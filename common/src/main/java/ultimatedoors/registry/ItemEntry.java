package ultimatedoors.registry;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;

public class ItemEntry<T extends Item> extends RegistryEntry<T> implements ItemLike
{
	ItemEntry(Identifier id)
	{
		super(id);
	}

	@Override
	public Item asItem()
	{
		return get();
	}
}
