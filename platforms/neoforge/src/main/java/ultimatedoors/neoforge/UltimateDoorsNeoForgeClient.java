package ultimatedoors.neoforge;

import java.util.List;
import java.util.Map;

import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import nadiendev.malisiscorerevived.registry.MalisisCoreRegistries;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.animated.AnimatedCopiesClient;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.AddClientReloadListenersEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.model.DelegateBlockStateModel;
import net.neoforged.neoforge.common.NeoForge;
import ultimatedoors.UltimateDoors;
import ultimatedoors.client.InPlaceDoorAnimator;

@Mod(value = UltimateDoors.MOD_ID, dist = Dist.CLIENT)
public class UltimateDoorsNeoForgeClient
{
	public UltimateDoorsNeoForgeClient(IEventBus modEventBus)
	{
		modEventBus.addListener(UltimateDoorsNeoForgeClient::changeModels);
		modEventBus.addListener((AddClientReloadListenersEvent event) -> event.addListener(MalisisCore.id("obj_models"), ObjModelCache.INSTANCE));
		modEventBus.addListener((RegisterClientExtensionsEvent event) -> event.registerBlock(new MultiBlockPartEffects(), MalisisCoreRegistries.MULTIBLOCK_PART.get()));
		NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> InPlaceDoorAnimator.tick());
		NeoForge.EVENT_BUS.addListener((SubmitCustomGeometryEvent event) -> InPlaceDoorAnimator.render(event.getPoseStack(), event.getLevelRenderState().cameraRenderState.pos, event.getSubmitNodeCollector()));
	}

	private static void changeModels(ModelEvent.ModifyBakingResult event)
	{
		Map<BlockState, BlockStateModel> models = event.getBakingResult().blockStateModels();
		AnimatedCopiesClient.useOriginalModels(models);
		InPlaceDoorAnimator.onModelsLoaded();
		models.replaceAll((state, model) -> InPlaceDoorAnimator.canBeHidden(state.getBlock()) ? new HideableModel(model) : model);
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends DelegateBlockStateModel
	{
		HideableModel(BlockStateModel delegate)
		{
			super(delegate);
		}

		@Override
		public void collectParts(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random, List<BlockStateModelPart> parts)
		{
			if (!InPlaceDoorAnimator.isHidden(state, pos))
				super.collectParts(level, pos, state, random, parts);
		}
	}

	/** The particles of the parts are the ones of the block which controls them. */
	private static class MultiBlockPartEffects implements IClientBlockExtensions
	{
		@Override
		public boolean addHitEffects(BlockState state, Level level, BlockPos pos, Direction face, ParticleEngine manager)
		{
			return true;
		}

		@Override
		public boolean addDestroyEffects(BlockState state, Level level, BlockPos pos, ParticleEngine manager)
		{
			BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
			if (origin != null)
				level.addDestroyBlockEffect(pos, level.getBlockState(origin));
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
