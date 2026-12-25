package com.extracraftx.minecraft.extradoors.block;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.redstone.Orientation;

/** This trapdoor opens by hand and ignores redstone. */
public class BambooTrapdoorBlock extends ExtraTrapdoorBlock
{
	public BambooTrapdoorBlock(BlockBehaviour.Properties properties)
	{
		super(properties, DoorTypes.BAMBOO);
	}

	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston)
	{
		//redstone does nothing
	}

	@Override
	public @Nullable BlockState getStateForPlacement(BlockPlaceContext context)
	{
		BlockState state = super.getStateForPlacement(context);
		return state == null ? null : state.setValue(OPEN, false).setValue(POWERED, false);
	}
}
