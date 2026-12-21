package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (zhaerak_hound): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ZhaerakHoundMesh
{
    private ZhaerakHoundMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -5f, -9f, 10, 10, 20)
                .texOffs(114, 26).addBox(-1f, -8f, -8f, 2, 3, 2)
                .texOffs(118, 7).addBox(-1f, -9f, -5f, 2, 4, 2)
                .texOffs(114, 26).addBox(-1f, -8f, -2f, 2, 3, 2)
                .texOffs(118, 7).addBox(-1f, -9f, 1f, 2, 4, 2)
                .texOffs(114, 26).addBox(-1f, -8f, 4f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-4f, -4f, -7f, 8, 8, 8)
                .texOffs(92, 26).addBox(-2.5f, -1f, -13f, 5, 4, 6),
                PartPose.offsetAndRotation(0f, -2f, -9f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(60, 29).addBox(-2f, 0f, -6f, 4, 2, 6),
                PartPose.offsetAndRotation(0f, 3f, -7f, 0f, 0f, 0f));
        PartDefinition rightEar = head.addOrReplaceChild("right_ear", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-3f, -4f, -2f, 0f, 0f, 0f));
        PartDefinition leftEar = head.addOrReplaceChild("left_ear", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(3f, -4f, -2f, 0f, 0f, 0f));
        PartDefinition frontRightLeg = body.addOrReplaceChild("front_right_leg", CubeListBuilder.create()
                .texOffs(92, 13).addBox(-2f, 0f, -2f, 4, 9, 4),
                PartPose.offsetAndRotation(-3f, 4f, -6f, 0f, 0f, 0f));
        PartDefinition frontLeftLeg = body.addOrReplaceChild("front_left_leg", CubeListBuilder.create()
                .texOffs(108, 13).addBox(-2f, 0f, -2f, 4, 9, 4),
                PartPose.offsetAndRotation(3f, 4f, -6f, 0f, 0f, 0f));
        PartDefinition backRightLeg = body.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
                .texOffs(60, 16).addBox(-2f, 0f, -2f, 4, 9, 4),
                PartPose.offsetAndRotation(-3f, 4f, 8f, 0f, 0f, 0f));
        PartDefinition backLeftLeg = body.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
                .texOffs(76, 16).addBox(-2f, 0f, -2f, 4, 9, 4),
                PartPose.offsetAndRotation(3f, 4f, 8f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1.5f, -1.5f, 0f, 3, 3, 10),
                PartPose.offsetAndRotation(0f, -3f, 11f, 0.6f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "right_ear" -> root.getChild("body").getChild("head").getChild("right_ear");
            case "left_ear" -> root.getChild("body").getChild("head").getChild("left_ear");
            case "front_right_leg" -> root.getChild("body").getChild("front_right_leg");
            case "front_left_leg" -> root.getChild("body").getChild("front_left_leg");
            case "back_right_leg" -> root.getChild("body").getChild("back_right_leg");
            case "back_left_leg" -> root.getChild("body").getChild("back_left_leg");
            case "tail" -> root.getChild("body").getChild("tail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
