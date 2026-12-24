package net.mcreator.butchery.block;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.mcreator.butchery.block.entity.AcidCarcassBlockEntity;
import net.mcreator.butchery.block.entity.BleedingCarcassBlockEntity;
import net.mcreator.butchery.init.ButcheryAcid;
import net.mcreator.butchery.init.ButcheryFish;
import net.mcreator.butchery.init.ButcheryModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;

public final class AcidProcessing {
    private static final TagKey<Item> ACID = TagKey.create(Registries.ITEM, ResourceLocation.parse("c:acid_bottle"));
    private static final TagKey<Item> FORGE_ACID = TagKey.create(Registries.ITEM, ResourceLocation.parse("forge:acid_bottle"));
    private static final int DURATION = 220;
    private static final int INTERVAL = 20;

    private AcidProcessing() {}

    public static void initialize() {
        UseBlockCallback.EVENT.register((player, level, hand, hit) -> {
            if (player.isSpectator() || !level.mayInteract(player, hit.getBlockPos())) return InteractionResult.PASS;
            BlockPos pos = hit.getBlockPos();
            BlockState state = level.getBlockState(pos);
            ItemStack stack = player.getItemInHand(hand);
            if (Block.byItem(stack.getItem()) instanceof AnimalSkeletonBlock skeleton
                    && (state.is(ButcheryModBlocks.HOOK) || state.is(ButcheryModBlocks.ROPE))) {
                boolean rope = state.is(ButcheryModBlocks.ROPE);
                int ropeStage = rope ? state.getValue(RopeBlock.BLOCKSTATE) : 0;
                if (ropeStage == 3 || ropeStage == 7 || !level.isEmptyBlock(pos.below())
                        || !level.mayInteract(player, pos.below())) return InteractionResult.FAIL;
                if (level instanceof ServerLevel server && level.setBlockAndUpdate(pos.below(), skeleton.defaultBlockState()
                        .setValue(skeleton.stage(), 1).setValue(AnimalPartsBlock.FACING, state.getValue(HookBlock.FACING)))) {
                    stack.consume(1, player);
                    if (rope) level.setBlockAndUpdate(pos, state.setValue(RopeBlock.BLOCKSTATE, ropeStage + 1));
                    server.playSound(null, pos, SoundEvents.CHAIN_PLACE, SoundSource.BLOCKS);
                }
                return InteractionResult.SUCCESS;
            }
            if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
            if (state.is(ButcheryAcid.HORSE) && LivestockButchering.isCleaver(stack)) {
                if (level instanceof ServerLevel server) {
                    int stage = state.getValue(AnimalSkeletonBlock.HORSE_STAGE);
                    String loot = switch (stage) {
                        case 0, 1 -> "skeleton_horse_head_drop";
                        case 2, 5 -> "skeleton_horse_cut_1_drop";
                        case 3, 6 -> "skeleton_horse_cut_2_drop";
                        default -> "skeleton_horse_cut_3_drop";
                    };
                    if (stage == 4 || stage == 7) {
                        server.removeBlock(pos, false);
                        if (stage == 4) LivestockButchering.releaseRope(server, pos);
                    } else {
                        server.setBlockAndUpdate(pos, state.setValue(AnimalSkeletonBlock.HORSE_STAGE, stage == 0 ? 5 : stage + 1));
                    }
                    server.playSound(null, pos, SoundEvents.BONE_BLOCK_BREAK, SoundSource.BLOCKS);
                    stack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
                    LivestockButchering.drop(server, pos, loot);
                }
                return InteractionResult.SUCCESS;
            }
            Block skeleton = skeletonFor(state);
            if (skeleton == null || !(level.getBlockEntity(pos) instanceof AcidCarcassBlockEntity data)) return InteractionResult.PASS;
            if (data.acidFinishesAt() > 0) return InteractionResult.SUCCESS;
            if (!(stack.is(ACID) || stack.is(FORGE_ACID))) return InteractionResult.PASS;
            if (!canConvert(state, skeleton)) return InteractionResult.FAIL;
            if (level instanceof ServerLevel server) {
                if (data instanceof BleedingCarcassBlockEntity bleeding) bleeding.setBleedingTicks(0);
                data.setAcidFinishesAt(server.getGameTime() + DURATION);
                if (!player.isCreative()) {
                    player.setItemInHand(hand, ItemUtils.createFilledResult(stack, player, new ItemStack(Items.GLASS_BOTTLE)));
                }
                var hiss = BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("butchery:acid"));
                if (hiss != null) server.playSound(null, pos, hiss, SoundSource.NEUTRAL);
                server.playSound(null, pos, SoundEvents.BOTTLE_EMPTY, SoundSource.NEUTRAL);
                particles(server, pos);
                server.scheduleTick(pos, state.getBlock(), INTERVAL);
            }
            return InteractionResult.SUCCESS;
        });
        PlayerBlockBreakEvents.AFTER.register((level, player, pos, state, entity) -> {
            if (state.getBlock() instanceof AnimalSkeletonBlock && stage(state) >= 1
                    && (!state.is(ButcheryAcid.HORSE) || stage(state) <= 4)) LivestockButchering.releaseRope(level, pos);
            if (state.is(ButcheryAcid.HORSE) && stage(state) <= 1 && !player.isCreative()) {
                Block.popResource(level, pos, new ItemStack(ButcheryAcid.HORSE));
            }
        });
    }

    private static int stage(BlockState state) {
        return state.getValue((IntegerProperty) state.getBlock().getStateDefinition().getProperty("blockstate"));
    }

    private static Block skeletonFor(BlockState state) {
        return state.getBlock() instanceof FishCarcassBlock.Fillet ? ButcheryFish.SKELETON : ButcheryAcid.skeletonFor(state);
    }

    private static boolean canConvert(BlockState state, Block skeleton) {
        return stage(state) <= (skeleton == ButcheryFish.SKELETON ? 0 : 1);
    }

    public static boolean tick(BlockState state, ServerLevel level, BlockPos pos) {
        if (!(level.getBlockEntity(pos) instanceof AcidCarcassBlockEntity data) || data.acidFinishesAt() == 0) return false;
        Block skeleton = skeletonFor(state);
        if (skeleton == null || !canConvert(state, skeleton)) {
            data.setAcidFinishesAt(0);
            return true;
        }
        long remaining = data.acidFinishesAt() - level.getGameTime();
        if (remaining <= 0) {
            BlockState result = skeleton.defaultBlockState().setValue(AnimalPartsBlock.FACING, state.getValue(AnimalPartsBlock.FACING));
            if (skeleton instanceof AnimalSkeletonBlock animal) result = result.setValue(animal.stage(), stage(state));
            level.setBlockAndUpdate(pos, result);
        } else {
            particles(level, pos);
            level.scheduleTick(pos, state.getBlock(), (int) Math.min(remaining, INTERVAL));
        }
        return true;
    }

    private static void particles(ServerLevel level, BlockPos pos) {
        level.sendParticles(ParticleTypes.BUBBLE_POP, pos.getX() + 0.5, pos.getY() + 0.55, pos.getZ() + 0.5,
            20, 0.16, 0.24, 0.16, 0.1);
    }
}
