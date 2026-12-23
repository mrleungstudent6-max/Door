package ultimatedoors.tests;

import com.mojang.authlib.GameProfile;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.FakePlayer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import ultimatedoors.registry.Registration;

public class TestPlatform implements ModInitializer
{
	@Override
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public void onInitialize()
	{
		DoorTests.init();
		Registration.run(Registries.TEST_FUNCTION, Registration.NORMAL, (id, test) -> Registry.register((Registry) BuiltInRegistries.TEST_FUNCTION, id, test));
	}

	static ServerPlayer createPlayer(ServerLevel level, GameProfile profile)
	{
		return new FakePlayer(level, profile)
		{};
	}
}
