package net.mcreator.butchery.init;

import net.mcreator.butchery.config.ButcheryConfig;
import java.util.Map;
import java.util.function.Function;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.CashRegisterBlock;
import net.mcreator.butchery.block.SaltBasinBlock;
import net.mcreator.butchery.block.WorkshopFixtures;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcheryWorkshop {
    private static final ResourceLocation DEFAULT_COIN_LOOT = ResourceLocation.withDefaultNamespace("chests/end_city_treasure");
    private static ResourceKey<LootTable> coinLoot = ResourceKey.create(Registries.LOOT_TABLE, DEFAULT_COIN_LOOT);

    public static final SaltBasinBlock BASIN = register("basin", props -> new SaltBasinBlock(props, WorkshopShapes::basin));
    public static final CashRegisterBlock REGISTER = register("cash_register_block", props ->
        new CashRegisterBlock(props, WorkshopShapes::cashRegisterBlock));
    public static final Item REGISTER_ITEM = Items.registerItem(ResourceKey.create(Registries.ITEM, id("cash_register")),
        props -> new BlockItem(REGISTER, props.useItemDescriptionPrefix()));
    public static final Item COIN = Items.registerItem(ResourceKey.create(Registries.ITEM, id("coin")), Item::new);

    public static final BlockEntityType<SaltBasinBlock.BasinData> BASIN_DATA = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
        id("basin"), FabricBlockEntityTypeBuilder.create(SaltBasinBlock.BasinData::new, BASIN).build());
    public static final BlockEntityType<CashRegisterBlock.RegisterData> REGISTER_DATA = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE,
        id("cash_register_block"), FabricBlockEntityTypeBuilder.create(CashRegisterBlock.RegisterData::new, REGISTER).build());

    public static final Block SALT_FORMATION_TIP = formation("salt_formation_tip", Block.box(6, 0, 6, 10, 8, 10));
    public static final Block SALT_FORMATION_BASE = formation("salt_formation_base", Block.box(0, 0, 0, 16, 16, 16));
    public static final Block SALT_FORMATION_FRUSTUM = formation("salt_formation_frustum", Block.box(0, 0, 0, 16, 16, 16));
    public static final Block SALT_FORMATION_MIDDLE = formation("salt_formation_middle", Block.box(6, 0, 6, 10, 8, 10));

    public static final Block EMPTY_DRAGON_TRIMMED = trophy("empty_dragon_trimmed_head_mount");
    public static final Block EMPTY_WARDEN_TRIMMED = trophy("empty_warden_trimmed_head_mount");
    private static final Block DRAGON_TRIMMED = dragonTrophy("trimmed_ender_dragon_head_mount");
    private static final Block WARDEN_TRIMMED = trophy("trimmed_warden_head_mount");
    private static final Block WARDEN_HEAD = decoration("warden_head", SoundType.STONE, WorkshopShapes::wardenHead);

    private static final Map<Item, WorkshopFixtures.Sausage> SAUSAGES = Map.of(
        ButcheryModItems.RAW_SAUSAGE, sausage("raw_sausages"),
        ButcheryModItems.RAW_BLOOD_SAUSAGE, sausage("raw_blood_sausages"),
        ButcheryModItems.COOKED_SAUSAGE, sausage("cooked_sausages"),
        ButcheryModItems.COOKED_BLOOD_SAUSAGE, sausage("cooked_blood_sausages"));

    private ButcheryWorkshop() {}

    public static void initialize() {
        register("skin_rack", props -> new WorkshopFixtures.Rack(props.sound(SoundType.WOOD), WorkshopShapes::skinRack));
        register("jar", props -> new WorkshopFixtures.Jar(props.sound(SoundType.GLASS).strength(0.3F), WorkshopShapes::jar));
        register("spike_trap", props -> new WorkshopFixtures.SpikeTrap(props.instrument(NoteBlockInstrument.BASEDRUM), WorkshopShapes::canopyBlack));
        register("blood_splatter", props -> new WorkshopFixtures.BloodSplatter(props, WorkshopShapes::bloodSplatter));
        register("plastic_sheet", props -> new WorkshopFixtures.Plastic(props, WorkshopShapes::plasticSheet));
        register("plastic_sheet_corner", props -> new WorkshopFixtures.Plastic(props, WorkshopShapes::plasticSheetCorner));
        decoration("floorstanding_sign", SoundType.WOOD, state -> Block.box(0, 0, 0, 16, 16, 16));
        decoration("bone_barrel", SoundType.WOOD, state -> Block.box(0, 0, 0, 16, 16, 16));
        decoration("butcher_statue", SoundType.STONE, WorkshopShapes::butcherStatue);
        decoration("cling_film", SoundType.STONE, WorkshopShapes::clingFilm);
        decoration("photos", SoundType.STONE, WorkshopShapes::photos);
        for (String color : new String[]{"black", "blue", "brown", "cyan", "gray", "green", "light_blue", "light_gray",
                "lime", "magenta", "orange", "pink", "purple", "red", "yellow"}) {
            decoration("canopy_" + color, SoundType.WOOL, WorkshopShapes::canopyBlack);
        }

        var bricks = register("diorite_bricks", props -> new Block(props.instrument(NoteBlockInstrument.BASEDRUM)));
        register("diorite_brick_stairs", props -> new StairBlock(bricks.defaultBlockState(), props.instrument(NoteBlockInstrument.BASEDRUM)));
        register("diorite_brick_slab", props -> new SlabBlock(props.instrument(NoteBlockInstrument.BASEDRUM)));
        register("diorite_brick_wall", props -> new WallBlock(props.forceSolidOn().instrument(NoteBlockInstrument.BASEDRUM)));
        ButcheryModBlocks.register("dragon_scale_block", props -> new WorkshopFixtures.FacingCube(
            props.strength(1, 10).instrument(NoteBlockInstrument.BASEDRUM)), 64);
        ButcheryModBlocks.register("salt_block", props -> new WorkshopFixtures.FacingCube(
            props.sound(SoundType.SAND).strength(1, 0.5F)), 64);

        ButcheryWildlife.registerMount(Items.DRAGON_HEAD, dragonTrophy("ender_dragon_head_mount").asItem());
        ButcheryWildlife.registerMount(WARDEN_HEAD.asItem(), trophy("warden_head_mount").asItem());
        FluidStorage.SIDED.registerForBlockEntity((data, side) -> data.tank, BASIN_DATA);
        loadSettings();
        FrogBalloonRewards.initialize();
    }

    public static WorkshopFixtures.Sausage sausageFor(Item item) { return SAUSAGES.get(item); }
    public static ResourceKey<LootTable> coinLoot() { return coinLoot; }
    public static boolean usesLargeBlank(ItemStack head) { return head.is(Items.DRAGON_HEAD) || head.is(WARDEN_HEAD.asItem()); }
    public static boolean isTrimmedBlank(ItemStack stack) { return stack.is(EMPTY_DRAGON_TRIMMED.asItem()) || stack.is(EMPTY_WARDEN_TRIMMED.asItem()); }
    public static ItemStack trimmedMount(ItemStack head, ItemStack blank) {
        if (head.is(Items.DRAGON_HEAD) && blank.is(EMPTY_DRAGON_TRIMMED.asItem())) return new ItemStack(DRAGON_TRIMMED);
        if (head.is(WARDEN_HEAD.asItem()) && blank.is(EMPTY_WARDEN_TRIMMED.asItem())) return new ItemStack(WARDEN_TRIMMED);
        return ItemStack.EMPTY;
    }

    private static void loadSettings() {
        var path = ResourceLocation.tryParse(ButcheryConfig.value("coin_loot_table", DEFAULT_COIN_LOOT.toString()));
        if (path != null) coinLoot = ResourceKey.create(Registries.LOOT_TABLE, path);
        if (ButcheryConfig.enabled("salt_generation", true)) {
            BiomeModifications.addFeature(BiomeSelectors.all(), GenerationStep.Decoration.SURFACE_STRUCTURES,
                ResourceKey.create(Registries.PLACED_FEATURE, id("saltdiscgeneration")));
        }
    }

    private static WorkshopFixtures.Sausage sausage(String path) {
        return register(path, props -> new WorkshopFixtures.Sausage(props, WorkshopShapes::rawSausages));
    }

    private static Block formation(String path, VoxelShape shape) {
        return register(path, props -> new WorkshopFixtures.SaltFormation(props.strength(1), shape));
    }

    private static Block dragonTrophy(String path) {
        return register(path, props -> new WorkshopFixtures.DragonTrophy(props.sound(SoundType.WOOD),
            WorkshopShapes::emptyDragonTrimmedHeadMount));
    }

    private static Block trophy(String id) {
        return decoration(id, SoundType.WOOD, WorkshopShapes::emptyDragonTrimmedHeadMount);
    }

    private static Block decoration(String path, SoundType sound, Function<BlockState, VoxelShape> shape) {
        return register(path, props -> new AnimalPartsBlock(props.sound(sound), shape));
    }

    private static <T extends Block> T register(String path, Function<BlockBehaviour.Properties, T> factory) {
        return ButcheryModBlocks.register(path,
            props -> factory.apply(props.strength(1, 10).noOcclusion().isRedstoneConductor((state, level, pos) -> false)), 64);
    }

    private static ResourceLocation id(String path) { return ResourceLocation.fromNamespaceAndPath("butchery", path); }
}

