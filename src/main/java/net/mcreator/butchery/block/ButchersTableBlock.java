package net.mcreator.butchery.block;

import net.mcreator.butchery.block.entity.ButchersTableBlockEntity;
import net.mcreator.butchery.init.ButcheryTables;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ButchersTableBlock extends Block implements EntityBlock {
    private static final EnumProperty<Direction> FACING = HorizontalDirectionalBlock.FACING;
    private static final IntegerProperty WOOD_STAGE = IntegerProperty.create("blockstate", 0, 3);
    private static final IntegerProperty METAL_STAGE = IntegerProperty.create("blockstate", 0, 2);

    public ButchersTableBlock(Properties properties) {
        this(properties.sound(SoundType.WOOD), WOOD_STAGE);
    }

    protected ButchersTableBlock(Properties properties, IntegerProperty stage) {
        super(properties.strength(1, 10).noOcclusion().isRedstoneConductor((state, level, pos) -> false));
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(stage, 0));
    }

    protected IntegerProperty stage() {
        return WOOD_STAGE;
    }

    private int leftStage() {
        return stage() == METAL_STAGE ? 1 : 2;
    }

    private int rightStage() {
        return leftStage() + 1;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, stage());
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }

    @Override
    protected BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    protected BlockState mirror(BlockState state, Mirror mirror) {
        BlockState rotated = rotate(state, mirror.getRotation(state.getValue(FACING)));
        int part = state.getValue(stage());
        if (mirror == Mirror.NONE || (part != leftStage() && part != rightStage())) return rotated;
        return rotated.setValue(stage(), part == leftStage() ? rightStage() : leftStage());
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (level.isClientSide() || state.getValue(stage()) != 0) return;
        Direction right = state.getValue(FACING).getClockWise();
        for (Direction side : new Direction[]{right, right.getOpposite()}) {
            BlockPos neighborPos = pos.relative(side);
            BlockState other = level.getBlockState(neighborPos);
            if (other.is(this) && other.getValue(FACING) == state.getValue(FACING) && other.getValue(stage()) == 0) {
                boolean neighborOnRight = side == right;
                level.setBlockAndUpdate(pos, state.setValue(stage(), neighborOnRight ? rightStage() : leftStage()));
                level.setBlockAndUpdate(neighborPos, other.setValue(stage(), neighborOnRight ? leftStage() : rightStage()));
                return;
            }
        }
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState replacement, boolean moving) {
        if (state.getBlock() == replacement.getBlock()) return;
        if (!level.isClientSide() && !moving) {
            int part = state.getValue(stage());
            if (part == leftStage() || part == rightStage()) {
                Direction right = state.getValue(FACING).getClockWise();
                BlockPos otherPos = pos.relative(part == rightStage() ? right : right.getOpposite());
                BlockState other = level.getBlockState(otherPos);
                int otherPart = part == rightStage() ? leftStage() : rightStage();
                if (other.is(this) && other.getValue(FACING) == state.getValue(FACING)
                        && other.getValue(stage()) == otherPart) {
                    level.setBlockAndUpdate(otherPos, other.setValue(stage(), 0));
                }
            }
            if (level.getBlockEntity(pos) instanceof ButchersTableBlockEntity table) {
                Containers.dropContents(level, pos, table);
                level.updateNeighbourForOutputSignal(pos, this);
            }
        }
        super.onRemove(state, level, pos, replacement, moving);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new ButchersTableBlockEntity(ButcheryTables.entityType(this), pos, state);
    }

    @Override
    protected boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    protected int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof ButchersTableBlockEntity table
            ? AbstractContainerMenu.getRedstoneSignalFromContainer(table) : 0;
    }

    @Override
    protected VoxelShape getVisualShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return Shapes.empty();
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state) {
        return true;
    }

    @Override
    public int getLightBlock(BlockState state) {
        return 0;
    }

    public static final class Metal extends ButchersTableBlock {
        public Metal(Properties properties) {
            super(properties, METAL_STAGE);
        }

        @Override
        protected IntegerProperty stage() {
            return METAL_STAGE;
        }
    }

    public static final class Display extends ButchersTableBlock {
        public Display(Properties properties) {
            super(properties, METAL_STAGE);
        }

        @Override
        protected IntegerProperty stage() {
            return METAL_STAGE;
        }

        @Override
        protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
            VoxelShape cabinet = switch (state.getValue(FACING)) {
                case NORTH -> box(0, 16, 3, 16, 30, 16);
                case EAST -> box(0, 16, 0, 13, 30, 16);
                case WEST -> box(3, 16, 0, 16, 30, 16);
                default -> box(0, 16, 0, 16, 30, 13);
            };
            return Shapes.or(Shapes.block(), cabinet);
        }
    }
}
