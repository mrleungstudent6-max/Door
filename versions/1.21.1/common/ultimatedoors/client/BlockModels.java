package ultimatedoors.client;

import java.util.Map;
import java.util.function.UnaryOperator;

import nadiendev.malisisdoorsrevived.animated.AnimatedCopies;
import nadiendev.malisisdoorsrevived.door.DoorAppearance;
import nadiendev.malisisdoorsrevived.door.IDoorBlock;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

/**
 * What the bundle changes in the models of the blocks, once they are baked. The models of the items are in the same map.
 */
public final class BlockModels
{
	/**
	 * @param hideable makes a model which can disappear from the chunks, see {@link InPlaceDoorAnimator#isHidden}
	 */
	public static void change(Map<ModelResourceLocation, BakedModel> models, UnaryOperator<BakedModel> hideable)
	{
		for (AnimatedCopies.Copy copy : AnimatedCopies.getCopies())
		{
			if (!(copy.animated() instanceof IDoorBlock door) || !(door.getAppearance() instanceof DoorAppearance.Copy appearance))
				continue;
			for (BlockState state : copy.animated().getStateDefinition().getPossibleStates())
			{
				BakedModel model = models.get(BlockModelShaper.stateToModelLocation(appearance.copyState(state)));
				if (model != null)
					models.put(BlockModelShaper.stateToModelLocation(state), model);
			}
		}

		InPlaceDoorAnimator.onModelsLoaded();
		for (Block block : BuiltInRegistries.BLOCK)
		{
			if (!InPlaceDoorAnimator.canBeHidden(block))
				continue;
			for (BlockState state : block.getStateDefinition().getPossibleStates())
				models.computeIfPresent(BlockModelShaper.stateToModelLocation(state), (id, model) -> hideable.apply(model));
		}
	}

	private BlockModels()
	{}
}
