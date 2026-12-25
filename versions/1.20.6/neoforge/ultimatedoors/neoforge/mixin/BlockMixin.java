package ultimatedoors.neoforge.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;

import net.minecraft.world.level.block.Block;
import ultimatedoors.neoforge.UltimateDoorsNeoForgeClient;

/** The blocks get their client extensions when they are created, before the client exists : ours are found later. */
@Mixin(Block.class)
public class BlockMixin
{
	@ModifyReturnValue(method = "getRenderPropertiesInternal", at = @At("RETURN"), remap = false)
	private Object ultimatedoors$useExtensions(Object properties)
	{
		return UltimateDoorsNeoForgeClient.EXTENSIONS.getOrDefault((Block) (Object) this, properties);
	}
}
