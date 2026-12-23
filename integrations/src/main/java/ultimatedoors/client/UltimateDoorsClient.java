package ultimatedoors.client;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import ultimatedoors.UltimateDoors;

@Mod(value = UltimateDoors.MOD_ID, dist = Dist.CLIENT)
public class UltimateDoorsClient
{
	public UltimateDoorsClient(IEventBus modEventBus)
	{
		InPlaceDoorAnimator.init(modEventBus);
	}
}
