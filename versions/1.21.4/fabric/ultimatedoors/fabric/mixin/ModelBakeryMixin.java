package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.client.resources.model.ModelBakery;
import ultimatedoors.fabric.UltimateDoorsFabricClient;

/** The models of Fabric API are changed one by one, but the animated copies need the one of another block. */
@Mixin(ModelBakery.class)
public class ModelBakeryMixin
{
	@ModifyReturnValue(method = "bakeModels", at = @At("RETURN"))
	private ModelBakery.BakingResult ultimatedoors$changeModels(ModelBakery.BakingResult models)
	{
		UltimateDoorsFabricClient.changeModels(models.blockStateModels());
		return models;
	}
}
