package net.mcreator.butchery.block.entity;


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


import org.jetbrains.annotations.Nullable;

import java.util.stream.IntStream;

public class BloodgrateBlockEntity extends RandomizableContainerBlockEntity implements WorldlyContainer {
	private NonNullList<ItemStack> stacks = NonNullList.withSize(9, ItemStack.EMPTY);

	public BloodgrateBlockEntity(BlockPos position, BlockState state) {
		super(net.mcreator.butchery.fluid.BloodSystem.GRATE_ENTITY, position, state);
	}

	@Override
	public void loadAdditional(CompoundTag compound, HolderLookup.Provider lookupProvider) {
		super.loadAdditional(compound, lookupProvider);
		if (!this.tryLoadLootTable(compound))
			this.stacks = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
		ContainerHelper.loadAllItems(compound, this.stacks, lookupProvider);
        tank.amount = Math.clamp(compound.getLong("bloodDroplets"), 0L, CAPACITY);
        tank.variant = tank.amount == 0 ? net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant.blank()
            : net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant.of(compound.getBoolean("infectedBlood")
                ? net.mcreator.butchery.fluid.BloodSystem.INFECTED_STILL : net.mcreator.butchery.fluid.BloodSystem.STILL);
	}

	@Override
	public void saveAdditional(CompoundTag compound, HolderLookup.Provider lookupProvider) {
		super.saveAdditional(compound, lookupProvider);
		if (!this.trySaveLootTable(compound)) {
			ContainerHelper.saveAllItems(compound, this.stacks, lookupProvider);
		}
		compound.putLong("bloodDroplets", tank.amount);
    compound.putBoolean("infectedBlood", tank.variant.isOf(net.mcreator.butchery.fluid.BloodSystem.INFECTED_STILL));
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
		return Component.literal("blood_grate");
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
		return Component.literal("Blood Grate");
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

    private static final long CAPACITY = 16000 * net.mcreator.butchery.fluid.BloodSystem.DROPLETS_PER_MILLIBUCKET;
    private final net.fabricmc.fabric.api.transfer.v1.storage.base.SingleVariantStorage<net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant> tank =
        new net.fabricmc.fabric.api.transfer.v1.storage.base.SingleVariantStorage<>() {
            @Override protected net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant getBlankVariant() {
                return net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant.blank();
            }
            @Override protected long getCapacity(net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant variant) {
                return variant.isBlank() || variant.isOf(net.mcreator.butchery.fluid.BloodSystem.STILL)
                    || variant.isOf(net.mcreator.butchery.fluid.BloodSystem.INFECTED_STILL) ? CAPACITY : 0;
            }
            @Override protected void onFinalCommit() {
                setChanged();
                if (level != null) level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
            }
        };

    public net.fabricmc.fabric.api.transfer.v1.storage.Storage<net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant> tank() {
        return tank;
    }

    public net.minecraft.world.InteractionResult transferToContainer(ItemStack input,
            net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand) {
        boolean bottle = input.is(net.minecraft.world.item.Items.GLASS_BOTTLE);
        if (!bottle && !input.is(net.minecraft.world.item.Items.BUCKET)) {
            return net.minecraft.world.InteractionResult.PASS;
        }
        long amount = (bottle ? 333 : 1000) * net.mcreator.butchery.fluid.BloodSystem.DROPLETS_PER_MILLIBUCKET;
        if (tank.amount < amount || level == null) return net.minecraft.world.InteractionResult.PASS;
        if (!level.isClientSide()) {
            boolean infected = tank.variant.isOf(net.mcreator.butchery.fluid.BloodSystem.INFECTED_STILL);
            try (var transaction = net.fabricmc.fabric.api.transfer.v1.transaction.Transaction.openOuter()) {
                if (tank.extract(tank.variant, amount, transaction) != amount) {
                    return net.minecraft.world.InteractionResult.PASS;
                }
                transaction.commit();
            }
            var output = new ItemStack(bottle
                ? infected ? net.mcreator.butchery.init.ButcheryModItems.BOTTLE_OF_INFECTED_BLOOD : net.mcreator.butchery.init.ButcheryModItems.BOTTLE_OF_BLOOD
                : infected ? net.mcreator.butchery.fluid.BloodSystem.INFECTED_BUCKET : net.mcreator.butchery.fluid.BloodSystem.BUCKET);
            player.setItemInHand(hand, net.minecraft.world.item.ItemUtils.createFilledResult(input, player, output));
            level.playSound(null, worldPosition, bottle ? net.minecraft.sounds.SoundEvents.BOTTLE_FILL
                : net.minecraft.sounds.SoundEvents.BUCKET_FILL, net.minecraft.sounds.SoundSource.NEUTRAL, 1, 1);
        }
        return net.minecraft.world.InteractionResult.SUCCESS;
    }
}
