package net.mcreator.butchery.block;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.ButcheryFabric;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.init.ButcheryWorkshopMachines;
import net.mcreator.butchery.menu.WorkshopMachineMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class WorkshopMachineBlock extends Block implements EntityBlock {
    public static final IntegerProperty DOOR = IntegerProperty.create("blockstate", 0, 5);
    private static final VoxelShape MORTAR_SHAPE = box(0, 0, 0, 16, 6, 16);

    public WorkshopMachineBlock(Properties properties) {
        super(properties.strength(1, 10).noOcclusion());
        registerDefaultState(stateDefinition.any().setValue(HorizontalDirectionalBlock.FACING, Direction.NORTH));
    }

    public static final class Freezer extends WorkshopMachineBlock {
        public Freezer(Properties properties) {
            super(properties);
            registerDefaultState(defaultBlockState().setValue(DOOR, 0));
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(DOOR);
        }
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(HorizontalDirectionalBlock.FACING);
    }

    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(HorizontalDirectionalBlock.FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(HorizontalDirectionalBlock.FACING, rotation.rotate(state.getValue(HorizontalDirectionalBlock.FACING)));
    }

    @Override public BlockState mirror(BlockState state, Mirror mirror) {
        return rotate(state, mirror.getRotation(state.getValue(HorizontalDirectionalBlock.FACING)));
    }

    @Override public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
        return this instanceof Freezer ? super.getShape(state, world, pos, context) : MORTAR_SHAPE;
    }

    @Override protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide() && level.getBlockEntity(pos) instanceof MachineData data) player.openMenu(data);
        return InteractionResult.SUCCESS;
    }

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (!state.is(replacement.getBlock()) && level.getBlockEntity(pos) instanceof MachineData data) {
            Containers.dropContents(level, pos, data);
            level.updateNeighbourForOutputSignal(pos, this);
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    @Override public boolean hasAnalogOutputSignal(BlockState state) { return true; }

    @Override public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof MachineData data ? AbstractContainerMenu.getRedstoneSignalFromContainer(data) : 0;
    }

    public static BlockEntityType<MachineData> createType(WorkshopMachineBlock block, boolean freezer) {
        return FabricBlockEntityTypeBuilder.create((pos, state) -> new MachineData(pos, state, freezer), block).build();
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new MachineData(pos, state, this instanceof Freezer);
    }

    @Override public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide() || type != ButcheryWorkshopMachines.MORTAR_ENTITY && type != ButcheryWorkshopMachines.FREEZER_ENTITY) return null;
        return (world, pos, current, entity) -> ((MachineData) entity).tick((ServerLevel) world);
    }

    public static final class MachineData extends RandomizableContainerBlockEntity implements net.minecraft.world.WorldlyContainer {
        private static final int GRIND_TIME = 150;
        private static final TagKey<Item> CRUSHABLE_BONE = TagKey.create(Registries.ITEM, ResourceLocation.parse("butchery:crushable_bone"));
        private final boolean freezer;
        private NonNullList<ItemStack> items;
        private int progress;
        private int viewers;
        private String recipe = "";

        public MachineData(BlockPos pos, BlockState state, boolean freezer) {
            super(freezer ? ButcheryWorkshopMachines.FREEZER_ENTITY : ButcheryWorkshopMachines.MORTAR_ENTITY, pos, state);
            this.freezer = freezer;
            this.items = NonNullList.withSize(freezer ? 27 : 2, ItemStack.EMPTY);
        }

        private void tick(ServerLevel level) {
            if (freezer) {
                BlockState state = getBlockState();
                int target = viewers > 0 ? 1 : 0;
                if (state.getValue(DOOR) != target) level.setBlock(worldPosition, state.setValue(DOOR, target), Block.UPDATE_CLIENTS);
                return;
            }
            ItemStack input = getItem(0);
            ItemStack result = result(input);
            ItemStack output = getItem(1);
            if (result.isEmpty() || !output.isEmpty() && (!ItemStack.isSameItemSameComponents(result, output)
                    || result.getCount() + output.getCount() > output.getMaxStackSize())) {
                if (progress != 0 || !recipe.isEmpty()) {
                    recipe = "";
                    progress = 0;
                    setChanged();
                }
                return;
            }
            String key = net.minecraft.core.registries.BuiltInRegistries.ITEM.getKey(result.getItem()).toString();
            if (!key.equals(recipe)) {
                recipe = key;
                progress = 0;
            }
            if (++progress >= GRIND_TIME) {
                removeItem(0, 1);
                result.grow(output.getCount());
                setItem(1, result);
                progress = 0;
            }
            setChanged();
        }

        private static ItemStack result(ItemStack item) {
            if (item.is(ButcheryModItems.HOOF)) return new ItemStack(Items.SLIME_BALL);
            if (item.is(CRUSHABLE_BONE)) return new ItemStack(Items.BONE_MEAL, 3);
            if (item.is(ButcheryModItems.WITHER_BONE)) return new ItemStack(ButcheryModItems.WITHER_BONE_MEAL, 2);
            if (item.is(ButcheryModItems.ICEY_BONE)) return new ItemStack(ButcheryModItems.ICEY_BONE_MEAL, 3);
            if (item.is(ButcheryModItems.SCULK_BONE)) return new ItemStack(ButcheryModItems.SCULK_BONE_MEAL, 2);
            return ItemStack.EMPTY;
        }

        @Override public void startOpen(Player player) {
            if (!freezer || player.isSpectator() || !(level instanceof ServerLevel server) || ++viewers != 1) return;
            server.playSound(null, worldPosition, SoundEvents.IRON_TRAPDOOR_OPEN, SoundSource.BLOCKS);
            server.sendParticles(ButcheryFabric.FREEZERSMOKE, worldPosition.getX() + 0.5, worldPosition.getY() + 0.8,
                worldPosition.getZ() + 0.5, 20, 0.2, 0.2, 0.2, 0);
        }

        @Override public void stopOpen(Player player) {
            if (!freezer || player.isSpectator() || !(level instanceof ServerLevel server) || viewers == 0 || --viewers != 0) return;
            server.playSound(null, worldPosition, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundSource.BLOCKS);
        }

        public int progress() { return progress; }
        @Override public int getContainerSize() { return items.size(); }
        @Override protected NonNullList<ItemStack> getItems() { return items; }
        @Override protected void setItems(NonNullList<ItemStack> stacks) { items = stacks; }
        @Override protected Component getDefaultName() { return Component.translatable(freezer ? "block.butchery.freezer" : "block.butchery.pestle_and_mortar"); }
        @Override protected AbstractContainerMenu createMenu(int id, Inventory player) { return new WorkshopMachineMenu(id, player, this, freezer); }

        @Override public int[] getSlotsForFace(Direction side) {
            return freezer ? java.util.stream.IntStream.range(0, 27).toArray() : side == Direction.DOWN ? new int[]{1} : new int[]{0};
        }
        @Override public boolean canPlaceItemThroughFace(int slot, ItemStack stack, Direction side) { return freezer || slot == 0; }
        @Override public boolean canTakeItemThroughFace(int slot, ItemStack stack, Direction side) { return freezer || slot == 1; }

        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.loadAdditional(tag, lookup);
            items = NonNullList.withSize(getContainerSize(), ItemStack.EMPTY);
            if (!tryLoadLootTable(tag)) ContainerHelper.loadAllItems(tag, items, lookup);
            progress = Math.clamp(tag.getInt("GrindingTicks"), 0, GRIND_TIME - 1);
            recipe = tag.getString("GrindingResult");
        }

        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
            super.saveAdditional(tag, lookup);
            if (!trySaveLootTable(tag)) ContainerHelper.saveAllItems(tag, items, lookup);
            if (!freezer) {
                tag.putInt("GrindingTicks", progress);
                tag.putString("GrindingResult", recipe);
            }
        }
    }
}
