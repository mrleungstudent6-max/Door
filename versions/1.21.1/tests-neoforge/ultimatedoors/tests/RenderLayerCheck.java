package ultimatedoors.tests;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.state.BlockState;

class RenderLayerCheck
{
	/** What is transparent is black on this layer. */
	static boolean isSolid(BlockState state)
	{
		return ItemBlockRenderTypes.getRenderLayers(state).contains(RenderType.solid());
	}
}
