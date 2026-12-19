package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (shadow_maw): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ShadowMawMesh
{
    private ShadowMawMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -5f, -7f, 10, 9, 14)
                .texOffs(82, 0).addBox(-5.5f, 2f, -6f, 11, 3, 12),
                PartPose.offsetAndRotation(0f, 12f, 1f, 0f, 0f, 0f));
        PartDefinition ruff = body.addOrReplaceChild("ruff", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-6.5f, -5.5f, -2.5f, 13, 12, 4),
                PartPose.offsetAndRotation(0f, -1f, -6f, 0f, 0f, 0f));
        PartDefinition spikes = body.addOrReplaceChild("spikes", CubeListBuilder.create()
                .texOffs(118, 22).addBox(-3f, -3f, -5f, 2, 3, 3)
                .texOffs(118, 15).addBox(0.5f, -4f, -3f, 2, 4, 3)
                .texOffs(94, 29).addBox(-2.5f, -3f, 0.5f, 3, 3, 3)
                .texOffs(118, 28).addBox(0.5f, -2f, 3f, 2, 2, 3),
                PartPose.offsetAndRotation(0f, -5f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(82, 15).addBox(-5f, -4.5f, -8f, 10, 6, 8),
                PartPose.offsetAndRotation(0f, 0f, -8f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(48, 16).addBox(-4.5f, 0f, -7.5f, 9, 3, 8)
                .texOffs(50, 27).addBox(-4f, 3f, -6.5f, 8, 2, 6),
                PartPose.offsetAndRotation(0f, 1.5f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(12, 23).addBox(-2f, -2f, 0f, 4, 4, 6)
                .texOffs(32, 27).addBox(-2.5f, -2.5f, 5f, 5, 5, 4),
                PartPose.offsetAndRotation(0f, -3f, 7f, -0.45f, 0f, 0f));
        PartDefinition frontRightLeg = root.addOrReplaceChild("front_right_leg", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-1.5f, 0f, -1.5f, 3, 8, 3)
                .texOffs(78, 29).addBox(-2f, 7f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(-3.2f, 15f, -4f, 0f, 0f, 0f));
        PartDefinition frontLeftLeg = root.addOrReplaceChild("front_left_leg", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-1.5f, 0f, -1.5f, 3, 8, 3)
                .texOffs(78, 29).addBox(-2f, 7f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(3.2f, 15f, -4f, 0f, 0f, 0f));
        PartDefinition backRightLeg = root.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-1.5f, 0f, -1.5f, 3, 8, 3)
                .texOffs(78, 29).addBox(-2f, 7f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(-3.2f, 15f, 5f, 0f, 0f, 0f));
        PartDefinition backLeftLeg = root.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-1.5f, 0f, -1.5f, 3, 8, 3)
                .texOffs(78, 29).addBox(-2f, 7f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(3.2f, 15f, 5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "ruff" -> root.getChild("body").getChild("ruff");
            case "spikes" -> root.getChild("body").getChild("spikes");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "tail" -> root.getChild("body").getChild("tail");
            case "front_right_leg" -> root.getChild("front_right_leg");
            case "front_left_leg" -> root.getChild("front_left_leg");
            case "back_right_leg" -> root.getChild("back_right_leg");
            case "back_left_leg" -> root.getChild("back_left_leg");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
