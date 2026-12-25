package net.mcreator.butchery.init;

import java.util.function.Function;
import net.mcreator.butchery.block.CowcarcassBlock;
import net.mcreator.butchery.block.CowheadBlock;
import net.mcreator.butchery.block.DrainedcowcarcassBlock;
import net.mcreator.butchery.block.HookBlock;
import net.mcreator.butchery.block.PigcarcassBlock;
import net.mcreator.butchery.block.DrainedpigcarcassBlock;
import net.mcreator.butchery.block.PigheadBlock;
import net.mcreator.butchery.block.SheepcarcassBlock;
import net.mcreator.butchery.block.DrainedSheepcarcassBlock;
import net.mcreator.butchery.block.SheepheadBlock;
import net.mcreator.butchery.block.RopeBlock;
import net.mcreator.butchery.block.ChickencarcassBlock;
import net.mcreator.butchery.block.DrainedchickencarcassBlock;
import net.mcreator.butchery.block.ChickenheadBlock;
import net.mcreator.butchery.block.RabbitcarcassBlock;
import net.mcreator.butchery.block.DrainedrabbitcarcassBlock;
import net.mcreator.butchery.block.RabbitheadBlock;
import net.mcreator.butchery.block.BloodpuddleBlock;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ButcheryModBlocks {
    public static final CowcarcassBlock COW_CARCASS = register("cow_carcass", CowcarcassBlock::new, 8);
    public static final DrainedcowcarcassBlock DRAINED_COW_CARCASS =
        register("drained_cow_carcass", DrainedcowcarcassBlock::new, 8);
    public static final HookBlock HOOK = register("hook", HookBlock::new, 64);

    public static final CowheadBlock COW_HEAD = register("cow_head", CowheadBlock::new, 64);

    public static final PigcarcassBlock PIG_CARCASS = register("pig_carcass", PigcarcassBlock::new, 16);

    public static final DrainedpigcarcassBlock DRAINED_PIG_CARCASS = register("drained_pig_carcass", DrainedpigcarcassBlock::new, 16);

    public static final PigheadBlock PIG_HEAD = register("pig_head", PigheadBlock::new, 64);

    public static final SheepcarcassBlock SHEEP_CARCASS = register("sheep_carcass", SheepcarcassBlock::new, 16);

    public static final DrainedSheepcarcassBlock DRAINED_SHEEP_CARCASS = register("drained_sheep_carcass", DrainedSheepcarcassBlock::new, 16);

    public static final SheepheadBlock SHEEP_HEAD = register("sheep_head", SheepheadBlock::new, 64);

    public static final RopeBlock ROPE = register("rope", RopeBlock::new, 64);

    public static final ChickencarcassBlock CHICKEN_CARCASS = register("chicken_carcass", ChickencarcassBlock::new, 16);

    public static final DrainedchickencarcassBlock DRAINED_CHICKEN_CARCASS = register("drained_chicken_carcass", DrainedchickencarcassBlock::new, 16);

    public static final ChickenheadBlock CHICKEN_HEAD = register("chicken_head", ChickenheadBlock::new, 64);

    public static final RabbitcarcassBlock RABBIT_CARCASS = register("rabbit_carcass", RabbitcarcassBlock::new, 32);

    public static final DrainedrabbitcarcassBlock DRAINED_RABBIT_CARCASS = register("drained_rabbit_carcass", DrainedrabbitcarcassBlock::new, 32);

    public static final RabbitheadBlock RABBIT_HEAD = register("rabbit_head", RabbitheadBlock::new, 64);

    public static final BloodpuddleBlock BLOOD_PUDDLE = register("blood_puddle", BloodpuddleBlock::new, 64);

    public static void initialize() {
    }

    static <T extends Block> T register(String name, Function<BlockBehaviour.Properties, T> factory, int stackSize) {
        return register(name, name, factory, stackSize);
    }

    static <T extends Block> T register(String name, String itemName, Function<BlockBehaviour.Properties, T> factory, int stackSize) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath("butchery", name);
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id));
        T block = Registry.register(BuiltInRegistries.BLOCK, id, factory.apply(properties));
        var itemId = ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("butchery", itemName));
        Items.registerItem(itemId, props -> new net.minecraft.world.item.BlockItem(block, props),
            new Item.Properties().stacksTo(stackSize).useBlockDescriptionPrefix());
        return block;
    }
}







