package ultimatedoors.registry;

import java.util.function.Consumer;
import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.Registry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

/**
 * A creative tab of the bundled mods. The tabs had no registry before 1.20: each mod loader makes them its way.
 */
public final class CreativeTab
{
	/** Only the name of the registration tasks. */
	public static final ResourceKey<Registry<CreativeTab>> REGISTRY = ResourceKey.createRegistryKey(new ResourceLocation("creative_mode_tab"));

	private Consumer<CreativeModeTab.Builder> properties = builder -> {};
	private @Nullable CreativeModeTab tab;

	public CreativeTab title(Component title)
	{
		properties = properties.andThen(builder -> builder.title(title));
		return this;
	}

	public CreativeTab icon(Supplier<ItemStack> icon)
	{
		properties = properties.andThen(builder -> builder.icon(icon));
		return this;
	}

	public CreativeTab displayItems(CreativeModeTab.DisplayItemsGenerator items)
	{
		properties = properties.andThen(builder -> builder.displayItems(items));
		return this;
	}

	public void configure(CreativeModeTab.Builder builder)
	{
		properties.accept(builder);
	}

	public void set(CreativeModeTab tab)
	{
		this.tab = tab;
	}

	public boolean is(CreativeModeTab other)
	{
		return tab != null && tab == other;
	}
}
