package com.extracraftx.minecraft.extradoors.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

/** Teleports the players above or below it, and only opens by hand when there is no room for them there. */
public class PurpurTrapdoorBlock extends ExtraTrapdoorBlock
{
	private static final int MAX_DROP = 4;

	public PurpurTrapdoorBlock(BlockBehaviour.Properties properties)
	{
		super(properties, DoorTypes.PURPUR);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit)
	{
		if (state.getValue(OPEN))
		{
			swing(state, level, pos, player);
			return InteractionResult.SUCCESS;
		}
		Direction side = hit.getDirection();
		if (side.getAxis() != Direction.Axis.Y)
			return InteractionResult.FAIL;
		if (!level.isClientSide() && !PurpurTeleport.teleport(player, level, pos.relative(side.getOpposite()), player.getYRot(), -player.getXRot(), MAX_DROP))
			swing(state, level, pos, null);
		return InteractionResult.SUCCESS;
	}
}
