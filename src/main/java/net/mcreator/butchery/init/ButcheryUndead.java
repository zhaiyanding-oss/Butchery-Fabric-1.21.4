package net.mcreator.butchery.init;

import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.HuskSandBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;

public final class ButcheryUndead {
    public static final ButcheryWildlife.Parts ZOMBIE = register("zombie");
    public static final ButcheryWildlife.Parts HUSK = register("husk");
    public static final ButcheryWildlife.Parts DROWNED = register("drowned");
    public static final Block SAND = ButcheryModBlocks.register("sand", HuskSandBlock::new, 64);

    private ButcheryUndead() {}

    static void initialize() {
        Block zombieMount = ButcheryModBlocks.register("zombie_head_mount", props ->
            new AnimalPartsBlock(props.sound(SoundType.WOOD).strength(1, 10), UndeadShapes::headMount), 64);
        ButcheryWildlife.registerMount(Items.ZOMBIE_HEAD, zombieMount.asItem());
        ButcheryWildlife.registerMount(Items.PLAYER_HEAD, zombieMount.asItem());
        ButcheryWildlife.registerHead("husk_head", "husk_head_mount", UndeadShapes::head, UndeadShapes::headMount);
        ButcheryWildlife.registerHead("drowned_head", "drowned_head_mount", UndeadShapes::head, UndeadShapes::headMount);
    }

    private static ButcheryWildlife.Parts register(String family) {
        return ButcheryWildlife.registerCarcasses(family + "_corpse", "drained_" + family + "_corpse",
            UndeadShapes::corpse, props -> new AnimalPartsBlock.DrainedFourCuts(props, UndeadShapes::drainedCorpse));
    }

    public static boolean matches(EntityType<?> type, EntityType<?> vanilla, String family) {
        return type == vanilla || type.is(mobTag("c", family)) || type.is(mobTag("forge", family));
    }

    private static TagKey<EntityType<?>> mobTag(String namespace, String path) {
        return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(namespace, path));
    }
}
