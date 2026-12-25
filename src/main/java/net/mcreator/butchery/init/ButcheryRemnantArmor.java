package net.mcreator.butchery.init;

import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;

final class ButcheryRemnantArmor {
    static final ArmorMaterial DRAGON = material("dragon_scale_armor", 40, 4, 6, 9, 4, 18,
        SoundEvents.ARMOR_EQUIP_NETHERITE, 3.5F, 0.1F);
    static final ArmorMaterial TURTLE = material("turtle_shell_armor", 13, 1, 4, 5, 2, 8,
        SoundEvents.ARMOR_EQUIP_LEATHER, 0.5F, 0);
    static final ArmorMaterial FUR = clothing("fur_suit", 15);
    static final ArmorMaterial APRON = clothing("butchers_apron", 3);
    static final ArmorMaterial BLOODY_APRON = clothing("bloody_butchers_apron", 3);

    private ButcheryRemnantArmor() {}

    private static ArmorMaterial clothing(String name, int durability) {
        return material(name, durability, 2, 5, 6, 2, 9, BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.EMPTY), 0, 0);
    }

    private static ArmorMaterial material(String name, int durability, int boots, int legs, int chest, int helmet,
            int enchantment, Holder<SoundEvent> equip, float toughness, float knockbackResistance) {
        return new ArmorMaterial(durability, Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE,
            chest, ArmorType.HELMET, helmet, ArmorType.BODY, chest), enchantment, equip, toughness, knockbackResistance,
            TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("butchery", name + "_repair_items")),
            ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath("butchery", name)));
    }
}
