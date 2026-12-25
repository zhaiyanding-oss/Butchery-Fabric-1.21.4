package net.mcreator.butchery.init;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;

public final class ButcheryProgress {
    private ButcheryProgress() {}

    public static void award(Player player, String id) {
        if (!(player instanceof ServerPlayer serverPlayer) || serverPlayer.connection == null) return;
        var advancement = serverPlayer.server.getAdvancements().get(ResourceLocation.fromNamespaceAndPath("butchery", id));
        if (advancement == null) return;
        var tracker = serverPlayer.getAdvancements();
        for (String criterion : tracker.getOrStartProgress(advancement).getRemainingCriteria()) tracker.award(advancement, criterion);
    }
}
