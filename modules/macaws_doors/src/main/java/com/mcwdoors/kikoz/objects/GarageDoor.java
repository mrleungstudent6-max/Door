package com.mcwdoors.kikoz.objects;

import org.jspecify.annotations.Nullable;

import com.mcwdoors.kikoz.init.SoundsInit;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * Garage doors and portcullises.<br>
 * Only the {@linkplain GaragePart#TOP roller box} is placed. When it closes, it fills the air below with curtain blocks, down to the first
 * block. When it opens, it removes them. The neighbouring boxes of the same type follow.
 */
public class GarageDoor extends Block
{
	public static final EnumProperty<GaragePart> PART = EnumProperty.create("part", GaragePart.class);
	public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
	public static final BooleanProperty OPEN = BlockStateProperties.OPEN;
	public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

	private static final VoxelShape EAST = Block.box(6, 0, 0, 10, 16, 16);
	private static final VoxelShape NORTH = Block.box(0, 0, 6, 16, 16, 10);

	public GarageDoor(BlockBehaviour.Properties properties)
	{
		super(properties);
		registerDefaultState(stateDefinition.any()
											.setValue(FACING, Direction.NORTH)
											.setValue(OPEN, true)
											.setValue(POWERED, false)
											.setValue(PART, GaragePart.TOP));
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder)
	{
		builder.add(FACING, OPEN, POWERED, PART);
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return state.getValue(FACING).getAxis() == Direction.Axis.X ? NORTH : EAST;
	}

	@Override
	public @Nullable BlockState getStateForPlacement(BlockPlaceContext context)
	{
		return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getClockWise());
	}

	@Override
	protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit)
	{
		//lets the players put another box against this one
		if (stack.is(asItem()))
			return InteractionResult.PASS;
		if (!level.isClientSide())
			toggle(level, pos, !state.getValue(OPEN), player);
		return InteractionResult.SUCCESS;
	}

	private void toggle(Level level, BlockPos pos, boolean open, @Nullable Player player)
	{
		toggleDoor(level, pos, open);
		level.playSound(null, pos, SoundsInit.GARAGE.get(), SoundSource.BLOCKS, 0.5F, level.getRandom().nextFloat() * 0.1F + 0.8F);
		level.gameEvent(player, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
	}

	/**
	 * Opens or closes the column of the position, and all the columns next to it.
	 */
	public void toggleDoor(Level level, BlockPos pos, boolean open)
	{
		BlockPos top = pos;
		while (level.getBlockState(top.above()).is(this))
			top = top.above();

		BlockState box = level.getBlockState(top);
		if (!box.is(this))
			return;

		level.setBlock(top, box.setValue(OPEN, open), Block.UPDATE_ALL);
		if (open)
			clearCurtain(level, top);
		else
		{
			BlockState curtain = defaultBlockState().setValue(FACING, box.getValue(FACING)).setValue(PART, GaragePart.MIDDLE).setValue(OPEN, false);
			//the curtain never goes below the world
			for (BlockPos current = top.below(); level.isInsideBuildHeight(current.getY()) && level.getBlockState(current).isAir(); current = current.below())
				level.setBlock(current, curtain, Block.UPDATE_ALL);
		}

		for (Direction side : Direction.Plane.HORIZONTAL)
		{
			BlockState neighbour = level.getBlockState(top.relative(side));
			if (neighbour.is(this) && neighbour.getValue(PART) == GaragePart.TOP && neighbour.getValue(OPEN) != open)
				toggleDoor(level, top.relative(side), open);
		}
	}

	private void clearCurtain(Level level, BlockPos top)
	{
		for (BlockPos current = top.below(); isCurtain(level.getBlockState(current)); current = current.below())
			level.setBlock(current, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
	}

	private boolean isCurtain(BlockState state)
	{
		return state.is(this) && state.getValue(PART) != GaragePart.TOP;
	}

	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston)
	{
		//only the box listens to redstone : the curtain comes and goes
		if (level.isClientSide() || block == this || state.getValue(PART) != GaragePart.TOP)
			return;
		boolean powered = level.hasNeighborSignal(pos) || level.hasNeighborSignal(pos.below());
		if (powered == state.getValue(POWERED))
			return;
		level.setBlock(pos, state.setValue(POWERED, powered), Block.UPDATE_CLIENTS);
		if (state.getValue(OPEN) != powered)
			toggle(level, pos, powered, null);
	}

	/**
	 * The curtain goes with its box, whatever destroyed it.
	 */
	@Override
	protected void affectNeighborsAfterRemoval(BlockState state, ServerLevel level, BlockPos pos, boolean movedByPiston)
	{
		super.affectNeighborsAfterRemoval(state, level, pos, movedByPiston);
		if (state.getValue(PART) == GaragePart.TOP)
			clearCurtain(level, pos);
	}

	@Override
	protected BlockState rotate(BlockState state, Rotation rotation)
	{
		return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
	}

	@Override
	protected BlockState mirror(BlockState state, Mirror mirror)
	{
		return state.rotate(mirror.getRotation(state.getValue(FACING)));
	}

	@Override
	protected boolean isPathfindable(BlockState state, PathComputationType type)
	{
		return false;
	}

	public enum GaragePart implements StringRepresentable
	{
		TOP("top"),
		MIDDLE("middle");

		private final String name;

		GaragePart(String name)
		{
			this.name = name;
		}

		@Override
		public String getSerializedName()
		{
			return name;
		}
	}
}
