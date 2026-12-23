package ultimatedoors.tests;

import com.mojang.authlib.GameProfile;

import io.netty.channel.ChannelFutureListener;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.server.level.ClientInformation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.CommonListenerCookie;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.PlayLevelSoundEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod("ultimatedoors_tests")
public class TestPlatform
{
	public TestPlatform()
	{
		DoorTests.init();
		PlayLevelSoundEvent.AtPosition.BUS.addListener(event -> {
			if (!event.getLevel().isClientSide())
				DoorTests.onSound(event.getPosition(), event.getSound().value());
		});
		if (FMLEnvironment.dist == Dist.CLIENT)
			Client.init();
	}

	/** Forge has no fake players anymore. */
	static ServerPlayer createPlayer(ServerLevel level, GameProfile profile)
	{
		ServerPlayer player = new ServerPlayer(level.getServer(), level, profile, ClientInformation.createDefault());
		player.connection = new ServerGamePacketListenerImpl(level.getServer(), new Connection(PacketFlow.SERVERBOUND), player, CommonListenerCookie.createInitial(profile, false))
		{
			@Override
			public void send(Packet<?> packet, ChannelFutureListener listener)
			{}
		};
		return player;
	}

	private static class Client
	{
		static void init()
		{
			Runnable test = ClientTest.create();
			if (test != null)
				TickEvent.ClientTickEvent.Post.BUS.addListener(event -> test.run());
		}
	}
}
