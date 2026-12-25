package ultimatedoors.forge;

import java.util.List;

import org.jspecify.annotations.Nullable;


import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.DelegateBakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.client.model.data.ModelData;
import net.minecraftforge.client.model.data.ModelProperty;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import ultimatedoors.client.BlockModels;
import ultimatedoors.client.InPlaceDoorAnimator;
import ultimatedoors.client.RenderLayers;
import ultimatedoors.registry.ClientRegistries;

/** Only loaded by the client. */
final class UltimateDoorsForgeClient
{
	static void init(IEventBus modBus)
	{
		modBus.addListener((ModelEvent.ModifyBakingResult event) -> BlockModels.change(event.getResults().blockStateModels(), HideableModel::new));
		modBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> ClientRegistries.fill());
		modBus.addListener((RegisterClientReloadListenersEvent event) -> event.registerReloadListener(ObjModelCache.INSTANCE));
		modBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(() -> {
			RenderLayers.register(ItemBlockRenderTypes::setRenderLayer);
		}));
		MinecraftForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent.Post event) -> InPlaceDoorAnimator.tick());
	}

	static void initMalisis()
	{
		MalisisDoorsClient.init();
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends DelegateBakedModel
	{
		private static final ModelProperty<Boolean> HIDDEN = new ModelProperty<>();
		private static final ModelData HIDDEN_DATA = ModelData.builder().with(HIDDEN, true).build();

		HideableModel(BakedModel delegate)
		{
			super(delegate);
		}

		@Override
		public ModelData getModelData(BlockAndTintGetter level, BlockPos pos, BlockState state, ModelData data)
		{
			return InPlaceDoorAnimator.isHidden(state, pos) ? HIDDEN_DATA : super.getModelData(level, pos, state, data);
		}

		@Override
		public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource random, ModelData data, @Nullable RenderType renderType)
		{
			return data.has(HIDDEN) ? List.of() : super.getQuads(state, side, random, data, renderType);
		}
	}

	private UltimateDoorsForgeClient()
	{}
}
