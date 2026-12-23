package nadiendev.malisisdoorsrevived.registry;

import java.util.function.Supplier;

import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.recipe.BigDoorRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import ultimatedoors.registry.Registrar;

public class ModRecipes
{
	public static final Registrar<RecipeSerializer<?>> SERIALIZERS = Registrar.create(Registries.RECIPE_SERIALIZER, MalisisDoors.MODID);

	public static final Supplier<RecipeSerializer<BigDoorRecipe>> BIG_DOOR = SERIALIZERS.register("big_door", () -> BigDoorRecipe.SERIALIZER);
}
