package ultimatedoors.neoforge;

import java.util.List;

import org.jspecify.annotations.Nullable;

import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import nadiendev.malisiscorerevived.registry.MalisisCoreRegistries;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import nadiendev.malisisdoorsrevived.client.MalisisItemRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;
import net.neoforged.neoforge.client.model.data.ModelProperty;
import net.neoforged.neoforge.common.NeoForge;
import ultimatedoors.UltimateDoors;
import ultimatedoors.client.BlockModels;
import ultimatedoors.client.InPlaceDoorAnimator;
import ultimatedoors.client.RenderLayers;
import ultimatedoors.registry.ClientRegistries;

@Mod(value = UltimateDoors.MOD_ID, dist = Dist.CLIENT)
public class UltimateDoorsNeoForgeClient
{
	public UltimateDoorsNeoForgeClient(IEventBus modEventBus)
	{
		modEventBus.addListener((ModelEvent.ModifyBakingResult event) -> BlockModels.change(event.getModels(), HideableModel::new));
		modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> ClientRegistries.fill());
		modEventBus.addListener((RegisterClientReloadListenersEvent event) -> event.registerReloadListener(ObjModelCache.INSTANCE));
		modEventBus.addListener(UltimateDoorsNeoForgeClient::registerExtensions);
		modEventBus.addListener((FMLClientSetupEvent event) -> event.enqueueWork(() -> {
			MalisisDoorsClient.registerItemProperties();
			RenderLayers.register(ItemBlockRenderTypes::setRenderLayer);
		}));
		NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> InPlaceDoorAnimator.tick());
		NeoForge.EVENT_BUS.addListener((RenderLevelStageEvent event) -> {
			if (event.getStage() == RenderLevelStageEvent.Stage.AFTER_BLOCK_ENTITIES)
				InPlaceDoorAnimator.render(event.getPoseStack(), event.getCamera().getPosition(), Minecraft.getInstance().renderBuffers().bufferSource());
		});
	}

	private static void registerExtensions(RegisterClientExtensionsEvent event)
	{
		event.registerBlock(new MultiBlockPartEffects(), MalisisCoreRegistries.MULTIBLOCK_PART.get());
		event.registerItem(new IClientItemExtensions()
		{
			@Override
			public BlockEntityWithoutLevelRenderer getCustomRenderer()
			{
				return MalisisItemRenderer.get();
			}
		}, MalisisDoorsClient.itemsWithRenderer().toArray(Item[]::new));
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends BakedModelWrapper<BakedModel>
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

	/** The particles of the parts are the ones of the block which controls them. */
	private static class MultiBlockPartEffects implements IClientBlockExtensions
	{
		@Override
		public boolean addHitEffects(BlockState state, Level level, net.minecraft.world.phys.HitResult target, ParticleEngine manager)
		{
			return true;
		}

		@Override
		public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine manager)
		{
			BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
			if (origin != null)
				manager.destroy(pos, level.getBlockState(origin));
			return true;
		}
	}

	@Mod(value = MalisisDoors.MODID, dist = Dist.CLIENT)
	public static class Malisis
	{
		public Malisis(ModContainer container)
		{
			container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
			MalisisDoorsClient.init();
		}
	}
}
