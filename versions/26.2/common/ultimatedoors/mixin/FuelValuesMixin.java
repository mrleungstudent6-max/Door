package ultimatedoors.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.FuelValues;
import ultimatedoors.registry.Fuels;

/** Data packs and other mods win. */
@Mixin(FuelValues.class)
public class FuelValuesMixin
{
	@ModifyReturnValue(method = "isFuel", at = @At("RETURN"))
	private boolean ultimatedoors$isFuel(boolean fuel, ItemStack stack)
	{
		return fuel || Fuels.get(stack.getItem()) > 0;
	}

	@ModifyReturnValue(method = "burnDuration", at = @At("RETURN"))
	private int ultimatedoors$burnDuration(int ticks, ItemStack stack)
	{
		return ticks > 0 ? ticks : Fuels.get(stack.getItem());
	}
}
