package net.mcreator.butchery.compat;

import net.fabricmc.loader.api.FabricLoader;
import net.mcreator.butchery.config.ButcheryConfig;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public final class FarmersDelightCompat {
    private static final String MOD_ID = "farmersdelight";
    private static final String OPTION = "farmers_delight";
    private static boolean enabled;

    private FarmersDelightCompat() {}

    public static void initialize() {
        enabled = FabricLoader.getInstance().isModLoaded(MOD_ID) && ButcheryConfig.enabled(OPTION, false);
    }

    public static String chickenLoot(String normalTable) {
        if (enabled && normalTable != null && normalTable.startsWith("chicken_cut_")
                && BuiltInRegistries.ITEM.containsKey(id("chicken_cuts"))) {
            return "fd_" + normalTable;
        }
        return normalTable;
    }

    public static Item mincedBeef(Item fallback) {
        if (!enabled) return fallback;
        return BuiltInRegistries.ITEM.getOptional(id("minced_beef")).orElse(fallback);
    }

    public static String fishLoot(String slice, String normalTable, String compatibleTable) {
        return enabled && BuiltInRegistries.ITEM.containsKey(id(slice)) ? compatibleTable : normalTable;
    }

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}

