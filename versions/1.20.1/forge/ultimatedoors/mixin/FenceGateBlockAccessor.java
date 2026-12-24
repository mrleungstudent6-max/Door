package ultimatedoors.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.FenceGateBlock;

/** This Forge only keeps the sounds of the type of wood. */
@Mixin(FenceGateBlock.class)
public interface FenceGateBlockAccessor
{
	@Accessor(value = "openSound", remap = false)
	SoundEvent ultimatedoors$getOpenSound();

	@Accessor(value = "closeSound", remap = false)
	SoundEvent ultimatedoors$getCloseSound();
}
