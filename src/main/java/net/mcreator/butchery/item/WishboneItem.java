package net.mcreator.butchery.item;

import java.util.List;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

public final class WishboneItem extends Item {
    private final boolean enchanted;

    public WishboneItem(Properties properties) { this(properties, false); }

    public WishboneItem(Properties properties, boolean enchanted) {
        super(properties.stacksTo(16));
        this.enchanted = enchanted;
    }

    @Override public boolean isFoil(ItemStack stack) { return enchanted || super.isFoil(stack); }
    @Override public ItemUseAnimation getUseAnimation(ItemStack stack) { return ItemUseAnimation.BOW; }
    @Override public int getUseDuration(ItemStack stack, LivingEntity user) { return 4; }

    @Override public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (enchanted) return InteractionResult.PASS;
        user.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> lines, TooltipFlag flag) {
        if (enchanted) lines.add(Component.translatable("item.butchery.magic_wishbone.description_0"));
    }

    @Override public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity user) {
        if (!(level instanceof ServerLevel server) || !(user instanceof Player player)) return stack;
        stack.consume(1, player);
        give(player, new ItemStack(ButcheryModItems.BROKEN_WISHBONE));
        var sound = BuiltInRegistries.SOUND_EVENT.getValue(ResourceLocation.parse("butchery:wishbone_break"));
        if (sound != null) server.playSound(null, player.blockPosition(), sound, SoundSource.PLAYERS, 1, 1);

        return stack;
    }

    private static void give(Player player, ItemStack stack) {
        if (!player.getInventory().add(stack)) player.drop(stack, false);
    }

}

