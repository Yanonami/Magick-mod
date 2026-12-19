package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (canine_sister): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class CanineSisterMesh
{
    private CanineSisterMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition skirt = root.addOrReplaceChild("skirt", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5f, 0f, -3.5f, 9, 12, 7),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3.5f, -9f, -2f, 7, 9, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-3.5f, -6f, -3.5f, 7, 6, 6)
                .texOffs(54, 12).addBox(-1.5f, -3f, -6f, 3, 3, 3)
                .texOffs(80, 0).addBox(-4f, -6.5f, -3f, 8, 3, 7, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition veil = head.addOrReplaceChild("veil", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-4f, 0f, 0f, 8, 9, 1),
                PartPose.offsetAndRotation(0f, -4f, 3.5f, 0f, 0f, 0f));
        PartDefinition rightEar = head.addOrReplaceChild("right_ear", CubeListBuilder.create()
                .texOffs(40, 13).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-2.5f, -6f, 0f, 0f, 0f, -0.2f));
        PartDefinition leftEar = head.addOrReplaceChild("left_ear", CubeListBuilder.create()
                .texOffs(40, 13).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(2.5f, -6f, 0f, 0f, 0f, 0.2f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(98, 10).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(110, 10).addBox(-2f, 4f, -2f, 4, 3, 4)
                .texOffs(32, 13).addBox(-1f, 7f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-4.5f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(98, 10).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(110, 10).addBox(-2f, 4f, -2f, 4, 3, 4)
                .texOffs(32, 13).addBox(-1f, 7f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(4.5f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition bell = rightArm.addOrReplaceChild("bell", CubeListBuilder.create()
                .texOffs(46, 13).addBox(-0.5f, 0f, -0.5f, 1, 1, 1)
                .texOffs(66, 12).addBox(-1.5f, 1f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 9f, -0.5f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(80, 10).addBox(-1.5f, -1.5f, 0f, 3, 3, 6),
                PartPose.offsetAndRotation(0f, -1f, 3f, 0.9f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "skirt" -> root.getChild("skirt");
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "veil" -> root.getChild("body").getChild("head").getChild("veil");
            case "right_ear" -> root.getChild("body").getChild("head").getChild("right_ear");
            case "left_ear" -> root.getChild("body").getChild("head").getChild("left_ear");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "bell" -> root.getChild("body").getChild("right_arm").getChild("bell");
            case "tail" -> root.getChild("body").getChild("tail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
