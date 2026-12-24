package ultimatedoors.fabric.mixin;

import java.util.Map;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;
import ultimatedoors.fabric.UltimateDoorsFabricClient;

@Mixin(ModelBakery.class)
public class ModelBakeryMixin
{
	@Shadow
	@Final
	private Map<ModelResourceLocation, BakedModel> bakedTopLevelModels;

	@Inject(method = "bakeModels", at = @At("RETURN"))
	private void ultimatedoors$changeModels(CallbackInfo info)
	{
		UltimateDoorsFabricClient.changeModels(bakedTopLevelModels);
	}
}
