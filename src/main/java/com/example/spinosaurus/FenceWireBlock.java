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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Das gespannte Gitter zwischen zwei Pfosten.
 * Gerade: AXIS = X oder Z. Diagonal: AXIS = X laeuft in Richtung (+x, +z), AXIS = Z in Richtung (+x, -z).
 */
public class FenceWireBlock extends Block {
	public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.HORIZONTAL_AXIS;
	public static final BooleanProperty DIAGONAL = BooleanProperty.create("diagonal");

	private static final VoxelShape ALONG_X = Block.box(0, 0, 7, 16, 16, 9);
	private static final VoxelShape ALONG_Z = Block.box(7, 0, 0, 9, 16, 16);
	private static final VoxelShape DIAG_SAME = diagonal(false);
	private static final VoxelShape DIAG_OPPOSITE = diagonal(true);

	/** Treppe aus kleinen Boxen entlang der Zellendiagonale. */
	private static VoxelShape diagonal(boolean flip) {
		VoxelShape shape = Shapes.empty();
		for (int i = 0; i < 5; i++) {
			int a = i * 3;
			int z = flip ? 12 - a : a;
			shape = Shapes.or(shape, Block.box(a, 0, z, a + 4, 16, z + 4));
		}
		return shape;
	}

	public FenceWireBlock(Properties properties) {
		super(properties);
		this.registerDefaultState(this.stateDefinition.any().setValue(AXIS, Direction.Axis.Z).setValue(DIAGONAL, false));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(AXIS, DIAGONAL);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
		boolean x = state.getValue(AXIS) == Direction.Axis.X;
		if (state.getValue(DIAGONAL)) {
			return x ? DIAG_SAME : DIAG_OPPOSITE;
		}
		return x ? ALONG_X : ALONG_Z;
	}

	/** Laufrichtung (dx, dz) des Gitters. */
	public static int[] run(BlockState state) {
		boolean x = state.getValue(AXIS) == Direction.Axis.X;
		if (state.getValue(DIAGONAL)) {
			return x ? new int[] {1, 1} : new int[] {1, -1};
		}
		return x ? new int[] {1, 0} : new int[] {0, 1};
	}

	public static BlockState stateFor(int dx, int dz) {
		boolean straight = dx == 0 || dz == 0;
		Direction.Axis axis = straight ? (dx != 0 ? Direction.Axis.X : Direction.Axis.Z)
				: (Integer.signum(dx) == Integer.signum(dz) ? Direction.Axis.X : Direction.Axis.Z);
		return FenceBlocks.WIRE.defaultBlockState().setValue(AXIS, axis).setValue(DIAGONAL, !straight);
	}

	/** Verlaeuft dieser Gitterblock in der Linie (dx, dz) oder genau entgegengesetzt? */
	static boolean matches(BlockState state, int dx, int dz) {
		if (!state.is(FenceBlocks.WIRE)) {
			return false;
		}
		int[] r = run(state);
		return (r[0] == dx && r[1] == dz) || (r[0] == -dx && r[1] == -dz);
	}

	/** Entfernt das Gitter ab "start" in Richtung (dx, dz) und loest es vom Pfosten am Ende. */
	static void removeRun(Level level, BlockPos start, int dx, int dz, boolean drop) {
		BlockPos pos = start.offset(dx, 0, dz);
		while (matches(level.getBlockState(pos), dx, dz)) {
			level.destroyBlock(pos, drop);
			pos = pos.offset(dx, 0, dz);
		}
		BlockState end = level.getBlockState(pos);
		if (end.is(FenceBlocks.POST)) {
			level.setBlock(pos, end.setValue(FencePostBlock.arm(-dx, -dz), false), Block.UPDATE_ALL);
		}
	}

	@Override
	public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
		if (!level.isClientSide()) {
			// ein zerschnittenes Gitter loest die ganze Reihe
			int[] r = run(state);
			removeRun(level, pos, r[0], r[1], !player.isCreative());
			removeRun(level, pos, -r[0], -r[1], !player.isCreative());
		}
		return super.playerWillDestroy(level, pos, state, player);
	}
}
