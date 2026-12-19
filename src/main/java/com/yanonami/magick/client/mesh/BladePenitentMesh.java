package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (blade_penitent): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class BladePenitentMesh
{
    private BladePenitentMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition robe = root.addOrReplaceChild("robe", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5f, 0f, -3.5f, 9, 14, 7),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3.5f, -11f, -2f, 7, 11, 4)
                .texOffs(96, 0).addBox(-5f, -12f, -3f, 10, 3, 6),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-2.5f, -8f, -3f, 5, 8, 5)
                .texOffs(96, 9).addBox(-2f, -11f, -2.5f, 4, 3, 4),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition ribbon = head.addOrReplaceChild("ribbon", CubeListBuilder.create()
                .texOffs(112, 9).addBox(-1f, 0f, 0f, 2, 6, 1),
                PartPose.offsetAndRotation(0f, -5f, 2f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, 0f, -1f, 2, 10, 2)
                .texOffs(80, 12).addBox(-1.5f, 7f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(-4.5f, -10f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-1f, 0f, -1f, 2, 10, 2)
                .texOffs(80, 12).addBox(-1.5f, 7f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(4.5f, -10f, 0f, 0f, 0f, 0f));
        PartDefinition sword0 = root.addOrReplaceChild("sword0", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword1 = root.addOrReplaceChild("sword1", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword2 = root.addOrReplaceChild("sword2", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword3 = root.addOrReplaceChild("sword3", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword4 = root.addOrReplaceChild("sword4", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword5 = root.addOrReplaceChild("sword5", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword6 = root.addOrReplaceChild("sword6", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition sword7 = root.addOrReplaceChild("sword7", CubeListBuilder.create()
                .texOffs(118, 9).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(60, 13).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(54, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "robe" -> root.getChild("robe");
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "ribbon" -> root.getChild("body").getChild("head").getChild("ribbon");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "sword0" -> root.getChild("sword0");
            case "sword1" -> root.getChild("sword1");
            case "sword2" -> root.getChild("sword2");
            case "sword3" -> root.getChild("sword3");
            case "sword4" -> root.getChild("sword4");
            case "sword5" -> root.getChild("sword5");
            case "sword6" -> root.getChild("sword6");
            case "sword7" -> root.getChild("sword7");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
