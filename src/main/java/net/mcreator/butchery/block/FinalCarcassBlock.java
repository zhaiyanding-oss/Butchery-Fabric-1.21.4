package net.mcreator.butchery.block;

import java.util.List;
import java.util.function.Function;
import net.mcreator.butchery.init.ButcheryRemainingCreatures;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.shapes.VoxelShape;

public class FinalCarcassBlock extends AnimalPartsBlock {
    public static final IntegerProperty STAGE_2 = IntegerProperty.create("blockstate", 0, 2);
    public static final IntegerProperty STAGE_3 = IntegerProperty.create("blockstate", 0, 3);
    public static final IntegerProperty STAGE_4 = IntegerProperty.create("blockstate", 0, 4);
    public static final IntegerProperty PLAYER_STAGE = IntegerProperty.create("blockstate", 0, 20);
    private static final IntegerProperty ANIMATED_STAGE = IntegerProperty.create("butcher_stage", 0, 5);
    private static final IntegerProperty SAW_HITS = IntegerProperty.create("saw_hits", 0, 2);
    private static final IntegerProperty REPAIR = IntegerProperty.create("repair_progress", 0, 2);
    private static final TagKey<net.minecraft.world.item.Item> BOSS_TOOL = TagKey.create(Registries.ITEM,
        ResourceLocation.parse("butchery:boss_tool"));
    private static final TagKey<net.minecraft.world.item.Item> HACKSAW = TagKey.create(Registries.ITEM, ResourceLocation.parse("c:hacksaw"));
    private static final TagKey<net.minecraft.world.item.Item> FORGE_HACKSAW = TagKey.create(Registries.ITEM, ResourceLocation.parse("forge:hacksaw"));

    public enum Tool { CLEAVER, BOSS, SAW }

    private final List<List<String>> cuts;
    private final Tool tool;
    private final int dragonForm;

    public FinalCarcassBlock(Properties settings, Function<BlockState, VoxelShape> shape, Tool tool,
            List<List<String>> cuts, int dragonForm) {
        super(settings, shape);
        this.cuts = cuts;
        this.tool = tool;
        this.dragonForm = dragonForm;
    }

    ButcheryHint hint() {
        return switch (tool) {
            case CLEAVER -> ButcheryHint.CLEAVER;
            case BOSS -> ButcheryHint.BOSS;
            case SAW -> ButcheryHint.HACKSAW;
        };
    }

    protected IntegerProperty stageProperty() { return null; }

    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        if (stageProperty() != null) builder.add(stageProperty());
    }

    public InteractionResult cut(Level level, BlockPos pos, BlockState state, Player player, ItemStack stack) {
        if (this == ButcheryRemainingCreatures.golemBody() && state.getValue(STAGE_3) == 0 && stack.is(Items.IRON_INGOT)) {
            if (level instanceof ServerLevel server && server.mayInteract(player, pos)) {
                int progress = state.getValue(REPAIR);
                var next = progress == 2 ? ButcheryRemainingCreatures.repairedGolem().defaultBlockState()
                    .setValue(FACING, state.getValue(FACING)).setValue(SAW_HITS, state.getValue(SAW_HITS))
                    : state.setValue(REPAIR, progress + 1);
                if (server.setBlockAndUpdate(pos, next)) {
                    stack.consume(1, player);
                    server.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.3F, 1);
                    server.sendParticles(net.mcreator.butchery.ButcheryFabric.SPARKS, pos.getX() + 0.5,
                        pos.getY() + 0.8, pos.getZ() + 0.5, 20, 0.4, 0.45, 0.4, 0.25);
                }
            }
            return InteractionResult.SUCCESS;
        }
        boolean correctTool = switch (tool) {
            case CLEAVER -> LivestockButchering.isCleaver(stack);
            case BOSS -> stack.is(BOSS_TOOL);
            case SAW -> stack.is(HACKSAW) || stack.is(FORGE_HACKSAW) || ButcheryRemainingCreatures.isHacksaw(stack);
        };
        if (!correctTool) return InteractionResult.PASS;
        if (!(level instanceof ServerLevel server) || !server.mayInteract(player, pos)) return InteractionResult.SUCCESS;
        if (this == ButcheryRemainingCreatures.WITHER) {
            if (state.getValue(ANIMATED_STAGE) == 0 && server.setBlockAndUpdate(pos, state.setValue(ANIMATED_STAGE, 1))) {
                server.scheduleTick(pos, this, 20);
                server.sendParticles(net.mcreator.butchery.ButcheryFabric.WITHERSMOKE, pos.getX() + 0.5,
                    pos.getY() + 0.5, pos.getZ() + 0.5, 45, 0.9, 0.5, 0.9, 0.1);
                LivestockButchering.dropCutLoot(server, pos, "wither_heart_drop",
                    LivestockButchering.enchantmentLevel(server, stack, Enchantments.LOOTING));
                stack.hurtAndBreak(5, player, EquipmentSlot.MAINHAND);
            }
            return InteractionResult.SUCCESS;
        }
        int stage = stageProperty() == null ? 0 : state.getValue(stageProperty());
        int looting = LivestockButchering.enchantmentLevel(server, stack, Enchantments.LOOTING);
        boolean advanced;
        if (tool == Tool.SAW && stage < 3 && state.getValue(SAW_HITS) < 2) {
            advanced = server.setBlockAndUpdate(pos, state.cycle(SAW_HITS));
        } else {
            advanced = advance(server, pos, state, stage);
            if (advanced) {
                if (dragonForm == 0) Block.popResource(server, pos, new ItemStack(Items.DRAGON_HEAD));
                for (String table : cuts.get(Math.min(stage, cuts.size() - 1))) LivestockButchering.dropCutLoot(server, pos, table, looting);
            }
        }
        if (advanced) {
            stack.hurtAndBreak(tool == Tool.BOSS ? 5 : 1, player, EquipmentSlot.MAINHAND);
            server.playSound(null, pos, tool == Tool.SAW ? SoundEvents.GRINDSTONE_USE : SoundEvents.HONEY_BLOCK_HIT,
                SoundSource.BLOCKS, 1, 1);
        }
        return InteractionResult.SUCCESS;
    }

    private boolean advance(ServerLevel level, BlockPos pos, BlockState state, int stage) {
        if (dragonForm >= 0 && dragonForm < 15) {
            return level.setBlockAndUpdate(pos, ButcheryRemainingCreatures.dragonForm(dragonForm + 1).defaultBlockState()
                .setValue(FACING, state.getValue(FACING)));
        }
        if (stage + 1 >= cuts.size()) return level.removeBlock(pos, false);
        BlockState next = state.setValue(stageProperty(), stage + 1);
        return level.setBlockAndUpdate(pos, tool == Tool.SAW ? next.setValue(SAW_HITS, 0) : next);
    }

    @Override protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        if (this == ButcheryRemainingCreatures.WITHER && state.getValue(ANIMATED_STAGE) == 1) level.removeBlock(pos, false);
    }

    @Override protected List<ItemStack> getDrops(BlockState state, net.minecraft.world.level.storage.loot.LootParams.Builder loot) {
        if (stageProperty() != null && state.getValue(stageProperty()) > 0) return List.of();
        return super.getDrops(state, loot);
    }

    public static class Three extends FinalCarcassBlock {
        public Three(Properties settings, Function<BlockState, VoxelShape> shape, Tool tool, List<List<String>> cuts) {
            super(settings, shape, tool, cuts, -1);
        }
        @Override protected IntegerProperty stageProperty() { return STAGE_3; }
    }

    public static final class Two extends FinalCarcassBlock {
        public Two(Properties settings, Function<BlockState, VoxelShape> shape, List<List<String>> cuts) {
            super(settings, shape, Tool.CLEAVER, cuts, -1);
        }
        @Override protected IntegerProperty stageProperty() { return STAGE_2; }
    }

    public static final class Four extends FinalCarcassBlock {
        public Four(Properties settings, Function<BlockState, VoxelShape> shape, List<List<String>> cuts) {
            super(settings, shape, Tool.CLEAVER, cuts, -1);
        }
        @Override protected IntegerProperty stageProperty() { return STAGE_4; }
    }

    public static final class Golem extends Three {
        public Golem(Properties settings, Function<BlockState, VoxelShape> shape, List<List<String>> cuts) {
            super(settings, shape, Tool.SAW, cuts);
        }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(SAW_HITS, REPAIR);
        }
    }

    public static final class GolemPiece extends FinalCarcassBlock {
        public GolemPiece(Properties settings, Function<BlockState, VoxelShape> shape, List<List<String>> cuts) {
            super(settings, shape, Tool.SAW, cuts, -1);
        }
        @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            super.createBlockStateDefinition(builder);
            builder.add(SAW_HITS);
        }
    }

    public static final class Animated extends FinalCarcassBlock implements EntityBlock {
        public Animated(Properties settings, Function<BlockState, VoxelShape> shape, Tool tool,
                List<List<String>> cuts, int dragonForm) {
            super(settings, shape, tool, cuts, dragonForm);
        }
        @Override protected IntegerProperty stageProperty() { return ANIMATED_STAGE; }
        @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.INVISIBLE; }
        @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) { return new RenderData(pos, state); }
    }

    public static final class RenderData extends BlockEntity {
        public RenderData(BlockPos pos, BlockState state) { super(ButcheryRemainingCreatures.renderType(), pos, state); }
    }
}

