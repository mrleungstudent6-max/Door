package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

/** The parts are invisible : they have no particles when they are hit. */
@Mixin(ParticleEngine.class)
public class ParticleEngineMixin
{
	@Shadow
	protected ClientLevel level;

	@Inject(method = "crack", at = @At("HEAD"), cancellable = true)
	private void ultimatedoors$noBreakingParticles(BlockPos pos, Direction direction, CallbackInfo info)
	{
		if (level.getBlockState(pos).getBlock() instanceof MultiBlockPartBlock)
			info.cancel();
	}
}
