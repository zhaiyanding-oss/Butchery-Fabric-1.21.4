package net.mcreator.butchery.init;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcheryWildlife {
    public record Parts(Block raw, Block drained) {}
    private static final Map<Block, BlockEntityType<AnimalPartsBlock.CarcassData>> TYPES = new LinkedHashMap<>();
    private static final java.util.List<Block> DRAINED = new java.util.ArrayList<>();
    private static BlockEntityType<AnimalPartsBlock.CarcassData> drainedType;
    private static final Map<Item, Item> MOUNTS = new LinkedHashMap<>();
    public static final Parts BAT = register("bat", WildlifeShapes::bat_carcass,
        WildlifeShapes::drained_bat_carcass, WildlifeShapes::bat_head, WildlifeShapes::bat_head_mount);
    public static final Parts ZOMBIE_HORSE = register("zombie_horse", WildlifeShapes::zombie_horse_carcass,
        WildlifeShapes::drained_zombie_horse_carcass, WildlifeShapes::zombie_horse_head, WildlifeShapes::zombie_horse_head_mount);
    public static final Parts DOLPHIN = register("dolphin_carcass", "drained_dolphin_carcass", "dolphin_head", "dolphin_head_mount",
        WildlifeShapes::dolphin_carcass, WildlifeShapes::drained_dolphin_carcass, WildlifeShapes::dolphin_head, WildlifeShapes::dolphin_head_mount);
    public static final Parts HOGLIN = register("hoglin_carcass", "drained_hoglin_carcass", "hoglin_head", "hoglin_head_mount",
        WildlifeShapes::hoglin_carcass, WildlifeShapes::drained_hoglin_carcass, WildlifeShapes::hoglin_head, WildlifeShapes::hoglin_head_mount);
    public static final Parts OCELOT = register("ocelot_carcass", "drained_ocelot_carcass", "ocelot_head", "ocelot_head_mount",
        WildlifeShapes::ocelot_carcass, WildlifeShapes::drained_ocelot_carcass, WildlifeShapes::ocelot_head, WildlifeShapes::ocelot_head_mount);
    public static final Parts PANDA = register("panda_carcass", "drained_panda_carcass", "panda_head", "panda_head_mount",
        WildlifeShapes::panda_carcass, WildlifeShapes::drained_panda_carcass, WildlifeShapes::panda_head, WildlifeShapes::panda_head_mount);
    public static final Parts POLAR_BEAR = register("polar_bear_carcass", "drained_polar_bear_carcass", "polar_bear_head", "polarbear_head_mount",
        WildlifeShapes::polar_bear_carcass, WildlifeShapes::drained_polar_bear_carcass, WildlifeShapes::polar_bear_head, WildlifeShapes::polarbear_head_mount);
    public static final Parts WOLF = register("wolf_carcass", "drained_wolf_carcass", "wolf_head", "wolf_head_mount",
        WildlifeShapes::wolf_carcass, WildlifeShapes::drained_wolf_carcass, WildlifeShapes::wolf_head, WildlifeShapes::wolf_head_mount);
    public static final Parts ZOGLIN = register("zoglin_carcass", "drained_zoglin_carcass", "zoglin_head", "zoglin_head_mount",
        WildlifeShapes::zoglin_carcass, WildlifeShapes::drained_zoglin_carcass, WildlifeShapes::zoglin_head, WildlifeShapes::zoglin_head_mount);
    public static final Parts BLACK_HORSE = register("regular_black_horse_carcass", "drained_regular_black_horse_carcass", "black_horse_head", "black_horse_head_mount",
        WildlifeShapes::regular_black_horse_carcass, WildlifeShapes::drained_regular_black_horse_carcass, WildlifeShapes::black_horse_head, WildlifeShapes::black_horse_head_mount);
    public static final Parts BROWN_HORSE = register("regular_brown_horse_carcass", "drained_regular_brown_horse_carcass", "brown_horse_head", "brown_horse_head_mount",
        WildlifeShapes::regular_brown_horse_carcass, WildlifeShapes::drained_regular_brown_horse_carcass, WildlifeShapes::brown_horse_head, WildlifeShapes::brown_horse_head_mount);
    public static final Parts CHESTNUT_HORSE = register("regular_chestnut_horse_carcass", "drained_regular_chestnut_horse_carcass", "chestnut_horse_head", "chestnut_horse_head_mount",
        WildlifeShapes::regular_chestnut_horse_carcass, WildlifeShapes::drained_regular_chestnut_horse_carcass, WildlifeShapes::chestnut_horse_head, WildlifeShapes::chestnut_horse_head_mount);
    public static final Parts CREAMY_HORSE = register("regular_creamy_horse_carcass", "drained_regular_creamy_horse_carcass", "creamy_horse_head", "creamy_horse_head_mount",
        WildlifeShapes::regular_creamy_horse_carcass, WildlifeShapes::drained_regular_creamy_horse_carcass, WildlifeShapes::creamy_horse_head, WildlifeShapes::creamy_horse_head_mount);
    public static final Parts DARK_BROWN_HORSE = register("regular_dark_brown_horse_carcass", "drained_regular_dark_brown_horse_carcass", "dark_brown_horse_head", "dark_brown_horse_head_mount",
        WildlifeShapes::regular_dark_brown_horse_carcass, WildlifeShapes::drained_regular_dark_brown_horse_carcass, WildlifeShapes::dark_brown_horse_head, WildlifeShapes::dark_brown_horse_head_mount);
    public static final Parts GRAY_HORSE = register("regular_gray_horse_carcass", "drained_gray_horse_carcass", "gray_horse_head", "gray_horse_head_mount",
        WildlifeShapes::regular_gray_horse_carcass, WildlifeShapes::drained_gray_horse_carcass, WildlifeShapes::gray_horse_head, WildlifeShapes::gray_horse_head_mount);
    public static final Parts WHITE_HORSE = register("regular_white_horse_carcass", "drained_white_horse_carcass", "white_horse_head", "white_horse_head_mount",
        WildlifeShapes::regular_white_horse_carcass, WildlifeShapes::drained_white_horse_carcass, WildlifeShapes::white_horse_head, WildlifeShapes::white_horse_head_mount);
    public static final Parts FOX = register("fox_carcass", "drained_fox_carcass", "fox_head", "fox_head_mount",
        WildlifeShapes::fox_carcass, WildlifeShapes::drained_fox_carcass, WildlifeShapes::fox_head, WildlifeShapes::fox_head_mount);
    public static final Parts SNOW_FOX = register("snow_fox_carcass", "drained_snowfox_carcass", "snow_fox_head", "snowy_fox_head_mount",
        WildlifeShapes::snow_fox_carcass, WildlifeShapes::drained_snowfox_carcass, WildlifeShapes::snow_fox_head, WildlifeShapes::snowy_fox_head_mount);
    public static final Parts GOAT = register("goat", WildlifeShapes::goat_carcass,
        WildlifeShapes::drained_goat_carcass, WildlifeShapes::goat_head, WildlifeShapes::goat_head_mount);
    public static final Parts CAMEL = register("camel", WildlifeShapes::camel_carcass,
        WildlifeShapes::drained_camel_carcass, WildlifeShapes::camel_head, WildlifeShapes::camel_head_mount);
    public static final Parts DONKEY = register("donkey", WildlifeShapes::donkey_carcass,
        WildlifeShapes::drained_donkey_carcass, WildlifeShapes::donkey_head, WildlifeShapes::donkey_head_mount);
    public static final Parts MULE = register("mule", WildlifeShapes::mule_carcass,
        WildlifeShapes::drained_mule_carcass, WildlifeShapes::mule_head, WildlifeShapes::mule_head_mount);
    public static final Parts RED_MOOSHROOM = register("red_mooshroom", WildlifeShapes::red_mooshroom_carcass,
        WildlifeShapes::drained_red_mooshroom_carcass, WildlifeShapes::red_mooshroom_head, WildlifeShapes::red_mooshroom_head_mount);
    public static final Parts BROWN_MOOSHROOM = register("brown_mooshroom", WildlifeShapes::brown_mooshroom_carcass,
        WildlifeShapes::drained_brown_mooshroom_carcass, WildlifeShapes::brown_mooshroom_head, WildlifeShapes::brown_mooshroom_head_mount);
    public static final Parts CREAMY_LLAMA = register("creamy_llama", WildlifeShapes::creamy_llama_carcass,
        WildlifeShapes::drained_creamy_llama_carcass, WildlifeShapes::creamy_llama_head, WildlifeShapes::creamy_llama_head_mount);
    public static final Parts WHITE_LLAMA = register("white_llama", WildlifeShapes::white_llama_carcass,
        WildlifeShapes::drained_white_llama_carcass, WildlifeShapes::white_llama_head, WildlifeShapes::white_llama_head_mount);
    public static final Parts BROWN_LLAMA = register("brown_llama", WildlifeShapes::brown_llama_carcass,
        WildlifeShapes::drained_brown_llama_carcass, WildlifeShapes::brown_llama_head, WildlifeShapes::brown_llama_head_mount);
    public static final Parts GRAY_LLAMA = register("gray_llama", WildlifeShapes::gray_llama_carcass,
        WildlifeShapes::drained_gray_llama_carcass, WildlifeShapes::gray_llama_head, WildlifeShapes::gray_llama_head_mount);

    private ButcheryWildlife() {}

    public static void initialize() {
        ButcheryAmphibious.initialize();
        ButcheryCompanions.initialize();
        ButcheryHostiles.initialize();
        ButcheryUndead.initialize();
        ButcheryHumanoids.initialize();
        ButcherySkeletons.initialize();
        ButcheryWildHostiles.initialize();
        ButcheryEnderman.initialize();
        ButcheryRemainingCreatures.initialize();
        drainedType = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.parse("butchery:wildlife_drained_carcass"),
            FabricBlockEntityTypeBuilder.create((pos, state) -> new AnimalPartsBlock.CarcassData(drainedType(), pos, state),
                DRAINED.toArray(Block[]::new)).build());
        ButcheryModBlocks.register("goat_rug", properties -> new AnimalPartsBlock(properties.sound(SoundType.WOOL), WildlifeShapes::goat_rug), 64);
        ButcheryModBlocks.register("panda_rug", properties -> new AnimalPartsBlock(properties.sound(SoundType.WOOL), WildlifeShapes::panda_rug), 64);
        ButcheryModBlocks.register("polarbear_rug", properties -> new AnimalPartsBlock(properties.sound(SoundType.WOOL), WildlifeShapes::polarbear_rug), 64);
    }

    private static Parts register(String path, Function<BlockState, VoxelShape> rawShape, Function<BlockState, VoxelShape> drainedShape,
            Function<BlockState, VoxelShape> headShape, Function<BlockState, VoxelShape> mountShape) {
        String rawId = path + "_carcass";
        return register(rawId, "drained_" + rawId, path + "_head", path + "_head_mount", rawShape, drainedShape, headShape, mountShape);
    }

    private static Parts register(String rawId, String drainedId, String headId, String mountId,
            Function<BlockState, VoxelShape> rawShape, Function<BlockState, VoxelShape> drainedShape,
            Function<BlockState, VoxelShape> headShape, Function<BlockState, VoxelShape> mountShape) {
        Parts parts = registerCarcasses(rawId, drainedId, rawShape, settings -> drainedId.equals("drained_zombie_horse_carcass")
            ? new AnimalPartsBlock.DrainedZombieHorse(settings, drainedShape) : new AnimalPartsBlock.Drained(settings, drainedShape));
        registerHead(headId, mountId, headShape, mountShape);
        return parts;
    }

    static Parts registerCarcasses(String rawId, String drainedId, Function<BlockState, VoxelShape> rawShape,
            Function<BlockBehaviour.Properties, AnimalPartsBlock.Drained> drainedFactory) {
        return registerCarcasses(rawId, rawId, drainedId, drainedId, rawShape, drainedFactory);
    }

    static Parts registerCarcasses(String rawId, String rawItem, String drainedId, String drainedItem,
            Function<BlockState, VoxelShape> rawShape, Function<BlockBehaviour.Properties, AnimalPartsBlock.Drained> drainedFactory) {
        var raw = ButcheryModBlocks.register(rawId, rawItem, properties -> new AnimalPartsBlock.Raw(
            properties.sound(SoundType.HONEY_BLOCK).strength(1, 10), rawShape, rawId.equals("sniffer_carcass_block")), 8);
        var drained = ButcheryModBlocks.register(drainedId, drainedItem,
            properties -> drainedFactory.apply(properties.sound(SoundType.HONEY_BLOCK).strength(1, 10)), 8);
        DRAINED.add(drained);
        TYPES.put(raw, Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", rawId),
            FabricBlockEntityTypeBuilder.create((pos, state) -> new AnimalPartsBlock.CarcassData(carcassType(raw), pos, state), raw).build()));
        return new Parts(raw, drained);
    }

    static AnimalPartsBlock.Drained registerDrained(String id,
            Function<BlockBehaviour.Properties, AnimalPartsBlock.Drained> factory) {
        var drained = ButcheryModBlocks.register(id,
            properties -> factory.apply(properties.sound(SoundType.HONEY_BLOCK).strength(1, 10)), 8);
        DRAINED.add(drained);
        return drained;
    }

    static Block registerHead(String headId, String mountId, Function<BlockState, VoxelShape> headShape,
            Function<BlockState, VoxelShape> mountShape) {
        var head = ButcheryModBlocks.register(headId, properties -> new AnimalPartsBlock(
            properties.sound(SoundType.HONEY_BLOCK).strength(1, 10), headShape), 64);
        var mount = ButcheryModBlocks.register(mountId, properties -> new AnimalPartsBlock(
            properties.sound(SoundType.WOOD).strength(1, 10), mountShape), 64);
        MOUNTS.put(head.asItem(), mount.asItem());
        return head;
    }

    public static BlockEntityType<AnimalPartsBlock.CarcassData> carcassType(Block block) {
        return TYPES.get(block);
    }

    public static BlockEntityType<AnimalPartsBlock.CarcassData> drainedType() {
        return drainedType;
    }

    public static void registerMount(Item head, Item mount) {
        MOUNTS.put(head, mount);
    }

    public static ItemStack mountFor(ItemStack head) {
        Item item = MOUNTS.get(head.getItem());
        return item == null ? ItemStack.EMPTY : new ItemStack(item);
    }

    public static boolean needsLargeMount(ItemStack head) {
        var path = BuiltInRegistries.ITEM.getKey(head.getItem()).getPath();
        return switch (path) {
            case "panda_head", "hoglin_head", "zoglin_head", "ravager_head",
                "iron_golem_head", "repaired_iron_golem_head" -> true;
            default -> false;
        };
    }

    public static boolean needsSmallMount(ItemStack head) {
        var id = BuiltInRegistries.ITEM.getKey(head.getItem());
        if (!id.getNamespace().equals("butchery")) return false;
        return switch (id.getPath()) {
            case "bat_head", "silverfish_head", "endermite_head" -> true;
            default -> false;
        };
    }
}


