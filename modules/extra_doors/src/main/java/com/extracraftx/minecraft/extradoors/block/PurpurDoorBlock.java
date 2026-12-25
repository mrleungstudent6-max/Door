package com.extracraftx.minecraft.extradoors.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.phys.BlockHitResult;

/** Teleports the players to its other side, and only opens by hand when there is no room for them there. */
public class PurpurDoorBlock extends ExtraDoorBlock
{
	public PurpurDoorBlock(BlockBehaviour.Properties properties)
	{
		super(properties, DoorTypes.PURPUR);
	}

	@Override
	protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit)
	{
		if (state.getValue(OPEN))
		{
			setOpen(player, level, state, pos, false);
			return InteractionResult.SUCCESS;
		}
		Direction side = hit.getDirection();
		if (state.getValue(FACING).getAxis() != side.getAxis())
			return InteractionResult.FAIL;
		if (!level.isClientSide())
		{
			BlockPos bottom = state.getValue(HALF) == DoubleBlockHalf.UPPER ? pos.below() : pos;
			if (!PurpurTeleport.teleport(player, level, bottom.relative(side.getOpposite()), player.getYRot() + 180, player.getXRot(), 0))
				setOpen(null, level, state, pos, true);
		}
		return InteractionResult.SUCCESS;
	}
}
