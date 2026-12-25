package ultimatedoors.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.TrapDoorBlock;

@Mixin(TrapDoorBlock.class)
public interface TrapDoorBlockAccessor
{
	@Accessor("closeSound")
	SoundEvent ultimatedoors$getCloseSound();

	@Accessor("openSound")
	SoundEvent ultimatedoors$getOpenSound();
}
