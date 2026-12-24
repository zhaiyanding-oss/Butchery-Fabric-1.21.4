package net.mcreator.butchery.client.particle;

import net.mcreator.butchery.menu.WorkshopMachineMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public final class WorkshopMachineScreen extends AbstractContainerScreen<WorkshopMachineMenu> {
    public WorkshopMachineScreen(WorkshopMachineMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        renderTooltip(graphics, mouseX, mouseY);
    }

    @Override protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        if (menu.freezer()) {
            draw(graphics, "freezerinventory", 0, 0, 176, 166);
            return;
        }
        draw(graphics, "pestleandmotargui", 0, 0, 176, 166);
        draw(graphics, "pestleandmotarguibg", 0, 0, 176, 166);
        int frame = Math.min(8, menu.progress() * 9 / 150);
        draw(graphics, "progressbardisplay" + frame, 73, 60, 32, 19);
        int pestle = 3 - Math.abs(2 - frame % 4);
        draw(graphics, "pestle_gui_" + pestle, 65, 25, 42, 38);
    }

    @Override protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        if (menu.freezer()) super.renderLabels(graphics, mouseX, mouseY);
    }

    private void draw(GuiGraphics graphics, String texture, int x, int y, int width, int height) {
        graphics.blit(RenderType::guiTextured, ResourceLocation.parse("butchery:textures/screens/" + texture + ".png"),
            leftPos + x, topPos + y, 0, 0, width, height, width, height);
    }
}
