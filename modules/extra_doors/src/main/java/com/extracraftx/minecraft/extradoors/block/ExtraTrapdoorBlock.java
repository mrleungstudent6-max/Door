package com.extracraftx.minecraft.extradoors.block;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.Fluids;

/** A vanilla trapdoor ; the ones which behave in their own way extend it. */
public class ExtraTrapdoorBlock extends TrapDoorBlock
{
	public ExtraTrapdoorBlock(BlockBehaviour.Properties properties, BlockSetType type)
	{
		super(type, properties);
	}

	/**
	 * Opens or closes the trapdoor.
	 *
	 * @param player the one who hears the sound from their own game, null if everybody has to get it from the server
	 */
	protected void swing(BlockState state, Level level, BlockPos pos, @Nullable Player player)
	{
		boolean open = !state.getValue(OPEN);
		level.setBlock(pos, state.setValue(OPEN, open), 2);
		if (state.getValue(WATERLOGGED))
			level.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		playSound(player, level, pos, open);
	}
}
