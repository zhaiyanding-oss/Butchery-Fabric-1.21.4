package net.mcreator.butchery.menu;

import net.mcreator.butchery.init.ButcheryTaxidermy;
import net.mcreator.butchery.init.ButcheryWildlife;
import net.mcreator.butchery.init.ButcheryWorkshop;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class TaxidermyMenu extends AbstractContainerMenu {
    private final Container inputs;
    private final Container preview = new SimpleContainer(1);
    private final boolean server;

    public TaxidermyMenu(int id, Inventory inventory) { this(id, inventory, new SimpleContainer(3)); }

    public TaxidermyMenu(int id, Inventory inventory, Container inputs) {
        super(ButcheryTaxidermy.MENU, id);
        this.inputs = inputs;
        this.server = !inventory.player.level().isClientSide();
        addSlot(new Slot(inputs, 0, 44, 25));
        addSlot(new Slot(inputs, 1, 80, 12));
        addSlot(new Slot(inputs, 2, 116, 25));
        addSlot(new Slot(preview, 0, 80, 56) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
            @Override public boolean mayPickup(Player player) {
                return !server || stillValid(player) && !getItem().isEmpty()
                    && ItemStack.matches(getItem(), result());
            }
            @Override public void onTake(Player player, ItemStack stack) {
                if (server) {
                    for (int index = 0; index < 3; index++) inputs.removeItem(index, 1);
                    preview.setItem(0, result());
                    net.mcreator.butchery.init.ButcheryProgress.award(player, "heads_up");
                }
                super.onTake(player, stack);
            }
        });
        addStandardInventorySlots(inventory, 8, 84);
        if (server) preview.setItem(0, result());
    }

    private ItemStack result() {
        if (!inputs.getItem(0).is(Items.WHEAT)) return ItemStack.EMPTY;
        var trimmed = ButcheryWorkshop.trimmedMount(inputs.getItem(1), inputs.getItem(2));
        if (!trimmed.isEmpty()) return trimmed;
        boolean large = ButcheryWildlife.needsLargeMount(inputs.getItem(1)) || ButcheryWorkshop.usesLargeBlank(inputs.getItem(1));
        var blank = large ? ButcheryTaxidermy.LARGE_BLANK : ButcheryTaxidermy.BLANK;
        if (ButcheryWildlife.needsSmallMount(inputs.getItem(1))) blank = ButcheryTaxidermy.SMALL_BLANK;
        return inputs.getItem(2).is(blank.asItem())
            ? ButcheryWildlife.mountFor(inputs.getItem(1)) : ItemStack.EMPTY;
    }

    @Override public void broadcastChanges() {
        if (server) preview.setItem(0, result());
        super.broadcastChanges();
    }

    @Override public boolean stillValid(Player player) { return inputs.stillValid(player); }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem() || !slot.mayPickup(player)) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack before = stack.copy();
        if (index < 4) {
            if (!moveItemStackTo(stack, 4, slots.size(), true)) return ItemStack.EMPTY;
        } else {
            boolean blank = stack.is(ButcheryTaxidermy.BLANK.asItem()) || stack.is(ButcheryTaxidermy.LARGE_BLANK.asItem())
                || stack.is(ButcheryTaxidermy.SMALL_BLANK.asItem()) || ButcheryWorkshop.isTrimmedBlank(stack);
            int target = stack.is(Items.WHEAT) ? 0 : blank ? 2 : 1;
            if (!moveItemStackTo(stack, target, target + 1, false)) return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return before;
    }
}
