package ultimatedoors.tests;

import com.mojang.authlib.GameProfile;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.util.FakePlayer;
import net.neoforged.neoforge.event.PlayLevelSoundEvent;

@Mod("ultimatedoors_tests")
public class TestPlatform
{
	public TestPlatform()
	{
		DoorTests.init();
		NeoForge.EVENT_BUS.addListener((PlayLevelSoundEvent.AtPosition event) -> {
			if (!event.getLevel().isClientSide())
				DoorTests.onSound(event.getPosition(), event.getSound().value());
		});
	}

	static ServerPlayer createPlayer(ServerLevel level, GameProfile profile)
	{
		return new FakePlayer(level, profile);
	}

	@Mod(value = "ultimatedoors_tests", dist = Dist.CLIENT)
	public static class Client
	{
		public Client()
		{
			Runnable test = ClientTest.create();
			if (test != null)
				NeoForge.EVENT_BUS.addListener((ClientTickEvent.Post event) -> test.run());
		}
	}
}
