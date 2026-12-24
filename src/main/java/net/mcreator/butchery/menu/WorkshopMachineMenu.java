package net.mcreator.butchery.menu;

import net.mcreator.butchery.block.WorkshopMachineBlock.MachineData;
import net.mcreator.butchery.init.ButcheryWorkshopMachines;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class WorkshopMachineMenu extends AbstractContainerMenu {
    private final Container machine;
    private final int machineSlots;
    private final DataSlot progress;

    public WorkshopMachineMenu(int id, Inventory inventory, boolean freezer) {
        this(id, inventory, new SimpleContainer(freezer ? 27 : 2), DataSlot.standalone(), freezer);
    }

    public WorkshopMachineMenu(int id, Inventory inventory, MachineData machine, boolean freezer) {
        this(id, inventory, machine, new DataSlot() {
            @Override public int get() { return machine.progress(); }
            @Override public void set(int value) {}
        }, freezer);
    }

    private WorkshopMachineMenu(int id, Inventory inventory, Container machine, DataSlot progress, boolean freezer) {
        super(freezer ? ButcheryWorkshopMachines.FREEZER_MENU : ButcheryWorkshopMachines.MORTAR_MENU, id);
        this.machine = machine;
        machineSlots = freezer ? 27 : 2;
        this.progress = addDataSlot(progress);
        if (freezer) {
            for (int index = 0; index < machineSlots; index++) {
                addSlot(new Slot(machine, index, 7 + index % 9 * 18, 17 + index / 9 * 18));
            }
        } else {
            addSlot(new Slot(machine, 0, 44, 38));
            addSlot(new Slot(machine, 1, 116, 38) {
                @Override public boolean mayPlace(ItemStack stack) { return false; }
            });
        }
        addStandardInventorySlots(inventory, 8, 84);
        machine.startOpen(inventory.player);
    }

    public int progress() { return progress.get(); }
    public boolean freezer() { return machineSlots == 27; }

    @Override public boolean stillValid(Player player) { return machine.stillValid(player); }

    @Override public void removed(Player player) {
        super.removed(player);
        machine.stopOpen(player);
    }

    @Override public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        boolean moved = index < machineSlots
            ? moveItemStackTo(stack, machineSlots, slots.size(), true)
            : moveItemStackTo(stack, 0, freezer() ? machineSlots : 1, false);
        if (!moved) return ItemStack.EMPTY;
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
}
