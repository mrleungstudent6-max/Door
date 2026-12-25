package com.extracraftx.minecraft.extradoors.block;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.redstone.Orientation;

/** Every pulse of redstone turns this door to its other side ; the end of the pulse does nothing. It also opens by hand. */
public class GlassDoorBlock extends ExtraDoorBlock
{
	public GlassDoorBlock(BlockBehaviour.Properties properties)
	{
		super(properties, DoorTypes.GLASS);
	}

	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston)
	{
		boolean powered = isReceivingPower(state, level, pos);
		if (level.isClientSide() || block == this || powered == state.getValue(POWERED))
			return;
		if (powered)
		{
			BlockState current = state.setValue(POWERED, true);
			level.setBlock(pos, current, 2);
			setOpen(null, level, current, pos, !state.getValue(OPEN));
		}
		else
			level.setBlock(pos, state.setValue(POWERED, false), 2);
	}
}
