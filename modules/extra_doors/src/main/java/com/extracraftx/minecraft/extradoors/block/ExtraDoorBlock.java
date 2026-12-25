package com.extracraftx.minecraft.extradoors.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;

/** A vanilla door ; the ones which behave in their own way extend it. */
public class ExtraDoorBlock extends DoorBlock
{
	public ExtraDoorBlock(BlockBehaviour.Properties properties, BlockSetType type)
	{
		super(type, properties);
	}

	protected static boolean isReceivingPower(BlockState state, Level level, BlockPos pos)
	{
		return level.hasNeighborSignal(pos)
				|| level.hasNeighborSignal(pos.relative(state.getValue(HALF) == DoubleBlockHalf.LOWER ? Direction.UP : Direction.DOWN));
	}
}
