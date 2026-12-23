package com.mcwdoors.kikoz.objects;

import org.jspecify.annotations.Nullable;

import com.mcwdoors.kikoz.init.SoundsInit;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A door which slides : shoji, jail and sliding glass doors.
 */
public class JapaneseDoors extends DoorBlock
{
	protected static final VoxelShape EAST = Block.box(0.0D, 0.0D, 7.0D, 16.0D, 16.0D, 9.0D);
	protected static final VoxelShape NORTH = Block.box(7.0D, 0.0D, 0.0D, 9.0D, 16.0D, 16.0D);

	public JapaneseDoors(BlockBehaviour.Properties properties, BlockSetType type)
	{
		super(type, properties);
	}

	protected VoxelShape getPanelShape(BlockState state)
	{
		return state.getValue(FACING).getAxis() == Direction.Axis.Z ? EAST : NORTH;
	}

	@Override
	protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return getPanelShape(state);
	}

	@Override
	protected VoxelShape getCollisionShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context)
	{
		return state.getValue(OPEN) ? Shapes.empty() : getPanelShape(state);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit)
	{
		if (!type().canOpenByHand())
			return InteractionResult.PASS;
		state = state.cycle(OPEN);
		level.setBlock(pos, state, Block.UPDATE_CLIENTS | Block.UPDATE_IMMEDIATE);
		playSlidingSound(player, level, pos);
		level.gameEvent(player, state.getValue(OPEN) ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
		return InteractionResult.SUCCESS;
	}

	@Override
	public void setOpen(@Nullable Entity entity, Level level, BlockState state, BlockPos pos, boolean open)
	{
		if (!state.is(this) || state.getValue(OPEN) == open)
			return;
		level.setBlock(pos, state.setValue(OPEN, open), Block.UPDATE_CLIENTS | Block.UPDATE_IMMEDIATE);
		playSlidingSound(entity, level, pos);
		level.gameEvent(entity, open ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
	}

	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston)
	{
		boolean powered = level.hasNeighborSignal(pos)
				|| level.hasNeighborSignal(pos.relative(state.getValue(HALF) == DoubleBlockHalf.LOWER ? Direction.UP : Direction.DOWN));
		if (defaultBlockState().is(block) || powered == state.getValue(POWERED))
			return;
		if (powered != state.getValue(OPEN))
		{
			playSlidingSound(null, level, pos);
			level.gameEvent(null, powered ? GameEvent.BLOCK_OPEN : GameEvent.BLOCK_CLOSE, pos);
		}
		level.setBlock(pos, state.setValue(POWERED, powered).setValue(OPEN, powered), Block.UPDATE_CLIENTS);
	}

	private static void playSlidingSound(@Nullable Entity entity, Level level, BlockPos pos)
	{
		level.playSound(entity, pos, SoundsInit.SHOJI.get(), SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.1F + 0.9F);
	}
}
