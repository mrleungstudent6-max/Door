package ultimatedoors.registry;

import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/**
 * A creative tab of the bundled mods in the array of the game.
 */
public class BundledTab extends CreativeModeTab
{
	private final CreativeTab tab;

	private BundledTab(ResourceLocation name, CreativeTab tab)
	{
		super(nextIndex(), name.getNamespace() + "." + name.getPath());
		this.tab = tab;
		tab.set(this);
	}

	private static int nextIndex()
	{
		((net.fabricmc.fabric.impl.item.group.ItemGroupExtensions) CreativeModeTab.TAB_BUILDING_BLOCKS).fabric_expandArray();
		return CreativeModeTab.TABS.length - 1;
	}

	public static void registerAll()
	{
		for (int phase = Registration.NORMAL; phase <= Registration.LAST; phase++)
			Registration.run(CreativeTab.REGISTRY, phase, (id, value) -> new BundledTab(id, (CreativeTab) value));
	}

	@Override
	public Component getDisplayName()
	{
		return tab.getTitle();
	}

	@Override
	public ItemStack makeIcon()
	{
		return tab.getIcon();
	}

	@Override
	public void fillItemList(NonNullList<ItemStack> list)
	{
		tab.fill(list);
	}
}
