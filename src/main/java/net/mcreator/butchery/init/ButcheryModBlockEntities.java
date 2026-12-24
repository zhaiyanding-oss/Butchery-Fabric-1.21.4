package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.block.entity.CowcarcassBlockEntity;
import net.mcreator.butchery.block.entity.DrainedcowcarcassBlockEntity;
import net.mcreator.butchery.block.entity.PigcarcassBlockEntity;
import net.mcreator.butchery.block.entity.DrainedpigcarcassBlockEntity;
import net.mcreator.butchery.block.entity.SheepcarcassBlockEntity;
import net.mcreator.butchery.block.entity.DrainedSheepcarcassBlockEntity;
import net.mcreator.butchery.block.entity.PigheadBlockEntity;
import net.mcreator.butchery.block.entity.ChickencarcassBlockEntity;
import net.mcreator.butchery.block.entity.DrainedchickencarcassBlockEntity;
import net.mcreator.butchery.block.entity.RabbitcarcassBlockEntity;
import net.mcreator.butchery.block.entity.DrainedrabbitcarcassBlockEntity;
import net.mcreator.butchery.block.entity.BloodpuddleBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ButcheryModBlockEntities {
    public static final BlockEntityType<CowcarcassBlockEntity> COW_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "cow_carcass"),
        FabricBlockEntityTypeBuilder.create(CowcarcassBlockEntity::new, ButcheryModBlocks.COW_CARCASS).build());
    public static final BlockEntityType<DrainedcowcarcassBlockEntity> DRAINED_COW_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "drained_cow_carcass"),
        FabricBlockEntityTypeBuilder.create(DrainedcowcarcassBlockEntity::new, ButcheryModBlocks.DRAINED_COW_CARCASS).build());

    public static final BlockEntityType<PigcarcassBlockEntity> PIG_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "pig_carcass"),
        FabricBlockEntityTypeBuilder.create(PigcarcassBlockEntity::new, ButcheryModBlocks.PIG_CARCASS).build());
    public static final BlockEntityType<DrainedpigcarcassBlockEntity> DRAINED_PIG_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "drained_pig_carcass"),
        FabricBlockEntityTypeBuilder.create(DrainedpigcarcassBlockEntity::new, ButcheryModBlocks.DRAINED_PIG_CARCASS).build());
    public static final BlockEntityType<SheepcarcassBlockEntity> SHEEP_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "sheep_carcass"),
        FabricBlockEntityTypeBuilder.create(SheepcarcassBlockEntity::new, ButcheryModBlocks.SHEEP_CARCASS).build());
    public static final BlockEntityType<DrainedSheepcarcassBlockEntity> DRAINED_SHEEP_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "drained_sheep_carcass"),
        FabricBlockEntityTypeBuilder.create(DrainedSheepcarcassBlockEntity::new, ButcheryModBlocks.DRAINED_SHEEP_CARCASS).build());
    public static final BlockEntityType<PigheadBlockEntity> PIG_HEAD = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "pig_head"),
        FabricBlockEntityTypeBuilder.create(PigheadBlockEntity::new, ButcheryModBlocks.PIG_HEAD).build());

    public static final BlockEntityType<ChickencarcassBlockEntity> CHICKEN_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "chicken_carcass"),
        FabricBlockEntityTypeBuilder.create(ChickencarcassBlockEntity::new, ButcheryModBlocks.CHICKEN_CARCASS).build());
    public static final BlockEntityType<DrainedchickencarcassBlockEntity> DRAINED_CHICKEN_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "drained_chicken_carcass"),
        FabricBlockEntityTypeBuilder.create(DrainedchickencarcassBlockEntity::new, ButcheryModBlocks.DRAINED_CHICKEN_CARCASS).build());
    public static final BlockEntityType<RabbitcarcassBlockEntity> RABBIT_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "rabbit_carcass"),
        FabricBlockEntityTypeBuilder.create(RabbitcarcassBlockEntity::new, ButcheryModBlocks.RABBIT_CARCASS).build());
    public static final BlockEntityType<DrainedrabbitcarcassBlockEntity> DRAINED_RABBIT_CARCASS = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "drained_rabbit_carcass"),
        FabricBlockEntityTypeBuilder.create(DrainedrabbitcarcassBlockEntity::new, ButcheryModBlocks.DRAINED_RABBIT_CARCASS).build());
    public static final BlockEntityType<BloodpuddleBlockEntity> BLOOD_PUDDLE = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", "blood_puddle"),
        FabricBlockEntityTypeBuilder.create(BloodpuddleBlockEntity::new, ButcheryModBlocks.BLOOD_PUDDLE).build());
    public static void initialize() {
    }
}



