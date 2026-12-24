package net.mcreator.butchery.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public abstract class BleedingCarcassBlockEntity extends AcidCarcassBlockEntity {
    private int bleedingTicks;

    protected BleedingCarcassBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public int bleedingTicks() { return bleedingTicks; }

    public void setBleedingTicks(int ticks) {
        bleedingTicks = ticks;
        setChanged();
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        bleedingTicks = Math.clamp(tag.getInt("bleedingTicks"), 0, 900);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (bleedingTicks > 0) tag.putInt("bleedingTicks", bleedingTicks);
    }
}
