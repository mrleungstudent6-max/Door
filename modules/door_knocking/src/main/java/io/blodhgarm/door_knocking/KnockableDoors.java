package io.blodhgarm.door_knocking;

import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.mcwdoors.kikoz.objects.GarageDoor;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import nadiendev.malisisdoorsrevived.door.IDoorBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jspecify.annotations.Nullable;

/**
 * Knows what a door is : the original mod only looked at the vanilla block tags, where most of the doors of the bundled mods cannot be
 * (a tall door is not a vanilla door, a garage door has no halves...).
 */
public class KnockableDoors {

    /** For the data packs : more blocks to knock on. */
    public static final TagKey<Block> KNOCKABLE = tag("knockable");
    /** For the data packs : doors which stay silent. */
    public static final TagKey<Block> NOT_KNOCKABLE = tag("not_knockable");

    private static TagKey<Block> tag(String path) {
        return TagKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath("ultimatedoors", path));
    }

    /**
     * Gets the door which is at the position. For the big doors, any of their blocks gives the main one.
     */
    public static @Nullable BlockState find(BlockGetter level, BlockPos pos) {
        var state = level.getBlockState(pos);

        if (state.getBlock() instanceof MultiBlockPartBlock) {
            var controller = MultiBlockPartBlock.getControllerPos(level, pos);

            if (controller == null) return null;

            state = level.getBlockState(controller);
        }

        return isKnockable(state) ? state : null;
    }

    public static boolean isKnockable(BlockState state) {
        if (state.is(NOT_KNOCKABLE)) return false;
        if (state.is(KNOCKABLE) || state.is(BlockTags.DOORS) || state.is(BlockTags.TRAPDOORS) || state.is(BlockTags.FENCE_GATES)) return true;

        var block = state.getBlock();

        return block instanceof DoorBlock || block instanceof TrapDoorBlock || block instanceof FenceGateBlock
                || block instanceof TallDoorBlock || block instanceof ShortDoorBlock
                || block instanceof GarageDoor
                || block instanceof IDoorBlock
                || isDoorOfAnotherMod(state);
    }

    // A block which opens and which is called a door.
    private static boolean isDoorOfAnotherMod(BlockState state) {
        return state.hasProperty(BlockStateProperties.OPEN) && BuiltInRegistries.BLOCK.getKey(state.getBlock()).getPath().contains("door");
    }

    public static boolean isWooden(BlockState state) {
        return state.ignitedByLava() || state.is(BlockTags.MINEABLE_WITH_AXE);
    }
}
