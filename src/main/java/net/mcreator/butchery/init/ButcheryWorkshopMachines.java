package net.mcreator.butchery.init;

import net.mcreator.butchery.block.WorkshopMachineBlock;
import net.mcreator.butchery.block.WorkshopMachineBlock.MachineData;
import net.mcreator.butchery.menu.WorkshopMachineMenu;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class ButcheryWorkshopMachines {
    private static final String MORTAR_ID = "pestle_and_mortar";
    private static final String FREEZER_ID = "freezer";
    public static final WorkshopMachineBlock MORTAR = ButcheryModBlocks.register(MORTAR_ID, WorkshopMachineBlock::new, 64);
    public static final WorkshopMachineBlock FREEZER = ButcheryModBlocks.register(FREEZER_ID, WorkshopMachineBlock.Freezer::new, 64);
    public static final BlockEntityType<MachineData> MORTAR_ENTITY = registerEntity(MORTAR_ID, MORTAR, false);
    public static final BlockEntityType<MachineData> FREEZER_ENTITY = registerEntity(FREEZER_ID, FREEZER, true);
    public static final MenuType<WorkshopMachineMenu> MORTAR_MENU = registerMenu("pestleandmotargui", false);
    public static final MenuType<WorkshopMachineMenu> FREEZER_MENU = registerMenu("freezerinventory", true);

    private ButcheryWorkshopMachines() {}
    public static void initialize() {}

    private static BlockEntityType<MachineData> registerEntity(String path, WorkshopMachineBlock block, boolean freezer) {
        return Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath("butchery", path),
            WorkshopMachineBlock.createType(block, freezer));
    }

    private static MenuType<WorkshopMachineMenu> registerMenu(String path, boolean freezer) {
        return Registry.register(BuiltInRegistries.MENU, ResourceLocation.fromNamespaceAndPath("butchery", path),
            new MenuType<>((id, player) -> new WorkshopMachineMenu(id, player, freezer), FeatureFlags.DEFAULT_FLAGS));
    }
}
