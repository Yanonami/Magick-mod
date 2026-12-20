package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (earth_colossus): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class EarthColossusMesh
{
    private EarthColossusMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10f, -16f, -6f, 20, 16, 12)
                .texOffs(160, 37).addBox(-8f, -20f, -5f, 16, 4, 10)
                .texOffs(64, 0).addBox(-11f, -6f, -7f, 22, 6, 14),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-4f, -7f, -4f, 8, 7, 8)
                .texOffs(32, 28).addBox(-5f, -8f, -2f, 10, 2, 5),
                PartPose.offsetAndRotation(0f, -20f, -1f, 0f, 0f, 0f));
        PartDefinition rightShoulder = body.addOrReplaceChild("right_shoulder", CubeListBuilder.create()
                .texOffs(160, 19).addBox(-4f, -5f, -5f, 8, 8, 10),
                PartPose.offsetAndRotation(-12f, -17f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = rightShoulder.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(216, 0).addBox(-3f, 0f, -3f, 6, 13, 6),
                PartPose.offsetAndRotation(0f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(64, 20).addBox(-3.5f, 0f, -3.5f, 7, 11, 7)
                .texOffs(136, 0).addBox(-5f, 10f, -5f, 10, 9, 10),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition leftShoulder = body.addOrReplaceChild("left_shoulder", CubeListBuilder.create()
                .texOffs(196, 19).addBox(-4f, -5f, -5f, 8, 8, 10),
                PartPose.offsetAndRotation(12f, -17f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = leftShoulder.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(136, 19).addBox(-3f, 0f, -3f, 6, 13, 6),
                PartPose.offsetAndRotation(0f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(92, 20).addBox(-3.5f, 0f, -3.5f, 7, 11, 7)
                .texOffs(176, 0).addBox(-5f, 10f, -5f, 10, 9, 10),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "right_shoulder" -> root.getChild("body").getChild("right_shoulder");
            case "right_arm" -> root.getChild("body").getChild("right_shoulder").getChild("right_arm");
            case "right_forearm" -> root.getChild("body").getChild("right_shoulder").getChild("right_arm").getChild("right_forearm");
            case "left_shoulder" -> root.getChild("body").getChild("left_shoulder");
            case "left_arm" -> root.getChild("body").getChild("left_shoulder").getChild("left_arm");
            case "left_forearm" -> root.getChild("body").getChild("left_shoulder").getChild("left_arm").getChild("left_forearm");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
