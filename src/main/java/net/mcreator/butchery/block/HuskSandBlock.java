package net.mcreator.butchery.block;

import net.mcreator.butchery.init.ButcheryUndead;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class HuskSandBlock extends Block {
    private static final IntegerProperty LAYERS = IntegerProperty.create("blockstate", 0, 14);

    public HuskSandBlock(Properties props) {
        super(props.sound(SoundType.SAND).strength(1, 10).noOcclusion().dynamicShape()
            .isRedstoneConductor((state, level, pos) -> false));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LAYERS);
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return box(0, 0, 0, 16, state.getValue(LAYERS) + 1, 16);
    }

    @Override public VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override public boolean propagatesSkylightDown(BlockState state) {
        return true;
    }

    @Override public int getLightBlock(BlockState state) {
        return 0;
    }

    static void deposit(ServerLevel level, BlockPos carcass) {
        for (int depth = 1; depth <= 16; depth++) {
            BlockPos pos = carcass.below(depth);
            BlockState state = level.getBlockState(pos);
            if (state.is(ButcheryUndead.SAND)) {
                int layers = state.getValue(LAYERS);
                level.setBlockAndUpdate(pos, layers == 14 ? Blocks.SAND.defaultBlockState()
                    : state.setValue(LAYERS, layers + 1));
                return;
            }
            if (!state.isAir()) return;
            BlockState support = level.getBlockState(pos.below());
            if (support.is(ButcheryUndead.SAND) || support.is(Blocks.SAND)) continue;
            if (support.isFaceSturdy(level, pos.below(), Direction.UP)) {
                level.setBlockAndUpdate(pos, ButcheryUndead.SAND.defaultBlockState());
                return;
            }
        }
    }
}
