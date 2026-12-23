package ultimatedoors.config;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BooleanSupplier;

/**
 * The options of a mod, by section, whatever the mod loader is.
 */
public final class ConfigSpec
{
	private final List<ConfigOption> options;
	private final Map<String, String> sections;
	private volatile BooleanSupplier loaded = () -> false;

	private ConfigSpec(List<ConfigOption> options, Map<String, String> sections)
	{
		this.options = List.copyOf(options);
		this.sections = sections;
	}

	public List<ConfigOption> options()
	{
		return options;
	}

	/** The names of the sections, with their comments. */
	public Map<String, String> sections()
	{
		return sections;
	}

	public void bind(BooleanSupplier loaded)
	{
		this.loaded = loaded;
	}

	/** Whether the options have the values of the current world. */
	public boolean isLoaded()
	{
		return loaded.getAsBoolean();
	}

	public static final class Builder
	{
		private final List<ConfigOption> options = new ArrayList<>();
		private final Map<String, String> sections = new LinkedHashMap<>();
		private String section = "";
		private String comment = "";
		private String translation = "";

		public Builder comment(String comment)
		{
			this.comment = comment;
			return this;
		}

		public Builder translation(String translation)
		{
			this.translation = translation;
			return this;
		}

		public Builder push(String section)
		{
			this.section = section;
			sections.put(section, comment);
			return this;
		}

		public Builder pop()
		{
			section = "";
			return this;
		}

		public ConfigOption define(String name, boolean defaultValue)
		{
			ConfigOption option = new ConfigOption(section, name, comment, translation, defaultValue);
			options.add(option);
			return option;
		}

		public ConfigSpec build()
		{
			return new ConfigSpec(options, sections);
		}
	}
}
