package net.mcreator.butchery.block;

import net.mcreator.butchery.init.ButcheryTaxidermy;
import net.mcreator.butchery.menu.TaxidermyMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.Shapes;

public final class TaxidermyTableBlock extends AnimalPartsBlock implements EntityBlock {
    public TaxidermyTableBlock(Properties properties) {
        super(properties, state -> Shapes.block());
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<net.minecraft.world.level.block.Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(RAW_STAGE);
    }

    private BlockPos otherHalf(BlockPos pos, BlockState state) {
        var direction = state.getValue(FACING).getClockWise();
        return pos.relative(state.getValue(RAW_STAGE) == 0 ? direction : direction.getOpposite());
    }

    private boolean isOtherHalf(BlockState first, BlockState second) {
        return second.is(this) && first.getValue(FACING) == second.getValue(FACING)
            && !first.getValue(RAW_STAGE).equals(second.getValue(RAW_STAGE));
    }

    @Override public void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean moving) {
        super.onPlace(state, level, pos, oldState, moving);
        if (level.isClientSide() || oldState.is(this) || state.getValue(RAW_STAGE) != 0) return;
        BlockPos extension = otherHalf(pos, state);
        if (level.isEmptyBlock(extension)) level.setBlockAndUpdate(extension, state.setValue(RAW_STAGE, 1));
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        BlockPos main = state.getValue(RAW_STAGE) == 0 ? pos : otherHalf(pos, state);
        if (state.getValue(RAW_STAGE) != 0 && !isOtherHalf(state, level.getBlockState(main))) return InteractionResult.PASS;
        if (!level.isClientSide() && level.getBlockEntity(main) instanceof TableData table) player.openMenu(table);
        return InteractionResult.SUCCESS;
    }

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
        if (!level.isClientSide() && !next.is(this)) {
            if (level.getBlockEntity(pos) instanceof TableData table) Containers.dropContents(level, pos, table);
            BlockPos extension = otherHalf(pos, state);
            if (isOtherHalf(state, level.getBlockState(extension))) level.removeBlock(extension, false);
        }
        super.onRemove(state, level, pos, next, moving);
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return state.getValue(RAW_STAGE) == 0 ? new TableData(pos, state) : null;
    }

    public static final class TableData extends RandomizableContainerBlockEntity {
        private NonNullList<ItemStack> inputs = NonNullList.withSize(3, ItemStack.EMPTY);

        public TableData(BlockPos pos, BlockState state) { super(ButcheryTaxidermy.ENTITY, pos, state); }
        @Override public int getContainerSize() { return 3; }
        @Override protected NonNullList<ItemStack> getItems() { return inputs; }
        @Override protected void setItems(NonNullList<ItemStack> stacks) { inputs = stacks; }
        @Override protected Component getDefaultName() { return Component.translatable("block.butchery.taxidermy_table"); }
        @Override protected AbstractContainerMenu createMenu(int id, Inventory inventory) { return new TaxidermyMenu(id, inventory, this); }
        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.loadAdditional(tag, lookup);
            inputs = NonNullList.withSize(3, ItemStack.EMPTY);
            if (!tryLoadLootTable(tag)) ContainerHelper.loadAllItems(tag, inputs, lookup);
        }
        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.saveAdditional(tag, lookup);
            if (!trySaveLootTable(tag)) ContainerHelper.saveAllItems(tag, inputs, lookup);
        }
    }
}
