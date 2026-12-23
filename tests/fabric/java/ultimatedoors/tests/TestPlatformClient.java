package ultimatedoors.tests;

import org.spongepowered.asm.mixin.MixinEnvironment;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class TestPlatformClient implements ClientModInitializer
{
	@Override
	public void onInitializeClient()
	{
		Runnable test = ClientTest.create();
		if (test == null)
			return;
		ClientTickEvents.END_CLIENT_TICK.register(minecraft -> test.run());
		ClientLifecycleEvents.CLIENT_STARTED.register(minecraft -> {
			//loads the target of every mixin
			MixinEnvironment.getCurrentEnvironment().audit();
			System.out.println("[ClientTest] mixins audited");
		});
	}
}
