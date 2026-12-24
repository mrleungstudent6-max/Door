package ultimatedoors.platform;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * The methods of the game have other names once the mod is in its jar : they are found by what they take and give.
 */
public final class ObfuscatedMethods
{
	/** Whether the method is one of those which make a door behave in its own way (uses, shapes, redstone, ticks...). */
	public static boolean changesBehavior(Method method)
	{
		if (method.isSynthetic() || Modifier.isStatic(method.getModifiers()))
			return false;
		List<Class<?>> parameters = Arrays.asList(method.getParameterTypes());
		if (parameters.isEmpty())
			return false;
		boolean state = parameters.get(0) == BlockState.class;
		//getShape, getCollisionShape
		if (state && method.getReturnType() == VoxelShape.class)
			return true;
		//updateShape
		if (state && method.getReturnType() == BlockState.class && parameters.contains(Direction.class))
			return true;
		//use, useItemOn, useWithoutItem
		if (parameters.contains(BlockState.class) && parameters.contains(Player.class) && parameters.contains(BlockHitResult.class))
			return true;
		//tick, randomTick
		if (state && parameters.contains(ServerLevel.class) && parameters.contains(RandomSource.class))
			return true;
		//neighborChanged
		if (state && parameters.contains(Level.class) && parameters.contains(Block.class))
			return true;
		//entityInside
		if (state && parameters.size() >= 4 && parameters.subList(1, 4).equals(List.of(Level.class, BlockPos.class, Entity.class)))
			return true;
		//setOpen
		if (parameters.equals(List.of(Entity.class, Level.class, BlockState.class, BlockPos.class, boolean.class)))
			return true;
		//createBlockStateDefinition
		return parameters.equals(List.of(StateDefinition.Builder.class));
	}

	private ObfuscatedMethods()
	{}
}
