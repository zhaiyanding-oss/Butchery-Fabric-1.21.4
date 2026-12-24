package net.mcreator.butchery.menu;

import net.mcreator.butchery.block.entity.MeatgrinderBlockEntity;
import net.mcreator.butchery.init.ButcheryGrinder;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public final class MeatGrinderMenu extends AbstractContainerMenu {
    private static final int MACHINE_SLOTS = 6;
    private final Container machine;
    private final DataSlot progress;

    public MeatGrinderMenu(int id, Inventory inventory) {
        this(id, inventory, new SimpleContainer(7), DataSlot.standalone());
    }

    public MeatGrinderMenu(int id, Inventory inventory, MeatgrinderBlockEntity grinder) {
        this(id, inventory, grinder, new DataSlot() {
            @Override public int get() { return grinder.progress(); }
            @Override public void set(int value) {}
        });
    }

    private MeatGrinderMenu(int id, Inventory inventory, Container machine, DataSlot progress) {
        super(ButcheryGrinder.MENU, id);
        this.machine = machine;
        this.progress = addDataSlot(progress);
        addMachineSlot(0, 80, 20);
        addMachineSlot(1, 114, 20);
        addMachineSlot(2, 8, 65);
        addMachineSlot(3, 134, 20);
        addMachineSlot(4, 114, 48);
        addMachineSlot(5, 134, 48);
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 9; column++) {
                addSlot(new Slot(inventory, column + (row + 1) * 9, 8 + column * 18, 84 + row * 18));
            }
        }
        for (int column = 0; column < 9; column++) {
            addSlot(new Slot(inventory, column, 8 + column * 18, 142));
        }
    }

    private void addMachineSlot(int index, int x, int y) {
        addSlot(new Slot(machine, index, x, y) {
            @Override public boolean mayPlace(ItemStack stack) { return MeatgrinderBlockEntity.accepts(index, stack); }
        });
    }

    public int progress() { return progress.get(); }
    @Override public boolean stillValid(Player player) { return machine.stillValid(player); }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) return ItemStack.EMPTY;
        ItemStack stack = slot.getItem();
        ItemStack original = stack.copy();
        if (index < MACHINE_SLOTS) {
            if (!moveItemStackTo(stack, MACHINE_SLOTS, slots.size(), true)) return ItemStack.EMPTY;
        } else {
            int target = 0;
            for (int input = 1; input <= 3; input++) {
                if (MeatgrinderBlockEntity.accepts(input, stack)) {
                    target = input;
                    break;
                }
            }
            if (!moveItemStackTo(stack, target, target + 1, false)) return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) slot.setByPlayer(ItemStack.EMPTY);
        else slot.setChanged();
        slot.onTake(player, stack);
        return original;
    }
}
