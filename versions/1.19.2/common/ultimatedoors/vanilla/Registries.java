package ultimatedoors.vanilla;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;

/**
 * The keys of the registries where the later versions have them.
 */
public class Registries
{
	public static final ResourceKey<Registry<Block>> BLOCK = Registry.BLOCK_REGISTRY;
	public static final ResourceKey<Registry<Item>> ITEM = Registry.ITEM_REGISTRY;
	public static final ResourceKey<Registry<BlockEntityType<?>>> BLOCK_ENTITY_TYPE = Registry.BLOCK_ENTITY_TYPE_REGISTRY;
	public static final ResourceKey<Registry<MenuType<?>>> MENU = Registry.MENU_REGISTRY;
	public static final ResourceKey<Registry<SoundEvent>> SOUND_EVENT = Registry.SOUND_EVENT_REGISTRY;
	public static final ResourceKey<Registry<RecipeSerializer<?>>> RECIPE_SERIALIZER = Registry.RECIPE_SERIALIZER_REGISTRY;
}
