package net.mcreator.butchery.init;

import net.mcreator.butchery.config.ButcheryConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.Function;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.FinalCarcassBlock;
import net.mcreator.butchery.block.FinalCarcassBlock.Tool;
import net.mcreator.butchery.block.LivestockButchering;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcheryRemainingCreatures {
    private static final List<Block> ANIMATED = new ArrayList<>();
    private static final List<Block> DRAGON_FORMS = new ArrayList<>();
    private record BossDrop(BlockPos origin, Block block, boolean falling, long at) {}
    private static final Map<ServerLevel, List<BossDrop>> PENDING_DROPS = new WeakHashMap<>();
    private static BlockEntityType<FinalCarcassBlock.RenderData> renderType;
    public static ButcheryWildlife.Parts STRIDER;
    public static ButcheryWildlife.Parts SNIFFER;
    public static ButcheryWildlife.Parts PLAYER;
    public static Block WITHER;
    private static Block ravager;
    private static Block elderGuardian;
    private static Block warden;
    private static Block golemBody;
    private static Block repairedGolem;

    private ButcheryRemainingCreatures() {}

    static void initialize() {
        STRIDER = ButcheryWildlife.registerCarcasses("strider_carcass", "drained_strider_carcass",
            RemainingCreatureShapes::strider_carcass,
            props -> new AnimalPartsBlock.DrainedFourCuts(props, RemainingCreatureShapes::drained_strider_carcass));
        PLAYER = ButcheryWildlife.registerCarcasses("playercorpse", "drainedplayercorpse", RemainingCreatureShapes::playercorpse,
            props -> new AnimalPartsBlock.Drained(props, RemainingCreatureShapes::drainedplayercorpse) {
                @Override protected net.minecraft.world.level.block.state.properties.IntegerProperty drainedStage() {
                    return FinalCarcassBlock.PLAYER_STAGE;
                }
            });
        SNIFFER = ButcheryWildlife.registerCarcasses("sniffer_carcass_block", "sniffer_carcass",
            "drained_sniffer_carcass_block", "drained_sniffer_carcass",
            state -> state.getValue(AnimalPartsBlock.RAW_STAGE) == 1 ? Block.box(1, 0, 1, 15, 28, 15)
                : Block.box(0, 0, 0, 16, 11, 16),
            props -> new AnimalPartsBlock.Drained(props, state -> state.getValue(AnimalPartsBlock.DRAINED_STAGE) >= 5
                ? Block.box(1, 0, 1, 15, 28, 15) : Block.box(0, 0, 0, 16, 11, 16)) {
                @Override protected RenderShape getRenderShape(BlockState state) { return RenderShape.INVISIBLE; }
            });

        ButcheryModBlocks.register("bee_carcass", props -> new FinalCarcassBlock.Three(meat(props),
            RemainingCreatureShapes::bee_carcass, Tool.CLEAVER, cuts("bee_head_drop", "bee_wing_drop", "bee_cut_1_drop", "bee_cut_2_drop")), 16);
        part("bee_head", RemainingCreatureShapes::bee_head);
        part("sniffer_head", state -> Block.box(2, 0, 2, 14, 9, 14));
        ButcheryModBlocks.register("shulker_carcass", props -> new FinalCarcassBlock.Two(meat(props),
            RemainingCreatureShapes::shulker_carcass, cuts("shulker_cut_1_drop", "shulker_cut_2_drop", "shulker_cut_3_drop")), 16);
        ButcheryModBlocks.register("small_slime_carcass", props -> new FinalCarcassBlock.Four(meat(props),
            RemainingCreatureShapes::small_slime_carcass, cuts("slime_cut_1_drop", "slime_cut_2_drop", "slime_cut_3_drop", "slime_cut_4_drop")), 16);
        single("medium_slime_carcass", state -> Block.box(0, 0, 0, 16, 10, 16), "medium_slime_cut_1_drop");
        ButcheryModBlocks.register("magma_cube_carcass", props -> new FinalCarcassBlock.Three(meat(props),
            RemainingCreatureShapes::magma_cube_carcass, Tool.CLEAVER, cuts("magma_cut_1_drop", "magma_cut_2_drop",
            "magma_cut_3_drop", "magma_cut_4_drop")), 16);
        single("medium_magma_cube_carcass", RemainingCreatureShapes::medium_magma_cube_carcass, "medium_magma_cut_1_drop");

        ButcheryWildlife.registerHead("ravager_head", "ravager_head_mount", RemainingCreatureShapes::ravager_head,
            RemainingCreatureShapes::ravager_head_mount);
        golemBody = golem("iron_golem", "iron_golem", RemainingCreatureShapes::iron_golem);
        repairedGolem = golem("repaired_irongolem", "repaired_iron_golem", RemainingCreatureShapes::repaired_irongolem);
        ButcheryWildlife.registerHead("iron_golem_head", "iron_golem_head_mount", RemainingCreatureShapes::iron_golem_head,
            RemainingCreatureShapes::iron_golem_head_mount);
        ButcheryWildlife.registerHead("repaired_iron_golem_head", "repaired_iron_golem_head_mount",
            RemainingCreatureShapes::repaired_iron_golem_head, RemainingCreatureShapes::repaired_iron_golem_head_mount);
        golemPiece("iron_golem_arms", RemainingCreatureShapes::iron_golem_arms, 1);
        golemPiece("iron_golem_body", RemainingCreatureShapes::iron_golem_body, 2);
        golemPiece("iron_golem_legs", RemainingCreatureShapes::iron_golem_legs, 3);
        golemPiece("repaired_iron_golem_arms", RemainingCreatureShapes::repaired_iron_golem_arms, 1);
        golemPiece("repaired_iron_golem_body", RemainingCreatureShapes::repaired_iron_golem_body, 2);
        golemPiece("repaired_iron_golem_legs", RemainingCreatureShapes::repaired_iron_golem_legs, 3);

        ravager = animated("ravager", RemainingCreatureShapes::ravager, Tool.CLEAVER, cuts("ravager_head_drop",
            "ravager_leg_1_drop ravager_body_drop", "ravager_leg_2_drop", "ravager_leg_3_drop", "ravager_leg_4_drop",
            "organs_drop_1 organs_drop_2 organs_drop_3"), -1);
        elderGuardian = animated("elder_guardian_carcass", RemainingCreatureShapes::elder_guardian_carcass, Tool.BOSS,
            cuts("elder_guardian_cut_1", "elder_guardian_cut_2", "elder_guardian_cut_3", "elder_guardian_cut_4"), -1);
        warden = animated("warden_carcass", RemainingCreatureShapes::warden_carcass, Tool.BOSS, cuts("wither_head_drop",
            "warden_cut_1_drop", "warden_cut_2_drop", "warden_cut_3_drop", "warden_cut_4_drop"), -1);
        WITHER = animated("wither_carcass", state -> Block.box(0, 0, 0, 16, 8, 16), Tool.BOSS, List.of(), -1);
        DRAGON_SHAPES.forEach(shape -> {
            int form = DRAGON_FORMS.size();
            String id = switch (form) {
                case 0 -> "ender_dragon_carcass";
                case 1 -> "ender_dragon_carcass_headless";
                default -> "enderdragoncut_" + (form - 1);
            };
            List<List<String>> loot = form == 0 ? List.of(List.of()) : cuts("ender_dragon_" + form + "_cut");
            DRAGON_FORMS.add(animated(id, shape, Tool.BOSS, loot, form));
        });
        renderType = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.parse("butchery:large_carcass"),
            FabricBlockEntityTypeBuilder.create(FinalCarcassBlock.RenderData::new, ANIMATED.toArray(Block[]::new)).build());
        ServerLivingEntityEvents.AFTER_DEATH.register((victim, source) -> {
            EntityType<?> type = victim.getType();
            Block carcass = type == EntityType.RAVAGER ? ravager : type == EntityType.ELDER_GUARDIAN ? elderGuardian
                : type == EntityType.WARDEN ? warden : type == EntityType.WITHER ? WITHER : null;
            if (carcass == null || !(victim.level() instanceof ServerLevel level)
                    || !ButcheryConfig.carcassEnabled(type)
                    || !LivestockButchering.qualifiesForCarcass(level, source.getEntity())) return;
            boolean falling = carcass != elderGuardian;
            BlockPos pos = falling ? victim.blockPosition() : victim.blockPosition().above();
            PENDING_DROPS.computeIfAbsent(level, world -> new ArrayList<>()).add(new BossDrop(pos, carcass, falling, level.getGameTime() + 10));
        });
        ServerTickEvents.END_WORLD_TICK.register(level -> {
            List<BossDrop> drops = PENDING_DROPS.get(level);
            if (drops == null) return;
            drops.removeIf(drop -> {
                if (drop.at() > level.getGameTime()) return false;
                placeBossCarcass(level, drop.origin(), drop.block(), drop.falling());
                return true;
            });
            if (drops.isEmpty()) PENDING_DROPS.remove(level);
        });
    }

    public static void placeBossCarcass(ServerLevel level, BlockPos origin, Block block, boolean falling) {
        BlockPos target = origin;
        while (target.getY() < level.getMaxY() && !level.getBlockState(target).canBeReplaced()) target = target.above();
        if (target.getY() > level.getMaxY() || !level.getBlockState(target).canBeReplaced()) {
            Block.popResource(level, origin, new ItemStack(block));
        } else if (falling) {
            FallingBlockEntity.fall(level, target, block.defaultBlockState());
        } else if (!level.setBlockAndUpdate(target, block.defaultBlockState())) {
            Block.popResource(level, origin, new ItemStack(block));
        }
    }

    public static boolean suppressRavagerLoot(ServerLevel level, LivingEntity victim, net.minecraft.world.entity.Entity attacker) {
        return victim.getType() == EntityType.RAVAGER && ButcheryConfig.carcassEnabled(victim.getType())
            && LivestockButchering.qualifiesForCarcass(level, attacker);
    }

    private static final List<Function<BlockState, VoxelShape>> DRAGON_SHAPES = List.of(
        RemainingCreatureShapes::ender_dragon_carcass, RemainingCreatureShapes::ender_dragon_carcass_headless,
        RemainingCreatureShapes::enderdragoncut_1, RemainingCreatureShapes::enderdragoncut_2,
        RemainingCreatureShapes::enderdragoncut_3, RemainingCreatureShapes::enderdragoncut_4,
        RemainingCreatureShapes::enderdragoncut_5, RemainingCreatureShapes::enderdragoncut_6,
        RemainingCreatureShapes::enderdragoncut_7, RemainingCreatureShapes::enderdragoncut_8,
        RemainingCreatureShapes::enderdragoncut_9, RemainingCreatureShapes::enderdragoncut_10,
        RemainingCreatureShapes::enderdragoncut_11, RemainingCreatureShapes::enderdragoncut_12,
        RemainingCreatureShapes::enderdragoncut_13, RemainingCreatureShapes::enderdragoncut_14);

    private static List<List<String>> cuts(String... groups) {
        return Arrays.stream(groups).map(group -> List.of(group.split(" "))).toList();
    }

    private static Block.Properties meat(Block.Properties props) {
        return props.strength(1, 10).sound(SoundType.HONEY_BLOCK);
    }

    private static void part(String id, Function<BlockState, VoxelShape> shape) {
        ButcheryModBlocks.register(id, props -> new AnimalPartsBlock(meat(props), shape), 64);
    }

    private static void single(String id, Function<BlockState, VoxelShape> shape, String loot) {
        ButcheryModBlocks.register(id, props -> new FinalCarcassBlock(meat(props), shape, Tool.CLEAVER, cuts(loot), -1), 16);
    }

    private static Block animated(String id, Function<BlockState, VoxelShape> shape, Tool tool,
            List<List<String>> loot, int dragonForm) {
        Block block = ButcheryModBlocks.register(id, id.equals("ravager") ? "ravager_carcass" : id, props -> new FinalCarcassBlock.Animated(meat(props), shape, tool, loot, dragonForm), 1);
        ANIMATED.add(block);
        return block;
    }

    private static Block golem(String id, String prefix, Function<BlockState, VoxelShape> shape) {
        return ButcheryModBlocks.register(id, props -> new FinalCarcassBlock.Golem(props.strength(3, 10).sound(SoundType.METAL), shape,
            cuts(prefix + "_head_drop", prefix + "_arm_drop", prefix + "_body_drop", prefix + "_legs_drop")), 1);
    }

    private static void golemPiece(String id, Function<BlockState, VoxelShape> shape, int cut) {
        ButcheryModBlocks.register(id, props -> new FinalCarcassBlock.GolemPiece(props.strength(3, 10).sound(SoundType.METAL),
            shape, cuts("iron_golem_cut_" + cut + "_drop")), 1);
    }

    public static List<Block> animatedBlocks() { return List.copyOf(ANIMATED); }
    public static Block dragonForm(int form) { return DRAGON_FORMS.get(form); }
    public static Block golemBody() { return golemBody; }
    public static Block repairedGolem() { return repairedGolem; }
    public static BlockEntityType<FinalCarcassBlock.RenderData> renderType() { return renderType; }

    public static boolean isHacksaw(ItemStack stack) {
        return stack.is(ButcheryModItems.BONE_HACKSAW) || stack.is(ButcheryModItems.COPPER_HACKSAW)
            || stack.is(ButcheryModItems.IRON_HACKSAW) || stack.is(ButcheryModItems.GOLD_HACKSAW)
            || stack.is(ButcheryModItems.DIAMOND_HACKSAW) || stack.is(ButcheryModItems.NETHERITE_HACKSAW);
    }

    public static String deathLoot(LivingEntity victim) {
        EntityType<?> type = victim.getType();
        if (type == EntityType.BEE) return "bee_carcass_loot";
        if (type == EntityType.SHULKER) return "shulker_carcass_loot";
        if (type == EntityType.IRON_GOLEM) return "iron_golem_corpse_loot";
        if (victim instanceof Slime slime) {
            String size = slime.getSize() <= 1 ? "small" : slime.getSize() <= 2 ? "med" : "large";
            return size + (type == EntityType.MAGMA_CUBE ? "_magma" : "_slime") + "_carcass_loot";
        }
        return null;
    }
}


