package net.mcreator.butchery.client.particle;

import net.mcreator.butchery.menu.TaxidermyMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class TaxidermyScreen extends AbstractContainerScreen<TaxidermyMenu> {
    private static final ResourceLocation BACKGROUND = ResourceLocation.parse("butchery:textures/screens/taxidermystationgui.png");
    private static final ResourceLocation OVERLAY = ResourceLocation.parse("butchery:textures/screens/taxidermy_gui.png");

    public TaxidermyScreen(TaxidermyMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(RenderType::guiTextured, BACKGROUND, leftPos, topPos, 0, 0, 176, 166, 176, 166);
        graphics.blit(RenderType::guiTextured, OVERLAY, leftPos, topPos, 0, 0, 256, 256, 256, 256);
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {}
}
