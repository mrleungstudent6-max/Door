package ultimatedoors.forge;

import java.lang.reflect.Method;

import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistry;
import net.minecraftforge.registries.IForgeRegistry;

/**
 * Forge has the aliases of the registries, but only opened them to the mods in 1.19.4.
 */
public class Aliases
{
	public static void add(IForgeRegistry<?> registry, ResourceLocation oldId, ResourceLocation newId)
	{
		try
		{
			Method method = ForgeRegistry.class.getDeclaredMethod("addAlias", ResourceLocation.class, ResourceLocation.class);
			method.setAccessible(true);
			method.invoke(registry, oldId, newId);
		}
		catch (ReflectiveOperationException e)
		{
			throw new IllegalStateException("Couldn't add the old id " + oldId, e);
		}
	}
}
