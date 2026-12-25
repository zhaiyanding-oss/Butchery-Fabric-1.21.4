package net.mcreator.butchery.config;

import com.mojang.logging.LogUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Properties;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.MushroomCow;

public final class ButcheryConfig {
    private static final Properties SETTINGS = new Properties();

    private ButcheryConfig() {}

    public static void initialize() {
        var file = FabricLoader.getInstance().getConfigDir().resolve("butchery.properties");
        SETTINGS.clear();
        try {
            if (Files.notExists(file)) {
                Files.createDirectories(file.getParent());
                Files.writeString(file, """
                    # Restart the client or server after editing.
                    show_hints=true
                    specific_tools=true
                    instant_bleed=false
                    organs=true
                    weighted_carcasses=true
                    looting_enchantment=true
                    blood_puddle=true
                    blood_spread=true
                    # Use carcass.<entity ID path>=false to disable an individual drop.
                    # Mooshroom variants: carcass.red_mooshroom and carcass.brown_mooshroom.
                    player_corpses=true
                    salt_generation=true
                    sulfur_generation=true
                    farmers_delight=false
                    coin_loot_table=minecraft:chests/end_city_treasure
                    """);
            }
            try (var reader = Files.newBufferedReader(file)) {
                SETTINGS.load(reader);
            }
        } catch (IOException | IllegalArgumentException ex) {
            LogUtils.getLogger().warn("Could not read Butchery configuration at {}", file, ex);
        }
    }

    public static String value(String key, String fallback) {
        return SETTINGS.getProperty(key, fallback).strip();
    }

    public static boolean enabled(String key, boolean fallback) {
        String raw = value(key, "");
        if (raw.equalsIgnoreCase("true")) return true;
        if (raw.equalsIgnoreCase("false")) return false;
        return fallback;
    }

    public static boolean playerCorpsesEnabled() { return enabled("player_corpses", true) && carcassEnabled(EntityType.PLAYER); }
    public static boolean specificTools() { return enabled("specific_tools", true); }
    public static boolean sulfurOreEnabled() { return enabled("sulfur_generation", true); }

    public static boolean carcassEnabled(EntityType<?> type) {
        var id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
        return enabled("carcass." + id, enabled("carcass." + id.getPath(), true));
    }

    public static boolean mooshroomEnabled(MushroomCow cow) {
        return enabled(cow.getVariant() == MushroomCow.Variant.BROWN ? "carcass.brown_mooshroom" : "carcass.red_mooshroom", true);
    }
}
