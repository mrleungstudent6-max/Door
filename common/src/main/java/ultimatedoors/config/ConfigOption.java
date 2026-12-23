package ultimatedoors.config;

import java.util.function.BooleanSupplier;

/**
 * An option which can be turned on and off. The mod loader (or our own file, for the loaders without configurations) gives its value.
 */
public final class ConfigOption
{
	private final String section;
	private final String name;
	private final String comment;
	private final String translation;
	private final boolean defaultValue;
	private volatile BooleanSupplier value;

	ConfigOption(String section, String name, String comment, String translation, boolean defaultValue)
	{
		this.section = section;
		this.name = name;
		this.comment = comment;
		this.translation = translation;
		this.defaultValue = defaultValue;
		this.value = () -> defaultValue;
	}

	public String section()
	{
		return section;
	}

	public String name()
	{
		return name;
	}

	public String comment()
	{
		return comment;
	}

	public String translation()
	{
		return translation;
	}

	public boolean defaultValue()
	{
		return defaultValue;
	}

	public void bind(BooleanSupplier value)
	{
		this.value = value;
	}

	public boolean get()
	{
		return value.getAsBoolean();
	}
}
