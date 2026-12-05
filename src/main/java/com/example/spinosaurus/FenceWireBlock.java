package com.example.spinosaurus;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Das gespannte Gitter zwischen zwei Pfosten. */
public class FenceWireBlock extends Block {
	public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;

	private static final VoxelShape ALONG_X = Block.box(0, 0, 7, 16, 16, 9);
	private static final VoxelShape ALONG_Z = Block.box(7, 0, 0, 9, 16, 16);

	public FenceWireBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(AXIS, Direction.Axis.Z));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(AXIS);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		return state.getValue(AXIS) == Direction.Axis.X ? ALONG_X : ALONG_Z;
	}

	/** Entfernt das Gitter ab "start" in eine Richtung und loest es vom Pfosten am Ende. */
	static void removeRun(Level level, BlockPos start, Direction direction, boolean drop) {
		BlockPos pos = start.relative(direction);
		while (level.getBlockState(pos).is(FenceBlocks.WIRE)
				&& level.getBlockState(pos).getValue(AXIS) == direction.getAxis()) {
			level.destroyBlock(pos, drop);
			pos = pos.relative(direction);
		}
		BlockState end = level.getBlockState(pos);
		if (end.is(FenceBlocks.POST)) {
			level.setBlock(pos, end.setValue(FencePostBlock.side(direction.getOpposite()), false), Block.UPDATE_ALL);
		}
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (!level.isClientSide()) {
			// ein zerschnittenes Gitter loest die ganze Reihe
			Direction forward = state.getValue(AXIS) == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
			removeRun(level, pos, forward, !player.isCreative());
			removeRun(level, pos, forward.getOpposite(), !player.isCreative());
		}
		return super.playerWillDestroy(level, pos, state, player);
	}
}
