package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.BlockSetType;

@Mixin(DoorBlock.class)
public interface DoorBlockAccessor
{
	@Accessor("type")
	BlockSetType ultimatedoors$getType();
}
