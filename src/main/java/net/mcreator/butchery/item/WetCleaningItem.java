package net.mcreator.butchery.item;

import java.util.List;
import net.mcreator.butchery.init.ButcheryModBlocks;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomModelData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.phys.HitResult;

public final class WetCleaningItem extends Item {
    private final int capacity;

    public WetCleaningItem(Properties properties, int capacity) {
        super(properties);
        this.capacity = capacity;
    }

    @Override public InteractionResult use(Level level, Player player, InteractionHand hand) {
        var hit = getPlayerPOVHitResult(level, player, ClipContext.Fluid.SOURCE_ONLY);
        if (hit.getType() != HitResult.Type.BLOCK || !level.getFluidState(hit.getBlockPos()).is(FluidTags.WATER)) {
            return InteractionResult.PASS;
        }
        return refill(level, player, hand, player.getItemInHand(hand), hit.getBlockPos(), false);
    }

    @Override public InteractionResult useOn(UseOnContext context) {
        var level = context.getLevel();
        var pos = context.getClickedPos();
        var state = level.getBlockState(pos);
        var player = context.getPlayer();
        if (player == null || !level.mayInteract(player, pos)) return InteractionResult.PASS;
        if (state.is(Blocks.WATER_CAULDRON)) return refill(level, player, context.getHand(), context.getItemInHand(), pos, true);
        if (!state.is(ButcheryModBlocks.BLOOD_PUDDLE) || !wet(context.getItemInHand())) return InteractionResult.PASS;
        if (!level.isClientSide() && level.removeBlock(pos, false)) {
            spend(context.getItemInHand(), player);
            level.playSound(null, pos, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 0.3F, 1);
        }
        return InteractionResult.SUCCESS;
    }

    private InteractionResult refill(Level level, Player player, InteractionHand hand, ItemStack stack,
            net.minecraft.core.BlockPos pos, boolean cauldron) {
        if (!level.mayInteract(player, pos) || wetness(stack) >= capacity) return InteractionResult.PASS;
        if (!level.isClientSide()) {
            if (stack.getCount() == 1) {
                setWetness(stack, capacity);
            } else {
                ItemStack wet = stack.split(1);
                setWetness(wet, capacity);
                player.setItemInHand(hand, wet);
                if (!player.getInventory().add(stack)) player.drop(stack, false);
            }
            if (cauldron && !player.getAbilities().instabuild) LayeredCauldronBlock.lowerFillLevel(level.getBlockState(pos), level, pos);
            level.playSound(null, pos, SoundEvents.FISHING_BOBBER_SPLASH, SoundSource.BLOCKS, 0.3F, 1);
        }
        return InteractionResult.SUCCESS;
    }

    private static int wetness(ItemStack stack) {
        var data = stack.getOrDefault(DataComponents.CUSTOM_MODEL_DATA, CustomModelData.EMPTY);
        Float value = data.getFloat(0);
        return value == null ? 0 : Math.max(0, value.intValue());
    }

    public static boolean wet(ItemStack stack) {
        return stack.getItem() instanceof WetCleaningItem && wetness(stack) > 0;
    }

    public static void spend(ItemStack stack, Player player) {
        if (!player.getAbilities().instabuild) setWetness(stack, wetness(stack) - 1);
    }

    private static void setWetness(ItemStack stack, int amount) {
        if (amount <= 0) {
            stack.remove(DataComponents.CUSTOM_MODEL_DATA);
            stack.set(DataComponents.MAX_STACK_SIZE, stack.getItem().components().getOrDefault(DataComponents.MAX_STACK_SIZE, 1));
        } else {
            stack.set(DataComponents.CUSTOM_MODEL_DATA, new CustomModelData(List.of((float) amount), List.of(), List.of(), List.of()));
            stack.set(DataComponents.MAX_STACK_SIZE, 1);
        }
    }
}

