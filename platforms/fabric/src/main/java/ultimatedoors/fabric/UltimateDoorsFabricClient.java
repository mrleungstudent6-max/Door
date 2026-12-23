package ultimatedoors.fabric;

import java.util.List;
import java.util.Map;
import java.util.function.Predicate;

import org.jspecify.annotations.Nullable;

import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisisdoorsrevived.animated.AnimatedCopiesClient;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.model.loading.v1.wrapper.WrapperBlockStateModel;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.renderer.v1.mesh.QuadEmitter;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.client.InPlaceDoorAnimator;

public class UltimateDoorsFabricClient implements ClientModInitializer
{
	private static final List<ResourceKey<? extends Registry<?>>> REGISTRIES = List.of(	ClientRegistries.BLOCK_ENTITY_RENDERER, ClientRegistries.MENU_SCREEN,
																						ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE,
																						ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE);

	@Override
	public void onInitializeClient()
	{
		MalisisDoorsClient.init();
		ResourceLoader.get(PackType.CLIENT_RESOURCES).registerReloadListener(MalisisCore.id("obj_models"), ObjModelCache.INSTANCE);
		ClientTickEvents.END_CLIENT_TICK.register(minecraft -> InPlaceDoorAnimator.tick());
		LevelRenderEvents.COLLECT_SUBMITS.register(context -> InPlaceDoorAnimator.render(context.poseStack(), context.levelState().cameraRenderState.pos, context.submitNodeCollector()));
		ClientPlayNetworking.registerGlobalReceiver(FabricConfig.Sync.TYPE, (sync, context) -> {
			if (!context.client().hasSingleplayerServer())
				FabricConfig.setRemote(sync.values());
		});
		ClientPlayConnectionEvents.DISCONNECT.register((handler, minecraft) -> FabricConfig.setRemote(null));
	}

	/** Called after {@link UltimateDoorsFabric#registerContents()}. */
	public static void registerContents()
	{
		REGISTRIES.forEach(key -> UltimateDoorsFabric.register(BuiltInClientRegistries.REGISTRY, key));
	}

	/** Called with the models of all the blocks. */
	public static void changeModels(Map<BlockState, BlockStateModel> models)
	{
		AnimatedCopiesClient.useOriginalModels(models);
		InPlaceDoorAnimator.onModelsLoaded();
		models.replaceAll((state, model) -> InPlaceDoorAnimator.canBeHidden(state.getBlock()) ? new HideableModel(model) : model);
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends WrapperBlockStateModel
	{
		private static final Object HIDDEN = new Object();

		HideableModel(BlockStateModel model)
		{
			super(model);
		}

		@Override
		public void emitQuads(QuadEmitter emitter, BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random, Predicate<@Nullable Direction> cullTest)
		{
			if (!InPlaceDoorAnimator.isHidden(state, pos))
				super.emitQuads(emitter, level, pos, state, random, cullTest);
		}

		@Override
		public @Nullable Object createGeometryKey(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random)
		{
			return InPlaceDoorAnimator.isHidden(state, pos) ? HIDDEN : super.createGeometryKey(level, pos, state, random);
		}
	}
}
