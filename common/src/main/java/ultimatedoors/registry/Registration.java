package ultimatedoors.registry;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

/**
 * What the mods of the bundle have to register, whatever the mod loader is. Each platform calls {@link #run} for every registry, when it
 * lets the mods fill it.
 */
public final class Registration
{
	/** The contents of the bundled mods. */
	public static final int NORMAL = 0;
	/** The doors which copy the doors of other mods : these have to be there already. */
	public static final int AFTER_OTHER_MODS = 1;
	/** What looks at everything which was registered. */
	public static final int LAST = 2;

	@FunctionalInterface
	public interface Helper<T>
	{
		void register(Identifier id, T value);
	}

	private record Task(int phase, Consumer<Helper<Object>> action)
	{}

	private static final Map<ResourceKey<?>, List<Task>> TASKS = new LinkedHashMap<>();

	/** The mod loaders create several of the bundled mods at the same time, on different threads. */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static synchronized <T> void on(ResourceKey<? extends Registry<T>> registry, int phase, Consumer<Helper<T>> action)
	{
		List<Task> tasks = TASKS.computeIfAbsent(registry, key -> new ArrayList<>());
		tasks.add(new Task(phase, (Consumer) action));
		tasks.sort(Comparator.comparingInt(Task::phase));
	}

	/** Runs the tasks of one phase for a registry. */
	public static void run(ResourceKey<?> registry, int phase, Helper<Object> helper)
	{
		List<Task> tasks;
		synchronized (Registration.class)
		{
			tasks = List.copyOf(TASKS.getOrDefault(registry, List.of()));
		}
		for (Task task : tasks)
		{
			if (task.phase == phase)
				task.action.accept(helper);
		}
	}

	private Registration()
	{}
}
