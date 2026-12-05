package com.example.spinosaurus;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Schiebetor aus 3 x 2 Bloecken. Das Modell wird vom unteren mittleren Teil gezeichnet,
 * jeder Teil hat seine eigene Kollision.
 */
public class GateBlock extends Block {
	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
	public static final IntegerProperty COLUMN = IntegerProperty.create("column", 0, 2); // 0 = links
	public static final IntegerProperty ROW = IntegerProperty.create("row", 0, 1);
	public static final BooleanProperty OPEN = BooleanProperty.create("open");
	public static final IntegerProperty OFFSET = IntegerProperty.create("offset", 0, 3); // schon verschoben

	private static final int DISTANCE = 3;
	private static final int TICKS_PER_STEP = 4;
	// ohne Nachbar-Updates, damit das Tor beim Verschieben nicht zerfaellt
	private static final int FLAGS = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;

	private static final VoxelShape NORTH = Block.box(0, 0, 0, 16, 16, 5);
	private static final VoxelShape SOUTH = Block.box(0, 0, 11, 16, 16, 16);
	private static final VoxelShape WEST = Block.box(0, 0, 0, 5, 16, 16);
	private static final VoxelShape EAST = Block.box(11, 0, 0, 16, 16, 16);

	public GateBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any()
				.setValue(FACING, Direction.NORTH).setValue(COLUMN, 1).setValue(ROW, 0)
				.setValue(OPEN, false).setValue(OFFSET, 0));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, COLUMN, ROW, OPEN, OFFSET);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return switch (state.getValue(FACING)) {
			case SOUTH -> SOUTH;
			case WEST -> WEST;
			case EAST -> EAST;
			default -> NORTH;
		};
	}

	/** "Rechts" aus Sicht von jemandem, der auf die Vorderseite schaut. */
	private static Direction right(BlockState state) {
		return state.getValue(FACING).getCounterClockWise();
	}

	/** Der untere mittlere Teil, von dem aus alles berechnet wird. */
	private static BlockPos origin(BlockPos pos, BlockState state) {
		return pos.relative(right(state), 1 - state.getValue(COLUMN)).below(state.getValue(ROW));
	}

	private static BlockPos partPos(BlockPos origin, BlockState state, int column, int row) {
		return origin.relative(right(state), column - 1).above(row);
	}

	private List<BlockPos> parts(BlockPos origin, BlockState state) {
		List<BlockPos> list = new ArrayList<>();
		for (int column = 0; column < 3; column++) {
			for (int row = 0; row < 2; row++) {
				list.add(partPos(origin, state, column, row));
			}
		}
		return list;
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
		for (BlockPos pos : this.parts(context.getClickedPos(), state)) {
			if (context.getLevel().isOutsideBuildHeight(pos) || !context.getLevel().getBlockState(pos).canBeReplaced()) {
				return null;
			}
		}
		return state;
	}

	@Override
	public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
		this.place(level, pos, state);
	}

	private void place(Level level, BlockPos origin, BlockState state) {
		for (int column = 0; column < 3; column++) {
			for (int row = 0; row < 2; row++) {
				level.setBlock(partPos(origin, state, column, row),
						state.setValue(COLUMN, column).setValue(ROW, row), FLAGS);
			}
		}
	}

	/** Entfernt alle Teile des Tors, ausser dem angegebenen. */
	private void remove(Level level, BlockPos origin, BlockState state, BlockPos keep) {
		for (BlockPos pos : this.parts(origin, state)) {
			if (!pos.equals(keep) && level.getBlockState(pos).is(this)) {
				level.setBlock(pos, Blocks.AIR.defaultBlockState(), FLAGS);
			}
		}
	}

	/** Ist an allen Stellen Platz, wenn das Tor um die angegebene Strecke rutscht? */
	private boolean canMove(Level level, BlockPos origin, BlockState state, Direction direction, int distance) {
		List<BlockPos> own = this.parts(origin, state);
		for (int step = 1; step <= distance; step++) {
			for (BlockPos pos : own) {
				BlockPos next = pos.relative(direction, step);
				if (!own.contains(next) && !level.getBlockState(next).canBeReplaced()) {
					return false;
				}
			}
		}
		return true;
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
		if (level.isClientSide()) {
			return InteractionResult.SUCCESS;
		}
		BlockPos origin = origin(pos, state);
		int offset = state.getValue(OFFSET);
		if (offset != (state.getValue(OPEN) ? DISTANCE : 0)) {
			return InteractionResult.SUCCESS; // bewegt sich gerade
		}
		boolean open = !state.getValue(OPEN);
		Direction direction = open ? right(state) : right(state).getOpposite();
		if (!this.canMove(level, origin, state, direction, DISTANCE)) {
			if (player instanceof ServerPlayer serverPlayer) {
				serverPlayer.sendSystemMessage(Component.translatable("message.spinosaurus.gate_blocked"));
			}
			return InteractionResult.SUCCESS;
		}
		this.place(level, origin, state.setValue(OPEN, open));
		level.scheduleTick(origin, this, TICKS_PER_STEP);
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (state.getValue(COLUMN) != 1 || state.getValue(ROW) != 0) {
			return;
		}
		int offset = state.getValue(OFFSET);
		int goal = state.getValue(OPEN) ? DISTANCE : 0;
		if (offset == goal) {
			return;
		}
		Direction direction = goal > offset ? right(state) : right(state).getOpposite();
		if (!this.canMove(level, pos, state, direction, 1)) {
			level.scheduleTick(pos, this, 20); // etwas steht im Weg: spaeter weiter
			return;
		}
		BlockPos next = pos.relative(direction);
		int newOffset = offset + Integer.signum(goal - offset);
		this.remove(level, pos, state, null);
		this.place(level, next, state.setValue(OFFSET, newOffset));
		level.playSound(null, next, SoundEvents.PISTON_EXTEND, SoundSource.BLOCKS, 0.5F, 0.7F);
		if (newOffset != goal) {
			level.scheduleTick(next, this, TICKS_PER_STEP);
		}
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (!level.isClientSide()) {
			// ein abgebauter Teil entfernt das ganze Tor und gibt genau einen Block zurueck
			this.remove(level, origin(pos, state), state, pos);
			if (!player.isCreative()) {
				Block.popResource(level, pos, new ItemStack(this));
			}
		}
		return super.playerWillDestroy(level, pos, state, player);
	}
}
