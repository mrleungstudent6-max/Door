package ultimatedoors.forge;

import java.util.List;
import java.util.Map;

import nadiendev.malisiscorerevived.client.model.ObjModelCache;
import nadiendev.malisisdoorsrevived.animated.AnimatedCopiesClient;
import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.event.ModelEvent;
import net.minecraftforge.client.event.RegisterClientReloadListenersEvent;
import net.minecraftforge.event.TickEvent;
import ultimatedoors.client.InPlaceDoorAnimator;

/** Only loaded on the clients. */
final class UltimateDoorsForgeClient
{
	static void init()
	{
		ModelEvent.ModifyBakingResult.BUS.addListener(event -> changeModels(event.getResults().blockStateModels()));
		RegisterClientReloadListenersEvent.BUS.addListener(event -> event.registerReloadListener(ObjModelCache.INSTANCE));
		TickEvent.ClientTickEvent.Post.BUS.addListener(event -> InPlaceDoorAnimator.tick());
	}

	static void initMalisis()
	{
		MalisisDoorsClient.init();
	}

	private static void changeModels(Map<BlockState, BlockStateModel> models)
	{
		AnimatedCopiesClient.useOriginalModels(models);
		InPlaceDoorAnimator.onModelsLoaded();
		models.replaceAll((state, model) -> InPlaceDoorAnimator.canBeHidden(state.getBlock()) ? new HideableModel(model) : model);
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private record HideableModel(BlockStateModel delegate) implements BlockStateModel
	{
		@Override
		public void collectParts(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random, List<BlockStateModelPart> parts)
		{
			if (!InPlaceDoorAnimator.isHidden(state, pos))
				delegate.collectParts(level, pos, state, random, parts);
		}

		@Override
		@SuppressWarnings("deprecation")
		public void collectParts(RandomSource random, List<BlockStateModelPart> parts)
		{
			delegate.collectParts(random, parts);
		}

		@Override
		@SuppressWarnings("deprecation")
		public Material.Baked particleMaterial()
		{
			return delegate.particleMaterial();
		}

		@Override
		public Material.Baked particleMaterial(BlockAndTintGetter level, BlockPos pos, BlockState state)
		{
			return delegate.particleMaterial(level, pos, state);
		}

		@Override
		public int materialFlags()
		{
			return delegate.materialFlags();
		}
	}

	private UltimateDoorsForgeClient()
	{}
}
