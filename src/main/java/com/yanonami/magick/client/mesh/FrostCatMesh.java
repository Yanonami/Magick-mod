package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (frost_cat): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FrostCatMesh
{
    private FrostCatMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5f, -2.5f, -6f, 5, 5, 12)
                .texOffs(88, 0).addBox(-3f, -2f, -7.5f, 6, 5, 3),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(104, 8).addBox(-1.5f, -3f, -2f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, -2f, -6f, -0.5f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-2.5f, -4f, -3.5f, 5, 4, 4)
                .texOffs(116, 8).addBox(-1.5f, -1.5f, -5f, 3, 2, 2),
                PartPose.offsetAndRotation(0f, -3f, -1f, 0.5f, 0f, 0f));
        PartDefinition rightEar = head.addOrReplaceChild("right_ear", CubeListBuilder.create()
                .texOffs(54, 10).addBox(-1f, -3f, -0.5f, 2, 3, 1)
                .texOffs(124, 0).addBox(-0.5f, -4f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.6f, -4f, -1.5f, 0f, 0f, -0.25f));
        PartDefinition leftEar = head.addOrReplaceChild("left_ear", CubeListBuilder.create()
                .texOffs(60, 10).addBox(-1f, -3f, -0.5f, 2, 3, 1)
                .texOffs(124, 0).addBox(-0.5f, -4f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1.6f, -4f, -1.5f, 0f, 0f, 0.25f));
        PartDefinition frontRightLeg = root.addOrReplaceChild("front_right_leg", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1f, 0f, -1f, 2, 8, 2)
                .texOffs(70, 9).addBox(-1f, 8f, -1.5f, 2, 1, 3),
                PartPose.offsetAndRotation(-1.6f, 15f, -4.5f, 0f, 0f, 0f));
        PartDefinition frontLeftLeg = root.addOrReplaceChild("front_left_leg", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1f, 0f, -1f, 2, 8, 2)
                .texOffs(70, 9).addBox(-1f, 8f, -1.5f, 2, 1, 3),
                PartPose.offsetAndRotation(1.6f, 15f, -4.5f, 0f, 0f, 0f));
        PartDefinition backRightLeg = root.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-1f, 0f, -1f, 2, 8, 3)
                .texOffs(70, 9).addBox(-1f, 8f, -1.5f, 2, 1, 3),
                PartPose.offsetAndRotation(-1.6f, 15f, 4.5f, 0f, 0f, 0f));
        PartDefinition backLeftLeg = root.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-1f, 0f, -1f, 2, 8, 3)
                .texOffs(70, 9).addBox(-1f, 8f, -1.5f, 2, 1, 3),
                PartPose.offsetAndRotation(1.6f, 15f, 4.5f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, -1.5f, 6f, 0.6f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(88, 8).addBox(-1f, -1f, 0f, 2, 2, 6)
                .texOffs(80, 9).addBox(-1f, -1f, 6f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 7f, -0.7f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "right_ear" -> root.getChild("body").getChild("neck").getChild("head").getChild("right_ear");
            case "left_ear" -> root.getChild("body").getChild("neck").getChild("head").getChild("left_ear");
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
