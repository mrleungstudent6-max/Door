package ultimatedoors.vanilla;

import net.minecraft.core.Registry;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * The registries where the later versions have them.
 */
public class BuiltInRegistries
{
	public static final Registry<? extends Registry<?>> REGISTRY = Registry.REGISTRY;
	public static final Registry<Block> BLOCK = Registry.BLOCK;
	public static final Registry<Item> ITEM = Registry.ITEM;
	public static final Registry<BlockEntityType<?>> BLOCK_ENTITY_TYPE = Registry.BLOCK_ENTITY_TYPE;
	public static final Registry<MenuType<?>> MENU = Registry.MENU;
	public static final Registry<SoundEvent> SOUND_EVENT = Registry.SOUND_EVENT;
}
