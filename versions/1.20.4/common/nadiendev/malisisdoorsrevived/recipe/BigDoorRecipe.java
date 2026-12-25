package nadiendev.malisisdoorsrevived.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import nadiendev.malisisdoorsrevived.registry.ModDataComponents;
import nadiendev.malisisdoorsrevived.registry.ModRecipes;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class BigDoorRecipe extends CustomRecipe
{
	public static final int FRAME_COUNT = 5;

	public static final Codec<BigDoorRecipe> CODEC = RecordCodecBuilder.create(instance -> instance.group(
					CraftingBookCategory.CODEC.optionalFieldOf("category", CraftingBookCategory.MISC).forGetter(BigDoorRecipe::category),
					Ingredient.CODEC.fieldOf("door").forGetter(BigDoorRecipe::getDoor),
					ItemStack.ITEM_WITH_COUNT_CODEC.fieldOf("result").forGetter(recipe -> recipe.result))
			.apply(instance, BigDoorRecipe::new));

	public static final RecipeSerializer<BigDoorRecipe> SERIALIZER = new RecipeSerializer<>()
	{
		@Override
		public Codec<BigDoorRecipe> codec()
		{
			return CODEC;
		}

		@Override
		public BigDoorRecipe fromNetwork(FriendlyByteBuf buffer)
		{
			return new BigDoorRecipe(buffer.readEnum(CraftingBookCategory.class), Ingredient.fromNetwork(buffer), buffer.readItem());
		}

		@Override
		public void toNetwork(FriendlyByteBuf buffer, BigDoorRecipe recipe)
		{
			buffer.writeEnum(recipe.category());
			recipe.door.toNetwork(buffer);
			buffer.writeItem(recipe.result);
		}
	};

	private final Ingredient door;
	private final ItemStack result;

	public BigDoorRecipe(CraftingBookCategory category, Ingredient door, ItemStack result)
	{
		super(category);
		this.door = door;
		this.result = result;
	}

	public Ingredient getDoor()
	{
		return door;
	}

	public ItemStack getResult()
	{
		return result.copy();
	}

	@Override
	public ItemStack getResultItem(RegistryAccess registries)
	{
		return getResult();
	}

	@Override
	public boolean canCraftInDimensions(int width, int height)
	{
		return width * height > FRAME_COUNT;
	}

	private ItemStack getFrame(CraftingContainer input)
	{
		boolean doorFound = false;
		ItemStack frame = ItemStack.EMPTY;
		int frameCount = 0;
		for (int i = 0; i < input.getContainerSize(); i++)
		{
			ItemStack stack = input.getItem(i);
			if (stack.isEmpty())
				continue;
			if (door.test(stack))
			{
				if (doorFound)
					return ItemStack.EMPTY;
				doorFound = true;
				continue;
			}
			if (!(stack.getItem() instanceof BlockItem) || (!frame.isEmpty() && !ItemStack.isSameItem(frame, stack)))
				return ItemStack.EMPTY;
			frame = stack;
			frameCount++;
		}
		return doorFound && frameCount >= FRAME_COUNT ? frame : ItemStack.EMPTY;
	}

	@Override
	public boolean matches(CraftingContainer input, Level level)
	{
		return !getFrame(input).isEmpty();
	}

	@Override
	public ItemStack assemble(CraftingContainer input, RegistryAccess registries)
	{
		ItemStack frame = getFrame(input);
		if (frame.isEmpty())
			return ItemStack.EMPTY;
		ItemStack stack = result.copy();
		ModDataComponents.FRAME_STATE.set(stack, ((BlockItem) frame.getItem()).getBlock().defaultBlockState());
		return stack;
	}

	@Override
	public RecipeSerializer<BigDoorRecipe> getSerializer()
	{
		return ModRecipes.BIG_DOOR.get();
	}
}
