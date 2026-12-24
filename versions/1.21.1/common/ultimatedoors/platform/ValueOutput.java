package ultimatedoors.platform;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;

/**
 * Writes the data of a block entity the way the later versions of the game do.
 */
public record ValueOutput(CompoundTag tag, HolderLookup.@Nullable Provider registries)
{
	private DynamicOps<Tag> ops()
	{
		return registries != null ? registries.createSerializationContext(NbtOps.INSTANCE) : NbtOps.INSTANCE;
	}

	public <T> void store(String name, Codec<T> codec, T value)
	{
		codec.encodeStart(ops(), value).result().ifPresent(encoded -> tag.put(name, encoded));
	}

	public <T> void storeNullable(String name, Codec<T> codec, @Nullable T value)
	{
		if (value != null)
			store(name, codec, value);
	}

	public void putBoolean(String name, boolean value)
	{
		tag.putBoolean(name, value);
	}

	public void putInt(String name, int value)
	{
		tag.putInt(name, value);
	}

	public void putDouble(String name, double value)
	{
		tag.putDouble(name, value);
	}

	public void putString(String name, String value)
	{
		tag.putString(name, value);
	}

	public ValueOutput child(String name)
	{
		CompoundTag child = new CompoundTag();
		tag.put(name, child);
		return new ValueOutput(child, registries);
	}
}
