package net.mcreator.butchery.block;

import net.mcreator.butchery.init.ButcheryAcid;
import net.mcreator.butchery.init.ButcheryEnderman;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public enum ButcheryHint {
    HANG("butchers_knife", "Hang it on a hook or rope."),
    BLEED("butchers_knife", "Use a cleaver to start draining."),
    CLEAVER("butchers_knife", "Use a cleaver to butcher."),
    BOSS("butchers_knife", "Use a netherite cleaver."),
    SKINNING("skinning_knife", "Use a skinning knife."),
    HAMMER("hammer", "Use a hammer to break down the head."),
    HACKSAW("hacksaw", "Use a hacksaw to dismantle."),
    TRAY(null, "Place the carcass on a metal tray."),
    HIDE("skin", "Hang a raw hide to cure it."),
    SALT("salt", "Apply salt to the hide."),
    SPONGE("sponge", "Wet the hide with a damp sponge or rag."),
    RAG("rag", "Wet the hide with a damp rag."),
    CURING(null, "Wait for the hide to cure."),
    LEATHER(null, "Use an empty hand to collect the leather.");

    private final ResourceLocation texture;
    private final String fallback;

    ButcheryHint(String icon, String fallback) {
        this.texture = icon == null ? null : ResourceLocation.fromNamespaceAndPath("butchery", "textures/screens/" + icon + "_overlay.png");
        this.fallback = fallback;
    }

    public ResourceLocation texture() { return texture; }

    public net.minecraft.network.chat.Component label() {
        return net.minecraft.network.chat.Component.translatableWithFallback(
            "hint.butchery." + name().toLowerCase(java.util.Locale.ROOT), fallback);
    }

    public static ButcheryHint forBlock(BlockState state, boolean holdingRag) {
        Block block = state.getBlock();
        if (block instanceof WorkshopFixtures.Rack) {
            return switch (state.getValue(WorkshopFixtures.SKIN_STAGE)) {
                case 0 -> HIDE;
                case 26 -> holdingRag ? RAG : SPONGE;
                case 27 -> CURING;
                case 30 -> LEATHER;
                default -> SALT;
            };
        }
        if (LivestockButchering.headBreakdownLoot(state) != null) return HAMMER;
        if (block instanceof FinalCarcassBlock carcass) return carcass.hint();
        if (state.is(ButcheryEnderman.RAW)) return HANG;
        if (state.is(ButcheryEnderman.HANGING)) return BLEED;
        if (state.is(ButcheryEnderman.HANGING_DRAINED)) return null;
        if (state.is(ButcheryEnderman.DRAINED) || state.is(ButcheryAcid.HORSE)
                || block instanceof FishCarcassBlock || block instanceof ArthropodCarcassBlock) return CLEAVER;
        if (block instanceof AnimalSkeletonBlock.Corpse corpse) {
            int stage = state.getValue(corpse.stage());
            return corpse.hasClothing() && (stage == 2 || stage == 6) ? SKINNING : CLEAVER;
        }
        return LivestockButchering.hint(state);
    }
}
