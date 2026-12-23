package ultimatedoors.vanilla.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.google.common.collect.Lists;
import com.google.common.collect.Iterables;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.component.BlockTransformer;
import net.minecraft.core.component.BlockTransformer.BlockTransformData;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.BlockTransformers;
import net.minecraft.world.item.context.UseOnContext;
import ultimatedoors.vanilla.CopperDoors;

@Mixin(BlockTransformer.class)
public class BlockTransformerMixin
{
	@ModifyExpressionValue(method = "transformBlock", at = @At(value = "FIELD", target = "Lnet/minecraft/core/component/BlockTransformer;transforms:Ljava/util/List;"))
	private List<BlockTransformData> ultimatedoors$scrapeDoors(List<BlockTransformData> transforms, @Local(argsOnly = true) UseOnContext context)
	{
		var transformer = context.getItemInHand().get(DataComponents.BLOCK_TRANSFORMER);
		if (transformer == null || !transformer.is(BlockTransformers.AXE))
			return transforms;
		return Lists.newArrayList(Iterables.concat(CopperDoors.getScraping(context.getLevel().registryAccess()), transforms));
	}
}
