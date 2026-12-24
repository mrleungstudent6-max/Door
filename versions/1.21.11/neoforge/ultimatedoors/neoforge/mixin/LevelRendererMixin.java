package ultimatedoors.neoforge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.state.LevelRenderState;
import ultimatedoors.client.InPlaceDoorAnimator;

/** There was no event to draw something with the block entities. */
@Mixin(LevelRenderer.class)
public class LevelRendererMixin
{
	@Inject(method = "submitBlockEntities", at = @At("TAIL"))
	private void ultimatedoors$drawMovingDoors(PoseStack poseStack, LevelRenderState state, SubmitNodeStorage collector, CallbackInfo info)
	{
		InPlaceDoorAnimator.render(poseStack, state.cameraRenderState.pos, collector);
	}
}
