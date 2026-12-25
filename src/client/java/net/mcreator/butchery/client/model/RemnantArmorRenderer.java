package net.mcreator.butchery.client.model;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.mcreator.butchery.init.ButcheryModItems;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;

public final class RemnantArmorRenderer {
    private record Rig(String head, String body, String leftArm, String rightArm, String leg, String boot) {}
    private static final Rig CLOTHING = new Rig("Head", "Body", "LeftArm", "RightArm", "Leg", "Boot");

    private RemnantArmorRenderer() {}

    public static void initialize() {
        register(Modeldragon_armor.LAYER_LOCATION, Modeldragon_armor::createBodyLayer, "dragon_scale_armor",
            new Rig("Helmet", "Chestplate", "LeftPlate", "RightPlate", "Legging", "Boot"),
            ButcheryModItems.DRAGON_SCALE_ARMOR_HELMET, ButcheryModItems.DRAGON_SCALE_ARMOR_CHESTPLATE,
            ButcheryModItems.DRAGON_SCALE_ARMOR_LEGGINGS, ButcheryModItems.DRAGON_SCALE_ARMOR_BOOTS);
        register(Modelwolf_fur_suit.LAYER_LOCATION, Modelwolf_fur_suit::createBodyLayer, "wolf_suit", CLOTHING,
            ButcheryModItems.FUR_SUIT_HELMET, ButcheryModItems.FUR_SUIT_CHESTPLATE,
            ButcheryModItems.FUR_SUIT_LEGGINGS, ButcheryModItems.FUR_SUIT_BOOTS);
        register(Modelbutcher_apron.LAYER_LOCATION, Modelbutcher_apron::createBodyLayer, "butchers_apron", CLOTHING,
            ButcheryModItems.BUTCHERS_APRON_CHESTPLATE);
        register(Modelbloody_butcher_apron.LAYER_LOCATION, Modelbloody_butcher_apron::createBodyLayer, "butchers_apron_bloody", CLOTHING,
            ButcheryModItems.BLOODY_BUTCHERS_APRON_CHESTPLATE);
        register(Modelturtle_shell_chestplate.LAYER_LOCATION, Modelturtle_shell_chestplate::createBodyLayer, "turtle_armor", CLOTHING,
            ButcheryModItems.TURTLE_SHELL_ARMOR_CHESTPLATE);
    }

    private static void register(ModelLayerLocation layer, Supplier<LayerDefinition> factory, String skin, Rig rig, Item... pieces) {
        EntityModelLayerRegistry.registerModelLayer(layer, factory::get);
        var resource = ResourceLocation.fromNamespaceAndPath("butchery", "textures/entities/" + skin + ".png");
        var models = new EnumMap<EquipmentSlot, HumanoidModel<HumanoidRenderState>>(EquipmentSlot.class);
        ArmorRenderer.register((pose, buffers, stack, state, slot, light, parent) -> {
            var model = models.computeIfAbsent(slot, key -> bake(layer, key, rig));
            parent.copyPropertiesTo(model);
            ArmorRenderer.renderPart(pose, buffers, light, stack, model, resource);
        }, pieces);
    }

    private static HumanoidModel<HumanoidRenderState> bake(ModelLayerLocation layer, EquipmentSlot slot, Rig rig) {
        ModelPart source = Minecraft.getInstance().getEntityModels().bakeLayer(layer);
        ModelPart head = new ModelPart(List.of(), slot == EquipmentSlot.HEAD
            ? Map.of("hat", empty(), "helmet", source.getChild(rig.head())) : Map.of("hat", empty()));
        boolean chest = slot == EquipmentSlot.CHEST;
        boolean legs = slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET;
        String legPart = slot == EquipmentSlot.FEET ? rig.boot() : rig.leg();
        return new HumanoidModel<>(new ModelPart(List.of(), Map.of(
            "head", head, "body", chest ? source.getChild(rig.body()) : empty(),
            "left_arm", chest ? source.getChild(rig.leftArm()) : empty(),
            "right_arm", chest ? source.getChild(rig.rightArm()) : empty(),
            "left_leg", legs ? source.getChild("Left" + legPart) : empty(),
            "right_leg", legs ? source.getChild("Right" + legPart) : empty())));
    }

    private static ModelPart empty() { return new ModelPart(List.of(), Map.of()); }
}
