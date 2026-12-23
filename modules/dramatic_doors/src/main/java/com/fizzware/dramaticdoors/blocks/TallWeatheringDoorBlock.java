package com.fizzware.dramaticdoors.blocks;

import com.fizzware.dramaticdoors.state.properties.TripleBlockPart;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;

/**
 * The stages, and their waxed versions, are in the NeoForge data maps "oxidizables" and "waxables".
 */
public class TallWeatheringDoorBlock extends TallDoorBlock implements WeatheringCopper
{
	private final WeatheringCopper.WeatherState weatherState;

	public TallWeatheringDoorBlock(BlockSetType blockset, WeatheringCopper.WeatherState state, BlockBehaviour.Properties properties) {
		super(blockset, properties);
		this.weatherState = state;
	}

	@Override
	protected void randomTick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (state.getValue(THIRD) == TripleBlockPart.LOWER) this.changeOverTime(state, level, pos, random);
	}

	@Override
	protected boolean isRandomlyTicking(BlockState state) {
		return WeatheringCopper.getNext(state.getBlock()).isPresent();
	}

	@Override
	public WeatheringCopper.WeatherState getAge() {
		return this.weatherState;
	}
}
