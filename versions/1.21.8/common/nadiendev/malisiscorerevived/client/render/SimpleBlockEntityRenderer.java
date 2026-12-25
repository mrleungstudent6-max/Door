package nadiendev.malisiscorerevived.client.render;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;

/** The later versions need more than this to draw a block entity. */
public abstract class SimpleBlockEntityRenderer<T extends BlockEntity> implements BlockEntityRenderer<T>
{
	@Override
	public void render(T blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource collector, int light, int overlay, Vec3 cameraPosition)
	{
		RecordingBufferSource buffer = new RecordingBufferSource();
		render(blockEntity, partialTick, poseStack, buffer, light, overlay);
		buffer.submit(collector);
	}

	protected abstract void render(T blockEntity, float partialTick, PoseStack poseStack, RecordingBufferSource buffer, int light, int overlay);
}
