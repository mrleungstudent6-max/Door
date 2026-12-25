package ultimatedoors.tests;

import ultimatedoors.registry.Registration;
import ultimatedoors.pack.GeneratedPack;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.packs.PackType;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;

import org.jspecify.annotations.Nullable;

import com.extracraftx.minecraft.extradoors.block.BambooDoorBlock;
import com.extracraftx.minecraft.extradoors.block.ExtraTrapdoorBlock;
import com.extracraftx.minecraft.extradoors.block.GlassDoorBlock;
import com.extracraftx.minecraft.extradoors.block.GoldDoorBlock;
import com.extracraftx.minecraft.extradoors.block.PurpurDoorBlock;
import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.fizzware.dramaticdoors.state.properties.TripleBlockPart;
import com.mcwdoors.kikoz.objects.GarageDoor;
import com.mojang.authlib.GameProfile;

import io.blodhgarm.door_knocking.KnockableDoors;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import nadiendev.malisisdoorsrevived.door.IDoorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/**
 * Runs on a real server level. Most of the tests go through all the doors rather than through a sample.
 */
public class DoorTests
{
	private static final BlockPos DOOR = new BlockPos(4, 1, 4);
	private static final Map<String, Consumer<GameTestHelper>> TESTS = new LinkedHashMap<>();
	private static final Map<String, Integer> TICKS = new LinkedHashMap<>();

	/** Always the same : the server keeps data for every player it sees. */
	private static final UUID PLAYER = UUID.fromString("5d1a2a3c-0b8e-4c5e-9d2b-6a3a4c1f0e77");

	private record Sound(BlockPos pos, SoundEvent sound)
	{}

	private static final List<Sound> SOUNDS = new ArrayList<>();

	/** Called once by the entry point of the platform. */
	public static void init()
	{
		add("registry", 20, DoorTests::registry);
		add("placement", 20, h -> all(h, DoorTests::placement));
		add("placement_needs_room", 20, h -> all(h, DoorTests::placementNeedsRoom));
		add("open_and_close", 20, h -> all(h, DoorTests::openAndClose));
		add("breaking", 20, h -> all(h, DoorTests::breaking));
		add("explosion", 20, h -> all(h, DoorTests::explosion));
		add("redstone", 20, h -> all(h, DoorTests::redstone));
		add("waterlogging", 20, h -> all(h, DoorTests::waterlogging));
		add("knocking", 20, DoorTests::knocking);
		add("knocking_only_with_empty_hand", 20, DoorTests::knockingConditions);
		add("chunk_reload", 1200, DoorTests::chunkReload);
		add("copper", 20, DoorTests::copper);
		add("garage", 100, DoorTests::garage);
		for (String kind : List.of("door", "trapdoor"))
		{
			add("extra/gold_" + kind, 20, h -> run(h, List.of(block("extradoors:gold_" + kind), block("extradoors:gold_glass_" + kind)), DoorTests::goldDoor));
			add("extra/bamboo_" + kind, 20, h -> run(h, List.of(block("extradoors:bamboo_" + kind)), DoorTests::bambooDoor));
			add("extra/glass_" + kind, 20, h -> run(h, List.of(block("extradoors:glass_" + kind)), DoorTests::glassDoor));
			add("extra/purpur_" + kind, 20, h -> run(h, List.of(block("extradoors:purpur_" + kind), block("extradoors:purpur_glass_" + kind)), kind.equals("door") ? DoorTests::purpurDoor : DoorTests::purpurTrapdoor));
		}
		add("extra/other_trapdoors", 20, h -> run(h, BuiltInRegistries.BLOCK.stream().filter(block -> block instanceof ExtraTrapdoorBlock).toList(), DoorTests::extraTrapdoor));
		add("old_animated_copies", 20, DoorTests::oldCopies);
		add("saloon_door", 200, DoorTests::saloonDoor);
		add("zombies_and_villagers", 600, DoorTests::villager);
		for (String id : List.of(	"minecraft:oak_door", "minecraft:iron_door", "minecraft:poplar_door", "minecraft:oak_trapdoor", "minecraft:oak_fence_gate", "minecraft:copper_door",
									"malisisdoors:factory_door", "malisisdoors:laboratory_door", "malisisdoors:jail_door", "malisisdoors:shoji_door",
									"malisisdoors:garage_door", "malisisdoors:rusty_hatch", "malisisdoors:hitech_door", "malisisdoors:carriage_door", "malisisdoors:medieval_door",
									"malisisdoors:big_door_oak_3x3", "malisisdoors:big_door_iron_3x3", "malisisdoors:custom_door"))
			add("malisis/" + id.replace(':', '/'), 200, h -> malisis(h, Identifier.parse(id)));

		Registration.on(Registries.TEST_FUNCTION, Registration.NORMAL, helper -> TESTS.forEach((name, test) -> helper.register(id(name), test)));
		//the tests are data, which every mod loader reads ; a world with tests is "experimental", which stops the client test
		if (System.getProperty("ultimatedoors.clientTest") == null)
			GeneratedPack.add(PackType.SERVER_DATA, "ultimatedoors_tests:tests", "Ultimate Doors tests", DoorTests::files);
	}

	private static Map<Identifier, JsonElement> files()
	{
		Map<Identifier, JsonElement> files = new LinkedHashMap<>();
		TESTS.keySet().forEach(name -> {
			JsonObject json = new JsonObject();
			json.addProperty("type", "minecraft:function");
			json.addProperty("function", id(name).toString());
			json.addProperty("environment", "minecraft:default");
			json.addProperty("structure", id("room").toString());
			json.addProperty("max_ticks", TICKS.get(name));
			files.put(id("test_instance/" + name + ".json"), json);
		});
		return files;
	}

	/** Called by the platform for every sound of the server. */
	static void onSound(Vec3 position, SoundEvent sound)
	{
		SOUNDS.add(new Sound(BlockPos.containing(position), sound));
	}

	private static void add(String name, int ticks, Consumer<GameTestHelper> test)
	{
		TESTS.put(name, test);
		TICKS.put(name, ticks);
	}

	private static Identifier id(String path)
	{
		return Identifier.fromNamespaceAndPath("ultimatedoors_tests", path);
	}

	//#region helpers

	private static class Failure extends RuntimeException
	{
		Failure(String message)
		{
			super(message);
		}
	}

	private static void check(boolean condition, String message)
	{
		if (!condition)
			throw new Failure(message);
	}

	private static String name(Block block)
	{
		return BuiltInRegistries.BLOCK.getKey(block).toString();
	}

	/** The doors which don't move by themselves : Macaw and Extra Doors (1x2) and Dramatic Doors (1x3 and 1x1). */
	private static List<Block> inPlaceDoors()
	{
		return BuiltInRegistries.BLOCK	.stream()
										.filter(block -> block instanceof TallDoorBlock || block instanceof ShortDoorBlock
												|| block instanceof DoorBlock && (name(block).startsWith("mcwdoors:") || name(block).startsWith("extradoors:")))
										.toList();
	}

	private static void all(GameTestHelper helper, java.util.function.BiConsumer<GameTestHelper, Block> test)
	{
		List<Block> doors = inPlaceDoors();
		check(doors.size() > 400, "only " + doors.size() + " doors");
		run(helper, doors, test);
	}

	private static void run(GameTestHelper helper, List<Block> doors, java.util.function.BiConsumer<GameTestHelper, Block> test)
	{
		List<String> failures = new ArrayList<>();
		for (Block door : doors)
		{
			clear(helper);
			try
			{
				test.accept(helper, door);
			}
			catch (Failure e)
			{
				failures.add(name(door) + ": " + e.getMessage());
			}
		}
		clear(helper);
		System.out.println("[DoorTests] " + helper.getClass().getSimpleName() + " tested " + doors.size() + " doors, " + failures.size() + " failures");
		failures.stream().limit(400).forEach(failure -> System.out.println("[DoorTests] FAIL " + failure));
		if (!failures.isEmpty())
			helper.fail(failures.size() + " of " + doors.size() + ", first: " + failures.getFirst());
		helper.succeed();
	}

	private static void clear(GameTestHelper helper)
	{
		for (int y = 1; y < 9; y++)
			for (int x = 0; x < 9; x++)
				for (int z = 0; z < 9; z++)
				{
					BlockPos pos = new BlockPos(x, y, z);
					if (!helper.getBlockState(pos).isAir())
						helper.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE | Block.UPDATE_SUPPRESS_DROPS);
				}
		for (int x = 0; x < 9; x++)
			for (int z = 0; z < 9; z++)
				if (!helper.getBlockState(new BlockPos(x, 0, z)).is(Blocks.STONE))
					helper.setBlock(new BlockPos(x, 0, z), Blocks.STONE.defaultBlockState(), Block.UPDATE_CLIENTS);
		for (ItemEntity item : items(helper))
			item.discard();
	}

	private static List<ItemEntity> items(GameTestHelper helper)
	{
		return helper.getLevel().getEntitiesOfClass(ItemEntity.class, new AABB(helper.absolutePos(DOOR)).inflate(6));
	}

	private static int count(GameTestHelper helper, Item item)
	{
		return items(helper).stream().filter(entity -> entity.getItem().is(item)).mapToInt(entity -> entity.getItem().getCount()).sum();
	}

	private static ServerPlayer player(GameTestHelper helper, GameType gameType)
	{
		ServerPlayer player = TestPlatform.createPlayer(helper.getLevel(), new GameProfile(PLAYER, "tester"));
		player.setGameMode(gameType);
		Vec3 pos = helper.absoluteVec(new Vec3(4.5, 1, 6.5));
		player.snapTo(pos.x, pos.y, pos.z, 180, 0);
		return player;
	}

	private static void hold(ServerPlayer player, ItemStack stack)
	{
		player.setItemInHand(InteractionHand.MAIN_HAND, stack);
	}

	private static BlockHitResult hit(GameTestHelper helper, BlockPos pos, Direction side)
	{
		BlockPos absolute = helper.absolutePos(pos);
		return new BlockHitResult(Vec3.atCenterOf(absolute).relative(side, 0.5), side, absolute, false);
	}

	/** Like a player would do : with the item, on the floor. */
	private static ServerPlayer place(GameTestHelper helper, Item item)
	{
		ServerPlayer player = player(helper, GameType.SURVIVAL);
		hold(player, new ItemStack(item));
		player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, DOOR.below(), Direction.UP));
		hold(player, ItemStack.EMPTY);
		return player;
	}

	private static void use(GameTestHelper helper, ServerPlayer player, BlockPos pos)
	{
		player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, pos, Direction.SOUTH));
	}

	private static int height(Block door)
	{
		return door instanceof TallDoorBlock ? 3 : door instanceof DoorBlock ? 2 : 1;
	}

	private static boolean isOpen(GameTestHelper helper, BlockPos pos)
	{
		return helper.getBlockState(pos).getValue(BlockStateProperties.OPEN);
	}

	/** Every block of the door is there, with the right part and the same OPEN. */
	private static void checkDoor(GameTestHelper helper, Block door, boolean open)
	{
		BlockState bottom = helper.getBlockState(DOOR);
		for (int i = 0; i < height(door); i++)
		{
			BlockState state = helper.getBlockState(DOOR.above(i));
			check(state.is(door), "block " + i + " is " + state);
			check(state.getValue(BlockStateProperties.OPEN) == open, "block " + i + " is not " + (open ? "open" : "closed"));
			check(state.getValue(BlockStateProperties.HORIZONTAL_FACING) == bottom.getValue(BlockStateProperties.HORIZONTAL_FACING), "block " + i + " faces elsewhere");
			if (door instanceof TallDoorBlock)
				check(state.getValue(TallDoorBlock.THIRD) == TripleBlockPart.values()[tripleIndex(i)], "third " + i + " is " + state.getValue(TallDoorBlock.THIRD));
			else if (door instanceof DoorBlock)
				check(state.getValue(DoorBlock.HALF) == (i == 0 ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER), "half " + i + " is " + state.getValue(DoorBlock.HALF));
		}
		check(helper.getBlockState(DOOR.above(height(door))).isAir(), "too high");
	}

	private static int tripleIndex(int height)
	{
		TripleBlockPart part = height == 0 ? TripleBlockPart.LOWER : height == 1 ? TripleBlockPart.MIDDLE : TripleBlockPart.UPPER;
		return part.ordinal();
	}

	private static void checkGone(GameTestHelper helper, Block door)
	{
		for (int i = 0; i < 4; i++)
			check(!helper.getBlockState(DOOR.above(i)).is(door), "block " + i + " is still there");
	}
	//#endregion

	private static void registry(GameTestHelper helper)
	{
		List<String> failures = new ArrayList<>();
		Map<String, Integer> counts = new LinkedHashMap<>();
		BuiltInRegistries.BLOCK.forEach(block -> {
			Identifier id = BuiltInRegistries.BLOCK.getKey(block);
			if (!List.of("mcwdoors", "malisisdoors", "dramaticdoors", "extradoors").contains(id.getNamespace()))
				return;
			counts.merge(id.getNamespace(), 1, Integer::sum);
			if (id.getPath().startsWith("animated/mcwdoors/"))
				failures.add("a second block for " + id);
			block.getLootTable().ifPresent(table -> {
				if (helper.getLevel().getServer().reloadableRegistries().getLootTable(table) == net.minecraft.world.level.storage.loot.LootTable.EMPTY)
					failures.add("no loot table for " + id);
			});
		});
		var recipes = new TreeSet<String>();
		helper.getLevel().getServer().getRecipeManager().getRecipes().forEach(recipe -> recipes.add(recipe.id().identifier().getNamespace()));
		System.out.println("[DoorTests] blocks " + counts + ", recipes from " + recipes);
		failures.forEach(failure -> System.out.println("[DoorTests] FAIL " + failure));
		helper.assertTrue(failures.isEmpty(), failures.size() + " problems, first: " + (failures.isEmpty() ? "" : failures.getFirst()));
		helper.assertTrue(counts.size() == 4 && counts.get("extradoors") == 30 && recipes.containsAll(counts.keySet()), "a namespace is missing");
		helper.succeed();
	}

	private static void placement(GameTestHelper helper, Block door)
	{
		check(door.asItem() instanceof BlockItem, "no item");
		place(helper, door.asItem());
		checkDoor(helper, door, false);
	}

	private static void placementNeedsRoom(GameTestHelper helper, Block door)
	{
		if (height(door) == 1)
			return;
		helper.setBlock(DOOR.above(height(door) - 1), Blocks.STONE);
		place(helper, door.asItem());
		checkGone(helper, door);
	}

	private static boolean opensByHand(GameTestHelper helper, Block door)
	{
		if (door instanceof DoorBlock vanilla)
			return vanilla.type().canOpenByHand();
		if (door instanceof TallDoorBlock tall)
			return tall.type().canOpenByHand() || TallDoorBlock.isMobInteractable(door.defaultBlockState());
		return ((ShortDoorBlock) door).type().canOpenByHand() || ShortDoorBlock.isMobInteractable(door.defaultBlockState());
	}

	/** The ones of Extra Doors which have their own tests. */
	private static boolean hasOwnRules(Block door)
	{
		return door instanceof GoldDoorBlock || door instanceof BambooDoorBlock || door instanceof GlassDoorBlock || door instanceof PurpurDoorBlock;
	}

	private static void openAndClose(GameTestHelper helper, Block door)
	{
		if (hasOwnRules(door))
			return;
		ServerPlayer player = place(helper, door.asItem());
		checkDoor(helper, door, false);
		boolean byHand = opensByHand(helper, door);
		//from each block of the door
		for (int i = 0; i < height(door); i++)
		{
			use(helper, player, DOOR.above(i));
			checkDoor(helper, door, byHand);
			if (door instanceof net.minecraft.world.level.block.WeatheringCopper)
				check(helper.getBlockState(DOOR).is(door), "changed");
			use(helper, player, DOOR.above(i));
			checkDoor(helper, door, false);
		}
	}

	private static void breaking(GameTestHelper helper, Block door)
	{
		Item item = door.asItem();
		for (GameType gameType : new GameType[] { GameType.SURVIVAL, GameType.CREATIVE })
			for (boolean open : new boolean[] { false, true })
				for (int i = 0; i < height(door); i++)
				{
					clear(helper);
					place(helper, item);
					if (open)
						helper.getLevel().setBlockAndUpdate(helper.absolutePos(DOOR), helper.getBlockState(DOOR).setValue(BlockStateProperties.OPEN, true));
					checkDoor(helper, door, open);
					ServerPlayer player = player(helper, gameType);
					hold(player, new ItemStack(Items.NETHERITE_PICKAXE));
					player.gameMode.destroyBlock(helper.absolutePos(DOOR.above(i)));
					checkGone(helper, door);
					int expected = gameType == GameType.SURVIVAL ? 1 : 0;
					int dropped = count(helper, item);
					check(dropped == expected, dropped + " dropped instead of " + expected + " (block " + i + ", " + gameType.getName() + ", " + (open ? "open" : "closed") + ")");
				}
		//the floor disappears (the short doors can stay in the air, like in the original mod)
		if (door instanceof ShortDoorBlock)
			return;
		clear(helper);
		place(helper, item);
		helper.getLevel().setBlockAndUpdate(helper.absolutePos(DOOR.below()), Blocks.AIR.defaultBlockState());
		checkGone(helper, door);
		check(count(helper, item) == 1, count(helper, item) + " dropped without floor");
	}

	private static void explosion(GameTestHelper helper, Block door)
	{
		for (int i = 0; i < height(door); i++)
		{
			clear(helper);
			place(helper, door.asItem());
			Vec3 pos = Vec3.atCenterOf(helper.absolutePos(DOOR.above(i).south()));
			helper.getLevel().explode(null, pos.x, pos.y, pos.z, 3, Level.ExplosionInteraction.TNT);
			//all or nothing
			boolean there = helper.getBlockState(DOOR).is(door);
			for (int j = 0; j < height(door); j++)
				check(helper.getBlockState(DOOR.above(j)).is(door) == there, "cut in two by an explosion");
			int dropped = count(helper, door.asItem());
			check(dropped <= (there ? 0 : 1), dropped + " dropped by an explosion");
		}
	}

	private static void redstone(GameTestHelper helper, Block door)
	{
		if (name(door).equals("dramaticdoors:tall_gold_door") || name(door).equals("dramaticdoors:short_gold_door") || hasOwnRules(door))
			return;
		place(helper, door.asItem());
		for (int i = 0; i < height(door); i++)
		{
			helper.setBlock(DOOR.above(i).north(), Blocks.REDSTONE_BLOCK);
			checkDoor(helper, door, true);
			for (int j = 0; j < height(door); j++)
				check(helper.getBlockState(DOOR.above(j)).getValue(BlockStateProperties.POWERED), "block " + j + " is not powered");
			helper.setBlock(DOOR.above(i).north(), Blocks.AIR);
			checkDoor(helper, door, false);
		}
	}

	private static void waterlogging(GameTestHelper helper, Block door)
	{
		check(door.defaultBlockState().hasProperty(BlockStateProperties.WATERLOGGED), "can't be waterlogged");
		//only the bottom is in the water
		helper.setBlock(DOOR, Blocks.WATER);
		ServerPlayer player = place(helper, door.asItem());
		for (boolean open : new boolean[] { false, true, false })
		{
			if (helper.getBlockState(DOOR).is(door) && isOpen(helper, DOOR) != open)
				helper.getLevel().setBlockAndUpdate(helper.absolutePos(DOOR), helper.getBlockState(DOOR).setValue(BlockStateProperties.OPEN, open));
			checkDoor(helper, door, open);
			check(helper.getBlockState(DOOR).getFluidState().is(Fluids.WATER), "the bottom lost its water, open: " + open);
			for (int i = 1; i < height(door); i++)
				check(helper.getBlockState(DOOR.above(i)).getFluidState().isEmpty(), "the water went up, open: " + open);
		}
		player.gameMode.destroyBlock(helper.absolutePos(DOOR));
		check(helper.getBlockState(DOOR).is(Blocks.WATER), "the water is gone with the door: " + helper.getBlockState(DOOR));
	}

	private static boolean isKnock(SoundEvent sound)
	{
		return sound == SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR || sound == SoundEvents.ZOMBIE_ATTACK_IRON_DOOR;
	}

	private static int knock(GameTestHelper helper, ServerPlayer player, BlockPos pos)
	{
		BlockPos absolute = helper.absolutePos(pos);
		SOUNDS.clear();
		int maxY = helper.getLevel().getMaxY();
		player.gameMode.handleBlockBreakAction(absolute, Action.START_DESTROY_BLOCK, Direction.SOUTH, maxY, 0);
		player.gameMode.handleBlockBreakAction(absolute, Action.ABORT_DESTROY_BLOCK, Direction.SOUTH, maxY, 1);
		return (int) SOUNDS.stream().filter(sound -> sound.pos.equals(absolute) && isKnock(sound.sound)).count();
	}

	/** On every block of the doors, trapdoors and fence gates of the game and of the bundled mods. */
	private static void knocking(GameTestHelper helper)
	{
		Predicate<Block> isDoor = block -> block instanceof DoorBlock || block instanceof TrapDoorBlock || block instanceof FenceGateBlock || block instanceof TallDoorBlock
				|| block instanceof ShortDoorBlock || block instanceof GarageDoor || block instanceof IDoorBlock;
		List<Block> doors = BuiltInRegistries.BLOCK.stream().filter(isDoor).filter(block -> block.asItem() != Items.AIR || block instanceof IDoorBlock).toList();
		check(doors.size() > 600, "only " + doors.size() + " doors");
		run(helper, doors, (h, door) -> {
			if (door.asItem() != Items.AIR)
				place(h, door.asItem());
			if (!KnockableDoors.isKnockable(h.getBlockState(DOOR)))
				h.setBlock(DOOR, door);
			int blocks = 0;
			for (int y = 1; y < 6; y++)
				for (int x = 2; x < 7; x++)
				{
					BlockPos pos = new BlockPos(x, y, 4);
					BlockState state = h.getBlockState(pos);
					if (state.isAir())
						continue;
					blocks++;
					int knocks = knock(h, player(h, GameType.SURVIVAL), pos);
					check(knocks == 1, knocks + " knocks on " + state);
					boolean wood = SOUNDS.stream().anyMatch(sound -> sound.sound == SoundEvents.ZOMBIE_ATTACK_WOODEN_DOOR);
					BlockState controller = KnockableDoors.find(h.getLevel(), h.absolutePos(pos));
					if (name(door).contains("iron") || name(door).contains("copper") || name(door).contains("metal"))
						check(!wood || name(door).contains("fence_gate"), "sounds like wood");
					if (door.defaultBlockState().is(net.minecraft.tags.BlockTags.WOODEN_DOORS))
						check(wood, "doesn't sound like wood");
					check(controller != null, "not found");
				}
			check(blocks >= 1, "not placed");
		});
	}

	private static void knockingConditions(GameTestHelper helper)
	{
		clear(helper);
		place(helper, inPlaceDoors().getFirst().asItem());
		ServerPlayer player = player(helper, GameType.SURVIVAL);
		helper.assertValueEqual(knock(helper, player, DOOR), 1, "knocks with an empty hand");
		hold(player, new ItemStack(Items.STICK));
		helper.assertValueEqual(knock(helper, player, DOOR), 0, "knocks with a stick");
		helper.assertValueEqual(knock(helper, player(helper, GameType.SPECTATOR), DOOR), 0, "knocks of a spectator");
		helper.assertValueEqual(knock(helper, player(helper, GameType.SURVIVAL), DOOR.below().south()), 0, "knocks on a stone");
		helper.assertValueEqual(knock(helper, player(helper, GameType.CREATIVE), DOOR), 0, "knocks in creative");
		helper.succeed();
	}

	/** Saves the chunk to the disk, unloads it, and reads it again. */
	private static void chunkReload(GameTestHelper helper)
	{
		ServerLevel level = helper.getLevel();
		List<Block> doors = new ArrayList<>(inPlaceDoors());
		BuiltInRegistries.BLOCK.stream().filter(block -> block instanceof IDoorBlock && (block instanceof DoorBlock || block instanceof TrapDoorBlock || block instanceof FenceGateBlock)).forEach(doors::add);
		int chunkX = 200, chunkZ = 200;
		Map<BlockPos, BlockState> expected = new LinkedHashMap<>();
		int side = (int) Math.ceil(Math.sqrt(doors.size() / 16.0));
		for (int x = 0; x <= side / 4; x++)
			for (int z = 0; z <= side / 4; z++)
				level.setChunkForced(chunkX + x, chunkZ + z, true);
		for (int i = 0; i < doors.size(); i++)
		{
			Block door = doors.get(i);
			BlockPos base = new BlockPos(chunkX * 16 + i % (side * 4), 200, chunkZ * 16 + i / (side * 4) * 2);
			level.setBlock(base.below(), Blocks.STONE.defaultBlockState(), 2);
			BlockState state = door.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_FACING, Direction.from2DDataValue(i));
			boolean open = i % 2 == 0;
			state = state.setValue(BlockStateProperties.OPEN, open);
			for (int j = 0; j < (door instanceof IDoorBlock && door instanceof DoorBlock ? 2 : height(door)); j++)
			{
				BlockState part = door instanceof TallDoorBlock ? state.setValue(TallDoorBlock.THIRD, TripleBlockPart.values()[tripleIndex(j)])
						: door instanceof DoorBlock ? state.setValue(DoorBlock.HALF, j == 0 ? DoubleBlockHalf.LOWER : DoubleBlockHalf.UPPER) : state;
				if (part.hasProperty(BlockStateProperties.WATERLOGGED))
					part = part.setValue(BlockStateProperties.WATERLOGGED, j == 0);
				level.setBlock(base.above(j), part, Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE);
				expected.put(base.above(j), part);
			}
		}
		for (int x = 0; x <= side / 4; x++)
			for (int z = 0; z <= side / 4; z++)
				level.setChunkForced(chunkX + x, chunkZ + z, false);
		System.out.println("[DoorTests] " + doors.size() + " doors in chunks to unload");
		boolean[] done = { false };
		//time for the chunks to be written
		helper.onEachTick(() -> {
			if (done[0] || helper.getTick() < 200 || expected.keySet().stream().anyMatch(pos -> level.getChunkSource().getChunkNow(pos.getX() >> 4, pos.getZ() >> 4) != null))
				return;
			done[0] = true;
			System.out.println("[DoorTests] unloaded after " + helper.getTick() + " ticks");
			List<String> failures = new ArrayList<>();
			expected.forEach((pos, state) -> {
				if (level.getBlockState(pos) != state)
					failures.add(state + " became " + level.getBlockState(pos));
				else if (state.getBlock() instanceof IDoorBlock && !(state.hasProperty(DoorBlock.HALF) && state.getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER) && level.getBlockEntity(pos) == null)
					failures.add(state + " lost its block entity");
			});
			failures.stream().limit(20).forEach(failure -> System.out.println("[DoorTests] FAIL " + failure));
			helper.assertTrue(failures.isEmpty(), failures.size() + " changed, first: " + (failures.isEmpty() ? "" : failures.getFirst()));
			helper.succeed();
		});
	}

	private static Block block(String id)
	{
		Block block = BuiltInRegistries.BLOCK.getValue(Identifier.parse(id));
		check(block != Blocks.AIR, "no " + id);
		return block;
	}

	private static void copper(GameTestHelper helper)
	{
		for (String size : List.of("tall", "short"))
		{
			clear(helper);
			ServerPlayer player = place(helper, block("dramaticdoors:" + size + "_copper_door").asItem());
			hold(player, new ItemStack(Items.HONEYCOMB));
			player.setShiftKeyDown(true);
			use(helper, player, DOOR);
			checkDoor(helper, block("dramaticdoors:" + size + "_waxed_copper_door"), false);
			hold(player, new ItemStack(Items.IRON_AXE));
			use(helper, player, DOOR);
			checkDoor(helper, block("dramaticdoors:" + size + "_copper_door"), false);
			//time passes
			BlockState weathered = ((net.minecraft.world.level.block.WeatheringCopper) block("dramaticdoors:" + size + "_copper_door")).getNext(block("dramaticdoors:" + size + "_copper_door").defaultBlockState()).orElseThrow();
			check(weathered.is(block("dramaticdoors:" + size + "_exposed_copper_door")), "weathers to " + weathered);
			clear(helper);
			player = place(helper, block("dramaticdoors:" + size + "_exposed_copper_door").asItem());
			player.setShiftKeyDown(true);
			hold(player, new ItemStack(Items.IRON_AXE));
			use(helper, player, DOOR);
			checkDoor(helper, block("dramaticdoors:" + size + "_copper_door"), false);
		}
		helper.succeed();
	}

	private static void garage(GameTestHelper helper)
	{
		run(helper, BuiltInRegistries.BLOCK.stream().filter(block -> block instanceof GarageDoor).toList(), (h, door) -> {
			BlockPos box = DOOR.above(4);
			for (int x = 3; x <= 5; x++)
				h.setBlock(new BlockPos(x, box.getY(), 4), door.defaultBlockState());
			ServerPlayer player = player(h, GameType.SURVIVAL);
			use(h, player, box);
			for (int x = 3; x <= 5; x++)
				for (int y = 1; y < box.getY(); y++)
					check(h.getBlockState(new BlockPos(x, y, 4)).is(door), "no curtain at " + x + " " + y);
			use(h, player, DOOR);
			for (int x = 3; x <= 5; x++)
				for (int y = 1; y < box.getY(); y++)
					check(h.getBlockState(new BlockPos(x, y, 4)).isAir(), "still a curtain at " + x + " " + y);
			use(h, player, box);
			h.setBlock(box.above(), Blocks.REDSTONE_BLOCK);
			check(h.getBlockState(DOOR).isAir(), "not opened by redstone");
			h.setBlock(box.above(), Blocks.AIR);
			check(h.getBlockState(DOOR).is(door), "not closed without redstone");
			hold(player, new ItemStack(Items.IRON_PICKAXE));
			player.gameMode.destroyBlock(h.absolutePos(DOOR.above()));
			check(count(h, door.asItem()) == 0, "the curtain drops something");
			player.gameMode.destroyBlock(h.absolutePos(box));
			check(h.getBlockState(DOOR.above(3)).isAir(), "the curtain stays without its box");
			check(count(h, door.asItem()) == 1, count(h, door.asItem()) + " boxes dropped");
		});
	}

	/** The worlds of Malisis Doors Revived + Macaw's Doors have blocks which are not registered here. */
	//#region Extra Doors

	private static void power(GameTestHelper helper, boolean powered)
	{
		helper.setBlock(DOOR.west(), powered ? Blocks.REDSTONE_BLOCK : Blocks.AIR);
	}

	private static void checkOpen(GameTestHelper helper, Block door, boolean open, String when)
	{
		for (int i = 0; i < height(door); i++)
			check(helper.getBlockState(DOOR.above(i)).is(door) && isOpen(helper, DOOR.above(i)) == open, "block " + i + " is not " + (open ? "open " : "closed ") + when);
	}

	private static boolean heard(String sound)
	{
		return SOUNDS.stream().anyMatch(s -> BuiltInRegistries.SOUND_EVENT.getKey(s.sound()).toString().equals(sound));
	}

	private static void goldDoor(GameTestHelper helper, Block door)
	{
		ServerPlayer player = place(helper, door.asItem());
		checkOpen(helper, door, false, "when placed");
		use(helper, player, DOOR);
		checkOpen(helper, door, true, "after a click");
		power(helper, true);
		checkOpen(helper, door, true, "with redstone");
		SOUNDS.clear();
		use(helper, player, DOOR);
		checkOpen(helper, door, true, "after a click while it is locked");
		check(heard("extradoors:locked"), "the lock is silent");
		power(helper, false);
		checkOpen(helper, door, true, "without redstone");
		use(helper, player, DOOR);
		checkOpen(helper, door, false, "after the last click");
		power(helper, true);
		checkOpen(helper, door, false, "locked while closed");
	}

	private static void bambooDoor(GameTestHelper helper, Block door)
	{
		power(helper, true);
		ServerPlayer player = place(helper, door.asItem());
		checkOpen(helper, door, false, "when placed next to redstone");
		use(helper, player, DOOR);
		checkOpen(helper, door, true, "after a click");
		power(helper, false);
		power(helper, true);
		checkOpen(helper, door, true, "after redstone");
		use(helper, player, DOOR);
		checkOpen(helper, door, false, "after two clicks");
	}

	private static void glassDoor(GameTestHelper helper, Block door)
	{
		ServerPlayer player = place(helper, door.asItem());
		for (boolean open : new boolean[] { true, false })
		{
			power(helper, true);
			checkOpen(helper, door, open, "after a pulse");
			power(helper, false);
			checkOpen(helper, door, open, "at the end of the pulse");
		}
		use(helper, player, DOOR);
		checkOpen(helper, door, true, "after a click");
	}

	private static void click(GameTestHelper helper, ServerPlayer player, Direction side)
	{
		player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, DOOR, side));
	}

	private static void checkAt(GameTestHelper helper, ServerPlayer player, BlockPos pos, String when)
	{
		check(player.blockPosition().equals(helper.absolutePos(pos)), "the player is at " + player.blockPosition().subtract(helper.absolutePos(BlockPos.ZERO)).toShortString() + " " + when);
	}

	private static void purpurDoor(GameTestHelper helper, Block door)
	{
		ServerPlayer player = place(helper, door.asItem());
		BlockPos before = player.blockPosition().subtract(helper.absolutePos(BlockPos.ZERO));
		click(helper, player, Direction.EAST);
		checkOpen(helper, door, false, "after a click on its edge");
		checkAt(helper, player, before, "after a click on the edge");

		click(helper, player, Direction.SOUTH);
		checkOpen(helper, door, false, "after a teleportation");
		checkAt(helper, player, DOOR.north(), "after going through");
		click(helper, player, Direction.NORTH);
		checkAt(helper, player, DOOR.south(), "after coming back");

		//no room, then no floor
		for (BlockPos pos : List.of(DOOR.north(), DOOR.north().above(), DOOR.north().below()))
		{
			BlockState old = helper.getBlockState(pos);
			helper.setBlock(pos, old.isAir() ? Blocks.STONE : Blocks.AIR);
			click(helper, player, Direction.SOUTH);
			checkOpen(helper, door, true, "without room behind it " + pos);
			checkAt(helper, player, DOOR.south(), "without room behind the door");
			click(helper, player, Direction.SOUTH);
			checkOpen(helper, door, false, "after another click");
			helper.setBlock(pos, old);
		}
		power(helper, true);
		checkOpen(helper, door, true, "with redstone");
		power(helper, false);
		checkOpen(helper, door, false, "without redstone");
	}

	/** On the floor of a room, with 3 empty blocks and another floor under it. */
	private static void purpurTrapdoor(GameTestHelper helper, Block door)
	{
		BlockPos trapdoor = DOOR.above(4);
		helper.setBlock(trapdoor, door.defaultBlockState().setValue(BlockStateProperties.HALF, net.minecraft.world.level.block.state.properties.Half.TOP));
		ServerPlayer player = player(helper, GameType.SURVIVAL);
		player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, trapdoor, Direction.UP));
		check(!isOpen(helper, trapdoor), "it opened instead of teleporting");
		checkAt(helper, player, DOOR, "after going down");
		player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, trapdoor, Direction.DOWN));
		check(!isOpen(helper, trapdoor), "it opened instead of teleporting up");
		checkAt(helper, player, trapdoor.above(), "after going up");
		helper.setBlock(trapdoor.above(), Blocks.STONE);
		player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, trapdoor, Direction.DOWN));
		check(isOpen(helper, trapdoor), "it is closed without room above it");
		helper.setBlock(trapdoor.above(), Blocks.AIR);
	}

	/** They are items which can be placed, give themselves back and hold water. */
	private static void extraTrapdoor(GameTestHelper helper, Block door)
	{
		check(door.asItem() instanceof BlockItem, "no item");
		helper.setBlock(DOOR, Blocks.WATER);
		place(helper, door.asItem());
		BlockState state = helper.getBlockState(DOOR);
		check(state.is(door) && state.getValue(BlockStateProperties.WATERLOGGED), "it is " + state);
		helper.setBlock(DOOR, state.setValue(BlockStateProperties.WATERLOGGED, false));
		helper.getLevel().destroyBlock(helper.absolutePos(DOOR), true);
		check(count(helper, door.asItem()) == 1, count(helper, door.asItem()) + " dropped");
		if (!hasOwnTrapdoorRules(door))
		{
			ServerPlayer player = place(helper, door.asItem());
			use(helper, player, DOOR);
			checkOpen(helper, door, !name(door).contains("iron"), "after a click");
			power(helper, true);
			checkOpen(helper, door, true, "with redstone");
			power(helper, false);
			checkOpen(helper, door, false, "without redstone");
		}
	}

	private static boolean hasOwnTrapdoorRules(Block door)
	{
		return door.getClass() != ExtraTrapdoorBlock.class;
	}
	//#endregion

	private static void oldCopies(GameTestHelper helper)
	{
		List<Block> doors = inPlaceDoors().stream().filter(block -> name(block).startsWith("mcwdoors:")).toList();
		run(helper, doors, (h, door) -> {
			Identifier old = Identifier.fromNamespaceAndPath("malisisdoors", "animated/mcwdoors/" + BuiltInRegistries.BLOCK.getKey(door).getPath());
			check(BuiltInRegistries.BLOCK.getValue(old) == door, "alias gives " + BuiltInRegistries.BLOCK.getValue(old));
			check(!BuiltInRegistries.BLOCK.keySet().contains(old), "registered twice");
			var tag = new net.minecraft.nbt.CompoundTag();
			tag.putString("id", old.toString());
			var properties = new net.minecraft.nbt.CompoundTag();
			properties.putString("open", "true");
			properties.putString("half", "upper");
			tag.put("properties", properties);
			BlockState state = BlockState.CODEC.parse(net.minecraft.nbt.NbtOps.INSTANCE, tag).getOrThrow();
			check(state == door.defaultBlockState().setValue(DoorBlock.OPEN, true).setValue(DoorBlock.HALF, DoubleBlockHalf.UPPER), "read as " + state);
		});
	}

	/** Villagers go through the tall doors. */
	private static void villager(GameTestHelper helper)
	{
		Block door = block("dramaticdoors:tall_oak_door");
		clear(helper);
		for (int x = 0; x < 9; x++)
			for (int y = 1; y < 5; y++)
			{
				if (x != 4)
					helper.setBlock(new BlockPos(x, y, 4), Blocks.STONE);
				for (int z = 0; z < 9; z += 8)
					helper.setBlock(new BlockPos(x, y, z), Blocks.STONE);
				helper.setBlock(new BlockPos(0, y, x), Blocks.STONE);
				helper.setBlock(new BlockPos(8, y, x), Blocks.STONE);
			}
		place(helper, door.asItem());
		helper.setBlock(DOOR.above(3), Blocks.STONE);
		var villager = helper.spawn(EntityTypes.VILLAGER, new BlockPos(4, 1, 6));
		BlockPos target = helper.absolutePos(new BlockPos(4, 1, 2));
		boolean[] opened = { false };
		helper.onEachTick(() -> {
			villager.getBrain().setMemory(	net.minecraft.world.entity.ai.memory.MemoryModuleType.WALK_TARGET,
											new net.minecraft.world.entity.ai.memory.WalkTarget(target, 0.6F, 0));
			opened[0] |= helper.getBlockState(DOOR).is(door) && isOpen(helper, DOOR);
		});
		helper.succeedWhen(() -> {
			helper.assertTrue(opened[0], "the door was never opened");
			helper.assertTrue(villager.blockPosition().getZ() < helper.absolutePos(DOOR).getZ(), "the villager is still behind the door");
		});
	}

	/** The animated blocks change their state at the end of their animation. */
	private static void malisis(GameTestHelper helper, Identifier id)
	{
		Item item = BuiltInRegistries.ITEM.getValue(id);
		helper.assertTrue(item != Items.AIR, "no item " + id);
		clear(helper);
		ServerPlayer player;
		if (id.getPath().equals("rusty_hatch"))
		{
			for (int x = 2; x < 7; x++)
				for (int y = 1; y < 5; y++)
					helper.setBlock(new BlockPos(x, y, 3), Blocks.STONE);
			player = player(helper, GameType.SURVIVAL);
			hold(player, new ItemStack(item));
			player.gameMode.useItemOn(player, helper.getLevel(), player.getMainHandItem(), InteractionHand.MAIN_HAND, hit(helper, new BlockPos(4, 2, 3), Direction.SOUTH));
			hold(player, ItemStack.EMPTY);
		}
		else
			player = place(helper, item);
		List<BlockPos> blocks = new ArrayList<>();
		for (BlockPos pos : BlockPos.betweenClosed(0, 1, 0, 8, 8, 8))
			if (!helper.getBlockState(pos).isAir() && !helper.getBlockState(pos).is(Blocks.STONE))
				blocks.add(pos.immutable());
		helper.assertFalse(blocks.isEmpty(), "nothing was placed");
		BlockPos main = blocks.stream().filter(pos -> helper.getLevel().getBlockEntity(helper.absolutePos(pos)) instanceof nadiendev.malisisdoorsrevived.blockentity.DoorBlockEntity).findFirst().orElse(null);
		helper.assertTrue(main != null, "not an animated door: " + helper.getBlockState(blocks.getFirst()));
		Block door = helper.getBlockState(main).getBlock();
		boolean byHand = ((IDoorBlock) door).getDescriptor().getRedstoneBehavior() != nadiendev.malisisdoorsrevived.door.RedstoneBehavior.REDSTONE_ONLY;
		BlockPos trigger = main.north();
		BlockState before = helper.getBlockState(main);
		if (byHand)
			use(helper, player, main);
		else
			helper.setBlock(trigger, Blocks.REDSTONE_BLOCK);
		helper.runAfterDelay(80, () -> {
			helper.assertTrue(isOpened(helper, main), id + " didn't open: " + helper.getBlockState(main) + " before: " + before);
			if (byHand)
				use(helper, player, main);
			else
				helper.setBlock(trigger, Blocks.AIR);
		});
		helper.runAfterDelay(160, () -> {
			helper.assertFalse(isOpened(helper, main), id + " didn't close");
			hold(player, new ItemStack(Items.NETHERITE_PICKAXE));
			//by another block than the main one if there is one
			player.gameMode.destroyBlock(helper.absolutePos(blocks.getLast()));
			for (BlockPos pos : blocks)
			{
				BlockState state = helper.getBlockState(pos);
				helper.assertFalse(state.getBlock() instanceof IDoorBlock || state.getBlock() instanceof MultiBlockPartBlock, id + " is still there at " + pos + ": " + state);
			}
			helper.assertTrue(items(helper).size() == 1 && count(helper, item) == 1, items(helper).stream().map(entity -> entity.getItem().toString()).toList() + " dropped by " + id);
			helper.succeed();
		});
	}

	/** Opens when a player walks in it, and closes the next time. */
	private static void saloonDoor(GameTestHelper helper)
	{
		clear(helper);
		ServerPlayer player = place(helper, BuiltInRegistries.ITEM.getValue(Identifier.parse("malisisdoors:saloon_door")));
		BlockPos pos = helper.absolutePos(DOOR);
		player.snapTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.9, 180, 0);
		Runnable walkIn = () -> helper.getBlockState(DOOR).entityInside(helper.getLevel(), pos, player, net.minecraft.world.entity.InsideBlockEffectApplier.NOOP, true);
		walkIn.run();
		helper.runAfterDelay(80, () -> {
			helper.assertTrue(isOpened(helper, DOOR), "didn't open");
			walkIn.run();
		});
		helper.runAfterDelay(160, () -> {
			helper.assertFalse(isOpened(helper, DOOR), "didn't close");
			helper.succeed();
		});
	}

	private static boolean isOpened(GameTestHelper helper, BlockPos pos)
	{
		return helper.getLevel().getBlockEntity(helper.absolutePos(pos)) instanceof nadiendev.malisisdoorsrevived.blockentity.DoorBlockEntity be && be.isOpened();
	}
}
