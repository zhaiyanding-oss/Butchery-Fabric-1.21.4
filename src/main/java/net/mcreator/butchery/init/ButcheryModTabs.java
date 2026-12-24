package net.mcreator.butchery.init;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.mcreator.butchery.ButcheryFabric;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ButcheryModTabs {
    private ButcheryModTabs() {
    }

    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath(ButcheryFabric.MOD_ID, "butchery"),
            FabricItemGroup.builder()
                .title(Component.translatable("item_group.butchery.butchery"))
                .icon(() -> new ItemStack(ButcheryModItems.IRON_CLEAVER))
                .displayItems((parameters, output) -> {
                    Set<Item> items = new LinkedHashSet<>(List.of(
                        ButcheryModBlocks.HOOK.asItem(), ButcheryModBlocks.ROPE.asItem(),
                        ButcheryModItems.BONE_CLEAVER, ButcheryModItems.BONE_SKINNING_KNIFE,
                        ButcheryModBlocks.COW_CARCASS.asItem(), ButcheryModBlocks.PIG_CARCASS.asItem(),
                        ButcheryModBlocks.SHEEP_CARCASS.asItem()
                    ));
                    BuiltInRegistries.ITEM.entrySet().stream()
                        .filter(entry -> entry.getKey().location().getNamespace().equals(ButcheryFabric.MOD_ID))
                        .sorted(java.util.Map.Entry.comparingByKey(java.util.Comparator.comparing(
                            key -> key.location().getPath())))
                        .forEach(entry -> items.add(entry.getValue()));
                    items.forEach(output::accept);
                })
                .build());
    }
}
