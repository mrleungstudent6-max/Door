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

/** This Forge does not ask the blocks what an axe scrapes. */
@Mixin(AxeItem.class)
public class AxeItemMixin
{
	/** The method of the game, and the one of Forge with the same name which replaces it in the later versions. */
	private static final String METHODS = "evaluateNewBlockState*";

	@ModifyExpressionValue(method = METHODS, remap = false, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/WeatheringCopper;getPrevious(Lnet/minecraft/world/level/block/state/BlockState;)Ljava/util/Optional;"))
	private Optional<BlockState> ultimatedoors$scrapeDoors(Optional<BlockState> scraped, @Local(argsOnly = true) BlockState state)
	{
		return ultimatedoors$or(scraped, CopperDoors.getPrevious(state.getBlock()), state);
	}

	@ModifyExpressionValue(method = METHODS, remap = false, at = @At(value = "INVOKE", target = "Ljava/util/Optional;map(Ljava/util/function/Function;)Ljava/util/Optional;"))
	private Optional<BlockState> ultimatedoors$removeWax(Optional<BlockState> unwaxed, @Local(argsOnly = true) BlockState state)
	{
		return ultimatedoors$or(unwaxed, CopperDoors.getUnwaxed(state.getBlock()), state);
	}

	private static Optional<BlockState> ultimatedoors$or(Optional<BlockState> result, Block door, BlockState state)
	{
		return result.isPresent() || door == null ? result : Optional.of(door.withPropertiesOf(state));
	}
}
