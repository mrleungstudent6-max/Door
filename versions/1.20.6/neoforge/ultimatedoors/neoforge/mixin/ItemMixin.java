package ultimatedoors.neoforge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.item.Item;
import ultimatedoors.neoforge.UltimateDoorsNeoForgeClient;

/** The items get their client extensions when they are created, before the client exists : ours are found later. */
@Mixin(Item.class)
public class ItemMixin
{
	@ModifyReturnValue(method = "getRenderPropertiesInternal", at = @At("RETURN"), remap = false)
	private Object ultimatedoors$useExtensions(Object properties)
	{
		return UltimateDoorsNeoForgeClient.EXTENSIONS.getOrDefault((Item) (Object) this, properties);
	}
}
