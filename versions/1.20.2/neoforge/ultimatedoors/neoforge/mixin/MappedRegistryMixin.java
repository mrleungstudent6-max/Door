package ultimatedoors.neoforge.mixin;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import net.minecraft.core.MappedRegistry;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

/** This NeoForge follows the aliases when it is asked with a key, but not with only the id. */
@Mixin(MappedRegistry.class)
public class MappedRegistryMixin
{
	@ModifyVariable(method = "get(Lnet/minecraft/resources/ResourceLocation;)Ljava/lang/Object;", at = @At("HEAD"), argsOnly = true)
	private @Nullable ResourceLocation ultimatedoors$followAliases(@Nullable ResourceLocation id)
	{
		return id == null ? null : ((Registry<?>) (Object) this).resolve(id);
	}
}
