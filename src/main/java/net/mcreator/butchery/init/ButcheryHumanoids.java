package net.mcreator.butchery.init;

import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcheryHumanoids {
    private static final Map<Block, Item> MASKS = new HashMap<>();
    private static final Set<Block> HEADS = new HashSet<>();
    public static final ButcheryWildlife.Parts VILLAGER = register("villager", "drained_villager",
        HumanoidShapes::villagerCorpse, HumanoidShapes::drainedVillager, false);
    public static final ButcheryWildlife.Parts ZOMBIE_VILLAGER = register("zombie_villager", "drained_zombie_villager",
        HumanoidShapes::villagerCorpse, HumanoidShapes::drainedVillager, false);
    public static final ButcheryWildlife.Parts PIGLIN = register("piglin", "drained_piglin_corpse",
        HumanoidShapes::piglinCorpse, HumanoidShapes::drainedPiglinCorpse, false);
    public static final ButcheryWildlife.Parts PIGLIN_BRUTE = register("piglin_brute", "drained_piglin_brute_corpse",
        HumanoidShapes::piglinBruteCorpse, HumanoidShapes::drainedPiglinBruteCorpse, true);
    public static final ButcheryWildlife.Parts ZOMBIFIED_PIGLIN = register("zombified_piglin", "drained_zombified_piglin_corpse",
        HumanoidShapes::piglinCorpse, HumanoidShapes::drainedPiglinCorpse, false);
    public static final ButcheryWildlife.Parts EVOKER = register("evoker", "drained_evoker_corpse",
        HumanoidShapes::villagerCorpse, HumanoidShapes::drainedEvokerCorpse, true);
    public static final ButcheryWildlife.Parts PILLAGER = register("pillager", "drained_pillager_corpse",
        HumanoidShapes::villagerCorpse, HumanoidShapes::drainedEvokerCorpse, true);
    public static final ButcheryWildlife.Parts VINDICATOR = register("vindicator", "drained_vindicator_corpse",
        HumanoidShapes::villagerCorpse, HumanoidShapes::drainedEvokerCorpse, true);

    private ButcheryHumanoids() {}

    static void initialize() {
        Block piglinMount = ButcheryModBlocks.register("piglin_head_mount", props ->
            new AnimalPartsBlock(props.sound(SoundType.WOOD).strength(1, 10), HumanoidShapes::villagerHeadMount), 64);
        ButcheryWildlife.registerMount(Items.PIGLIN_HEAD, piglinMount.asItem());
        HEADS.addAll(Set.of(Blocks.PIGLIN_HEAD, Blocks.PIGLIN_WALL_HEAD));
        registerHead("villager", HumanoidShapes::villagerHead);
        registerHead("zombie_villager", HumanoidShapes::zombieVillagerHead);
        registerHead("piglin_brute", HumanoidShapes::piglinBruteHead);
        registerHead("zombified_piglin", HumanoidShapes::zombifiedPiglinHead);
        MASKS.put(registerHead("evoker", HumanoidShapes::villagerHead), ButcheryModItems.EVOKER_ROBES_HELMET);
        MASKS.put(registerHead("pillager", HumanoidShapes::villagerHead), ButcheryModItems.PILLAGER_ARMOR_HELMET);
        MASKS.put(registerHead("vindicator", HumanoidShapes::villagerHead), ButcheryModItems.VINDICATORARMOR_HELMET);

    }

    public static boolean isHead(Block block) { return HEADS.contains(block); }

    public static Item maskFor(Block block) {
        return MASKS.get(block);
    }

    private static Block registerHead(String family, Function<BlockState, VoxelShape> headShape) {
        Block head = ButcheryWildlife.registerHead(family + "_head", family + "_head_mount",
            headShape, HumanoidShapes::villagerHeadMount);
        HEADS.add(head);
        return head;
    }

    private static ButcheryWildlife.Parts register(String family, String drainedId,
            Function<BlockState, VoxelShape> body, Function<BlockState, VoxelShape> drained, boolean armored) {
        return ButcheryWildlife.registerCarcasses(family + "_corpse", drainedId, body,
            properties -> armored ? new AnimalPartsBlock.Drained(properties, drained)
                : new AnimalPartsBlock.DrainedFourCuts(properties, drained));
    }
}
