package ultimatedoors.fabric;

import java.util.Map;
import java.util.function.Supplier;

import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import nadiendev.malisisdoorsrevived.client.MalisisItemRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.rendering.v1.BuiltinItemRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.fabricmc.fabric.api.renderer.v1.model.ForwardingBakedModel;
import net.fabricmc.fabric.api.renderer.v1.render.RenderContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.packs.PackType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.client.BlockModels;
import ultimatedoors.client.InPlaceDoorAnimator;
import ultimatedoors.client.RenderLayers;
import ultimatedoors.registry.ClientRegistries;

public class UltimateDoorsFabricClient implements ClientModInitializer
{
	@Override
	public void onInitializeClient()
	{
		MalisisDoorsClient.init();

		UltimateDoorsFabric.registerReloadListener(PackType.CLIENT_RESOURCES, MalisisCore.id("obj_models"), ObjModelCache.INSTANCE);
		ClientTickEvents.END_CLIENT_TICK.register(minecraft -> InPlaceDoorAnimator.tick());
		WorldRenderEvents.AFTER_ENTITIES.register(context -> InPlaceDoorAnimator.render(context.matrixStack(), context.camera().getPosition(), Minecraft.getInstance().renderBuffers().bufferSource()));

		ClientPlayNetworking.registerGlobalReceiver(FabricConfig.Sync.TYPE, (sync, context) -> {
			if (!context.client().hasSingleplayerServer())
				FabricConfig.setRemote(sync.values());
		});
		ClientPlayConnectionEvents.DISCONNECT.register((handler, minecraft) -> FabricConfig.setRemote(null));
	}

	/** Called after {@link UltimateDoorsFabric#registerContents()}. */
	public static void registerContents()
	{
		ClientRegistries.fill();
		MalisisDoorsClient.registerItemProperties();
		RenderLayers.register(BlockRenderLayerMap.INSTANCE::putBlock);
		MalisisDoorsClient.itemsWithRenderer().forEach(item -> BuiltinItemRendererRegistry.INSTANCE.register(item,
				(stack, context, poseStack, buffer, light, overlay) -> MalisisItemRenderer.get().renderByItem(stack, context, poseStack, buffer, light, overlay)));
	}

	/** Called with the models of all the blocks and items. */
	public static void changeModels(Map<ModelResourceLocation, BakedModel> models)
	{
		BlockModels.change(models, HideableModel::new);
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends ForwardingBakedModel
	{
		HideableModel(BakedModel model)
		{
			wrapped = model;
		}

		@Override
		public boolean isVanillaAdapter()
		{
			return false;
		}

		@Override
		public void emitBlockQuads(BlockAndTintGetter level, BlockState state, BlockPos pos, Supplier<RandomSource> random, RenderContext context)
		{
			if (!InPlaceDoorAnimator.isHidden(state, pos))
				super.emitBlockQuads(level, state, pos, random, context);
		}
	}
}
