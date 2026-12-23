package nadiendev.malisisdoorsrevived.animated;

import java.util.Map;

import nadiendev.malisisdoorsrevived.door.DoorAppearance;
import nadiendev.malisisdoorsrevived.door.IDoorBlock;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.world.level.block.state.BlockState;

public class AnimatedCopiesClient
{
	/** Called with the models of all the blocks, once they are baked. */
	public static void useOriginalModels(Map<BlockState, BlockStateModel> models)
	{
		for (AnimatedCopies.Copy copy : AnimatedCopies.getCopies())
		{
			if (!(copy.animated() instanceof IDoorBlock door) || !(door.getAppearance() instanceof DoorAppearance.Copy appearance))
				continue;
			for (BlockState state : copy.animated().getStateDefinition().getPossibleStates())
			{
				BlockStateModel model = models.get(appearance.copyState(state));
				if (model != null)
					models.put(state, model);
			}
		}
	}
}
