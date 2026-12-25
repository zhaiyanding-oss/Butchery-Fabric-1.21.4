package net.mcreator.butchery.block.entity;

import net.mcreator.butchery.config.ButcheryConfig;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.ContainerHelper;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.core.NonNullList;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import net.mcreator.butchery.init.ButcheryModBlockEntities;

import org.jetbrains.annotations.Nullable;

import java.util.stream.IntStream;

public class BloodpuddleBlockEntity extends RandomizableContainerBlockEntity implements WorldlyContainer {
	private NonNullList<ItemStack> stacks = NonNullList.withSize(9, ItemStack.EMPTY);

	public BloodpuddleBlockEntity(BlockPos position, BlockState state) {
		super(ButcheryModBlockEntities.BLOOD_PUDDLE, position, state);
	}

	@Override
	public void loadAdditional(CompoundTag compound, HolderLookup.Provider lookupProvider) {
		super.loadAdditional(compound, lookupProvider);
		spreadStep = Math.clamp(compound.getInt("spreadStep"), 0, OFFSETS.length);
		nextSpread = compound.getLong("nextSpread");
		if (!this.tryLoadLootTable(compound))
			this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
		ContainerHelper.loadAllItems(compound, this.stacks, lookupProvider);
	}

	@Override
	public void saveAdditional(CompoundTag compound, HolderLookup.Provider lookupProvider) {
		super.saveAdditional(compound, lookupProvider);
		compound.putInt("spreadStep", spreadStep);
		compound.putLong("nextSpread", nextSpread);
		if (!this.trySaveLootTable(compound)) {
			ContainerHelper.saveAllItems(compound, this.stacks, lookupProvider);
		}
	}

	@Override
	public ClientboundBlockEntityDataPacket getUpdatePacket() {
		return ClientboundBlockEntityDataPacket.create(this);
	}

	@Override
	public CompoundTag getUpdateTag(HolderLookup.Provider lookupProvider) {
		return this.saveWithFullMetadata(lookupProvider);
	}

	@Override
	public int getContainerSize() {
		return stacks.size();
	}

	@Override
	public boolean isEmpty() {
		for (ItemStack itemstack : this.stacks)
			if (!itemstack.isEmpty())
				return false;
		return true;
	}

	@Override
	public Component getDefaultName() {
		return Component.literal("blood_puddle");
	}

	@Override
	public int getMaxStackSize() {
		return 64;
	}

	@Override
	public AbstractContainerMenu createMenu(int id, Inventory inventory) {
		return ChestMenu.threeRows(id, inventory);
	}

	@Override
	public Component getDisplayName() {
		return Component.literal("Blood");
	}

	@Override
	protected NonNullList<ItemStack> getItems() {
		return this.stacks;
	}

	@Override
	protected void setItems(NonNullList<ItemStack> stacks) {
		this.stacks = stacks;
	}

	@Override
	public boolean canPlaceItem(int index, ItemStack stack) {
		return true;
	}

	@Override
	public int[] getSlotsForFace(Direction side) {
		return IntStream.range(0, this.getContainerSize()).toArray();
	}

	@Override
	public boolean canPlaceItemThroughFace(int index, ItemStack itemstack, @Nullable Direction direction) {
		return this.canPlaceItem(index, itemstack);
	}

	@Override
	public boolean canTakeItemThroughFace(int index, ItemStack itemstack, Direction direction) {
		return true;
	}

    private static final int[][] OFFSETS = {
        {1,0},{-1,0},{0,-1},{0,1},{1,1},{-1,1},{1,-1},{-1,-1},
        {2,0},{-2,0},{0,-2},{0,2},{2,1},{-2,1},{1,-2},{-1,2},
        {-2,-1},{-1,-2},{2,-1},{-2,-2},{2,-2},{2,2},{-2,2},{1,2}
    };
    private int spreadStep;
    private long nextSpread;

    public void startSpreading(net.minecraft.server.level.ServerLevel level, BlockPos pos) {
        if (!ButcheryConfig.enabled("blood_spread", true)) return;
        nextSpread = level.getGameTime() + 4;
        setChanged();
        level.scheduleTick(pos, getBlockState().getBlock(), 4);
    }

    public void spread(net.minecraft.server.level.ServerLevel level, BlockPos pos, BlockState state) {
        if (!ButcheryConfig.enabled("blood_spread", true) || nextSpread == 0 || spreadStep >= OFFSETS.length) return;
        if (level.getGameTime() < nextSpread) {
            level.scheduleTick(pos, state.getBlock(), (int) (nextSpread - level.getGameTime()));
            return;
        }
        int[] offset = OFFSETS[spreadStep++];
        BlockPos neighbor = pos.offset(offset[0], 0, offset[1]);
        if (level.isEmptyBlock(neighbor)) {
            level.setBlockAndUpdate(neighbor, state.getBlock().defaultBlockState());
        }
        if (spreadStep < OFFSETS.length) {
            nextSpread = level.getGameTime() + 4;
            level.scheduleTick(pos, state.getBlock(), 4);
        } else {
            nextSpread = 0;
        }
        setChanged();
    }
}
