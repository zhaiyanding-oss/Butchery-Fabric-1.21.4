package net.mcreator.butchery.block;

import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;

public class ArthropodCarcassBlock extends AnimalPartsBlock {
    public static final IntegerProperty STAGE = IntegerProperty.create("blockstate", 0, 3);
    private final String family;

    public ArthropodCarcassBlock(Properties props, Function<BlockState, VoxelShape> shape, String family) {
        super(props.sound(SoundType.HONEY_BLOCK).strength(1, 10), shape);
        this.family = family;
    }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(stageProperty());
    }

    protected IntegerProperty stageProperty() { return STAGE; }

    protected int cutNumber(int stage) { return stage; }
    protected int afterHead(int stage) { return 1; }
    protected boolean isHanging(int stage) { return false; }

    public String deathLoot() { return family + "_carcass_loot"; }

    boolean canHang() { return this instanceof Spider; }

    BlockState hanging(Direction direction) {
        return defaultBlockState().setValue(FACING, direction).setValue(stageProperty(), 7);
    }

    InteractionResult interact(Level level, BlockPos pos, BlockState state, Player player, ItemStack tool) {
        if (!LivestockButchering.isCleaver(tool)) return InteractionResult.PASS;
        if (level instanceof ServerLevel server && level.mayInteract(player, pos)) {
            int stage = state.getValue(stageProperty());
            int cut = cutNumber(stage);
            boolean changed = cut == 3 ? server.removeBlock(pos, false) : server.setBlockAndUpdate(pos,
                state.setValue(stageProperty(), cut == 0 ? afterHead(stage) : stage + 1));
            if (!changed) return InteractionResult.FAIL;
            if (cut == 0) {
                LivestockButchering.drop(server, pos, family + "_head_drop");
            } else {
                int looting = LivestockButchering.enchantmentLevel(server, tool, Enchantments.LOOTING);
                LivestockButchering.dropCutLoot(server, pos, family + "_cut_" + cut + "_drop", looting);
                if (canHang() && cut == 3) {
                    for (int organ = 1; organ <= 3; organ++) {
                        LivestockButchering.dropCutLoot(server, pos, "organs_drop_" + organ, looting);
                    }
                }
            }
            tool.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            server.levelEvent(2001, pos, Block.getId(state));
            server.playSound(null, pos, SoundEvents.HONEY_BLOCK_HIT, SoundSource.BLOCKS);
        }
        return InteractionResult.SUCCESS;
    }

    void dropBroken(Level level, BlockPos pos, BlockState state) {
        if (cutNumber(state.getValue(stageProperty())) == 0) popResource(level, pos, new ItemStack(this));
    }

    @Override public void onRemove(BlockState state, Level level, BlockPos pos, BlockState next, boolean moving) {
        super.onRemove(state, level, pos, next, moving);
        if (!level.isClientSide() && !next.is(this) && isHanging(state.getValue(stageProperty()))) {
            LivestockButchering.releaseRope(level, pos);
        }
    }

    public static final class Spider extends ArthropodCarcassBlock {
        public static final IntegerProperty STAGE = IntegerProperty.create("blockstate", 0, 7);

        public Spider(Properties props, Function<BlockState, VoxelShape> shape, String family) {
            super(props, shape, family);
        }

        @Override protected IntegerProperty stageProperty() { return STAGE; }
        @Override protected int cutNumber(int stage) { return stage == 7 ? 0 : stage >= 4 ? stage - 3 : stage; }
        @Override protected int afterHead(int stage) { return stage == 7 ? 1 : 4; }
        @Override protected boolean isHanging(int stage) { return stage == 7 || stage >= 1 && stage <= 3; }
    }
}
