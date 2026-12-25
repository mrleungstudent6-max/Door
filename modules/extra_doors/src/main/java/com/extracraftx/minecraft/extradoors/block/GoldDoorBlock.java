package com.extracraftx.minecraft.extradoors.block;

import org.jspecify.annotations.Nullable;

import com.extracraftx.minecraft.extradoors.sound.Sounds;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.redstone.Orientation;
import net.minecraft.world.phys.BlockHitResult;

/** Redstone locks this door : it opens by hand, but only while it is not powered. */
public class GoldDoorBlock extends ExtraDoorBlock
{
	public GoldDoorBlock(BlockBehaviour.Properties properties)
	{
		super(properties, DoorTypes.GOLD);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit)
	{
		if (state.getValue(POWERED))
		{
			level.playSound(player, pos, Sounds.LOCKED.get(), SoundSource.BLOCKS, 1.0F, level.getRandom().nextFloat() * 0.1F + 1.1F);
			return InteractionResult.CONSUME;
		}
		setOpen(player, level, state, pos, !state.getValue(OPEN));
		return InteractionResult.SUCCESS;
	}

	@Override
	protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, @Nullable Orientation orientation, boolean movedByPiston)
	{
		boolean powered = isReceivingPower(state, level, pos);
		if (block != this && powered != state.getValue(POWERED))
			level.setBlock(pos, state.setValue(POWERED, powered), 2);
	}

	@Override
	public @Nullable BlockState getStateForPlacement(BlockPlaceContext context)
	{
		BlockState state = super.getStateForPlacement(context);
		return state == null ? null : state.setValue(OPEN, false);
	}
}
