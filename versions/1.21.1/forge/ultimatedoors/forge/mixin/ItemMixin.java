package ultimatedoors.forge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.item.Item;
import ultimatedoors.forge.SpecialItems;

/** The items get their renderer when they are created, before the client exists : ours are found later. */
@Mixin(Item.class)
public class ItemMixin
{
	@ModifyReturnValue(method = "getRenderPropertiesInternal", at = @At("RETURN"), remap = false)
	private Object ultimatedoors$useRenderer(Object properties)
	{
		return SpecialItems.contains((Item) (Object) this) ? SpecialItems.EXTENSIONS : properties;
	}
}
