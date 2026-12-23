package ultimatedoors.registry;

import java.util.function.Supplier;

import net.minecraft.resources.Identifier;

/**
 * Something which is, or will be, in a registry.
 */
public class RegistryEntry<T> implements Supplier<T>
{
	private final Identifier id;
	private T value;

	protected RegistryEntry(Identifier id)
	{
		this.id = id;
	}

	void set(T value)
	{
		this.value = value;
	}

	public Identifier getId()
	{
		return id;
	}

	@Override
	public T get()
	{
		if (value == null)
			throw new IllegalStateException(id + " is not registered yet");
		return value;
	}
}
