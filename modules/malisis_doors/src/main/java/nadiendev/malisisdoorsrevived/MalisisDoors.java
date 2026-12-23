package nadiendev.malisisdoorsrevived;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import nadiendev.malisisdoorsrevived.door.DoorRegistry;
import nadiendev.malisisdoorsrevived.animated.AnimatedCopies;
import nadiendev.malisisdoorsrevived.animated.AnimatedCopiesPack;
import nadiendev.malisisdoorsrevived.registry.ModBlockEntities;
import nadiendev.malisisdoorsrevived.registry.ModBlocks;
import nadiendev.malisisdoorsrevived.registry.ModCreativeTabs;
import nadiendev.malisisdoorsrevived.registry.ModDataComponents;
import nadiendev.malisisdoorsrevived.registry.ModItems;
import nadiendev.malisisdoorsrevived.registry.ModMenus;
import nadiendev.malisisdoorsrevived.registry.ModRecipes;
import nadiendev.malisisdoorsrevived.registry.ModSounds;
import net.minecraft.core.registries.Registries;
import ultimatedoors.registry.Registration;
import net.minecraft.resources.Identifier;

/**
 * MalisisDoors : animated doors, trapdoors and fence gates, and a lot of new doors.
 *
 * @author Ordinastie
 */
public class MalisisDoors
{
	public static final String MODID = "malisisdoors";
	public static final Logger LOGGER = LogUtils.getLogger();

	public static void init()
	{
		ModSounds.SOUNDS.register();
		ModDataComponents.COMPONENTS.register();
		ModBlocks.BLOCKS.register();
		ModItems.ITEMS.register();
		ModBlockEntities.BLOCK_ENTITIES.register();
		ModMenus.MENUS.register();
		ModRecipes.SERIALIZERS.register();
		ModCreativeTabs.TABS.register();
		Registration.on(Registries.BLOCK, Registration.LAST, AnimatedCopies::register);
		AnimatedCopiesPack.addPacks();

		//make sure the movements and sounds are registered before anything uses them
		LOGGER.debug("{} door movements registered", DoorRegistry.listMovements().size());


	}

	public static Identifier id(String path)
	{
		return Identifier.fromNamespaceAndPath(MODID, path);
	}
}
