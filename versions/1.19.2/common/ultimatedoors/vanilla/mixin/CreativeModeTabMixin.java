package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.fizzware.dramaticdoors.setup.DDContent;

import net.minecraft.core.NonNullList;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import ultimatedoors.registry.CreativeTab;

/** The tall and short doors next to the doors of the game. */
@Mixin(CreativeModeTab.class)
public class CreativeModeTabMixin
{
	@Inject(method = "fillItemList", at = @At("TAIL"))
	private void ultimatedoors$addItems(NonNullList<ItemStack> list, CallbackInfo ci)
	{
		DDContent.assignItemsToTabs((CreativeModeTab) (Object) this, new CreativeTab.Contents(list));
	}
}
