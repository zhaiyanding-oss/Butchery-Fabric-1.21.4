package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.block.MeatgrinderBlock;
import net.mcreator.butchery.block.entity.MeatgrinderBlockEntity;
import net.mcreator.butchery.menu.MeatGrinderMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ButcheryGrinder {
    private static final ResourceLocation ID = ResourceLocation.parse("butchery:meat_grinder");
    public static final MeatgrinderBlock BLOCK = ButcheryModBlocks.register(ID.getPath(), MeatgrinderBlock::new, 64);
    public static final BlockEntityType<MeatgrinderBlockEntity> ENTITY = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ID, FabricBlockEntityTypeBuilder.create(MeatgrinderBlockEntity::new, BLOCK).build());
    public static final MenuType<MeatGrinderMenu> MENU = Registry.register(BuiltInRegistries.MENU,
        ResourceLocation.parse("butchery:meatgrindergui"), new MenuType<>(MeatGrinderMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static void initialize() {}
}
