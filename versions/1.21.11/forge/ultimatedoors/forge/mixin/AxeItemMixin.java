package ultimatedoors.forge.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.vanilla.CopperDoors;

/** This Forge asks the blocks what an axe strips instead of what it scrapes. */
@Mixin(AxeItem.class)
public class AxeItemMixin
{
	@ModifyExpressionValue(method = "evaluateNewBlockState(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/item/context/UseOnContext;)Ljava/util/Optional;", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/WeatheringCopper;getPrevious(Lnet/minecraft/world/level/block/state/BlockState;)Ljava/util/Optional;"))
	private Optional<BlockState> ultimatedoors$scrapeDoors(Optional<BlockState> scraped, @Local(argsOnly = true) BlockState state)
	{
		Block previous = CopperDoors.getPrevious(state.getBlock());
		return scraped.isPresent() || previous == null ? scraped : Optional.of(previous.withPropertiesOf(state));
	}
}
