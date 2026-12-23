package ultimatedoors.platform;

import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;

import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;

/**
 * What the common code asks to the mod loader. There is one version of this class per platform.
 */
public final class Platform
{
	@FunctionalInterface
	public interface MenuFactory<T extends AbstractContainerMenu>
	{
		T create(int containerId, Inventory inventory, BlockPos pos);
	}

	public record PackEntry(PackType type, RepositorySource source)
	{}

	public static final List<PackEntry> PACKS = new ArrayList<>();

	public static boolean isModLoaded(String modId)
	{
		return FabricLoader.getInstance().isModLoaded(modId);
	}

	public static void addPack(PackType type, RepositorySource source)
	{
		PACKS.add(new PackEntry(type, source));
	}

	/** The blocks saved with the old id become the new ones. */
	public static void addBlockAlias(Identifier oldId, Identifier newId)
	{
		BuiltInRegistries.BLOCK.addAlias(oldId, newId);
	}

	/** Whether honeycombs do something to this block. */
	public static boolean canBeWaxed(Block block)
	{
		return HoneycombItem.getWaxed(block.defaultBlockState()).isPresent();
	}

	/** Whether axes do something to this block. */
	public static boolean canBeScraped(Block block)
	{
		return HoneycombItem.WAX_OFF_BY_BLOCK.get().containsKey(block) || WeatheringCopper.getPrevious(block).isPresent();
	}

	/** A menu which knows the position of its block on the client. */
	public static <T extends AbstractContainerMenu> MenuType<T> menuType(MenuFactory<T> factory)
	{
		return new ExtendedMenuType<T, BlockPos>(factory::create, BlockPos.STREAM_CODEC);
	}

	public static void openMenu(ServerPlayer player, MenuProvider provider, BlockPos pos)
	{
		player.openMenu(new ExtendedMenuProvider<BlockPos>()
		{
			@Override
			public BlockPos getScreenOpeningData(ServerPlayer player)
			{
				return pos;
			}

			@Override
			public Component getDisplayName()
			{
				return provider.getDisplayName();
			}

			@Override
			public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player)
			{
				return provider.createMenu(containerId, inventory, player);
			}
		});
	}

	/** A creative tab, which comes after the given ones when the mod loader can do it. */
	@SafeVarargs
	public static CreativeModeTab.Builder creativeTab(ResourceKey<CreativeModeTab>... tabsBefore)
	{
		return FabricCreativeModeTab.builder();
	}

	public static boolean hasCorrectTool(Player player, BlockState state, Level level, BlockPos pos)
	{
		return player.hasCorrectToolForDrops(state);
	}

	private Platform()
	{}
}
