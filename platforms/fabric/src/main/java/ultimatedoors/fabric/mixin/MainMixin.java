package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.server.Main;
import ultimatedoors.fabric.UltimateDoorsFabric;

/** After the entry points of all the mods, and (thanks to the priority) before Fabric API freezes the registries. */
@Mixin(value = Main.class, priority = 500)
public class MainMixin
{
	@Inject(method = "main", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Util;startTimerHackThread()V"))
	private static void ultimatedoors$register(CallbackInfo info)
	{
		UltimateDoorsFabric.registerContents();
	}
}
