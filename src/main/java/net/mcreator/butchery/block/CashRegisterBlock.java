package net.mcreator.butchery.block;

import java.util.function.Function;
import net.mcreator.butchery.init.ButcheryWorkshop;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class CashRegisterBlock extends AnimalPartsBlock implements EntityBlock {
    public CashRegisterBlock(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
    @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.INVISIBLE; }
    @Override public RegisterData newBlockEntity(BlockPos pos, BlockState state) { return new RegisterData(pos, state); }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        return operate(level, pos, player.getMainHandItem(), player);
    }

    @Override protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
            Player player, InteractionHand hand, BlockHitResult hit) {
        return hand == InteractionHand.MAIN_HAND ? operate(level, pos, stack, player) : InteractionResult.PASS;
    }

    private InteractionResult operate(Level level, BlockPos pos, ItemStack stack, Player player) {
        if (!(level.getBlockEntity(pos) instanceof RegisterData data)) return InteractionResult.PASS;
        if (level instanceof ServerLevel server) {
            data.open = !data.open;
            data.setChanged();
            level.sendBlockUpdated(pos, data.getBlockState(), data.getBlockState(), Block.UPDATE_CLIENTS);
            play(level, pos, data.open ? "drawer_open" : "drawer_close", data.open ? 0.4F : 0.6F);
            if (data.open) {
                play(level, pos, "cha_ching", 0.8F);
                if (stack.is(ButcheryWorkshop.COIN)) {
                    stack.consume(1, player);
                    var params = new LootParams.Builder(server).withParameter(LootContextParams.ORIGIN, Vec3.atCenterOf(pos))
                        .withOptionalParameter(LootContextParams.THIS_ENTITY, player).create(LootContextParamSets.CHEST);
                    var table = server.getServer().reloadableRegistries().getLootTable(ButcheryWorkshop.coinLoot());
                    for (ItemStack reward : table.getRandomItems(params)) Block.popResource(level, pos, reward);
                }
            }
        }
        return InteractionResult.SUCCESS;
    }

    private static void play(Level level, BlockPos pos, String name, float volume) {
        level.playSound(null, pos, BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("butchery:" + name)),
            SoundSource.NEUTRAL, volume, 1);
    }

    public static final class RegisterData extends BlockEntity {
        public final AnimationState closing = new AnimationState();
        public final AnimationState opening = new AnimationState();
        private boolean open;

        public RegisterData(BlockPos pos, BlockState state) { super(ButcheryWorkshop.REGISTER_DATA, pos, state); }
        public boolean isOpen() { return open; }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookups) {
            super.loadAdditional(tag, lookups);
            open = tag.getBoolean("registerOpen");
        }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookups) {
            super.saveAdditional(tag, lookups);
            tag.putBoolean("registerOpen", open);
        }

        @Override public CompoundTag getUpdateTag(HolderLookup.Provider lookups) { return saveWithoutMetadata(lookups); }
        @Override public ClientboundBlockEntityDataPacket getUpdatePacket() { return ClientboundBlockEntityDataPacket.create(this); }
    }
}

