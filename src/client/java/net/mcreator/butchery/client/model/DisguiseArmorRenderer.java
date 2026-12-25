package net.mcreator.butchery.client.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.LivingEntityFeatureRendererRegistrationCallback;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.resources.model.EquipmentClientInfo.LayerType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;

public final class DisguiseArmorRenderer {
    private static EquipmentLayerRenderer equipmentRenderer;

    private DisguiseArmorRenderer() {}

    public static void initialize() {
        LivingEntityFeatureRendererRegistrationCallback.EVENT.register((type, renderer, helper, context) ->
            equipmentRenderer = context.getEquipmentRenderer());
        register("evoker_robes", DisguiseArmorGeometry::evoker, true,
            ButcheryModItems.EVOKER_ROBES_HELMET, ButcheryModItems.EVOKER_ROBES_CHESTPLATE,
            ButcheryModItems.EVOKER_ROBES_LEGGINGS, ButcheryModItems.EVOKER_ROBES_BOOTS);
        register("pillager_armor", DisguiseArmorGeometry::pillager, false,
            ButcheryModItems.PILLAGER_ARMOR_HELMET, ButcheryModItems.PILLAGER_ARMOR_CHESTPLATE,
            ButcheryModItems.PILLAGER_ARMOR_LEGGINGS, ButcheryModItems.PILLAGER_ARMOR_BOOTS);
        register("vindicatorarmor", DisguiseArmorGeometry::vindicator, false,
            ButcheryModItems.VINDICATORARMOR_HELMET, ButcheryModItems.VINDICATORARMOR_CHESTPLATE,
            ButcheryModItems.VINDICATORARMOR_LEGGINGS, ButcheryModItems.VINDICATORARMOR_BOOTS);
        register("witches_clothes", DisguiseArmorGeometry::witch, false,
            ButcheryModItems.WITCHES_CLOTHES_HELMET, ButcheryModItems.WITCHES_CLOTHES_CHESTPLATE);
        register("stray_necklace", DisguiseArmorGeometry::stray, false, ButcheryModItems.STRAY_NECKLACE_CHESTPLATE);
        register("piglin_brute_armor", DisguiseArmorGeometry::piglinBrute, false,
            ButcheryModItems.PIGLIN_BRUTE_ARMOR_CHESTPLATE);
    }

    private static void register(String path, Supplier<LayerDefinition> geometry, boolean separateBoots, Item... pieces) {
        var layer = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("butchery", path), "main");
        EntityModelLayerRegistry.registerModelLayer(layer, geometry::get);
        var models = new EnumMap<EquipmentSlot, HumanoidModel<HumanoidRenderState>>(EquipmentSlot.class);
        ArmorRenderer.register((pose, buffers, stack, state, slot, light, parent) -> {
            var equippable = stack.get(DataComponents.EQUIPPABLE);
            if (equippable == null || equippable.slot() != slot || equipmentRenderer == null) return;
            var model = models.computeIfAbsent(slot, key -> bake(layer, key, separateBoots));
            parent.copyPropertiesTo(model);
            var layerType = slot == EquipmentSlot.LEGS ? LayerType.HUMANOID_LEGGINGS : LayerType.HUMANOID;
            equippable.assetId().ifPresent(asset ->
                equipmentRenderer.renderLayers(layerType, asset, model, stack, pose, buffers, light));
        }, pieces);
    }

    private static HumanoidModel<HumanoidRenderState> bake(ModelLayerLocation layer, EquipmentSlot slot, boolean separateBoots) {
        ModelPart source = Minecraft.getInstance().getEntityModels().bakeLayer(layer);
        ModelPart hat = emptyPart();
        ModelPart head = new ModelPart(List.of(), slot == EquipmentSlot.HEAD
            ? Map.of("hat", hat, "mask", source.getChild("Head")) : Map.of("hat", hat));
        boolean chest = slot == EquipmentSlot.CHEST;
        boolean legs = slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET;
        String legPart = slot == EquipmentSlot.FEET && separateBoots ? "Boot" : "Leg";
        return new HumanoidModel<>(new ModelPart(List.of(), Map.of(
            "head", head,
            "body", chest ? source.getChild("Body") : emptyPart(),
            "left_arm", chest ? source.getChild("LeftArm") : emptyPart(),
            "right_arm", chest ? source.getChild("RightArm") : emptyPart(),
            "left_leg", legs ? source.getChild("Left" + legPart) : emptyPart(),
            "right_leg", legs ? source.getChild("Right" + legPart) : emptyPart())));
    }

    private static ModelPart emptyPart() {
        return new ModelPart(List.of(), Map.of());
    }
}
