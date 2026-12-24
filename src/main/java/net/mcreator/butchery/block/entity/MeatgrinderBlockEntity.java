package net.mcreator.butchery.block.entity;

import net.mcreator.butchery.block.MeatgrinderBlock;
import net.mcreator.butchery.compat.FarmersDelightCompat;
import net.mcreator.butchery.init.ButcheryGrinder;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.menu.MeatGrinderMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.TagKey;
import net.minecraft.world.WorldlyContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class MeatgrinderBlockEntity extends RandomizableContainerBlockEntity implements WorldlyContainer {
    public static final int GRIND_TIME = 150;
    private NonNullList<ItemStack> stacks = NonNullList.withSize(7, ItemStack.EMPTY);
    private int progress;
    private String currentRecipe = "";

    private enum Recipe {
        SCRAPS(ButcheryModItems.MEAT_SCRAPS),
        SAUSAGE(ButcheryModItems.RAW_SAUSAGE),
        BLOOD_SAUSAGE(ButcheryModItems.RAW_BLOOD_SAUSAGE),
        LAMB(ButcheryModItems.RAW_LAMB_MINCE),
        BEEF(ButcheryModItems.RAW_BEEF_MINCE);

        final Item output;
        Recipe(Item output) { this.output = output; }

        Item result() {
            return this == BEEF ? FarmersDelightCompat.mincedBeef(output) : output;
        }
    }

    public MeatgrinderBlockEntity(BlockPos pos, BlockState state) {
        super(ButcheryGrinder.ENTITY, pos, state);
    }

    private Recipe recipe() {
        ItemStack input = getItem(0);
        if (input.isEmpty()) return null;
        if (input.is(itemTag("butchery:scrappable")) || input.getItem() instanceof BlockItem block
                && block.getBlock().defaultBlockState().is(TagKey.create(Registries.BLOCK,
                    ResourceLocation.parse("butchery:scrappable")))) {
            return Recipe.SCRAPS;
        }
        if (inCommonTag(input, "raw_pork") && getItem(2).is(ButcheryModItems.SAUSAGE_ATTACHMENT)
                && getItem(1).is(ButcheryModItems.INTESTINES)) {
            if (getItem(3).isEmpty()) return Recipe.SAUSAGE;
            if (getItem(3).is(ButcheryModItems.BOTTLE_OF_BLOOD) || inCommonTag(getItem(3), "blood_bottle")) {
                return Recipe.BLOOD_SAUSAGE;
            }
        }
        if (inCommonTag(input, "raw_mutton")) return Recipe.LAMB;
        if (inCommonTag(input, "raw_beef")) return Recipe.BEEF;
        return null;
    }

    public void tick(ServerLevel level) {
        boolean hasMeat = !getItem(0).isEmpty();
        boolean hasIntestines = getItem(1).is(ButcheryModItems.INTESTINES);
        int model = hasMeat ? 1 : 0;
        if (getItem(2).is(ButcheryModItems.SAUSAGE_ATTACHMENT)) {
            model = 2 + (hasMeat ? 1 : 0) + (hasIntestines ? 2 : 0);
        }
        BlockState state = getBlockState();
        if (state.getValue(MeatgrinderBlock.BLOCKSTATE) != model) {
            level.setBlock(getBlockPos(), state.setValue(MeatgrinderBlock.BLOCKSTATE, model), Block.UPDATE_CLIENTS);
        }
        Recipe recipe = recipe();
        Item output = recipe == null ? Items.AIR : recipe.result();
        boolean wholeCarcass = recipe == Recipe.SCRAPS && getItem(0).getItem() instanceof BlockItem block
            && (block.getBlock().defaultBlockState().is(TagKey.create(Registries.BLOCK, ResourceLocation.parse("butchery:carcass")))
                || block.getBlock().defaultBlockState().is(TagKey.create(Registries.BLOCK, ResourceLocation.parse("butchery:drained_carcass"))));
        if (recipe == null || !canFit(4, output, wholeCarcass ? 7 : 1)
                || recipe == Recipe.BLOOD_SAUSAGE && !canFit(5, Items.GLASS_BOTTLE, 1)) {
            if (progress != 0 || !currentRecipe.isEmpty()) {
                progress = 0;
                currentRecipe = "";
                setChanged();
            }
            return;
        }
        if (!recipe.name().equals(currentRecipe)) {
            currentRecipe = recipe.name();
            progress = 0;
        }
        if (++progress >= GRIND_TIME) {
            removeItem(0, 1);
            if (recipe == Recipe.SAUSAGE || recipe == Recipe.BLOOD_SAUSAGE) removeItem(1, 1);
            if (recipe == Recipe.BLOOD_SAUSAGE) {
                removeItem(3, 1);
                addOutput(5, Items.GLASS_BOTTLE, 1);
            }
            addOutput(4, output, wholeCarcass ? 3 + level.random.nextInt(5) : 1);
            progress = 0;
        }
        setChanged();
    }

    private boolean canFit(int slot, Item item, int count) {
        ItemStack stack = getItem(slot);
        return stack.isEmpty() || stack.is(item) && stack.getCount() + count <= stack.getMaxStackSize();
    }

    private void addOutput(int slot, Item item, int count) {
        setItem(slot, new ItemStack(item, getItem(slot).getCount() + count));
    }

    private static boolean inCommonTag(ItemStack stack, String path) {
        return stack.is(itemTag("c:" + path)) || stack.is(itemTag("forge:" + path));
    }

    private static TagKey<Item> itemTag(String id) {
        return TagKey.create(Registries.ITEM, ResourceLocation.parse(id));
    }

    public static boolean accepts(int slot, ItemStack stack) {
        return switch (slot) {
            case 0 -> true;
            case 1 -> stack.is(ButcheryModItems.INTESTINES);
            case 2 -> stack.is(ButcheryModItems.SAUSAGE_ATTACHMENT);
            case 3 -> stack.is(ButcheryModItems.BOTTLE_OF_BLOOD) || inCommonTag(stack, "blood_bottle");
            default -> false;
        };
    }

    public int progress() { return progress; }
    @Override public int getContainerSize() { return stacks.size(); }
    @Override protected NonNullList<ItemStack> getItems() { return stacks; }
    @Override protected void setItems(NonNullList<ItemStack> items) { stacks = items; }
    @Override protected Component getDefaultName() { return Component.translatable("block.butchery.meat_grinder"); }
    @Override protected AbstractContainerMenu createMenu(int id, Inventory inventory) {
        return new MeatGrinderMenu(id, inventory, this);
    }
    @Override public int[] getSlotsForFace(Direction face) {
        return face == Direction.DOWN ? new int[]{4, 5} : new int[]{0, 1, 2, 3};
    }
    @Override public boolean canPlaceItemThroughFace(int slot, ItemStack item, Direction face) { return accepts(slot, item); }
    @Override public boolean canTakeItemThroughFace(int slot, ItemStack item, Direction face) { return slot == 4 || slot == 5; }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.loadAdditional(tag, lookup);
        stacks = NonNullList.withSize(7, ItemStack.EMPTY);
        if (!tryLoadLootTable(tag)) net.minecraft.world.ContainerHelper.loadAllItems(tag, stacks, lookup);
        progress = Math.clamp(tag.getInt("craftingProgress"), 0, GRIND_TIME - 1);
        currentRecipe = tag.getString("craftingRecipe");
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.saveAdditional(tag, lookup);
        if (!trySaveLootTable(tag)) net.minecraft.world.ContainerHelper.saveAllItems(tag, stacks, lookup);
        tag.putInt("craftingProgress", progress);
        tag.putString("craftingRecipe", currentRecipe);
    }
}
