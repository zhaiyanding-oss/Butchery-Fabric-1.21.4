package net.mcreator.butchery.block;

import java.util.function.Function;
import net.mcreator.butchery.compat.FarmersDelightCompat;
import net.mcreator.butchery.init.ButcheryFish;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;

public abstract class FishCarcassBlock extends AnimalPartsBlock {
    private static final VoxelShape COD_FLAT = box(2, 0, 6, 13, 3, 11);
    private static final VoxelShape COD_FLAT_SIDE = box(5, 0, 2, 10, 3, 13);
    private static final VoxelShape COD_HANGING = box(3, 0, 5, 13, 20, 12);
    private static final VoxelShape COD_HANGING_SIDE = box(4, 0, 3, 11, 20, 13);
    private static final VoxelShape SALMON_FLAT = box(0, 0, 5, 16, 4, 11);
    private static final VoxelShape SALMON_FLAT_SIDE = box(5, 0, 0, 11, 4, 16);
    private static final VoxelShape SALMON_HANGING = box(1, -10, 2, 15, 20, 14);
    private static final VoxelShape PUFFER_FLAT = box(4, 0, 4, 12, 8, 12);
    private static final VoxelShape PUFFER_HANGING = box(4, 14, 4, 12, 22, 12);
    private final boolean salmon;

    private FishCarcassBlock(Properties props, Function<BlockState, VoxelShape> shape, boolean salmon) {
        super(props.sound(SoundType.HONEY_BLOCK).strength(1, 10), shape);
        this.salmon = salmon;
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(RAW_STAGE);
    }

    public BlockState hanging(Direction direction) {
        return defaultBlockState().setValue(FACING, direction).setValue(RAW_STAGE, 1);
    }

    boolean isHanging(BlockState state) {
        return state.getValue(RAW_STAGE) == 1;
    }

    String cutLoot(BlockState state) {
        return salmon ? FarmersDelightCompat.fishLoot("salmon_slice", "salmon_cut_drop", "fd_salmon_cut_up")
            : FarmersDelightCompat.fishLoot("cod_slice", "cod_cut_drop", "fd_cod_cut_drop");
    }

    boolean cut(ServerLevel level, BlockPos pos, BlockState state) {
        return level.removeBlock(pos, false);
    }

    InteractionResult interact(Level level, BlockPos pos, BlockState state, Player player, ItemStack tool) {
        if (!LivestockButchering.isCleaver(tool)) return InteractionResult.PASS;
        if (level instanceof ServerLevel server && cut(server, pos, state)) {
            int looting = LivestockButchering.enchantmentLevel(server, tool, Enchantments.LOOTING);
            LivestockButchering.dropCutLoot(server, pos, cutLoot(state), looting);
            tool.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            server.levelEvent(2001, pos, Block.getId(state));
            server.playSound(null, pos, SoundEvents.AXE_STRIP, SoundSource.BLOCKS, 0.3F, 1);
        }
        return InteractionResult.SUCCESS;
    }

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
        super.onRemove(state, level, pos, next, moving);
        if (!level.isClientSide() && !next.is(this) && isHanging(state)) LivestockButchering.releaseRope(level, pos);
    }

    private static boolean side(BlockState state) {
        return state.getValue(FACING).getAxis() == Direction.Axis.X;
    }

    private static VoxelShape codShape(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) return side(state) ? COD_HANGING_SIDE : COD_HANGING;
        return side(state) ? COD_FLAT_SIDE : COD_FLAT;
    }

    private static VoxelShape salmonShape(BlockState state) {
        if (state.getValue(RAW_STAGE) == 1) return SALMON_HANGING;
        return side(state) ? SALMON_FLAT_SIDE : SALMON_FLAT;
    }

    public static final class Fillet extends FishCarcassBlock implements EntityBlock {
        public Fillet(Properties props, boolean salmon) {
            super(props, salmon ? FishCarcassBlock::salmonShape : FishCarcassBlock::codShape, salmon);
        }

        @Override public CarcassData newBlockEntity(BlockPos pos, BlockState state) {
            return new CarcassData(ButcheryFish.ACID_CARCASS, pos, state);
        }

        @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
            AcidProcessing.tick(state, level, pos);
        }
    }

    public static final class Pufferfish extends FishCarcassBlock {
        public static final IntegerProperty STAGE = IntegerProperty.create("blockstate", 0, 3);

        public Pufferfish(Properties props) {
            super(props, FishCarcassBlock::pufferShape, false);
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(FACING, STAGE);
        }

        @Override public BlockState hanging(Direction direction) {
            return defaultBlockState().setValue(FACING, direction).setValue(STAGE, 2);
        }

        @Override boolean isHanging(BlockState state) {
            return state.getValue(STAGE) >= 2;
        }

        @Override String cutLoot(BlockState state) {
            return state.getValue(STAGE) % 2 == 0 ? "pufferfish_cut_1_drop" : "pufferfish_cut_2_drop";
        }

        @Override boolean cut(ServerLevel level, BlockPos pos, BlockState state) {
            int stage = state.getValue(STAGE);
            if (stage % 2 != 0) return super.cut(level, pos, state);
            return level.setBlockAndUpdate(pos, state.setValue(STAGE, stage + 1));
        }
    }

    public static final class Squid extends FishCarcassBlock {
        public static final IntegerProperty STAGE = IntegerProperty.create("blockstate", 0, 5);
        private final String loot;
        private final Block head;

        public Squid(Properties props, Function<BlockState, VoxelShape> shape, String loot, Block head) {
            super(props, shape, false);
            this.loot = loot;
            this.head = head;
        }

        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(FACING, STAGE);
        }

        @Override public BlockState hanging(Direction direction) {
            return defaultBlockState().setValue(FACING, direction).setValue(STAGE, 1);
        }

        @Override boolean isHanging(BlockState state) {
            int stage = state.getValue(STAGE);
            return stage >= 1 && stage <= 3;
        }

        @Override String cutLoot(BlockState state) {
            return loot + switch (state.getValue(STAGE)) {
                case 0, 1 -> "_cut_1_drop";
                case 2, 4 -> "_cut_2_drop";
                default -> "_head_drop";
            };
        }

        @Override boolean cut(ServerLevel level, BlockPos pos, BlockState state) {
            int stage = state.getValue(STAGE);
            if (stage == 3 || stage == 5) return super.cut(level, pos, state);
            return level.setBlockAndUpdate(pos, state.setValue(STAGE, stage == 0 ? 4 : stage + 1));
        }

        void dropBroken(Level level, BlockPos pos, BlockState state) {
            int stage = state.getValue(STAGE);
            if (stage <= 1) popResource(level, pos, new ItemStack(this));
            if (stage == 3 || stage == 5) popResource(level, pos, new ItemStack(head));
        }
    }

    private static VoxelShape pufferShape(BlockState state) {
        return state.getValue(Pufferfish.STAGE) >= 2 ? PUFFER_HANGING : PUFFER_FLAT;
    }
}
