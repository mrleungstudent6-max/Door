package ultimatedoors.neoforge.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.core.Holder;
import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

/** The aliases of this NeoForge are forgotten by this method, which reads the saved blocks. */
@Mixin(MappedRegistry.class)
public abstract class MappedRegistryMixin<T>
{
	@Shadow
	@Final
	ResourceKey<? extends Registry<T>> key;

	@Shadow
	public abstract Optional<Holder.Reference<T>> getHolder(ResourceKey<T> key);

	@ModifyReturnValue(method = "getHolder(Lnet/minecraft/resources/ResourceLocation;)Ljava/util/Optional;", at = @At("RETURN"))
	private Optional<Holder.Reference<T>> ultimatedoors$followAliases(Optional<Holder.Reference<T>> holder, ResourceLocation id)
	{
		return holder.isEmpty() ? getHolder(ResourceKey.create(key, id)) : holder;
	}
}
