package nadiendev.malisiscorerevived.client.render;

import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;

/** The later versions need more than this to draw a block entity. */
public abstract class SimpleBlockEntityRenderer<T extends BlockEntity> implements BlockEntityRenderer<T>
{
	@Override
	public abstract void render(T blockEntity, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int light, int overlay);
}
