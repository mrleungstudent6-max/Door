package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.Minecraft;
import ultimatedoors.fabric.UltimateDoorsFabric;
import ultimatedoors.fabric.UltimateDoorsFabricClient;

/** After the entry points of all the mods, and (thanks to the priority) before Fabric API freezes the registries. */
@Mixin(value = Minecraft.class, priority = 500)
public class MinecraftMixin
{
	@Inject(method = "<init>", at = @At(value = "INVOKE", target = "Ljava/lang/Thread;currentThread()Ljava/lang/Thread;"))
	private void ultimatedoors$register(CallbackInfo info)
	{
		UltimateDoorsFabric.registerContents();
		UltimateDoorsFabricClient.registerContents();
	}
}
