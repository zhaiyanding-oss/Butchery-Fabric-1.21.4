package net.mcreator.butchery.block;

import java.util.function.Function;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class WitchHeadMountBlock extends AnimalPartsBlock {
    public WitchHeadMountBlock(Properties properties, Function<BlockState, VoxelShape> shape) {
        super(properties, shape);
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(RAW_STAGE);
    }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(ButcheryModItems.WITCHES_CLOTHES_HELMET)) {
            return super.useItemOn(stack, state, level, pos, player, hand, hit);
        }
        if (state.getValue(RAW_STAGE) != 0) return InteractionResult.FAIL;
        if (!level.isClientSide() && level.setBlockAndUpdate(pos, state.setValue(RAW_STAGE, 1))) {
            stack.consume(1, player);
        }
        return InteractionResult.SUCCESS;
    }
}
