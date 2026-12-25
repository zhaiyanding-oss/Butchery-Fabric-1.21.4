package net.mcreator.butchery.block;

import net.mcreator.butchery.config.ButcheryConfig;
import java.util.function.Function;
import net.mcreator.butchery.ButcheryFabric;
import net.mcreator.butchery.fluid.BloodSystem;
import net.mcreator.butchery.init.ButcheryEnderman;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class EndermanCarcassBlock {
    private static final int BLEED_TIME = 900;
    private static final int DRIP_INTERVAL = 45;
    private static final String[] EXTRA_ORGANS = {"end_organs_drop_2", "end_organs_drop_3", "end_organs_drop_4"};

    private EndermanCarcassBlock() {}

    public static class Hanging extends AnimalPartsBlock implements EntityBlock {
        public Hanging(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }

        @Override public CarcassData newBlockEntity(BlockPos pos, BlockState state) {
            return new CarcassData(ButcheryEnderman.HANGING_DATA, pos, state);
        }
    }

    public static final class HangingRaw extends Hanging {
        public HangingRaw(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }

        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            if (!(level.getBlockEntity(pos) instanceof CarcassData data) || data.bleedingTicks() <= 0) return;
            int remaining = Math.max(0, data.bleedingTicks() - DRIP_INTERVAL);
            data.setBleedingTicks(remaining);
            if (remaining == 0) {
                level.setBlockAndUpdate(pos, ButcheryEnderman.HANGING_DRAINED.defaultBlockState()
                    .setValue(FACING, state.getValue(FACING)));
                return;
            }
            BloodSystem.collect(level, pos, 16, false);
            drip(level, pos);
            level.scheduleTick(pos, this, DRIP_INTERVAL);
        }
    }

    public static final class Drained extends AnimalPartsBlock {
        static final IntegerProperty STAGE = IntegerProperty.create("blockstate", 0, 5);
        public Drained(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(STAGE);
        }
    }

    static BlockState hanging(ItemStack item, Direction facing) {
        Block form = item.is(ButcheryEnderman.RAW.asItem()) ? ButcheryEnderman.HANGING
            : item.is(ButcheryEnderman.DRAINED.asItem()) ? ButcheryEnderman.HANGING_DRAINED : null;
        return form == null ? null : form.defaultBlockState().setValue(AnimalPartsBlock.FACING, facing);
    }

    static InteractionResult interact(Level level, BlockPos pos, BlockState state, Player player, ItemStack item) {
        if (!LivestockButchering.isCleaver(item)) return InteractionResult.PASS;
        if (state.is(ButcheryEnderman.HANGING)) {
            if (level instanceof ServerLevel server && server.getBlockEntity(pos) instanceof AnimalPartsBlock.CarcassData data
                    && server.mayInteract(player, pos) && data.bleedingTicks() == 0) {
                boolean instant = ButcheryConfig.enabled("instant_bleed", false);
                if (instant) {
                    if (!server.setBlockAndUpdate(pos, ButcheryEnderman.HANGING_DRAINED.defaultBlockState()
                            .setValue(AnimalPartsBlock.FACING, state.getValue(AnimalPartsBlock.FACING)))) return InteractionResult.FAIL;
                } else {
                    data.setBleedingTicks(BLEED_TIME);
                    server.scheduleTick(pos, state.getBlock(), DRIP_INTERVAL);
                }
                BloodSystem.collect(server, pos, 16, false, instant ? 1000 : 50);
                BloodSystem.placePuddle(server, pos);
                drip(server, pos);
                server.playSound(null, pos, SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.NEUTRAL, 1, 1);
            }
            return InteractionResult.SUCCESS;
        }
        if (!state.is(ButcheryEnderman.DRAINED)) return InteractionResult.PASS;
        if (level instanceof ServerLevel server) {
            int stage = state.getValue(Drained.STAGE);
            if (stage == 5) {
                if (!level.removeBlock(pos, false)) return InteractionResult.FAIL;
            } else if (!level.setBlockAndUpdate(pos, state.setValue(Drained.STAGE, stage + 1))) {
                return InteractionResult.FAIL;
            }
            int looting = stage == 0 ? 0 : LivestockButchering.enchantmentLevel(server, item, Enchantments.LOOTING);
            item.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            server.levelEvent(2001, pos, Block.getId(state));
            LivestockButchering.dropCutLoot(server, pos,
                stage == 0 ? "enderman_head_drop" : "enderman_cut_" + stage + "_drop", looting);
            if (stage == 3) LivestockButchering.dropCutLoot(server, pos, "end_organs_drop_1", looting);
            if (stage == 4) {
                for (String organ : EXTRA_ORGANS) LivestockButchering.dropCutLoot(server, pos, organ, looting);
            }
        }
        return InteractionResult.SUCCESS;
    }

    static void broken(Level level, BlockPos pos, BlockState state, Player player) {
        if (state.is(ButcheryEnderman.HANGING) || state.is(ButcheryEnderman.HANGING_DRAINED)) {
            LivestockButchering.releaseRope(level, pos);
        } else if (state.is(ButcheryEnderman.DRAINED) && !player.isCreative()) {
            ItemStack drop = state.getValue(Drained.STAGE) == 0 ? new ItemStack(ButcheryEnderman.DRAINED)
                : new ItemStack(ButcheryModItems.RAW_ENDERMAN_STEAK);
            Block.popResource(level, pos, drop);
        }
    }

    private static void drip(ServerLevel level, BlockPos pos) {
        level.sendParticles(ButcheryFabric.BLOOD_PARTICLE, pos.getX() + 0.5,
            pos.getY() - 0.6, pos.getZ() + 0.5, 3, 0.12, 0.1, 0.12, 0.1);
    }
}

