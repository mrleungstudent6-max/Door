package ultimatedoors.registry;

import net.minecraft.world.item.ItemStack;

/**
 * The items of a creative tab, which can still be changed.
 */
public interface CreativeTabContents
{
	boolean contains(ItemStack stack);

	/** Adds an item at the end of the tab. */
	void add(ItemStack stack);

	/** Adds an item which is already in another tab, and so in the search tab. */
	void insertBefore(ItemStack existing, ItemStack stack);

	void insertAfter(ItemStack existing, ItemStack stack);
}
