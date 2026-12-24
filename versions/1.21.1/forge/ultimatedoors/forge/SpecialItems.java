package ultimatedoors.forge;

import java.util.Set;

import nadiendev.malisisdoorsrevived.client.MalisisDoorsClient;
import nadiendev.malisisdoorsrevived.client.MalisisItemRenderer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;

/** The items drawn by the code of Malisis Doors. */
public final class SpecialItems
{
	private static volatile Set<Item> items = Set.of();

	public static final IClientItemExtensions EXTENSIONS = new IClientItemExtensions()
	{
		@Override
		public BlockEntityWithoutLevelRenderer getCustomRenderer()
		{
			return MalisisItemRenderer.get();
		}
	};

	/** Called when the items are registered. */
	static void init()
	{
		items = Set.copyOf(MalisisDoorsClient.itemsWithRenderer());
	}

	public static boolean contains(Item item)
	{
		return items.contains(item);
	}

	private SpecialItems()
	{}
}
