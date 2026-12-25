package ultimatedoors.neoforge.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.vanilla.CopperDoors;

@Mixin(HoneycombItem.class)
public class HoneycombItemMixin
{
	@ModifyReturnValue(method = "getWaxed", at = @At("RETURN"))
	private static Optional<BlockState> ultimatedoors$waxDoors(Optional<BlockState> waxed, BlockState state)
	{
		if (waxed.isPresent())
			return waxed;
		Block door = CopperDoors.getWaxed(state.getBlock());
		return door != null ? Optional.of(door.withPropertiesOf(state)) : waxed;
	}
}
