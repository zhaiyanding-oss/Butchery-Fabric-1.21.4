package net.mcreator.butchery.init;

import java.util.Comparator;
import java.util.List;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.mcreator.butchery.ButcheryFabric;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ButcheryModTabs {
    private static final List<String> WORKFLOW = List.of(
        "hook", "rope", "blood_grate", "oak_butchers_table", "skin_rack",
        "meat_grinder", "wooden_spit_rotisserie", "freezer", "taxidermy_table",
        "metal_tray", "basin", "pestle_and_mortar", "sausage_attachment",
        "cash_register", "cash_register_block", "sponge", "rag", "spike_trap");
    private static final List<String> HAND_TOOLS = List.of("cleaver", "skinning_knife", "hacksaw", "hammer");
    private static final List<String> TIERS = List.of("bone", "copper", "iron", "gold", "diamond", "netherite");
    private static final List<String> FIRST_ANIMALS = List.of("cow", "pig", "sheep", "chicken", "rabbit", "goat");
    private static final List<String> MOUNT_BLANKS = List.of("small_empty_head_mount", "empty_head_mount",
        "large_empty_head_mount", "empty_dragon_trimmed_head_mount", "empty_warden_trimmed_head_mount");
    private static final List<String> CARCASS_ALIASES = List.of(
        "drained_villager", "drained_zombie_villager", "iron_golem", "repaired_irongolem", "pufferfish",
        "iron_golem_body", "iron_golem_arms", "iron_golem_legs",
        "repaired_iron_golem_body", "repaired_iron_golem_arms", "repaired_iron_golem_legs");
    private static final List<String> DECORATIONS = List.of(
        "butcher_statue", "floorstanding_sign", "photos", "blood_splatter",
        "cling_film", "plastic_sheet", "plastic_sheet_corner", "jar", "dragon_scale_block");

    private ButcheryModTabs() {}

    public static void initialize() {
        registerTab("butchery", "tools", Group.TOOLS, ButcheryModItems.IRON_CLEAVER);
        registerTab("butcherycarcasses", "carcasses", Group.CARCASSES, ButcheryModBlocks.COW_CARCASS.asItem());
        registerTab("butchery_food", "food", Group.FOOD, ButcheryModItems.COOKED_BEEF_MINCE);
        registerTab("butchery_blocks", "decorations", Group.DECORATIONS, ButcheryModBlocks.COW_HEAD.asItem());
        registerTab("butchery_items", "materials", Group.MATERIALS, ButcheryModItems.SALT);
    }

    private static void registerTab(String path, String label, Group group, Item icon) {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(ButcheryFabric.MOD_ID, path),
            FabricItemGroup.builder()
                .title(Component.translatable("item_group.butchery.butchery_" + label))
                .icon(() -> new ItemStack(icon))
                .displayItems((parameters, output) -> BuiltInRegistries.ITEM.entrySet().stream()
                    .filter(entry -> entry.getKey().location().getNamespace().equals(ButcheryFabric.MOD_ID))
                    .map(entry -> new Entry(entry.getKey().location().getPath(), entry.getValue()))
                    .filter(entry -> category(entry) == group)
                    .sorted(Comparator.comparingInt((Entry entry) -> section(group, entry.path()))
                        .thenComparing(entry -> family(group, entry.path()))
                        .thenComparingInt(entry -> stage(group, entry.path()))
                        .thenComparing(Entry::path))
                    .forEach(entry -> output.accept(entry.item())))
                .build());
    }

    private static Group category(Entry entry) {
        String id = entry.path();
        if (WORKFLOW.contains(id) || toolType(id) >= 0 || id.endsWith("_butchers_table")
                || entry.item().components().has(DataComponents.EQUIPPABLE)) return Group.TOOLS;
        if (isHead(id) || id.endsWith("_rug") || id.endsWith("_counter") || id.endsWith("_butcher_display")
                || id.startsWith("canopy_") || id.startsWith("diorite_brick") || id.endsWith("_barrel")
                || DECORATIONS.contains(id)) return Group.DECORATIONS;
        if (id.contains("carcass") || id.contains("corpse") || id.endsWith("_skeleton") || id.equals("skeleton")
                || id.startsWith("enderdragoncut_") || CARCASS_ALIASES.contains(id)) return Group.CARCASSES;
        if (id.equals("bottle_of_blood") || id.equals("bottle_of_infected_blood")) return Group.MATERIALS;
        if (id.startsWith("raw_") || id.startsWith("cooked_") || id.equals("rawhumanmeat")
                || id.equals("cookedhumanmeat") || id.equals("meat_scraps")
                || entry.item().components().has(DataComponents.FOOD)) return Group.FOOD;
        return Group.MATERIALS;
    }

    private static int section(Group group, String id) {
        return switch (group) {
            case TOOLS -> {
                int position = WORKFLOW.indexOf(id);
                if (position >= 0) yield position;
                int tool = toolType(id);
                if (tool >= 0) yield WORKFLOW.size() + tool;
                yield WORKFLOW.size() + HAND_TOOLS.size() + (id.endsWith("_butchers_table") ? 0 : 1);
            }
            case CARCASSES -> {
                int position = FIRST_ANIMALS.indexOf(carcassFamily(id));
                yield position < 0 ? FIRST_ANIMALS.size() : position;
            }
            case DECORATIONS -> {
                int blank = MOUNT_BLANKS.indexOf(id);
                if (blank >= 0) yield blank;
                if (isHead(id)) yield MOUNT_BLANKS.size();
                if (id.endsWith("_rug")) yield MOUNT_BLANKS.size() + 1;
                yield MOUNT_BLANKS.size() + 2;
            }
            case FOOD -> id.equals("meat_scraps") ? 1 : 0;
            case MATERIALS -> {
                if (id.equals("salt") || id.startsWith("salt_")) yield 0;
                if (id.contains("sulfur") || id.contains("blood")) yield 1;
                if (id.endsWith("_skin") || id.endsWith("_fur") || id.endsWith("_pelt")) yield 2;
                if (id.contains("bone")) yield 3;
                yield 4;
            }
        };
    }

    private static String family(Group group, String id) {
        return switch (group) {
            case TOOLS -> toolType(id) < 0 ? id : "";
            case CARCASSES -> carcassFamily(id);
            case FOOD -> id.replaceFirst("^(raw|cooked)_?", "");
            case DECORATIONS -> isHead(id) ? id.replaceFirst("_head(?:_mount)?$", "") : id;
            case MATERIALS -> id;
        };
    }

    private static int stage(Group group, String id) {
        return switch (group) {
            case TOOLS -> toolType(id) < 0 ? 0 : TIERS.indexOf(id.substring(0, id.indexOf('_')));
            case CARCASSES -> {
                if (id.startsWith("hanging_")) yield 3;
                if (id.startsWith("drained")) yield 1;
                yield id.endsWith("_skeleton") ? 2 : 0;
            }
            case FOOD -> id.startsWith("cooked") ? 1 : 0;
            case DECORATIONS -> id.endsWith("_head_mount") ? 1 : 0;
            case MATERIALS -> 0;
        };
    }

    private static String carcassFamily(String id) {
        return switch (id) {
            case "villager_corpse", "drained_villager" -> "villager";
            case "zombie_villager_corpse", "drained_zombie_villager" -> "zombie_villager";
            case "playercorpse", "drainedplayercorpse" -> "player";
            case "repaired_irongolem", "iron_golem_body", "iron_golem_arms", "iron_golem_legs",
                "repaired_iron_golem_body", "repaired_iron_golem_arms", "repaired_iron_golem_legs" -> "iron_golem";
            default -> id.replaceFirst("^(hanging_)?(drained_)?", "")
                .replaceFirst("(_carcass(?:_headless)?|_corpse|_skeleton)$", "");
        };
    }

    private static int toolType(String id) {
        int separator = id.indexOf('_');
        return separator < 0 ? -1 : HAND_TOOLS.indexOf(id.substring(separator + 1));
    }

    private static boolean isHead(String id) {
        return id.endsWith("_head") || id.endsWith("_head_mount");
    }

    private enum Group { TOOLS, CARCASSES, FOOD, DECORATIONS, MATERIALS }
    private record Entry(String path, Item item) {}
}
