package net.mcreator.butchery.config;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Item;

public final class CarcassWeight {
    private static final TagKey<Item> LIGHT = TagKey.create(Registries.ITEM, ResourceLocation.parse("butchery:weighted_carcass_l"));
    private static final TagKey<Item> HEAVY = TagKey.create(Registries.ITEM, ResourceLocation.parse("butchery:weighted_carcass_ll"));

    private CarcassWeight() {}

    public static void initialize() {
        if (!ButcheryConfig.enabled("weighted_carcasses", true)) return;
        ServerTickEvents.START_SERVER_TICK.register(server -> server.getPlayerList().getPlayers().forEach(CarcassWeight::apply));
    }

    private static void apply(ServerPlayer player) {
        if (player.getAbilities().instabuild || player.isSpectator() || !player.isAlive()) return;
        var strength = player.getEffect(MobEffects.DAMAGE_BOOST);
        boolean light = false;
        var inventory = player.getInventory();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            var stack = inventory.getItem(slot);
            if (stack.is(HEAVY)) {
                if (strength == null || strength.getAmplifier() > 1) slow(player, 1);
                else if (strength.getAmplifier() == 0) slow(player, 0);
                return;
            }
            light |= stack.is(LIGHT);
        }
        if (light && strength == null) slow(player, 0);
    }

    private static void slow(ServerPlayer player, int amplifier) {
        player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 3, amplifier, false, false));
    }
}
