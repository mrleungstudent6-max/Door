package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.Material;

@Mixin(BlockBehaviour.Properties.class)
public interface BlockPropertiesAccessor
{
	@Accessor("material")
	Material ultimatedoors$getMaterial();

	@Accessor("material")
	void ultimatedoors$setMaterial(Material material);
}
