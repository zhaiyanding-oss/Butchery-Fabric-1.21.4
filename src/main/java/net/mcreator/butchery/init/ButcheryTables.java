package net.mcreator.butchery.init;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.ButcheryFabric;
import net.mcreator.butchery.block.ButchersCounterBlock;
import net.mcreator.butchery.block.ButchersTableBlock;
import net.mcreator.butchery.block.entity.ButchersTableBlockEntity;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ButcheryTables {
    private static final Map<ButchersTableBlock, BlockEntityType<ButchersTableBlockEntity>> TYPES = new HashMap<>();

    private ButcheryTables() {}

    public static void initialize() {
        for (String material : List.of("oak", "acacia", "birch", "crimson", "dark_oak", "jungle",
                "mangrove", "spruce", "warped", "metal")) {
            registerContainer(material + "_butchers_table",
                material.equals("metal") ? ButchersTableBlock.Metal::new : ButchersTableBlock::new);
        }
        for (String material : List.of("oak", "acacia", "birch", "crimson", "dark_oak", "jungle", "spruce", "warped")) {
            registerContainer(material + "_butcher_display", ButchersTableBlock.Display::new);
            ButcheryModBlocks.register(material + "_counter", ButchersCounterBlock::new, 64);
        }
    }

    private static void registerContainer(String path, Function<BlockBehaviour.Properties, ButchersTableBlock> factory) {
        ButchersTableBlock block = ButcheryModBlocks.register(path, factory, 64);
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(ButcheryFabric.MOD_ID, path);
        TYPES.put(block, Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, id,
            FabricBlockEntityTypeBuilder.create((pos, state) -> new ButchersTableBlockEntity(entityType(block), pos, state),
                block).build()));
    }
    public static BlockEntityType<ButchersTableBlockEntity> entityType(ButchersTableBlock block) {
        return TYPES.get(block);
    }
}

