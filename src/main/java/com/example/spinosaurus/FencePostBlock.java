package com.example.spinosaurus;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Zaunpfosten: hoechstens 4 uebereinander, kann mit Zaungitter verbunden werden. */
public class FencePostBlock extends Block {
	public static final EnumProperty<Direction> FACING = BlockStateProperties.HORIZONTAL_FACING;
	public static final int MAX_HEIGHT = 4;
	/** Nur der oberste Pfosten eines Stapels traegt die Lampe. */
	public static final BooleanProperty LAMP = BooleanProperty.create("lamp");
	public static final BooleanProperty NORTH_EAST = BooleanProperty.create("ne");
	public static final BooleanProperty SOUTH_EAST = BooleanProperty.create("se");
	public static final BooleanProperty SOUTH_WEST = BooleanProperty.create("sw");
	public static final BooleanProperty NORTH_WEST = BooleanProperty.create("nw");

	/** Alle 8 Richtungen als (dx, dz). */
	public static final int[][] DIRECTIONS = {{0, -1}, {1, 0}, {0, 1}, {-1, 0}, {1, -1}, {1, 1}, {-1, 1}, {-1, -1}};

	private static final VoxelShape CENTER = Block.box(5, 0, 5, 11, 16, 11);

	public FencePostBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(LAMP, true)
				.setValue(BlockStateProperties.NORTH, false).setValue(BlockStateProperties.EAST, false)
				.setValue(BlockStateProperties.SOUTH, false).setValue(BlockStateProperties.WEST, false)
				.setValue(NORTH_EAST, false).setValue(SOUTH_EAST, false)
				.setValue(SOUTH_WEST, false).setValue(NORTH_WEST, false));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(FACING, LAMP, BlockStateProperties.NORTH, BlockStateProperties.EAST,
				BlockStateProperties.SOUTH, BlockStateProperties.WEST,
				NORTH_EAST, SOUTH_EAST, SOUTH_WEST, NORTH_WEST);
	}

	/** Anschluss-Eigenschaft fuer eine Richtung (dx, dz), gerade oder diagonal. */
	public static BooleanProperty arm(int dx, int dz) {
		if (dx == 0) {
			return dz < 0 ? BlockStateProperties.NORTH : BlockStateProperties.SOUTH;
		}
		if (dz == 0) {
			return dx > 0 ? BlockStateProperties.EAST : BlockStateProperties.WEST;
		}
		if (dx > 0) {
			return dz < 0 ? NORTH_EAST : SOUTH_EAST;
		}
		return dz > 0 ? SOUTH_WEST : NORTH_WEST;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		VoxelShape shape = CENTER;
		if (state.getValue(BlockStateProperties.NORTH)) shape = Shapes.or(shape, Block.box(7, 0, 0, 9, 16, 5));
		if (state.getValue(BlockStateProperties.SOUTH)) shape = Shapes.or(shape, Block.box(7, 0, 11, 9, 16, 16));
		if (state.getValue(BlockStateProperties.WEST)) shape = Shapes.or(shape, Block.box(0, 0, 7, 5, 16, 9));
		if (state.getValue(BlockStateProperties.EAST)) shape = Shapes.or(shape, Block.box(11, 0, 7, 16, 16, 9));
		if (state.getValue(NORTH_EAST)) shape = Shapes.or(shape, Block.box(10, 0, 2, 14, 16, 6));
		if (state.getValue(SOUTH_EAST)) shape = Shapes.or(shape, Block.box(10, 0, 10, 14, 16, 14));
		if (state.getValue(SOUTH_WEST)) shape = Shapes.or(shape, Block.box(2, 0, 10, 6, 16, 14));
		if (state.getValue(NORTH_WEST)) shape = Shapes.or(shape, Block.box(2, 0, 2, 6, 16, 6));
		return shape;
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		Level level = context.getLevel();
		BlockPos pos = context.getClickedPos();
		int height = 1;
		for (BlockPos p = pos.below(); level.getBlockState(p).is(this); p = p.below()) height++;
		for (BlockPos p = pos.above(); level.getBlockState(p).is(this); p = p.above()) height++;
		if (height > MAX_HEIGHT) {
			return null;
		}
		return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite())
				.setValue(LAMP, !level.getBlockState(pos.above()).is(this));
	}

	@Override
	protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
			Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		if (direction == Direction.UP) {
			return state.setValue(LAMP, !neighborState.is(this));
		}
		return state;
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (!level.isClientSide()) {
			// Gitter, das an diesem Pfosten haengt, faellt mit ab
			for (int[] d : DIRECTIONS) {
				if (state.getValue(arm(d[0], d[1]))) {
					FenceWireBlock.removeRun(level, pos, d[0], d[1], !player.isCreative());
				}
			}
		}
		return super.playerWillDestroy(level, pos, state, player);
	}
}
