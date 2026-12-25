package ultimatedoors.tests;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.fizzware.dramaticdoors.state.properties.TripleBlockPart;
import com.mcwdoors.kikoz.objects.GarageDoor;

import nadiendev.malisiscorerevived.client.render.RenderUtils;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.renderer.item.MissingItemModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import ultimatedoors.client.DoorMotion;
import ultimatedoors.client.InPlaceDoorAnimator;

/**
 * Started with a world : checks every model, then takes pictures of the animations, one per tick.
 */
public class ClientTest
{
	private static final int Y = -60;
	private static final List<List<String>> ROWS = List.of(
			List.of("mcwdoors:oak_barn_door", "mcwdoors:oak_japanese_door", "mcwdoors:oak_stable_door", "mcwdoors:metal_door", "mcwdoors:sliding_glass_door", "mcwdoors:jail_door", "dramaticdoors:tall_oak_door", "dramaticdoors:tall_macaw_oak_japanese_door", "dramaticdoors:short_oak_door"),
			List.of("dramaticdoors:tall_macaw_oak_barn_door", "dramaticdoors:tall_macaw_oak_stable_door", "dramaticdoors:tall_macaw_oak_glass_door", "dramaticdoors:tall_iron_door", "malisisdoors:factory_door", "malisisdoors:shoji_door", "malisisdoors:animated_oak_door", "mcwdoors:oak_modern_door"),
			List.of("extradoors:gold_door", "extradoors:bamboo_door", "extradoors:glass_door", "extradoors:purpur_door", "extradoors:oak_glass_door", "extradoors:gold_trapdoor", "extradoors:glass_trapdoor", "extradoors:warped_glass_trapdoor", "extradoors:purpur_trapdoor"),
			List.of("mcwdoors:garage_gray_door", "mcwdoors:garage_gray_door", "mcwdoors:garage_gray_door", "mcwdoors:iron_portcullis", "mcwdoors:iron_portcullis"));

	private int ticks = -1;
	private int row = Integer.getInteger("ultimatedoors.firstRow", 0);

	/** @return what has to be called at the end of the ticks of the client, null if the test was not asked */
	static Runnable create()
	{
		return System.getProperty("ultimatedoors.clientTest") != null ? new ClientTest()::tick : null;
	}

	private static Block block(String id)
	{
		return BuiltInRegistries.BLOCK.getValue(Identifier.parse(id));
	}

	private void tick()
	{
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.level == null || minecraft.player == null)
			return;
		MinecraftServer server = minecraft.getSingleplayerServer();
		ticks++;
		if (ticks == 0)
		{
			minecraft.options.pauseOnLostFocus = false;
			minecraft.gui.hud.toggle();
			audit();
			command(server, "gamemode spectator @a");
			command(server, "time set noon");
			command(server, "weather clear");
			return;
		}
		if (row >= ROWS.size())
		{
			bigDoors(minecraft, server);
			return;
		}
		if (minecraft.gui.screen() != null)
			minecraft.gui.setScreen(null);
		String name = "row" + row + "_";
		int z = row * 24;
		switch (ticks)
		{
			case 5 -> server.execute(() -> build(server.overworld(), ROWS.get(row), z));
			case 6 -> command(server, "tp @a " + (row == 3 ? "2.5" : "8") + " " + (Y + 1.5) + " " + (z + 9) + " 180 5");
			case 60 -> {
				shot(name + "0closed");
				command(server, "tick rate 2");
			}
			case 63 -> server.execute(() -> toggle(server.overworld(), ROWS.get(row), z));
			case 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 78 -> shot(name + "1opening" + ticks);
			case 82 -> server.execute(() -> toggle(server.overworld(), ROWS.get(row), z));
			case 85, 86, 87, 88, 89 -> shot(name + "2closing" + ticks);
			case 93 -> command(server, "tick rate 20");
			case 120 -> {
				shot(name + "3closed");
				for (int x = 0; x < 20; x++)
					for (int y = 0; y < 4; y++)
						if (InPlaceDoorAnimator.isAnimating(new BlockPos(x, Y + y, z)))
							System.out.println("[ClientTest] FAIL still animating at " + x + " " + y);
				row++;
				ticks = 0;
			}
			default -> {}
		}
	}

	private static final List<String> BIG = List.of("malisisdoors:big_door_oak_3x3", "malisisdoors:carriage_door", "malisisdoors:medieval_door", "malisisdoors:custom_door", "malisisdoors:hitech_door", "malisisdoors:door_factory");
	private static final int BIG_Z = 104;

	/** Placed and used by the player, like the Door Factory and its screen. */
	private void bigDoors(Minecraft minecraft, MinecraftServer server)
	{
		switch (ticks - 60)
		{
			case -59 -> {
				command(server, "gamemode creative @a");
				command(server, "tp @a 12 " + Y + " " + (BIG_Z + 9) + " 180 0");
			}
			case 20 -> server.execute(() -> {
				var player = server.getPlayerList().getPlayers().getFirst();
				for (int i = 0; i < BIG.size(); i++)
				{
					player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, new net.minecraft.world.item.ItemStack(BuiltInRegistries.ITEM.getValue(Identifier.parse(BIG.get(i)))));
					useOn(player, bigPos(i).below(), net.minecraft.core.Direction.UP);
				}
				player.setItemInHand(net.minecraft.world.InteractionHand.MAIN_HAND, net.minecraft.world.item.ItemStack.EMPTY);
			});
			case 50 -> shot("row4_0closed");
			case 51 -> server.execute(() -> {
				for (int i = 0; i < BIG.size() - 1; i++)
					useOn(server.getPlayerList().getPlayers().getFirst(), bigPos(i), net.minecraft.core.Direction.SOUTH);
			});
			case 56 -> shot("row4_1opening");
			case 110 -> shot("row4_2open");
			case 111 -> server.execute(() -> useOn(server.getPlayerList().getPlayers().getFirst(), bigPos(BIG.size() - 1), net.minecraft.core.Direction.SOUTH));
			case 125 -> {
				System.out.println("[ClientTest] screen " + minecraft.gui.screen());
				buttons(minecraft.gui.screen());
				shot("row4_3factory");
			}
			case 126 -> minecraft.gui.setScreen(new net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen(minecraft.player, minecraft.level.enabledFeatures(), false));
			case 140 -> shot("row4_4creative");
			case 145 -> minecraft.stop();
			default -> {}
		}
	}

	/** A click on a button must arrive at it: since 26.4 the groups of the slots are widgets too, which can lie over the buttons. */
	private static void buttons(net.minecraft.client.gui.screens.Screen screen)
	{
		int count = 0, covered = 0;
		for (var child : screen.children())
		{
			if (!(child instanceof net.minecraft.client.gui.components.Button))
				continue;
			boolean free = true;
			for (int x = 0; x < screen.width; x += 3)
				for (int y = 0; y < screen.height; y += 3)
					free &= !child.isMouseOver(x, y) || screen.getChildAt(x, y).orElse(null) == child;
			count++;
			if (!free)
				covered++;
		}
		System.out.println("[ClientTest] " + (count == 0 || covered > 0 ? "ERROR " : "") + "buttons " + count + ", covered " + covered);
	}

	/** The last one is close to the player, whose screens are closed when they are too far. */
	private static BlockPos bigPos(int i)
	{
		return i == BIG.size() - 1 ? new BlockPos(14, Y, BIG_Z + 6) : new BlockPos(1 + i * 5, Y, BIG_Z);
	}

	private static void useOn(net.minecraft.server.level.ServerPlayer player, BlockPos pos, net.minecraft.core.Direction side)
	{
		var hit = new net.minecraft.world.phys.BlockHitResult(net.minecraft.world.phys.Vec3.atCenterOf(pos).relative(side, 0.5), side, pos, false);
		player.gameMode.useItemOn(player, player.level(), player.getMainHandItem(), net.minecraft.world.InteractionHand.MAIN_HAND, hit);
	}

	private static void command(MinecraftServer server, String command)
	{
		server.execute(() -> server.getCommands().performPrefixedCommand(server.createCommandSourceStack(), command));
	}

	private static void shot(String name)
	{
		Minecraft minecraft = Minecraft.getInstance();
		Screenshot.grab(minecraft.gameDirectory, name + ".png", minecraft.gameRenderer.mainRenderTarget(), 1, message -> {});
	}

	private static void build(ServerLevel level, List<String> ids, int z)
	{
		for (int i = 0; i < ids.size(); i++)
		{
			Block door = block(ids.get(i));
			if (door instanceof GarageDoor garage)
			{
				BlockPos box = new BlockPos(i, Y + 3, z);
				level.setBlockAndUpdate(box, door.defaultBlockState().setValue(GarageDoor.FACING, net.minecraft.core.Direction.EAST));
				continue;
			}
			BlockPos pos = new BlockPos(i * 2, Y, z);
			BlockState state = door.defaultBlockState();
			int height = door instanceof TallDoorBlock ? 3 : door instanceof DoorBlock ? 2 : 1;
			for (int j = 0; j < height; j++)
			{
				if (height == 3)
					state = state.setValue(TallDoorBlock.THIRD, j == 0 ? TripleBlockPart.LOWER : j == 1 ? TripleBlockPart.MIDDLE : TripleBlockPart.UPPER);
				else if (height == 2)
					state = state.setValue(DoorBlock.HALF, j == 0 ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER);
				level.setBlock(pos.above(j), state, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
			}
			//a frame, to see where the door goes
			for (int j = 0; j < height; j++)
				level.setBlockAndUpdate(pos.east().above(j), Blocks.STONE_BRICKS.defaultBlockState());
		}
		if (block(ids.getFirst()) instanceof GarageDoor garage)
		{
			garage.toggleDoor(level, new BlockPos(0, Y + 3, z), false);
			((GarageDoor) block(ids.getLast())).toggleDoor(level, new BlockPos(ids.size() - 1, Y + 3, z), false);
		}
	}

	private static void toggle(ServerLevel level, List<String> ids, int z)
	{
		for (int i = 0; i < ids.size(); i++)
		{
			Block door = block(ids.get(i));
			if (door instanceof GarageDoor garage)
			{
				BlockPos box = new BlockPos(i, Y + 3, z);
				if (i == 0 || i == ids.size() - 1)
					garage.toggleDoor(level, box, !level.getBlockState(box).getValue(GarageDoor.OPEN));
				continue;
			}
			BlockPos pos = new BlockPos(i * 2, Y, z);
			if (level.getBlockEntity(pos) instanceof nadiendev.malisisdoorsrevived.blockentity.DoorBlockEntity be)
				be.openOrCloseDoor();
			else
				level.setBlockAndUpdate(pos, level.getBlockState(pos).cycle(BlockStateProperties.OPEN));
		}
	}

	private static void audit()
	{
		TreeSet<String> problems = new TreeSet<>();
		Map<String, Integer> motions = new LinkedHashMap<>();
		int states = 0;
		for (Block block : BuiltInRegistries.BLOCK)
		{
			Identifier id = BuiltInRegistries.BLOCK.getKey(block);
			if (!List.of("mcwdoors", "malisisdoors", "malisiscore", "dramaticdoors", "extradoors").contains(id.getNamespace()))
				continue;
			if (!net.minecraft.locale.Language.getInstance().has(block.getDescriptionId()))
				problems.add("no name: " + block.getDescriptionId());
			for (BlockState state : block.getStateDefinition().getPossibleStates())
			{
				states++;
				String particle = RenderUtils.getModel(state).particleMaterial().sprite().contents().name().toString();
				//invisible states
				boolean special = id.toString().equals("malisiscore:multiblock_part")
						|| block instanceof GarageDoor && state.getValue(GarageDoor.PART) != GarageDoor.GaragePart.TOP && state.getValue(GarageDoor.OPEN);
				if (particle.contains("missing") && !special)
					problems.add("no model or particle: " + id);
				RenderUtils.getQuads(state).forEach(quad -> {
					if (quad.materialInfo().sprite().contents().name().toString().contains("missing"))
						problems.add("missing texture: " + state);
				});
			}
			if (!InPlaceDoorAnimator.isAnimated(block))
				continue;
			for (BlockState state : block.getStateDefinition().getPossibleStates())
			{
				if (state.getValue(BlockStateProperties.OPEN))
					continue;
				DoorMotion motion = DoorMotion.of(state);
				String kind = motion == null ? "none" : motion.rotates() ? "rotates" : String.format("slides %.3f", Math.abs(motion.x()) + Math.abs(motion.z()));
				motions.merge(kind, 1, Integer::sum);
				if (motion == null)
					problems.add("doesn't move: " + id);
				else if (motion.error(state) > 0.13F)
					problems.add("ends " + motion.error(state) + " (" + kind + ") away: " + id);
			}
		}
		int items = 0;
		for (var item : BuiltInRegistries.ITEM)
		{
			Identifier id = BuiltInRegistries.ITEM.getKey(item);
			if (!List.of("mcwdoors", "malisisdoors", "malisiscore", "dramaticdoors", "extradoors").contains(id.getNamespace()))
				continue;
			items++;
			if (Minecraft.getInstance().getModelManager().getItemModel(id) instanceof MissingItemModel)
				problems.add("no item model: " + id);
			var layers = new net.minecraft.client.renderer.item.ItemStackRenderState();
			Minecraft.getInstance().getItemModelResolver().updateForTopItem(layers, new net.minecraft.world.item.ItemStack(item), net.minecraft.world.item.ItemDisplayContext.GUI, null, null, 0);
			var particle = layers.pickParticleMaterial(net.minecraft.util.RandomSource.create());
			if (particle != null && particle.sprite().contents().name().toString().contains("missing"))
				problems.add("missing item texture: " + id);
			if (!net.minecraft.locale.Language.getInstance().has(item.getDescriptionId()))
				problems.add("no name: " + item.getDescriptionId());
		}
		System.out.println("[ClientTest] " + states + " block states, " + items + " items, motions " + motions + ", " + problems.size() + " problems");
		new ArrayList<>(problems).stream().limit(150).forEach(problem -> System.out.println("[ClientTest] FAIL " + problem));
	}
}
