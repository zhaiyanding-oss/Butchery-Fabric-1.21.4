package net.mcreator.butchery.init;

import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.mcreator.butchery.block.AnimalPartsBlock;
import net.mcreator.butchery.block.TaxidermyTableBlock;
import net.mcreator.butchery.menu.TaxidermyMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ButcheryTaxidermy {
    public static final AnimalPartsBlock BLANK = ButcheryModBlocks.register("empty_head_mount",
        properties -> new AnimalPartsBlock(properties.sound(SoundType.WOOD).strength(1, 10), WildlifeShapes::empty_head_mount), 64);
    public static final AnimalPartsBlock LARGE_BLANK = ButcheryModBlocks.register("large_empty_head_mount",
        properties -> new AnimalPartsBlock(properties.sound(SoundType.WOOD).strength(1, 10), WildlifeShapes::large_empty_head_mount), 64);
    public static final AnimalPartsBlock SMALL_BLANK = ButcheryModBlocks.register("small_empty_head_mount",
        properties -> new AnimalPartsBlock(properties.sound(SoundType.WOOD).strength(1, 10), WildlifeShapes::small_empty_head_mount), 64);
    public static final TaxidermyTableBlock TABLE = ButcheryModBlocks.register("taxidermy_table",
        properties -> new TaxidermyTableBlock(properties.sound(SoundType.WOOD).strength(1, 10)), 64);
    public static final BlockEntityType<TaxidermyTableBlock.TableData> ENTITY = Registry.register(
        BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.parse("butchery:taxidermy_table"),
        FabricBlockEntityTypeBuilder.create(TaxidermyTableBlock.TableData::new, TABLE).build());
    public static final MenuType<TaxidermyMenu> MENU = Registry.register(BuiltInRegistries.MENU,
        ResourceLocation.parse("butchery:taxidermystationgui"), new MenuType<>(TaxidermyMenu::new, FeatureFlags.DEFAULT_FLAGS));

    private ButcheryTaxidermy() {}
    public static void initialize() {}
}
