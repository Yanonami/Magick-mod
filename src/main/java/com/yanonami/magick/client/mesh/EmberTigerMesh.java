package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ember_tiger): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class EmberTigerMesh
{
    private EmberTigerMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -4f, -8f, 8, 8, 17)
                .texOffs(50, 0).addBox(-4.5f, -4.5f, -10f, 9, 9, 5)
                .texOffs(66, 14).addBox(-1f, -7f, -7f, 2, 3, 3)
                .texOffs(116, 0).addBox(-1f, -8f, -2f, 2, 4, 3)
                .texOffs(66, 14).addBox(-1f, -7f, 3f, 2, 3, 3),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-3.5f, -4f, -6f, 7, 7, 6)
                .texOffs(64, 22).addBox(-2f, -1f, -9f, 4, 3, 3)
                .texOffs(116, 7).addBox(-3.5f, -6f, -3f, 2, 2, 1)
                .texOffs(116, 7).addBox(1.5f, -6f, -3f, 2, 2, 1)
                .texOffs(78, 13).addBox(-5f, -5f, -2f, 10, 9, 3, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2f, -10f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 25).addBox(-2f, 0f, -3f, 4, 1, 3),
                PartPose.offsetAndRotation(0f, 2f, -6f, 0f, 0f, 0f));
        PartDefinition frontRightLeg = root.addOrReplaceChild("front_right_leg", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(104, 22).addBox(-2f, 8f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(-2.5f, 14f, -6f, 0f, 0f, 0f));
        PartDefinition frontLeftLeg = root.addOrReplaceChild("front_left_leg", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(104, 22).addBox(-2f, 8f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(2.5f, 14f, -6f, 0f, 0f, 0f));
        PartDefinition backRightLeg = root.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(104, 22).addBox(-2f, 8f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(-2.5f, 14f, 6f, 0f, 0f, 0f));
        PartDefinition backLeftLeg = root.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(104, 22).addBox(-2f, 8f, -2.5f, 4, 2, 4),
                PartPose.offsetAndRotation(2.5f, 14f, 6f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(104, 12).addBox(-1f, -1f, 0f, 2, 2, 8),
                PartPose.offsetAndRotation(0f, -3f, 9f, 0.35f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(50, 14).addBox(-1f, -1f, 0f, 2, 2, 6)
                .texOffs(50, 22).addBox(-1.5f, -1.5f, 6f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 0f, 8f, -0.3f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "front_right_leg" -> root.getChild("front_right_leg");
            case "front_left_leg" -> root.getChild("front_left_leg");
            case "back_right_leg" -> root.getChild("back_right_leg");
            case "back_left_leg" -> root.getChild("back_left_leg");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("tail").getChild("tail_tip");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
