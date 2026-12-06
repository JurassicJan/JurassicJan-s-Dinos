package com.example.spinosaurus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/** Zaungitter: erst einen Pfosten anklicken, dann den zweiten. */
public class FenceMeshItem extends Item {
	private static final int MAX_BETWEEN = 10;
	private static final Map<UUID, Selection> SELECTIONS = new HashMap<>();

	private record Selection(Level level, BlockPos pos) {
	}

	public FenceMeshItem(Properties properties) {
		super(properties);
	}

	@Override
	public InteractionResult useOn(UseOnContext context) {
		Level level = context.getLevel();
		BlockPos clicked = context.getClickedPos();
		if (!level.getBlockState(clicked).is(FenceBlocks.POST)) {
			return InteractionResult.PASS;
		}
		if (!(context.getPlayer() instanceof ServerPlayer player)) {
			return InteractionResult.SUCCESS;
		}

		Selection first = SELECTIONS.get(player.getUUID());
		if (first == null || first.level() != level || !level.getBlockState(first.pos()).is(FenceBlocks.POST)) {
			SELECTIONS.put(player.getUUID(), new Selection(level, clicked));
			message(player, "fence_first");
			return InteractionResult.SUCCESS;
		}
		SELECTIONS.remove(player.getUUID());

		BlockPos a = first.pos();
		int dx = clicked.getX() - a.getX();
		int dz = clicked.getZ() - a.getZ();
		if (dx == 0 && dz == 0) {
			message(player, "fence_cancel");
			return InteractionResult.SUCCESS;
		}
		// gerade Linie oder genau diagonal (45 Grad)
		if (dx != 0 && dz != 0 && Math.abs(dx) != Math.abs(dz)) {
			message(player, "fence_line");
			return InteractionResult.SUCCESS;
		}
		int length = Math.max(Math.abs(dx), Math.abs(dz));
		if (length - 1 > MAX_BETWEEN) {
			message(player, "fence_far");
			return InteractionResult.SUCCESS;
		}
		int sx = Integer.signum(dx);
		int sz = Integer.signum(dz);
		BlockState wireState = FenceWireBlock.stateFor(sx, sz);

		// verbunden wird jede Hoehe, auf der beide Pfostenstapel einen Pfosten haben
		int bottom = Math.max(bottom(level, a).getY(), bottom(level, clicked).getY());
		int top = Math.min(top(level, a).getY(), top(level, clicked).getY());
		if (bottom > top) {
			message(player, "fence_line");
			return InteractionResult.SUCCESS;
		}

		List<BlockPos> wires = new ArrayList<>();
		for (int y = bottom; y <= top; y++) {
			for (int i = 1; i < length; i++) {
				BlockPos pos = new BlockPos(a.getX() + sx * i, y, a.getZ() + sz * i);
				BlockState state = level.getBlockState(pos);
				if (FenceWireBlock.matches(state, sx, sz)) {
					continue; // schon gespannt
				}
				if (!state.canBeReplaced()) {
					message(player, "fence_blocked");
					return InteractionResult.SUCCESS;
				}
				wires.add(pos);
			}
		}
		if (!player.isCreative() && context.getItemInHand().getCount() < wires.size()) {
			player.sendSystemMessage(Component.translatable("message.spinosaurus.fence_items", wires.size()));
			return InteractionResult.SUCCESS;
		}

		for (BlockPos pos : wires) {
			level.setBlock(pos, wireState, Block.UPDATE_ALL);
		}
		for (int y = bottom; y <= top; y++) {
			connect(level, new BlockPos(a.getX(), y, a.getZ()), sx, sz);
			connect(level, new BlockPos(clicked.getX(), y, clicked.getZ()), -sx, -sz);
		}
		if (!player.isCreative()) {
			context.getItemInHand().shrink(wires.size());
		}
		level.playSound(null, clicked, SoundEvents.PISTON_CONTRACT, SoundSource.BLOCKS, 0.5F, 1.4F);
		message(player, "fence_done");
		return InteractionResult.SUCCESS;
	}

	private static void connect(Level level, BlockPos pos, int dx, int dz) {
		level.setBlock(pos, level.getBlockState(pos).setValue(FencePostBlock.arm(dx, dz), true), Block.UPDATE_ALL);
	}

	private static BlockPos bottom(Level level, BlockPos pos) {
		while (level.getBlockState(pos.below()).is(FenceBlocks.POST)) pos = pos.below();
		return pos;
	}

	private static BlockPos top(Level level, BlockPos pos) {
		while (level.getBlockState(pos.above()).is(FenceBlocks.POST)) pos = pos.above();
		return pos;
	}

	private static void message(ServerPlayer player, String key) {
		player.sendSystemMessage(Component.translatable("message.spinosaurus." + key));
	}
}
