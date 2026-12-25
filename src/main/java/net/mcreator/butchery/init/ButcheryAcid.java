package net.mcreator.butchery.init;

import net.mcreator.butchery.config.ButcheryConfig;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.AnimalSkeletonBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcheryAcid {
    public static final TagKey<Item> SULFUR_TAG = TagKey.create(Registries.ITEM, id("c", "sulfur"));
    public static final AnimalSkeletonBlock HORSE = ButcheryModBlocks.register("skeleton_horse_carcass",
        props -> new AnimalSkeletonBlock.Horse(props.sound(SoundType.BONE_BLOCK).strength(1, 10),
            WildlifeShapes::skeleton_horse_carcass), 8);
    private static final Map<TagKey<Block>, AnimalSkeletonBlock> SKELETONS = new LinkedHashMap<>();
    private static final String ACID_ID = "bottle_of_sulfuric_acid";
    public static final Item ACID = net.minecraft.world.item.Items.registerItem(ResourceKey.create(Registries.ITEM, id("butchery", ACID_ID)),
        props -> new Item(props.stacksTo(16)) {
            @Override public void appendHoverText(ItemStack stack, TooltipContext context, java.util.List<Component> lines, TooltipFlag flag) {
                lines.add(Component.translatable("item.butchery.bottle_of_sulfuric_acid.description_0"));
            }
        });

    private ButcheryAcid() {}

    public static void initialize() {
        ButcheryModBlocks.register("sulfur_ore", properties -> new Block(properties.strength(1, 3).requiresCorrectToolForDrops()), 64);
        ButcheryModBlocks.register("deepslate_sulfur_ore", properties -> new Block(properties.strength(1, 4.5f).requiresCorrectToolForDrops()), 64);
        register("cow", "cow_skeleton", WildlifeShapes::cow_skeleton);
        register("pig", "pig_skeleton", WildlifeShapes::pig_skeleton);
        register("sheep", "sheep_skeleton", WildlifeShapes::sheep_skeleton);
        register("chicken", "chicken_skeleton", WildlifeShapes::chicken_skeleton);
        register("goat", "goat_skeleton", WildlifeShapes::goat_skeleton);
        register("camel", "camel_skeleton", WildlifeShapes::camel_skeleton);
        register("donkey", "donkey_skeleton", WildlifeShapes::donkey_skeleton);
        register("mule", "mule_skeleton", WildlifeShapes::mule_skeleton);
        register("mooshroom", "mooshroom_skeleton", WildlifeShapes::mooshroom_skeleton);
        register("llama", "llama_skeleton", WildlifeShapes::llama_skeleton);
        register("fox", "fox_skeleton", WildlifeShapes::fox_skeleton);
        register("dolphin", "dolphin_skeleton", WildlifeShapes::dolphin_skeleton);
        register("hoglin", "hoglin_skeleton", WildlifeShapes::hoglin_skeleton);
        register("ocelot", "ocelot_skeleton", WildlifeShapes::ocelot_skeleton);
        register("panda", "panda_skeleton", WildlifeShapes::panda_skeleton);
        register("polarbear", "polarbear_skeleton", WildlifeShapes::polarbear_skeleton);
        register("wolf", "wolf_skeleton", WildlifeShapes::wolf_skeleton);
        tags("horse", HORSE);
        tags("villager", ButcherySkeletons.HUMAN);
        tags("piglin", ButcherySkeletons.PIGLIN);
        tags("phantom", ButcherySkeletons.PHANTOM);
        tags("zombie", ButcherySkeletons.SKELETON_CORPSE);
        tags("husk", ButcherySkeletons.SKELETON_CORPSE);
        tags("drowned", ButcherySkeletons.SKELETON_CORPSE);
        register("bat", "bat_skeleton", WildlifeShapes::bat_skeleton);
        register("axolotl", "axolotl_skeleton", AmphibiousShapes::axolotlSkeleton);
        register("cat", "cat_skeleton", CompanionShapes::catSkeleton);
        register("creeper", "creeper_skeleton", HostileShapes::creeperSkeleton);
        var head = ButcheryModBlocks.register("skeleton_horse_head", props ->
            new AnimalPartsBlock(props.sound(SoundType.BONE_BLOCK), WildlifeShapes::skeleton_horse_head), 64);
        var mount = ButcheryModBlocks.register("skeleton_horse_head_mount", props ->
            new AnimalPartsBlock(props.sound(SoundType.WOOD), WildlifeShapes::skeleton_horse_head_mount), 64);
        ButcheryWildlife.registerMount(head.asItem(), mount.asItem());
        if (ButcheryConfig.sulfurOreEnabled()) {
            BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES,
                ResourceKey.create(Registries.PLACED_FEATURE, id("butchery", "sulfuroregeneration")));
            BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.UNDERGROUND_ORES,
                ResourceKey.create(Registries.PLACED_FEATURE, id("butchery", "deepslate_sulfur_ore")));
        }
        net.mcreator.butchery.block.AcidProcessing.initialize();
    }

    private static void register(String family, String path, Function<BlockState, VoxelShape> shape) {
        var skeleton = ButcheryModBlocks.register(path, props -> new AnimalSkeletonBlock(
            props.sound(SoundType.BONE_BLOCK).strength(1, 10), shape), 64);
        tags(family, skeleton);
    }

    private static void tags(String family, AnimalSkeletonBlock skeleton) {
        SKELETONS.put(TagKey.create(Registries.BLOCK, id("c", family)), skeleton);
        SKELETONS.put(TagKey.create(Registries.BLOCK, id("forge", family)), skeleton);
    }

    public static AnimalSkeletonBlock skeletonFor(BlockState state) {
        if (!(state.getBlock().getStateDefinition().getProperty("blockstate") instanceof net.minecraft.world.level.block.state.properties.IntegerProperty)) {
            return null;
        }
        for (var entry : SKELETONS.entrySet()) {
            if (state.is(entry.getKey())) return entry.getValue();
        }
        return null;
    }

    private static ResourceLocation id(String namespace, String path) {
        return ResourceLocation.fromNamespaceAndPath(namespace, path);
    }
}


