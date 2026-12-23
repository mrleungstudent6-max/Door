package com.fizzware.dramaticdoors.blocks;

import java.util.Optional;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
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
		return this.weatherState != WeatheringCopper.WeatherState.OXIDIZED;
	}

	@Override
	public WeatheringCopper.WeatherState getAge() {
		return this.weatherState;
	}

	// The oxidation of the vanilla blocks is a list which can not be extended with every mod loader.
	@Override
	public Optional<BlockState> getNext(BlockState state) {
		if (this.weatherState == WeatheringCopper.WeatherState.OXIDIZED) {
			return Optional.empty();
		}
		String stage = this.weatherState == WeatheringCopper.WeatherState.UNAFFECTED ? "" : this.weatherState.getSerializedName() + "_";
		Identifier id = BuiltInRegistries.BLOCK.getKey(this);
		Identifier next = id.withPath(id.getPath().replace(stage + "copper", this.weatherState.next().getSerializedName() + "_copper"));
		return BuiltInRegistries.BLOCK.getOptional(next).map(block -> block.withPropertiesOf(state));
	}
}
