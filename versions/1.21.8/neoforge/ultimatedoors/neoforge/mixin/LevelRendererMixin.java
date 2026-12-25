package ultimatedoors.neoforge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.Camera;
import ultimatedoors.client.InPlaceDoorAnimator;

/** There was no event to draw something with the block entities. */
@Mixin(LevelRenderer.class)
public class LevelRendererMixin
{
	@Inject(method = "renderBlockEntities", at = @At("TAIL"))
	private void ultimatedoors$drawMovingDoors(PoseStack poseStack, MultiBufferSource.BufferSource buffer, MultiBufferSource.BufferSource crumbling, Camera camera, float partialTick, CallbackInfo info)
	{
		InPlaceDoorAnimator.render(poseStack, camera.getPosition(), buffer);
	}
}
