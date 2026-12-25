package net.mcreator.butchery.client.model;

import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.resources.ResourceLocation;

public final class HangingEndermanModel {
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(
        ResourceLocation.fromNamespaceAndPath("butchery", "modelhanging_enderman"), "main");

    private HangingEndermanModel() {}

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition bone = mesh.getRoot().addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0, 12, 0));
        bone.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 16).addBox(-4, 0, -2, 8, 12, 4),
            PartPose.ZERO);
        bone.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-4, -8, -4, 8, 8, 8),
            PartPose.offsetAndRotation(0, 0, 0, 0.5236F, 0, 0));
        addLimb(bone, "right_arm", -5, 2, -2, false);
        addLimb(bone, "left_arm", 5, 2, -2, true);
        addLimb(bone, "right_leg", -2, 9, 0, false);
        addLimb(bone, "left_leg", 2, 9, 0, true);
        return LayerDefinition.create(mesh, 64, 32);
    }

    private static void addLimb(PartDefinition bone, String name, float x, float y, float cubeY, boolean mirrored) {
        bone.addOrReplaceChild(name,
            CubeListBuilder.create().texOffs(56, 0).mirror(mirrored).addBox(-1, cubeY, -1, 2, 30, 2),
            PartPose.offset(x, y, 0));
    }
}
