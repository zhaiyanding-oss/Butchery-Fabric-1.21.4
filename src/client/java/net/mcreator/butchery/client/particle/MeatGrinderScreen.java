package net.mcreator.butchery.client.particle;

import net.mcreator.butchery.menu.MeatGrinderMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class MeatGrinderScreen extends AbstractContainerScreen<MeatGrinderMenu> {
    private static final ResourceLocation BASE = ResourceLocation.parse("butchery:textures/screens/meatgrindergui.png");
    private static final ResourceLocation OVERLAY = ResourceLocation.parse("butchery:textures/screens/meat_grinder_gui.png");

    public MeatGrinderScreen(MeatGrinderMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
        imageWidth = 176;
        imageHeight = 166;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(RenderType::guiTextured, BASE, leftPos, topPos, 0, 0, imageWidth, imageHeight, imageWidth, imageHeight);
        graphics.blit(RenderType::guiTextured, OVERLAY, leftPos, topPos, 0, 0, 256, 256, 256, 256);
        int frame = Math.min(9, menu.progress() / 15);
        ResourceLocation progress = ResourceLocation.parse("butchery:textures/screens/meat_grinder_" + frame + ".png");
        graphics.blit(RenderType::guiTextured, progress, leftPos + 67, topPos + 42, 0, 0, 37, 27, 37, 27);
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {}
}
