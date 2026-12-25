package ultimatedoors.forge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.Camera;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import ultimatedoors.client.InPlaceDoorAnimator;

/** There was no event to draw something with the block entities. */
@Mixin(LevelRenderer.class)
public class LevelRendererMixin
{
	/** Forge adds a parameter and a result to this method: this doesn't depend on them. */
	@ModifyVariable(method = "renderBlockEntities", at = @At("HEAD"), argsOnly = true)
	private PoseStack ultimatedoors$drawMovingDoors(PoseStack poseStack, @Local(argsOnly = true, ordinal = 0) MultiBufferSource.BufferSource buffer, @Local(argsOnly = true) Camera camera)
	{
		InPlaceDoorAnimator.render(poseStack, camera.getPosition(), buffer);
		return poseStack;
	}
}
