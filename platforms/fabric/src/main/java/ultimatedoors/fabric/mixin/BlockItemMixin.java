package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import nadiendev.malisisdoorsrevived.event.VanillaDoorReplacer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;

/** Fabric has no event for the placed blocks. */
@Mixin(BlockItem.class)
public class BlockItemMixin
{
	@Inject(method = "place", at = @At("RETURN"))
	private void ultimatedoors$onPlaced(BlockPlaceContext context, CallbackInfoReturnable<InteractionResult> info)
	{
		if (info.getReturnValue().consumesAction())
			VanillaDoorReplacer.onBlockPlaced(context.getLevel(), context.getClickedPos());
	}
}
