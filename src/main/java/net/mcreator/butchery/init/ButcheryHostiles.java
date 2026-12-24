package net.mcreator.butchery.init;

import java.util.List;
import java.util.function.Function;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.ArthropodCarcassBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

public final class ButcheryHostiles {
    public static final ButcheryWildlife.Parts CREEPER = ButcheryWildlife.registerCarcasses(
        "creeper_carcass", "drained_creeper_carcass", HostileShapes::creeper,
        props -> new AnimalPartsBlock.Drained(props, HostileShapes::drainedCreeper));
    private static final VoxelShape BRAIN_SHAPE = Block.box(4.6, 0, 4, 11.7, 5.4, 13);
    public static final Block BRAIN = ButcheryModBlocks.register("brain", props ->
        new AnimalPartsBlock(props.sound(SoundType.HONEY_BLOCK).strength(1, 10), state -> BRAIN_SHAPE), 64);

    private record Carcass(EntityType<?> type, TagKey<EntityType<?>> common, TagKey<EntityType<?>> forge, ArthropodCarcassBlock block) {}

    private static final List<Carcass> ARTHROPODS = List.of(
        arthropod("cave_spider", EntityType.CAVE_SPIDER, HostileShapes::caveSpider, HostileShapes::caveSpiderHead,
            HostileShapes::caveSpiderMount, true),
        arthropod("spider", EntityType.SPIDER, HostileShapes::spider, HostileShapes::spiderHead, HostileShapes::spiderMount, true),
        arthropod("silverfish", EntityType.SILVERFISH, HostileShapes::silverfish, HostileShapes::silverfishHead,
            HostileShapes::silverfishMount, false),
        arthropod("endermite", EntityType.ENDERMITE, HostileShapes::endermite, HostileShapes::endermiteHead,
            HostileShapes::endermiteMount, false));

    private ButcheryHostiles() {}

    static void initialize() {
        Block mount = ButcheryModBlocks.register("creeper_head_mount", props ->
            new AnimalPartsBlock(props.sound(SoundType.WOOD).strength(1, 10), HostileShapes::creeperMount), 64);
        ButcheryWildlife.registerMount(Items.CREEPER_HEAD, mount.asItem());
    }

    public static ArthropodCarcassBlock forVictim(EntityType<?> type) {
        for (Carcass entry : ARTHROPODS) {
            if (type == entry.type() || type.is(entry.common()) || type.is(entry.forge())) return entry.block();
        }
        return null;
    }

    public static boolean isCreeper(EntityType<?> type) {
        return type == EntityType.CREEPER || type.is(CREEPERS) || type.is(FORGE_CREEPERS);
    }

    private static final TagKey<EntityType<?>> CREEPERS = mobTag("c", "creeper");
    private static final TagKey<EntityType<?>> FORGE_CREEPERS = mobTag("forge", "creeper");

    private static TagKey<EntityType<?>> mobTag(String namespace, String family) {
        return TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(namespace, family));
    }

    private static Carcass arthropod(String id, EntityType<?> type, Function<BlockState, VoxelShape> body,
            Function<BlockState, VoxelShape> head, Function<BlockState, VoxelShape> mount, boolean spider) {
        var block = ButcheryModBlocks.register(id + "_carcass",
            props -> spider ? new ArthropodCarcassBlock.Spider(props, body, id) : new ArthropodCarcassBlock(props, body, id), 16);
        ButcheryWildlife.registerHead(id + "_head", id + "_head_mount", head, mount);
        return new Carcass(type, mobTag("c", id), mobTag("forge", id), block);
    }
}
