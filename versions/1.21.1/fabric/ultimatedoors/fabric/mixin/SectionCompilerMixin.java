package ultimatedoors.fabric.mixin;

import java.util.List;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;

import nadiendev.malisisdoorsrevived.MalisisDoors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.chunk.SectionCompiler;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * The game drew twice what is drawn out of the screen too (MC-112730, which Forge and NeoForge fix) : the glass of our doors was nearly opaque.
 */
@Mixin(SectionCompiler.class)
public class SectionCompilerMixin
{
	/** The first list is the one of the section, the second one is always drawn. */
	@WrapWithCondition(method = "handleBlockEntity", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 0))
	private boolean ultimatedoors$drawOnce(List<Object> list, Object blockEntity)
	{
		return !(blockEntity instanceof BlockEntity be) || !BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(be.getType()).getNamespace().equals(MalisisDoors.MODID) || !ultimatedoors$isAlwaysDrawn(be);
	}

	private static <E extends BlockEntity> boolean ultimatedoors$isAlwaysDrawn(E blockEntity)
	{
		var renderer = Minecraft.getInstance().getBlockEntityRenderDispatcher().getRenderer(blockEntity);
		return renderer != null && renderer.shouldRenderOffScreen(blockEntity);
	}
}
