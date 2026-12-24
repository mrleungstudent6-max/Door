package ultimatedoors.platform;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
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
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;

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

	/** The mods which add them are created at the same time. */
	public static final List<PackEntry> PACKS = new CopyOnWriteArrayList<>();

	public static boolean isModLoaded(String modId)
	{
		return ModList.isLoaded(modId);
	}

	public static void addPack(PackType type, RepositorySource source)
	{
		PACKS.add(new PackEntry(type, source));
	}

	/** The blocks saved with the old id become the new ones. */
	public static void addBlockAlias(Identifier oldId, Identifier newId)
	{
		((ForgeRegistry<Block>) ForgeRegistries.BLOCKS).addAlias(oldId, newId);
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
		return IForgeMenuType.create((id, inventory, buffer) -> factory.create(id, inventory, buffer.readBlockPos()));
	}

	public static void openMenu(ServerPlayer player, MenuProvider provider, BlockPos pos)
	{
		player.openMenu(provider, pos);
	}

	/** A creative tab, which comes after the given ones when the mod loader can do it. */
	@SafeVarargs
	public static CreativeModeTab.Builder creativeTab(ResourceKey<CreativeModeTab>... tabsBefore)
	{
		return CreativeModeTab.builder().withTabsBefore(tabsBefore);
	}

	public static boolean hasCorrectTool(Player player, BlockState state, Level level, BlockPos pos)
	{
		return state.canHarvestBlock(level, pos, player);
	}

	private Platform()
	{}
}
