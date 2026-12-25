package net.mcreator.butchery.fluid;

import net.mcreator.butchery.config.ButcheryConfig;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.mcreator.butchery.block.BloodgrateBlock;
import net.mcreator.butchery.block.entity.BloodgrateBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;

public final class BloodSystem {
    public static final long DROPLETS_PER_MILLIBUCKET = 81;
    public static final BloodFluid STILL = Registry.register(BuiltInRegistries.FLUID, id("blood"), new BloodFluid.Still(false));
    public static final BloodFluid FLOWING = Registry.register(BuiltInRegistries.FLUID, id("flowing_blood"), new BloodFluid.Flowing(false));
    public static final BloodFluid INFECTED_STILL = Registry.register(BuiltInRegistries.FLUID, id("infected_blood"), new BloodFluid.Still(true));
    public static final BloodFluid INFECTED_FLOWING = Registry.register(BuiltInRegistries.FLUID, id("flowing_infected_blood"), new BloodFluid.Flowing(true));
    public static final LiquidBlock BLOOD = registerBloodBlock("blood", STILL);
    public static final LiquidBlock INFECTED_BLOOD = registerBloodBlock("infected_blood", INFECTED_STILL);
    public static final Item BUCKET = Items.registerItem(ResourceKey.create(Registries.ITEM, id("blood_bucket")),
        properties -> new BucketItem(STILL, properties.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final Item INFECTED_BUCKET = Items.registerItem(ResourceKey.create(Registries.ITEM, id("infected_blood_bucket")),
        properties -> new BucketItem(INFECTED_STILL, properties.craftRemainder(Items.BUCKET).stacksTo(1)));
    public static final BloodgrateBlock GRATE = Registry.register(BuiltInRegistries.BLOCK, id("blood_grate"),
        new BloodgrateBlock(properties("blood_grate")));
    public static final BlockEntityType<BloodgrateBlockEntity> GRATE_ENTITY = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, id("blood_grate"),
        FabricBlockEntityTypeBuilder.create(BloodgrateBlockEntity::new, GRATE).build());

    public static void initialize() {
        Items.registerBlock(GRATE);
        FluidStorage.SIDED.registerForBlockEntity((grate, direction) -> grate.tank(), GRATE_ENTITY);
    }

    private static LiquidBlock registerBloodBlock(String path, BloodFluid fluid) {
        return Registry.register(BuiltInRegistries.BLOCK, id(path),
            new LiquidBlock(fluid, properties(path).mapColor(MapColor.WATER).strength(10).noCollission()
                .noLootTable().liquid().pushReaction(PushReaction.DESTROY).sound(SoundType.EMPTY).replaceable()) {
                    @Override public int getLightBlock(BlockState state) { return 5; }
                });
    }

    public static void collect(ServerLevel level, BlockPos carcass, int maxDepth, boolean infected) {
        collect(level, carcass, maxDepth, infected, 50);
    }

    public static void collect(ServerLevel level, BlockPos carcass, int maxDepth, boolean infected, int millibuckets) {
        for (int depth = 1; depth <= maxDepth; depth++) {
            BlockPos pos = carcass.below(depth);
            if (level.getBlockEntity(pos) instanceof BloodgrateBlockEntity grate
                && level.getBlockState(pos).getValue(BloodgrateBlock.BLOCKSTATE) == 0) {
                try (Transaction transaction = Transaction.openOuter()) {
                    grate.tank().insert(FluidVariant.of(infected ? INFECTED_STILL : STILL), millibuckets * DROPLETS_PER_MILLIBUCKET, transaction);
                    transaction.commit();
                }
                return;
            }
        }
    }

    public static void placePuddle(ServerLevel level, BlockPos carcass) {
        if (!ButcheryConfig.enabled("blood_puddle", true)) return;
        var puddle = net.mcreator.butchery.init.ButcheryModBlocks.BLOOD_PUDDLE;
        for (int depth = 1; depth <= 16; depth++) {
            if (level.getBlockState(carcass.below(depth)).is(GRATE)) return;
        }
        for (int depth = 1; depth <= 16; depth++) {
            BlockPos pos = carcass.below(depth);
            if (!level.isEmptyBlock(pos)) return;
            BlockState floor = level.getBlockState(pos.below());
            if (floor.isAir()) continue;
            if (!floor.is(puddle) && level.setBlockAndUpdate(pos, puddle.defaultBlockState())
                && level.getBlockEntity(pos) instanceof net.mcreator.butchery.block.entity.BloodpuddleBlockEntity source) {
                source.startSpreading(level, pos);
            }
            return;
        }
    }

    private static BlockBehaviour.Properties properties(String path) {
        return BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id(path)));
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath("butchery", path);
    }
}


