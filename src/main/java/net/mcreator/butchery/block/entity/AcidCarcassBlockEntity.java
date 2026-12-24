package net.mcreator.butchery.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public abstract class AcidCarcassBlockEntity extends RandomizableContainerBlockEntity {
    private long acidFinishesAt;

    protected AcidCarcassBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public long acidFinishesAt() { return acidFinishesAt; }
    public void setAcidFinishesAt(long tick) {
        acidFinishesAt = tick;
        setChanged();
    }

    @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.loadAdditional(tag, lookup);
        acidFinishesAt = tag.getLong("acidFinishesAt");
    }

    @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.saveAdditional(tag, lookup);
        if (acidFinishesAt > 0) tag.putLong("acidFinishesAt", acidFinishesAt);
    }
}
