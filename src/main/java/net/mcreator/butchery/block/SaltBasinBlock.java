package net.mcreator.butchery.block;

import java.util.function.Function;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.base.SingleVariantStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.init.ButcheryWorkshop;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class SaltBasinBlock extends WorkshopFixtures.StageBlock implements EntityBlock {
    private static final int INTERVAL = 2000;
    private static final long STEP = 166 * FluidConstants.BUCKET / 1000;
    private static final IntegerProperty STAGE = WorkshopFixtures.BASIN_STAGE;

    public SaltBasinBlock(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
    @Override protected IntegerProperty stage() { return STAGE; }
    @Override public BasinData newBlockEntity(BlockPos pos, BlockState state) { return new BasinData(pos, state); }

    @Override protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState previous, boolean moving) {
        if (!previous.is(this)) level.scheduleTick(pos, this, INTERVAL);
    }

    @Override protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!replacement.is(this) && level instanceof ServerLevel && level.getBlockEntity(pos) instanceof BasinData data) {
            Containers.dropContents(level, pos, data);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(Items.WATER_BUCKET)) return InteractionResult.PASS;
        if (!(level.getBlockEntity(pos) instanceof BasinData data) || data.tank.amount != 0) return InteractionResult.FAIL;
        if (level instanceof ServerLevel) {
            try (Transaction tx = Transaction.openOuter()) {
                if (data.tank.insert(FluidVariant.of(Fluids.WATER), FluidConstants.BUCKET, tx) != FluidConstants.BUCKET) {
                    return InteractionResult.FAIL;
                }
                tx.commit();
            }
            level.setBlockAndUpdate(pos, state.setValue(STAGE, 1));
            player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(Items.BUCKET)));
            level.playSound(null, pos, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1, 1);
        }
        return InteractionResult.SUCCESS;
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        level.scheduleTick(pos, this, INTERVAL);
        if (!(level.getBlockEntity(pos) instanceof BasinData data)) return;
        int stage = state.getValue(STAGE);
        long water = data.tank.amount;
        var salt = data.getItem(0);
        if (water == FluidConstants.BUCKET && stage != 1) {
            level.setBlockAndUpdate(pos, state.setValue(STAGE, 1));
            return;
        }
        if (water == 0) {
            int dryStage = salt.is(ButcheryModItems.SALT) ? 7 : 0;
            if (stage != dryStage) level.setBlockAndUpdate(pos, state.setValue(STAGE, dryStage));
            return;
        }
        if (stage < 1 || stage > 6 || !level.isDay() || !level.canSeeSkyFromBelowWater(pos) || level.isRaining()) return;
        if (!salt.isEmpty() && (!salt.is(ButcheryModItems.SALT) || salt.getCount() >= salt.getMaxStackSize())) return;
        try (Transaction tx = Transaction.openOuter()) {
            long drained = stage == 6 ? water : Math.min(water, STEP);
            if (data.tank.extract(FluidVariant.of(Fluids.WATER), drained, tx) != drained) return;
            tx.commit();
        }
        data.setItem(0, new ItemStack(ButcheryModItems.SALT, salt.getCount() + 1));
        level.setBlockAndUpdate(pos, state.setValue(STAGE, data.tank.amount == 0 ? 7 : stage + 1));
    }

    public static final class BasinData extends RandomizableContainerBlockEntity {
        private NonNullList<ItemStack> stacks = NonNullList.withSize(9, ItemStack.EMPTY);
        public final SingleVariantStorage<FluidVariant> tank = new SingleVariantStorage<>() {
            @Override protected FluidVariant getBlankVariant() { return FluidVariant.blank(); }
            @Override protected long getCapacity(FluidVariant variant) {
                return variant.isBlank() || variant.isOf(Fluids.WATER) ? FluidConstants.BUCKET : 0;
            }
            @Override protected void onFinalCommit() { setChanged(); }
        };

        public BasinData(BlockPos pos, BlockState state) { super(ButcheryWorkshop.BASIN_DATA, pos, state); }
        @Override public int getContainerSize() { return stacks.size(); }
        @Override protected NonNullList<ItemStack> getItems() { return stacks; }
        @Override protected void setItems(NonNullList<ItemStack> items) { stacks = items; }
        @Override protected Component getDefaultName() { return getBlockState().getBlock().getName(); }
        @Override protected AbstractContainerMenu createMenu(int id, Inventory inventory) { return null; }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookups) {
            super.loadAdditional(tag, lookups);
            stacks = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
            if (!tryLoadLootTable(tag)) ContainerHelper.loadAllItems(tag, stacks, lookups);
            tank.amount = Math.clamp(tag.getLong("water"), 0L, FluidConstants.BUCKET);
            tank.variant = tank.amount == 0 ? FluidVariant.blank() : FluidVariant.of(Fluids.WATER);
        }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookups) {
            super.saveAdditional(tag, lookups);
            if (!trySaveLootTable(tag)) ContainerHelper.saveAllItems(tag, stacks, lookups);
            tag.putLong("water", tank.amount);
        }
    }
}

