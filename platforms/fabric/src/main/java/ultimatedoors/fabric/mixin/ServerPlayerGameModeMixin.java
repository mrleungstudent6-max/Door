package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import nadiendev.malisisdoorsrevived.item.ForcefieldItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.level.ServerPlayerGameMode;

/** The blocks can be used with the forcefield item, even when sneaking. */
@Mixin(ServerPlayerGameMode.class)
public class ServerPlayerGameModeMixin
{
	@ModifyExpressionValue(method = "useItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerPlayer;isSecondaryUseActive()Z"))
	private boolean ultimatedoors$useBlocks(boolean sneaking, @Local(argsOnly = true) ServerPlayer player)
	{
		return sneaking && !ForcefieldItem.isOnlyItemInHands(player);
	}
}
