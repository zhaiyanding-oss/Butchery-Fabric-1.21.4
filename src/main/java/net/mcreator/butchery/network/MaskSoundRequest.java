package net.mcreator.butchery.network;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public enum MaskSoundRequest implements CustomPacketPayload {
    INSTANCE;

    private static final Type<MaskSoundRequest> TYPE =
        new Type<>(ResourceLocation.fromNamespaceAndPath("butchery", "mask_sound"));

    @Override
    public Type<MaskSoundRequest> type() {
        return TYPE;
    }

    public static void initialize() {
        PayloadTypeRegistry.playC2S().register(TYPE, StreamCodec.<RegistryFriendlyByteBuf, MaskSoundRequest>unit(INSTANCE));
        ServerPlayNetworking.registerGlobalReceiver(TYPE, (request, context) -> {
            var player = context.player();
            var mask = player.getItemBySlot(EquipmentSlot.HEAD);
            var sound = soundFor(mask);
            if (sound == null || player.getCooldowns().isOnCooldown(mask)) return;
            player.getCooldowns().addCooldown(mask, 5);
            player.serverLevel().playSound(null, player.getX(), player.getY(), player.getZ(),
                sound, SoundSource.NEUTRAL, 1, 1);
        });
    }

    public static SoundEvent soundFor(ItemStack mask) {
        if (mask.is(ButcheryModItems.EVOKER_ROBES_HELMET)) return SoundEvents.EVOKER_CELEBRATE;
        if (mask.is(ButcheryModItems.PILLAGER_ARMOR_HELMET)) return SoundEvents.PILLAGER_AMBIENT;
        if (mask.is(ButcheryModItems.VINDICATORARMOR_HELMET)) return SoundEvents.VINDICATOR_AMBIENT;
        return null;
    }
}
