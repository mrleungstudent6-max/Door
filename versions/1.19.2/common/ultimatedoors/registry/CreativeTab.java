package ultimatedoors.registry;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * A creative tab of the bundled mods. Before 1.19.3 the tabs are in an array, and they ask each item whether it is there.
 */
public final class CreativeTab
{
	/** Only the name of the registration tasks. */
	public static final ResourceKey<Registry<CreativeTab>> REGISTRY = ResourceKey.createRegistryKey(new ResourceLocation("creative_mode_tab"));

	private static final List<CreativeTab> ALL = new ArrayList<>();
	private static @Nullable Set<Item> searchable;

	private Component title = Component.empty();
	private Supplier<ItemStack> icon = () -> ItemStack.EMPTY;
	private Items items = (features, output, operator) -> {};
	private @Nullable CreativeModeTab tab;

	public interface Items
	{
		void add(Object features, Output output, boolean operator);
	}

	public interface Output
	{
		void accept(ItemStack stack);

		default void accept(Item item)
		{
			accept(new ItemStack(item));
		}
	}

	public CreativeTab title(Component title)
	{
		this.title = title;
		return this;
	}

	public CreativeTab icon(Supplier<ItemStack> icon)
	{
		this.icon = icon;
		return this;
	}

	public CreativeTab displayItems(Items items)
	{
		this.items = items;
		return this;
	}

	public Component getTitle()
	{
		return title;
	}

	public ItemStack getIcon()
	{
		return icon.get();
	}

	public void fill(List<ItemStack> list)
	{
		items.add(this, list::add, false);
		com.fizzware.dramaticdoors.setup.DDContent.assignItemsToTabs(tab, new Contents(list));
	}

	public void set(CreativeModeTab tab)
	{
		this.tab = tab;
		ALL.add(this);
		searchable = null;
	}

	public boolean is(CreativeModeTab other)
	{
		return tab != null && tab == other;
	}

	/** Whether the item is in one of the tabs of the bundled mods, and so in the search tab. */
	public static boolean isSearchable(Item item)
	{
		Set<Item> set = searchable;
		if (set == null)
		{
			set = new HashSet<>();
			for (CreativeTab tab : ALL)
			{
				NonNullList<ItemStack> list = NonNullList.create();
				tab.fill(list);
				for (ItemStack stack : list)
					set.add(stack.getItem());
			}
			searchable = set;
		}
		return set.contains(item);
	}

	public record Contents(List<ItemStack> list) implements CreativeTabContents
	{
		private int indexOf(ItemStack stack)
		{
			for (int i = 0; i < list.size(); i++)
				if (ItemStack.isSameItemSameTags(list.get(i), stack))
					return i;
			return -1;
		}

		@Override
		public boolean contains(ItemStack stack)
		{
			return indexOf(stack) >= 0;
		}

		@Override
		public void add(ItemStack stack)
		{
			list.add(stack);
		}

		@Override
		public void insertBefore(ItemStack existing, ItemStack stack)
		{
			list.add(indexOf(existing), stack);
		}

		@Override
		public void insertAfter(ItemStack existing, ItemStack stack)
		{
			list.add(indexOf(existing) + 1, stack);
		}
	}
}
