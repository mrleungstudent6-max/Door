package com.fizzware.dramaticdoors.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import net.minecraft.world.level.Level;

/**
 * Lets the doors be waterlogged.<br>
 * The state is only completed after the vanilla code, so that the subclasses and the other mods keep their own behavior. A subclass which
 * does not call the original createBlockStateDefinition has no "waterlogged" property : nothing is changed for it.
 */
@Mixin(DoorBlock.class)
public abstract class DoorBlockMixin extends Block implements SimpleWaterloggedBlock
{
	private static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

	private DoorBlockMixin(Properties properties) {
		super(properties);
	}

	@Inject(method = "<init>(Lnet/minecraft/world/level/block/state/properties/BlockSetType;Lnet/minecraft/world/level/block/state/BlockBehaviour$Properties;)V", at = @At("TAIL"))
	private void dramaticdoors$setDefault(CallbackInfo ci) {
		if (this.defaultBlockState().hasProperty(WATERLOGGED)) {
			this.registerDefaultState(this.defaultBlockState().setValue(WATERLOGGED, false));
		}
	}

	@Inject(method = "createBlockStateDefinition", at = @At("TAIL"))
	private void dramaticdoors$addProperty(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
		builder.add(WATERLOGGED);
	}

	@ModifyReturnValue(method = "getStateForPlacement", at = @At("RETURN"))
	private BlockState dramaticdoors$waterlogPlaced(BlockState state, BlockPlaceContext context) {
		return state == null || !state.hasProperty(WATERLOGGED) ? state
				: state.setValue(WATERLOGGED, context.getLevel().getFluidState(context.getClickedPos()).is(Fluids.WATER));
	}

	@ModifyReturnValue(method = "updateShape", at = @At("RETURN"))
	private BlockState dramaticdoors$keepWater(BlockState result, BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
		if (!state.hasProperty(WATERLOGGED) || !state.getValue(WATERLOGGED)) {
			// The other half may have water : this one does not.
			return result.is(this) && result.hasProperty(WATERLOGGED) ? result.setValue(WATERLOGGED, false) : result;
		}
		ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
		return result.is(this) ? result.setValue(WATERLOGGED, true) : result;
	}

	// The upper half has its own water.
	@ModifyArg(method = "setPlacedBy", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/Level;setBlockAndUpdate(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;)Z"))
	private BlockState dramaticdoors$waterlogUpper(BlockState upper, @Local(argsOnly = true) Level level, @Local(argsOnly = true) BlockPos pos) {
		return upper.hasProperty(WATERLOGGED) ? upper.setValue(WATERLOGGED, level.getFluidState(pos.above()).is(Fluids.WATER)) : upper;
	}

	@Override
	protected FluidState getFluidState(BlockState state) {
		return state.hasProperty(WATERLOGGED) && state.getValue(WATERLOGGED) ? Fluids.WATER.getSource() : super.getFluidState(state);
	}
}
