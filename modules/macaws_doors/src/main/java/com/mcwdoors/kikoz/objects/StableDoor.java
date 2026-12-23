package com.mcwdoors.kikoz.objects;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.phys.shapes.VoxelShape;

/**
 * A barn style sliding door, hung in front of the wall.
 */
public class StableDoor extends JapaneseDoors
{
	protected static final VoxelShape FACING_EAST = Block.box(0.02, -0.02, 0, 3.0, 15.98, 16);
	protected static final VoxelShape FACING_NORTH = Block.box(0, -0.02, 12.98, 16, 15.98, 15.98);
	protected static final VoxelShape FACING_SOUTH = Block.box(0, -0.02, -0.02, 16, 15.98, 2.98);
	protected static final VoxelShape FACING_WEST = Block.box(13.02, -0.02, 0, 16.02, 15.98, 16);

	public StableDoor(BlockBehaviour.Properties properties, BlockSetType type)
	{
		super(properties, type);
	}

	@Override
	protected VoxelShape getPanelShape(BlockState state)
	{
		return switch (state.getValue(FACING))
		{
			case NORTH -> FACING_NORTH;
			case SOUTH -> FACING_SOUTH;
			case EAST -> FACING_EAST;
			default -> FACING_WEST;
		};
	}
}
