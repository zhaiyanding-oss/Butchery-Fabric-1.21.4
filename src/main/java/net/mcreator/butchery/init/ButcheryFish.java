package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.FishCarcassBlock;
import net.minecraft.core.Direction;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.phys.shapes.Shapes;

public final class ButcheryFish {
    public static final FishCarcassBlock COD = ButcheryModBlocks.register("cod_carcass",
        props -> new FishCarcassBlock.Fillet(props, false), 16);
    public static final FishCarcassBlock SALMON = ButcheryModBlocks.register("salmon_carcass",
        props -> new FishCarcassBlock.Fillet(props, true), 16);
    public static final FishCarcassBlock PUFFERFISH = ButcheryModBlocks.register("pufferfish", FishCarcassBlock.Pufferfish::new, 16);
    public static final Block COD_BARREL = barrel("cod_barrel");
    public static final Block SALMON_BARREL = barrel("salmon_barrel");
    private static final Block SQUID_HEAD = ButcheryModBlocks.register("squid_head", props ->
        new AnimalPartsBlock(props.sound(SoundType.HONEY_BLOCK).strength(1, 10), CompanionShapes::squidHead), 64);
    private static final Block GLOW_SQUID_HEAD = ButcheryModBlocks.register("glow_squid_head", props ->
        new AnimalPartsBlock(props.sound(SoundType.HONEY_BLOCK).strength(1, 10), CompanionShapes::glowSquidHead), 64);
    public static final FishCarcassBlock SQUID = ButcheryModBlocks.register("squid_carcass", props ->
        new FishCarcassBlock.Squid(props, CompanionShapes::squid, "squid", SQUID_HEAD), 16);
    public static final FishCarcassBlock GLOW_SQUID = ButcheryModBlocks.register("glow_squid_carcass", props ->
        new FishCarcassBlock.Squid(props, CompanionShapes::glowSquid, "glowsquid", GLOW_SQUID_HEAD), 16);
    public static final Block SKELETON = ButcheryModBlocks.register("fish_skeleton",
        props -> new AnimalPartsBlock(props.sound(SoundType.BONE_BLOCK).strength(1, 10),
            state -> state.getValue(AnimalPartsBlock.FACING).getAxis() == Direction.Axis.X
                ? Block.box(5, 0, 2, 11, 3, 14) : Block.box(2, 0, 5, 14, 3, 11)), 16);
    public static final BlockEntityType<AnimalPartsBlock.CarcassData> ACID_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.parse("butchery:fish_carcass"),
        FabricBlockEntityTypeBuilder.create(ButcheryFish::createCarcass, COD, SALMON).build());

    private ButcheryFish() {}

    public static void initialize() {
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder ->
            builder.addMix(Potions.AWKWARD, ButcheryModItems.PUFFERFISH_SPIKE, Potions.POISON));
    }

    private static AnimalPartsBlock.CarcassData createCarcass(net.minecraft.core.BlockPos pos,
            net.minecraft.world.level.block.state.BlockState state) {
        return new AnimalPartsBlock.CarcassData(ACID_CARCASS, pos, state);
    }

    public static FishCarcassBlock forVictim(LivingEntity victim) {
        EntityType<?> type = victim.getType();
        if (type == EntityType.COD || matches(type, "cod")) return COD;
        if (type == EntityType.SALMON || matches(type, "salmon")) return SALMON;
        if (type == EntityType.PUFFERFISH || matches(type, "pufferfish")) return PUFFERFISH;
        if (type == EntityType.GLOW_SQUID || matches(type, "glow_squid")) return GLOW_SQUID;
        if (type == EntityType.SQUID || matches(type, "squid")) return SQUID;
        return null;
    }

    private static boolean matches(EntityType<?> type, String path) {
        return type.is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("c", path)))
            || type.is(TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("forge", path)));
    }

    private static Block barrel(String name) {
        return ButcheryModBlocks.register(name, props -> new AnimalPartsBlock(
            props.sound(SoundType.WOOD).strength(1, 10).ignitedByLava().instrument(NoteBlockInstrument.BASS),
            state -> Shapes.block()), 64);
    }
}
