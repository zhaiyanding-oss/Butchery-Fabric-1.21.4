package net.mcreator.butchery.item;

import java.util.Map;
import net.mcreator.butchery.init.ButcheryModItems;
import net.mcreator.butchery.init.ButcheryRemnantEffects;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.level.Level;

public final class DisguiseArmorItem extends ArmorItem {
    public static final ArmorMaterial EVOKER_ROBES = material("evoker_robes", 3, 1, 2, 3, 15, 0F);
    public static final ArmorMaterial PILLAGER_ARMOR = material("pillager_armor", 5, 1, 3, 4, 13, 0.4F);
    public static final ArmorMaterial VINDICATORARMOR = material("vindicatorarmor", 13, 2, 5, 6, 13, 0.6F);
    public static final ArmorMaterial PIGLIN_BRUTE_ARMOR = material("piglin_brute_armor", 15, 2, 5, 6, 9, 0F);

    public static final ArmorMaterial WITCHES_CLOTHES = material("witches_clothes", 3, 1, 2, 3, 15, 0F);
    public static final ArmorMaterial STRAY_NECKLACE = material("stray_necklace", 0, 0, 0, 0, 9, 0F);

    private final ArmorMaterial material;

    public DisguiseArmorItem(ArmorMaterial material, ArmorType type, Item.Properties properties) {
        super(material, type, properties);
        this.material = material;
    }

    @Override
    public void inventoryTick(ItemStack stack, Level level, Entity entity, int slot, boolean selected) {
        super.inventoryTick(stack, level, entity, slot, selected);
        if (!level.isClientSide() && entity instanceof Player player && player.getItemBySlot(EquipmentSlot.CHEST) == stack) {
            if (material == PIGLIN_BRUTE_ARMOR) {
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 3, 1, false, false));
            } else if (material == STRAY_NECKLACE) {
                player.setTicksFrozen(0);
            } else if (material == PILLAGER_ARMOR && isWearingPillagerDisguise(player)) {
                player.addEffect(new MobEffectInstance(ButcheryRemnantEffects.PILLAGER_DISGUISE, 3, 1, false, false));
            }
        }
    }

    public static boolean isWearingPillagerDisguise(Entity entity) {
        return entity instanceof Player player
            && player.getItemBySlot(EquipmentSlot.HEAD).is(ButcheryModItems.PILLAGER_ARMOR_HELMET)
            && player.getItemBySlot(EquipmentSlot.CHEST).is(ButcheryModItems.PILLAGER_ARMOR_CHESTPLATE)
            && player.getItemBySlot(EquipmentSlot.LEGS).is(ButcheryModItems.PILLAGER_ARMOR_LEGGINGS)
            && player.getItemBySlot(EquipmentSlot.FEET).is(ButcheryModItems.PILLAGER_ARMOR_BOOTS);
    }

    private static ArmorMaterial material(String path, int durability, int boots, int legs, int chest,
            int enchantability, float toughness) {
        var sound = (path.equals("piglin_brute_armor") || path.equals("stray_necklace"))
            ? BuiltInRegistries.SOUND_EVENT.wrapAsHolder(SoundEvents.EMPTY) : SoundEvents.ARMOR_EQUIP_LEATHER;
        var repairItems = TagKey.create(Registries.ITEM, ResourceLocation.parse("butchery:" + path + "_repair_items"));
        var asset = ResourceKey.create(EquipmentAssets.ROOT_ID, ResourceLocation.parse("butchery:" + path));
        return new ArmorMaterial(durability,
            Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest,
                ArmorType.HELMET, boots, ArmorType.BODY, chest),
            enchantability, sound, toughness, 0F, repairItems, asset);
    }
}
