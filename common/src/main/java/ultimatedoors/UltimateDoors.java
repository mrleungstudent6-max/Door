package ultimatedoors;

import org.slf4j.Logger;

import ultimatedoors.platform.Platform;
import ultimatedoors.registry.Registration;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

/**
 * The mod which holds the bundle together. The four door mods keep their own mod ids, entry points and namespaces ; what they need from
 * each other is here and in the <code>integrations</code> folder.
 */
public class UltimateDoors
{
	public static final String MOD_ID = "ultimatedoors";
	public static final Logger LOGGER = LogUtils.getLogger();

	/** Where Malisis Doors Revived registered the animated copies of the Macaw doors. */
	private static final String OLD_COPIES = "animated/mcwdoors/";

	public static void init()
	{
		Registration.on(Registries.BLOCK, Registration.LAST, helper -> addAliases());
	}

	/**
	 * Malisis Doors Revived replaced the Macaw doors by copies when they were used. These copies don't exist here : in the worlds which
	 * have some, they become the original doors again.
	 */
	private static void addAliases()
	{
		BuiltInRegistries.BLOCK	.keySet()
								.stream()
								.filter(id -> id.getNamespace().equals("mcwdoors"))
								.toList()
								.forEach(id -> Platform.addBlockAlias(Identifier.fromNamespaceAndPath("malisisdoors", OLD_COPIES + id.getPath()), id));
	}
}
