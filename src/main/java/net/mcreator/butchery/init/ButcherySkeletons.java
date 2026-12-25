package net.mcreator.butchery.init;

import java.util.function.Function;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.AnimalSkeletonBlock;
import net.mcreator.butchery.block.SkeletonDisplayBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcherySkeletons {
    public static final AnimalSkeletonBlock.Corpse SKELETON_CORPSE = boneCorpse("skeleton");
    public static final AnimalSkeletonBlock.Corpse WITHER_SKELETON_CORPSE = boneCorpse("wither_skeleton");
    public static final AnimalSkeletonBlock.Corpse STRAY_CORPSE = ButcheryModBlocks.register("stray_corpse",
        props -> new AnimalSkeletonBlock.Corpse.Stray(props.sound(SoundType.BONE_BLOCK).strength(1, 10),
            SkeletonAndWildShapes::strayCorpse), 8);

    public static final SkeletonDisplayBlock HUMAN = display("skeleton", SkeletonAndWildShapes::skeleton);
    public static final SkeletonDisplayBlock PIGLIN = display("piglin_skeleton", SkeletonAndWildShapes::piglinSkeleton);
    public static final AnimalSkeletonBlock PHANTOM = ButcheryModBlocks.register("phantom_skeleton",
        props -> new AnimalSkeletonBlock(props.sound(SoundType.BONE_BLOCK).strength(1, 10),
            SkeletonAndWildShapes::phantomCarcass), 64);
    public static final BlockEntityType<SkeletonDisplayBlock.Storage> STORAGE = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
        ResourceLocation.parse("butchery:skeletal_display"),
        FabricBlockEntityTypeBuilder.create(SkeletonDisplayBlock.Storage::new, HUMAN, PIGLIN).build());

    private ButcherySkeletons() {}

    static void initialize() {
        registerMount("skeleton", Items.SKELETON_SKULL, SkeletonAndWildShapes::skeletonHeadMount);
        registerMount("wither_skeleton", Items.WITHER_SKELETON_SKULL, SkeletonAndWildShapes::skeletonHeadMount);
        registerMount("cow", ButcheryModBlocks.COW_HEAD.asItem(), SkeletonAndWildShapes::cowMount);
        registerMount("pig", ButcheryModBlocks.PIG_HEAD.asItem(), SkeletonAndWildShapes::pigMount);
        registerMount("sheep", ButcheryModBlocks.SHEEP_HEAD.asItem(), SkeletonAndWildShapes::sheepMount);
        registerMount("chicken", ButcheryModBlocks.CHICKEN_HEAD.asItem(), SkeletonAndWildShapes::chickenMount);
        registerMount("rabbit", ButcheryModBlocks.RABBIT_HEAD.asItem(), SkeletonAndWildShapes::rabbitMount);
        ButcheryWildlife.registerHead("stray_head", "stray_head_mount", SkeletonAndWildShapes::strayHead,
            SkeletonAndWildShapes::skeletonHeadMount);
    }

    public static AnimalSkeletonBlock.Corpse corpseForVictim(EntityType<?> type) {
        if (ButcheryUndead.matches(type, EntityType.STRAY, "stray")) return STRAY_CORPSE;
        if (ButcheryUndead.matches(type, EntityType.WITHER_SKELETON, "wither_skeleton")) return WITHER_SKELETON_CORPSE;
        if (ButcheryUndead.matches(type, EntityType.SKELETON, "skeleton")) return SKELETON_CORPSE;
        return null;
    }

    private static AnimalSkeletonBlock.Corpse boneCorpse(String family) {
        return ButcheryModBlocks.register(family + "_corpse",
            props -> new AnimalSkeletonBlock.Corpse(props.sound(SoundType.BONE_BLOCK).strength(1, 10),
                SkeletonAndWildShapes::skeletonCorpse, family), 8);
    }

    private static SkeletonDisplayBlock display(String path, Function<BlockState, VoxelShape> shape) {
        return ButcheryModBlocks.register(path,
            props -> new SkeletonDisplayBlock(props.sound(SoundType.BONE_BLOCK).strength(1, 10), shape), 64);
    }

    private static void registerMount(String family, Item head, Function<BlockState, VoxelShape> shape) {
        Block mount = ButcheryModBlocks.register(family + "_head_mount",
            props -> new AnimalPartsBlock(props.sound(SoundType.WOOD).strength(1, 10), shape), 64);
        ButcheryWildlife.registerMount(head, mount.asItem());
    }
}
