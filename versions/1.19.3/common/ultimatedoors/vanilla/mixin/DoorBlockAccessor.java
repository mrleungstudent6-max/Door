package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.DoorBlock;

@Mixin(DoorBlock.class)
public interface DoorBlockAccessor
{
	@Accessor("closeSound")
	SoundEvent ultimatedoors$getCloseSound();

	@Accessor("openSound")
	SoundEvent ultimatedoors$getOpenSound();
}
