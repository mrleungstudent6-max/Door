package ultimatedoors.forge.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.core.Holder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;

/**
 * Forge follows the aliases of a registry when it is asked for a value, but not for a holder, which is what the game uses to read the
 * blocks of the chunks : the doors saved with their old id would disappear.
 */
@Mixin(targets = "net.minecraftforge.registries.NamespacedWrapper")
public abstract class NamespacedWrapperMixin<T>
{
	@ModifyReturnValue(method = "get(Lnet/minecraft/resources/Identifier;)Ljava/util/Optional;", at = @At("RETURN"))
	private Optional<Holder.Reference<T>> ultimatedoors$followAliases(Optional<Holder.Reference<T>> holder, Identifier id)
	{
		@SuppressWarnings("unchecked")
		Registry<T> registry = (Registry<T>) (Object) this;
		if (holder.isPresent() || !registry.key().equals(Registries.BLOCK))
			return holder;
		//without the default value
		return registry.getOptional(id).map(registry::wrapAsHolder).map(alias -> alias instanceof Holder.Reference<T> reference ? reference : null);
	}
}
