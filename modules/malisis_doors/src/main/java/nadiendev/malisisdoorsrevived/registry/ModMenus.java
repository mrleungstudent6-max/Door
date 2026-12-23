package nadiendev.malisisdoorsrevived.registry;

import java.util.function.Supplier;

import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.menu.DoorFactoryMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.inventory.MenuType;
import ultimatedoors.platform.Platform;
import ultimatedoors.registry.Registrar;

public class ModMenus
{
	public static final Registrar<MenuType<?>> MENUS = Registrar.create(Registries.MENU, MalisisDoors.MODID);

	public static final Supplier<MenuType<DoorFactoryMenu>> DOOR_FACTORY = MENUS.register("door_factory",
																							() -> Platform.menuType(DoorFactoryMenu::new));
}
