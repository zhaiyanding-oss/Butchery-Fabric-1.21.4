package net.mcreator.butchery.block;

import java.util.function.Function;
import net.mcreator.butchery.init.ButcherySkeletons;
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
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class SkeletonDisplayBlock extends AnimalSkeletonBlock implements EntityBlock {
    public SkeletonDisplayBlock(Properties properties, Function<BlockState, VoxelShape> shape) {
        super(properties, shape);
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new Storage(pos, state);
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos,
            Player player, BlockHitResult hit) {
        if (level.getBlockEntity(pos) instanceof Storage storage) {
            if (!level.isClientSide()) player.openMenu(storage);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement,
            boolean moving) {
        if (!state.is(replacement.getBlock()) && !level.isClientSide()
                && level.getBlockEntity(pos) instanceof Storage storage) {
            Containers.dropContents(level, pos, storage);
            level.updateNeighbourForOutputSignal(pos, this);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    @Override protected boolean hasAnalogOutputSignal(BlockState state) { return true; }

    @Override protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(level.getBlockEntity(pos));
    }

    public static final class Storage extends RandomizableContainerBlockEntity {
        private NonNullList<ItemStack> stacks = NonNullList.withSize(9, ItemStack.EMPTY);

        public Storage(BlockPos pos, BlockState state) { super(ButcherySkeletons.STORAGE, pos, state); }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookups) {
            super.loadAdditional(tag, lookups);
            stacks = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
            if (!tryLoadLootTable(tag)) ContainerHelper.loadAllItems(tag, stacks, lookups);
        }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookups) {
            super.saveAdditional(tag, lookups);
            if (!trySaveLootTable(tag)) ContainerHelper.saveAllItems(tag, stacks, lookups);
        }

        @Override public int getContainerSize() { return stacks.size(); }
        @Override protected NonNullList<ItemStack> getItems() { return stacks; }
        @Override protected void setItems(NonNullList<ItemStack> items) { stacks = items; }
        @Override protected Component getDefaultName() { return getBlockState().getBlock().getName(); }
        @Override protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
            return new ChestMenu(MenuType.GENERIC_9x1, id, inventory, this, 1);
        }
    }
}
