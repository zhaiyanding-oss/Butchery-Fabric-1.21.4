package net.mcreator.butchery.compat;

import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import org.slf4j.Logger;

public final class FarmersDelightCompat {
    private static final Logger LOGGER = LogUtils.getLogger();
    private static final String MOD_ID = "farmersdelight";
    private static final String OPTION = "farmers_delight";
    private static boolean enabled;

    private FarmersDelightCompat() {}

    public static void initialize() {
        var loader = FabricLoader.getInstance();
        var file = loader.getConfigDir().resolve("butchery.properties");
        Properties settings = new Properties();
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                Files.writeString(file, """
                    # Use Farmer's Delight chicken cuts, fish slices and minced beef. Restart after editing.
                    farmers_delight=false
                    """);
            }
            try (var reader = Files.newBufferedReader(file)) {
                settings.load(reader);
            }
        } catch (IOException | IllegalArgumentException ex) {
            LOGGER.warn("Could not read Butchery configuration at {}", file, ex);
        }
        enabled = loader.isModLoaded(MOD_ID)
            && Boolean.parseBoolean(settings.getProperty(OPTION, "false").strip());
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
