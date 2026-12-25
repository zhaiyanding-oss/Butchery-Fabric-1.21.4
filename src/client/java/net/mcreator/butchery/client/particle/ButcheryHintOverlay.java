package net.mcreator.butchery.client.particle;

import net.fabricmc.fabric.api.client.rendering.v1.HudLayerRegistrationCallback;
import net.fabricmc.fabric.api.client.rendering.v1.IdentifiedLayer;
import net.minecraft.resources.ResourceLocation;
import net.mcreator.butchery.block.ButcheryHint;
import net.mcreator.butchery.config.ButcheryConfig;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

final class ButcheryHintOverlay {
    private ButcheryHintOverlay() {}

    static void initialize() {
        if (!ButcheryConfig.enabled("show_hints", true)) return;
        HudLayerRegistrationCallback.EVENT.register(layers -> layers.attachLayerAfter(IdentifiedLayer.CROSSHAIR,
            ResourceLocation.parse("butchery:hints"), (graphics, tick) -> {
            Minecraft client = Minecraft.getInstance();
            if (client.player == null || client.level == null || client.player.isSpectator()
                    || client.options.hideGui || client.screen != null
                    || !(client.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;
            var hint = ButcheryHint.forBlock(client.level.getBlockState(hit.getBlockPos()),
                client.player.getMainHandItem().is(ButcheryModItems.RAG) || client.player.getOffhandItem().is(ButcheryModItems.RAG));
            if (hint == null) return;
            int x = graphics.guiWidth() / 2;
            int y = graphics.guiHeight() / 2;
            if (hint.texture() != null) {
                int iconY = hint == ButcheryHint.RAG ? y - 238 : y - 269;
                graphics.blit(RenderType::guiTextured, hint.texture(), x - 480, iconY, 0, 0, 960, 540, 960, 540);
            }
            var label = hint.label();
            int labelY = y + (hint == ButcheryHint.RAG ? 43 : 26);
            int halfWidth = (client.font.width(label) + 1) / 2;
            graphics.fill(x - halfWidth - 4, labelY - 3, x + halfWidth + 4, labelY + client.font.lineHeight + 3, 0x90000000);
            graphics.drawCenteredString(client.font, label, x, labelY, 0xFFFFFFFF);
        }));
    }
}

