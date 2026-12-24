package ultimatedoors.platform;

import java.util.Optional;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;

/**
 * Reads the data of a block entity the way the later versions of the game do.
 */
public record ValueInput(CompoundTag tag, HolderLookup.@Nullable Provider registries)
{
	private DynamicOps<Tag> ops()
	{
		return registries != null ? registries.createSerializationContext(NbtOps.INSTANCE) : NbtOps.INSTANCE;
	}

	public <T> Optional<T> read(String name, Codec<T> codec)
	{
		Tag value = tag.get(name);
		return value == null ? Optional.empty() : codec.parse(ops(), value).result();
	}

	public boolean getBooleanOr(String name, boolean defaultValue)
	{
		return tag.contains(name, Tag.TAG_ANY_NUMERIC) ? tag.getBoolean(name) : defaultValue;
	}

	public int getIntOr(String name, int defaultValue)
	{
		return tag.contains(name, Tag.TAG_ANY_NUMERIC) ? tag.getInt(name) : defaultValue;
	}

	public Optional<Integer> getInt(String name)
	{
		return tag.contains(name, Tag.TAG_ANY_NUMERIC) ? Optional.of(tag.getInt(name)) : Optional.empty();
	}

	public double getDoubleOr(String name, double defaultValue)
	{
		return tag.contains(name, Tag.TAG_ANY_NUMERIC) ? tag.getDouble(name) : defaultValue;
	}

	public Optional<String> getString(String name)
	{
		return tag.contains(name, Tag.TAG_STRING) ? Optional.of(tag.getString(name)) : Optional.empty();
	}

	public String getStringOr(String name, String defaultValue)
	{
		return getString(name).orElse(defaultValue);
	}

	public Optional<ValueInput> child(String name)
	{
		return tag.contains(name, Tag.TAG_COMPOUND) ? Optional.of(new ValueInput(tag.getCompound(name), registries)) : Optional.empty();
	}
}
