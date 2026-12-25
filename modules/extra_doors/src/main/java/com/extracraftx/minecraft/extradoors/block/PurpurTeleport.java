package com.extracraftx.minecraft.extradoors.block;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;

/** Purpur is made of chorus fruits : its doors bring the players to their other side without opening. */
final class PurpurTeleport
{
	/** Same as the chorus fruits : the particles between the two places. */
	private static final byte TELEPORT_EVENT = 46;

	/**
	 * Only called by the server.
	 *
	 * @param maxDrop how many blocks the floor may be under the place
	 * @return false if there is no room for the player there
	 */
	static boolean teleport(Player player, Level level, BlockPos to, float yaw, float pitch, int maxDrop)
	{
		if (!(player instanceof ServerPlayer serverPlayer) || !level.hasChunkAt(to) || level.getBlockState(to).isSuffocating(level, to))
			return false;

		BlockPos feet = to;
		while (level.getBlockState(feet.below()).getCollisionShape(level, feet.below()).isEmpty())
		{
			if (to.getY() - feet.getY() >= maxDrop)
				return false;
			feet = feet.below();
		}

		double x = feet.getX() + 0.5, y = feet.getY(), z = feet.getZ() + 0.5;
		AABB box = player.getBoundingBox().move(x - player.getX(), y - player.getY(), z - player.getZ());
		if (level.containsAnyLiquid(box) || level.getBlockState(feet.above()).isSuffocating(level, feet.above()))
			return false;

		player.stopRiding();
		serverPlayer.snapTo(x, y, z, yaw, pitch);
		serverPlayer.connection.teleport(x, y, z, yaw, pitch);
		level.broadcastEntityEvent(player, TELEPORT_EVENT);
		level.playSound(null, x, y, z, SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
		return true;
	}

	private PurpurTeleport()
	{}
}
