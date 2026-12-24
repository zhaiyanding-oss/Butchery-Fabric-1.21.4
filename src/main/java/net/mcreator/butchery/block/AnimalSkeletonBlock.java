package net.mcreator.butchery.block;

import java.util.function.Function;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AnimalSkeletonBlock extends AnimalPartsBlock {
    public static final IntegerProperty HORSE_STAGE = IntegerProperty.create("blockstate", 0, 7);

    public AnimalSkeletonBlock(Properties properties, Function<BlockState, VoxelShape> shape) {
        super(properties, shape);
    }

    IntegerProperty stage() { return RAW_STAGE; }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(stage());
    }

    public static final class Horse extends AnimalSkeletonBlock {
        public Horse(Properties properties, Function<BlockState, VoxelShape> shape) { super(properties, shape); }
        @Override IntegerProperty stage() { return HORSE_STAGE; }
    }
}
