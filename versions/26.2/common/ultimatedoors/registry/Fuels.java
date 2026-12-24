package ultimatedoors.registry;

import java.util.IdentityHashMap;
import java.util.Map;

import net.minecraft.world.item.Item;

/** The items which burn. Since 26.3 it's a property of the item. */
public final class Fuels
{
	private static final Map<Item, Integer> TIMES = new IdentityHashMap<>();

	public static synchronized void add(Item item, int ticks)
	{
		TIMES.put(item, ticks);
	}

	/** @return the time in ticks, 0 for the items of the others */
	public static int get(Item item)
	{
		return TIMES.getOrDefault(item, 0);
	}

	private Fuels()
	{}
}
