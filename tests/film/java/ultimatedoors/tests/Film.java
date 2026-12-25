package ultimatedoors.tests;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSource;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RenderFrameEvent;
import net.neoforged.neoforge.common.NeoForge;

/** Lets tools/video.py play in the game: one command per line over a local socket. Only built with -Pfilm. */
@Mod(value = "ultimatedoors_tests", dist = Dist.CLIENT)
public class Film
{
	private static final AtomicInteger FRAMES = new AtomicInteger();

	public Film()
	{
		int port = Integer.getInteger("ultimatedoors.film", 0);
		if (port == 0)
			return;
		NeoForge.EVENT_BUS.addListener((RenderFrameEvent.Post event) -> FRAMES.incrementAndGet());
		Thread thread = new Thread(() -> serve(port), "film");
		thread.setDaemon(true);
		thread.start();
	}

	private static void serve(int port)
	{
		try (ServerSocket server = new ServerSocket(port, 1, InetAddress.getLoopbackAddress()))
		{
			while (true)
				serve(server);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
	}

	private static void serve(ServerSocket server) throws Exception
	{
		try (Socket socket = server.accept();
				BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
				PrintStream out = new PrintStream(socket.getOutputStream(), true, StandardCharsets.UTF_8))
		{
			for (String line; (line = in.readLine()) != null;)
			{
				String[] command = line.split("\t");
				String answer;
				try
				{
					answer = command[0].equals("s") ? onServer(command[1]) : command[0].equals("place") || command[0].equals("useblock") ? onBlock(command) : Minecraft.getInstance().submit(() -> run(command)).get();
				}
				catch (Exception e)
				{
					answer = "ERROR " + e;
				}
				out.println(answer.replace("\n", " | "));
			}
		}
	}

	private static String onServer(String command) throws Exception
	{
		var server = Minecraft.getInstance().getSingleplayerServer();
		StringBuilder output = new StringBuilder();
		CommandSource source = new CommandSource()
		{
			@Override
			public void sendSystemMessage(Component message)
			{
				output.append(message.getString()).append(' ');
			}

			@Override
			public boolean acceptsSuccess()
			{
				return true;
			}

			@Override
			public boolean acceptsFailure()
			{
				return true;
			}

			@Override
			public boolean shouldInformAdmins()
			{
				return false;
			}
		};
		server.submit(() -> server.getCommands().performPrefixedCommand(server.createCommandSourceStack().withSource(source), command)).get();
		return output.toString();
	}

	/** place x y z item : on the top of this block ; useblock x y z : a right click on its north side */
	private static String onBlock(String[] c) throws Exception
	{
		var server = Minecraft.getInstance().getSingleplayerServer();
		return server.submit(() -> {
			var player = server.getPlayerList().getPlayers().getFirst();
			var side = c[0].equals("place") ? Direction.UP : Direction.NORTH;
			BlockPos pos = new BlockPos(Integer.parseInt(c[1]), Integer.parseInt(c[2]), Integer.parseInt(c[3]));
			ItemStack before = player.getMainHandItem();
			player.setItemInHand(InteractionHand.MAIN_HAND, c.length > 4 ? new ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(c[4]))) : ItemStack.EMPTY);
			var hit = new BlockHitResult(Vec3.atCenterOf(pos).relative(side, 0.5), side, pos, false);
			var result = player.gameMode.useItemOn(player, player.level(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit);
			player.setItemInHand(InteractionHand.MAIN_HAND, before);
			return result.toString();
		}).get();
	}

	private static KeyMapping key(String name)
	{
		var options = Minecraft.getInstance().options;
		return switch (name)
		{
			case "forward" -> options.keyUp;
			case "back" -> options.keyDown;
			case "left" -> options.keyLeft;
			case "right" -> options.keyRight;
			case "use" -> options.keyUse;
			case "attack" -> options.keyAttack;
			default -> throw new IllegalArgumentException(name);
		};
	}

	private static String run(String[] c)
	{
		Minecraft minecraft = Minecraft.getInstance();
		var player = minecraft.player;
		switch (c[0])
		{
			case "ready":
				return String.valueOf(player != null && minecraft.level != null && minecraft.getSingleplayerServer() != null);
			case "look":
				player.setYRot(Float.parseFloat(c[1]));
				player.setXRot(Float.parseFloat(c[2]));
				player.yRotO = player.getYRot();
				player.xRotO = player.getXRot();
				return "";
			//the camera, between the ticks too
			case "cam":
				player.setPos(Double.parseDouble(c[1]), Double.parseDouble(c[2]), Double.parseDouble(c[3]));
				player.setOldPosAndRot();
				player.setDeltaMovement(net.minecraft.world.phys.Vec3.ZERO);
				if (c.length > 4)
					return run(new String[] { "look", c[4], c[5] });
				return "";
			case "fov":
				minecraft.options.fov().set(Integer.parseInt(c[1]));
				return "";
			case "subtitles":
				minecraft.options.showSubtitles().set(c[1].equals("1"));
				return "";
			case "select":
				player.getInventory().setSelectedSlot(Integer.parseInt(c[1]));
				return "";
			//what the keyboard and the mouse do
			case "click":
				KeyMapping.click(key(c[1]).getKey());
				return "";
			case "hold":
				key(c[1]).setDown(c[2].equals("1"));
				return "";
			case "hudshown":
				return String.valueOf(!minecraft.gui.hud.isHidden());
			case "hud":
				minecraft.gui.hud.toggle();
				return "";
			case "pos":
				return player.getX() + " " + player.getY() + " " + player.getZ();
			case "screen":
				return minecraft.gui.screen() == null ? "none" : minecraft.gui.screen().getClass().getSimpleName();
			case "button":
				minecraft.gameMode.handleInventoryButtonClick(player.containerMenu.containerId, Integer.parseInt(c[1]));
				return player.containerMenu.getClass().getSimpleName() + " " + player.containerMenu.containerId;
			case "close":
				if (minecraft.gui.screen() != null)
					minecraft.gui.screen().onClose();
				return "";
			case "creative":
				minecraft.gui.setScreen(new net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen(player, minecraft.level.enabledFeatures(), false));
				return "";
			case "frames":
				return String.valueOf(FRAMES.get());
			case "options":
				minecraft.options.pauseOnLostFocus = false;
				return "";
			case "stop":
				minecraft.stop();
				return "";
			default:
				throw new IllegalArgumentException(c[0]);
		}
	}
}
