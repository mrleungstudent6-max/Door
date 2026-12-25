package ultimatedoors.fabric;

import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;

import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.api.renderer.v1.model.FabricBakedModel;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.DelegateBakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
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
		RenderLayers.register(BlockRenderLayerMap.INSTANCE::putBlock);
	}

	/** Called with the models of all the blocks and items. */
	public static void changeModels(Map<ModelResourceLocation, BakedModel> models)
	{
		BlockModels.change(models, HideableModel::new);
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends DelegateBakedModel
	{
		HideableModel(BakedModel model)
		{
			super(model);
		}

		@Override
		public boolean isVanillaAdapter()
		{
			return false;
		}

		@Override
		public void emitBlockQuads(QuadEmitter emitter, BlockAndTintGetter level, BlockState state, BlockPos pos, Supplier<RandomSource> random, Predicate<@Nullable Direction> cullTest)
		{
			if (!InPlaceDoorAnimator.isHidden(state, pos))
				((FabricBakedModel) parent).emitBlockQuads(emitter, level, state, pos, random, cullTest);
		}
	}
}
