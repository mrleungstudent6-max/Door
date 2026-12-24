package ultimatedoors.platform;

import org.jspecify.annotations.Nullable;

import com.mojang.serialization.Codec;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

/**
 * Something saved in the tag of an item : there were no data components before 1.20.5. The names are the ones of the components.
 */
public record ItemData<T>(String name, Codec<T> codec)
{
	public @Nullable T get(ItemStack stack)
	{
		CompoundTag tag = stack.getTag();
		Tag value = tag != null ? tag.get(name) : null;
		return value != null ? codec.parse(NbtOps.INSTANCE, value).result().orElse(null) : null;
	}

	public T getOrDefault(ItemStack stack, T defaultValue)
	{
		T value = get(stack);
		return value != null ? value : defaultValue;
	}

	public void set(ItemStack stack, T value)
	{
		codec.encodeStart(NbtOps.INSTANCE, value).result().ifPresent(encoded -> stack.getOrCreateTag().put(name, encoded));
	}

	public void remove(ItemStack stack)
	{
		stack.removeTagKey(name);
	}
}
