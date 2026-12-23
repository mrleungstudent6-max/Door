package ultimatedoors.registry;

import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;

public class BlockEntry<T extends Block> extends RegistryEntry<T> implements ItemLike
{
	BlockEntry(Identifier id)
	{
		super(id);
	}

	/** The entry of a block which already exists. */
	public static <T extends Block> BlockEntry<T> of(Identifier id, T block)
	{
		BlockEntry<T> entry = new BlockEntry<>(id);
		entry.set(block);
		return entry;
	}

	@Override
	public Item asItem()
	{
		return get().asItem();
	}
}
