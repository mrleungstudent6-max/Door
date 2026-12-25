package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import ultimatedoors.registry.CreativeTab;

/** The items of the bundled mods are only in the lists of their tabs: the search tab asks each item. */
@Mixin(Item.class)
public class ItemSearchMixin
{
	@ModifyReturnValue(method = "allowedIn", at = @At("RETURN"))
	private boolean ultimatedoors$allowSearch(boolean allowed, CreativeModeTab tab)
	{
		return allowed || tab == CreativeModeTab.TAB_SEARCH && CreativeTab.isSearchable((Item) (Object) this);
	}
}
