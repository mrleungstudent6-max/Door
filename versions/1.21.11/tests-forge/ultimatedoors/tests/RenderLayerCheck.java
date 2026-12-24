package ultimatedoors.tests;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.world.level.block.state.BlockState;

class RenderLayerCheck
{
	/** What is transparent is black on this layer. */
	@SuppressWarnings("deprecation")
	static boolean isSolid(BlockState state)
	{
		return ItemBlockRenderTypes.getRenderLayers(state).contains(ChunkSectionLayer.SOLID);
	}
}
