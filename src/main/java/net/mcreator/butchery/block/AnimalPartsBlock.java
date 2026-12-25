package net.mcreator.butchery.block;

import java.util.function.Function;
import net.mcreator.butchery.block.entity.BleedingCarcassBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponentMap;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

public class AnimalPartsBlock extends Block {
    public static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    public static final IntegerProperty RAW_STAGE = IntegerProperty.create("blockstate", 0, 1);
    public static final IntegerProperty DRAINED_STAGE = IntegerProperty.create("blockstate", 0, 9);
    public static final IntegerProperty ZOMBIE_HORSE_STAGE = IntegerProperty.create("blockstate", 0, 7);
    public static final IntegerProperty PHANTOM_STAGE = IntegerProperty.create("blockstate", 0, 13);
    public static final IntegerProperty FOUR_CUT_STAGE = IntegerProperty.create("blockstate", 0, 7);
    public static final IntegerProperty AXOLOTL_STAGE = IntegerProperty.create("blockstate", 0, 7);
    public static final IntegerProperty FROG_STAGE = IntegerProperty.create("blockstate", 0, 6);
    public static final IntegerProperty TURTLE_STAGE = IntegerProperty.create("blockstate", 0, 17);
    public static final IntegerProperty CAT_STAGE = IntegerProperty.create("blockstate", 0, 3);
    public static final IntegerProperty SKINNED_CAT_STAGE = IntegerProperty.create("blockstate", 0, 6);
    private final Function<BlockState, VoxelShape> shape;

    public AnimalPartsBlock(Properties props, Function<BlockState, VoxelShape> shape) {
        super(props.noOcclusion().dynamicShape());
        this.shape = shape;
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) { builder.add(FACING); }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }
    @Override public BlockState rotate(BlockState state, Rotation rotation) { return state.setValue(FACING, rotation.rotate(state.getValue(FACING))); }
    @Override public BlockState mirror(BlockState state, Mirror mirror) { return rotate(state, mirror.getRotation(state.getValue(FACING))); }
    @Override public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) { return shape.apply(state); }

    public static final class Raw extends AnimalPartsBlock implements EntityBlock {
        private final boolean animated;
        public Raw(Properties props, Function<BlockState, VoxelShape> shape, boolean animated) {
            super(props, shape);
            this.animated = animated;
        }
        @Override protected net.minecraft.world.level.block.RenderShape getRenderShape(BlockState state) {
            return animated ? net.minecraft.world.level.block.RenderShape.INVISIBLE : super.getRenderShape(state);
        }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(RAW_STAGE);
        }
        @Override public CarcassData newBlockEntity(BlockPos pos, BlockState state) {
            return new CarcassData(net.mcreator.butchery.init.ButcheryWildlife.carcassType(this), pos, state);
        }
        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            LivestockButchering.finishBleeding(state, level, pos);
        }
    }

    public static class Drained extends AnimalPartsBlock implements EntityBlock {
        public Drained(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(drainedStage());
        }
        protected IntegerProperty drainedStage() { return DRAINED_STAGE; }
        @Override public CarcassData newBlockEntity(BlockPos pos, BlockState state) {
            return new CarcassData(net.mcreator.butchery.init.ButcheryWildlife.drainedType(), pos, state);
        }
        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            LivestockButchering.finishBleeding(state, level, pos);
        }
    }

    public static final class DrainedZombieHorse extends Drained {
        public DrainedZombieHorse(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return ZOMBIE_HORSE_STAGE; }
    }

    public static final class DrainedFourCuts extends Drained {
        public DrainedFourCuts(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return FOUR_CUT_STAGE; }
    }

    public static final class DrainedPhantom extends Drained {
        public DrainedPhantom(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return PHANTOM_STAGE; }
    }

    public static final class DrainedAxolotl extends Drained {
        public DrainedAxolotl(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return AXOLOTL_STAGE; }
    }

    public static final class DrainedFrog extends Drained {
        public DrainedFrog(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return FROG_STAGE; }
    }

    public static final class DrainedTurtle extends Drained {
        public DrainedTurtle(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return TURTLE_STAGE; }
    }

    public static final class DrainedCat extends Drained {
        public DrainedCat(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return CAT_STAGE; }
    }

    public static final class SkinnedCat extends Drained {
        public SkinnedCat(Properties props, Function<BlockState, VoxelShape> shape) { super(props, shape); }
        @Override protected IntegerProperty drainedStage() { return SKINNED_CAT_STAGE; }
        @Override public BlockState getStateForPlacement(BlockPlaceContext context) {
            return super.getStateForPlacement(context).setValue(SKINNED_CAT_STAGE, 4);
        }
    }

    public static final class CarcassData extends BleedingCarcassBlockEntity {
        private NonNullList<ItemStack> items = NonNullList.create();
        private ResolvableProfile profile;
        public CarcassData(BlockEntityType<?> type, BlockPos pos, BlockState state) { super(type, pos, state); }
        public ResolvableProfile profile() { return profile; }
        public void setProfile(ResolvableProfile profile) {
            this.profile = profile;
            setChanged();
        }
        @Override protected void applyImplicitComponents(DataComponentInput input) {
            super.applyImplicitComponents(input);
            setProfile(input.get(DataComponents.PROFILE));
        }
        @Override protected void collectImplicitComponents(DataComponentMap.Builder components) {
            super.collectImplicitComponents(components);
            if (profile != null) components.set(DataComponents.PROFILE, profile);
        }
        @Override protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
            super.loadAdditional(tag, registries);
            profile = tag.contains("CarcassOwner") ? ResolvableProfile.CODEC.parse(NbtOps.INSTANCE, tag.get("CarcassOwner"))
                .result().orElse(null) : null;
        }
        @Override protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
            super.saveAdditional(tag, registries);
            if (profile != null) ResolvableProfile.CODEC.encodeStart(NbtOps.INSTANCE, profile)
                .result().ifPresent(value -> tag.put("CarcassOwner", value));
        }
        @Override public int getContainerSize() { return 0; }
        @Override protected NonNullList<ItemStack> getItems() { return items; }
        @Override protected void setItems(NonNullList<ItemStack> stacks) { items = stacks; }
        @Override protected net.minecraft.network.chat.Component getDefaultName() { return getBlockState().getBlock().getName(); }
        @Override protected AbstractContainerMenu createMenu(int id, Inventory inventory) { return null; }
    }
}
