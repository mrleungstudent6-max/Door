package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.fabric.MultiBlockParts;

/** The sounds of the falls on the parts of the multi blocks. */
@Mixin(LivingEntity.class)
public class LivingEntityMixin
{
	@WrapOperation(method = "playBlockFallSound", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
	private BlockState ultimatedoors$useController(Level level, BlockPos pos, Operation<BlockState> original)
	{
		return MultiBlockParts.getController(level, pos, original.call(level, pos));
	}
}
