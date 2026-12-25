package ultimatedoors.fabric.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import ultimatedoors.platform.Platform;

/** The blocks saved with an old id : Fabric API only has aliases since 1.21.1. */
@Mixin(MappedRegistry.class)
public abstract class MappedRegistryMixin<T>
{
	@Shadow
	@Final
	ResourceKey<? extends Registry<T>> key;

	@Shadow
	public abstract T get(ResourceLocation id);

	@Shadow
	public abstract Optional<Holder.Reference<T>> getHolder(ResourceKey<T> key);

	@Shadow
	public abstract Optional<Holder.Reference<T>> getHolder(ResourceLocation id);

	private ResourceLocation ultimatedoors$getNewId(ResourceLocation id)
	{
		return id != null && key.equals(Registries.BLOCK) ? Platform.BLOCK_ALIASES.get(id) : null;
	}

	@ModifyReturnValue(method = "get(Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;", at = @At("RETURN"))
	private T ultimatedoors$followAliases(T value, ResourceLocation id)
	{
		ResourceLocation newId = value == null ? ultimatedoors$getNewId(id) : null;
		return newId != null ? get(newId) : value;
	}

	@ModifyReturnValue(method = "getHolder(Lnet/minecraft/resources/ResourceKey;)Ljava/util/Optional;", at = @At("RETURN"))
	private Optional<Holder.Reference<T>> ultimatedoors$followAliases(Optional<Holder.Reference<T>> holder, ResourceKey<T> id)
	{
		ResourceLocation newId = holder.isEmpty() ? ultimatedoors$getNewId(id.location()) : null;
		return newId != null ? getHolder(ResourceKey.create(key, newId)) : holder;
	}

	@ModifyReturnValue(method = "getHolder(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;", at = @At("RETURN"))
	private Optional<Holder.Reference<T>> ultimatedoors$followAliases(Optional<Holder.Reference<T>> holder, ResourceLocation id)
	{
		ResourceLocation newId = holder.isEmpty() ? ultimatedoors$getNewId(id) : null;
		return newId != null ? getHolder(newId) : holder;
	}
}
