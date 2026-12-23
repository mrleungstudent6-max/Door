package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.fabric.MultiBlockParts;

/** The sounds of the steps on the parts of the multi blocks. */
@Mixin(Entity.class)
public abstract class EntityMixin
{
	@Shadow
	public abstract Level level();

	@ModifyVariable(method = "playStepSound", at = @At("HEAD"), argsOnly = true)
	private BlockState ultimatedoors$useController(BlockState state, @Local(argsOnly = true) BlockPos pos)
	{
		return MultiBlockParts.getController(level(), pos, state);
	}
}
