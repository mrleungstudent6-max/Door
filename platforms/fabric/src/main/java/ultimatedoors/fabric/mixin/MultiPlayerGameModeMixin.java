package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import nadiendev.malisisdoorsrevived.item.ForcefieldItem;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;

/** The blocks can be used with the forcefield item, even when sneaking. */
@Mixin(MultiPlayerGameMode.class)
public class MultiPlayerGameModeMixin
{
	@ModifyExpressionValue(method = "performUseItemOn", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/player/LocalPlayer;isSecondaryUseActive()Z"))
	private boolean ultimatedoors$useBlocks(boolean sneaking, @Local(argsOnly = true) LocalPlayer player)
	{
		return sneaking && !ForcefieldItem.isOnlyItemInHands(player);
	}
}
