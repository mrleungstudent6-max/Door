package nadiendev.malisisdoorsrevived.config;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import nadiendev.malisisdoorsrevived.animated.AnimatedCopies;
import nadiendev.malisisdoorsrevived.animated.DoorIntegration;
import ultimatedoors.config.ConfigOption;
import ultimatedoors.config.ConfigSpec;

/**
 * Configuration of MalisisDoors. The options are per world and synced to the clients.
 *
 * @author Ordinastie
 */
public class MalisisDoorsConfig
{
	public static final ConfigSpec SERVER_SPEC;

	public static final ConfigOption ANIMATE_VANILLA_DOORS;
	public static final ConfigOption ANIMATE_VANILLA_TRAPDOORS;
	public static final ConfigOption ANIMATE_VANILLA_FENCE_GATES;
	public static final Map<String, ConfigOption> INTEGRATIONS = new LinkedHashMap<>();
	/** Macaw's Doors and Dramatic Doors : their own blocks are animated, they are not replaced. */
	public static final Map<String, ConfigOption> IN_PLACE = new LinkedHashMap<>();

	static
	{
		ConfigSpec.Builder builder = new ConfigSpec.Builder();
		builder.comment("Vanilla doors, trapdoors and fence gates are replaced by their animated version when placed or used.").push("vanilla");
		ANIMATE_VANILLA_DOORS = builder	.comment("Animate the vanilla doors.")
										.translation("malisisdoors.configuration.animateVanillaDoors")
										.define("animateVanillaDoors", true);
		ANIMATE_VANILLA_TRAPDOORS = builder	.comment("Animate the vanilla trapdoors.")
											.translation("malisisdoors.configuration.animateVanillaTrapdoors")
											.define("animateVanillaTrapdoors", true);
		ANIMATE_VANILLA_FENCE_GATES = builder	.comment("Animate the vanilla fence gates.")
												.translation("malisisdoors.configuration.animateVanillaFenceGates")
												.define("animateVanillaFenceGates", true);
		builder.pop();
		builder.comment("Doors, trapdoors and fence gates of other mods are replaced by their animated version when placed or used.").push("integrations");
		for (var mod : List.of(Map.entry("mcwdoors", "Macaw's Doors"), Map.entry("dramaticdoors", "Dramatic Doors"), Map.entry("extradoors", "Extra Doors")))
			IN_PLACE.put(mod.getKey(),
						builder	.comment("Animate the doors of " + mod.getValue() + ". The blocks stay the same, only their opening is animated.")
								.translation("malisisdoors.configuration." + mod.getKey())
								.define(mod.getKey(), true));
		for (DoorIntegration integration : AnimatedCopies.INTEGRATIONS)
			INTEGRATIONS.put(integration.modId(),
								builder	.comment("Animate the doors, trapdoors and fence gates of " + integration.name() + ".")
										.translation("malisisdoors.configuration." + integration.modId())
										.define(integration.modId(), true));
		builder.pop();
		SERVER_SPEC = builder.build();
	}

	/**
	 * Whether the doors of this mod have to be animated in place.
	 */
	public static boolean isAnimatedInPlace(String modId)
	{
		ConfigOption value = IN_PLACE.get(modId);
		return value != null && (!SERVER_SPEC.isLoaded() || value.get());
	}
}
