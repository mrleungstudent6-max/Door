package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.ExplosionDamageCalculator;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.fabric.MultiBlockParts;

/** The parts of the multi blocks resist to the explosions like the block which controls them. */
@Mixin(ExplosionDamageCalculator.class)
public class ExplosionDamageCalculatorMixin
{
	@ModifyVariable(method = "getBlockExplosionResistance", at = @At("HEAD"), argsOnly = true)
	private BlockState ultimatedoors$useController(BlockState state, @Local(argsOnly = true) BlockGetter level, @Local(argsOnly = true) BlockPos pos)
	{
		return MultiBlockParts.getController(level, pos, state);
	}
}
