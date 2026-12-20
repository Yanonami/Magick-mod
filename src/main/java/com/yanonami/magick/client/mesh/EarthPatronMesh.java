package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (earth_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class EarthPatronMesh
{
    private EarthPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(80, 26).addBox(-2.5f, -1f, -2.5f, 5, 7, 5),
                PartPose.offsetAndRotation(-3.5f, 13f, 1.5f, -0.1f, 0f, 0f));
        PartDefinition shinR = legR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(110, 38).addBox(-2f, 0f, -2f, 4, 4, 4)
                .texOffs(58, 49).addBox(-2.5f, 4f, -4f, 5, 1, 6)
                .texOffs(124, 10).addBox(-2f, 4f, -5f, 1, 1, 1)
                .texOffs(124, 10).addBox(-0.39999998f, 4f, -5f, 1, 1, 1)
                .texOffs(124, 10).addBox(1.2f, 4f, -5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0.1f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(100, 26).addBox(-2.5f, -1f, -2.5f, 5, 7, 5),
                PartPose.offsetAndRotation(3.5f, 13f, 1.5f, -0.1f, 0f, 0f));
        PartDefinition shinL = legL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(110, 38).addBox(-2f, 0f, -2f, 4, 4, 4)
                .texOffs(58, 49).addBox(-2.5f, 4f, -4f, 5, 1, 6)
                .texOffs(124, 10).addBox(-2f, 4f, -5f, 1, 1, 1)
                .texOffs(124, 10).addBox(-0.39999998f, 4f, -5f, 1, 1, 1)
                .texOffs(124, 10).addBox(1.2f, 4f, -5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0.1f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -12f, -3.5f, 10, 12, 7)
                .texOffs(0, 19).addBox(-6.5f, -14f, -4f, 13, 4, 8)
                .texOffs(42, 26).addBox(-5.5f, -2f, -4f, 11, 4, 8)
                .texOffs(0, 49).addBox(-5.5f, -4.5f, -4f, 11, 2, 8, new CubeDeformation(0.15f))
                .texOffs(124, 6).addBox(-3.5f, -2.5f, -4.6f, 1, 3, 1)
                .texOffs(124, 6).addBox(-0.5f, -2.5f, -4.6f, 1, 3, 1)
                .texOffs(124, 6).addBox(2.5f, -2.5f, -4.6f, 1, 3, 1)
                .texOffs(28, 38).addBox(-7f, -15f, -4.5f, 14, 2, 9)
                .texOffs(68, 0).addBox(-6f, -14f, 3.5f, 12, 11, 2),
                PartPose.offsetAndRotation(0f, 13f, 1.5f, 0.3f, 0f, 0f));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(110, 46).addBox(-1.5f, -1.5f, 0f, 3, 3, 5)
                .texOffs(52, 57).addBox(-0.5f, -2.7f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, -1f, 3.5f, 0.9f, 0f, 0f));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(28, 31).addBox(-1f, -1f, 0f, 2, 2, 5)
                .texOffs(0, 59).addBox(-0.5f, -2.2f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, -0.35f, 0f, 0f));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-0.5f, -0.5f, 0f, 1, 1, 4, new CubeDeformation(0.25f))
                .texOffs(6, 59).addBox(-0.5f, -1.7f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, -0.35f, 0f, 0f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-0.5f, -0.5f, 0f, 1, 1, 4, new CubeDeformation(0.25f))
                .texOffs(12, 59).addBox(-0.5f, -1.7f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.3f, 0f, 0f));
        PartDefinition tailTip = tail3.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(58, 56).addBox(-2f, -0.5f, 0f, 4, 1, 3)
                .texOffs(24, 59).addBox(-1f, -0.5f, 3f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.2f, 0f, 0f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(68, 13).addBox(-3f, -2f, -3f, 6, 7, 6),
                PartPose.offsetAndRotation(-7.5f, 3f, -2.5f, 0f, 0f, 0.08f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(42, 16).addBox(-2f, 0f, -2f, 4, 6, 4)
                .texOffs(38, 49).addBox(-2.5f, 6f, -2.5f, 5, 3, 5)
                .texOffs(124, 10).addBox(-2.4f, 8.4f, -3f, 1, 1, 1)
                .texOffs(124, 10).addBox(-1.0500001f, 8.4f, -3f, 1, 1, 1)
                .texOffs(124, 10).addBox(0.29999995f, 8.4f, -3f, 1, 1, 1)
                .texOffs(124, 10).addBox(1.6500001f, 8.4f, -3f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, -0.35f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(92, 13).addBox(-3f, -2f, -3f, 6, 7, 6),
                PartPose.offsetAndRotation(7.5f, 3f, -2.5f, 0f, 0f, -0.08f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(42, 16).addBox(-2f, 0f, -2f, 4, 6, 4)
                .texOffs(38, 49).addBox(-2.5f, 6f, -2.5f, 5, 3, 5)
                .texOffs(124, 10).addBox(-2.4f, 8.4f, -3f, 1, 1, 1)
                .texOffs(124, 10).addBox(-1.0500001f, 8.4f, -3f, 1, 1, 1)
                .texOffs(124, 10).addBox(0.29999995f, 8.4f, -3f, 1, 1, 1)
                .texOffs(124, 10).addBox(1.6500001f, 8.4f, -3f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, -0.35f, 0f, 0f));
        PartDefinition club = forearmR.addOrReplaceChild("club", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1, new CubeDeformation(0.3f))
                .texOffs(34, 16).addBox(-1f, 3f, -1f, 2, 1, 2, new CubeDeformation(0.1f))
                .texOffs(116, 13).addBox(-1.5f, 4f, -1.5f, 3, 10, 3, new CubeDeformation(0.35f))
                .texOffs(64, 20).addBox(-2.7f, 5f, -0.5f, 1, 1, 1)
                .texOffs(64, 22).addBox(1.7f, 6f, -0.5f, 1, 1, 1)
                .texOffs(64, 24).addBox(-0.5f, 5f, -2.7f, 1, 1, 1)
                .texOffs(106, 49).addBox(-0.5f, 6f, 1.7f, 1, 1, 1)
                .texOffs(106, 51).addBox(-2.7f, 8f, -0.5f, 1, 1, 1)
                .texOffs(30, 59).addBox(1.7f, 9f, -0.5f, 1, 1, 1)
                .texOffs(34, 59).addBox(-0.5f, 8f, -2.7f, 1, 1, 1)
                .texOffs(112, 59).addBox(-0.5f, 9f, 1.7f, 1, 1, 1)
                .texOffs(116, 59).addBox(-2.7f, 11f, -0.5f, 1, 1, 1)
                .texOffs(120, 59).addBox(1.7f, 12f, -0.5f, 1, 1, 1)
                .texOffs(124, 59).addBox(-0.5f, 11f, -2.7f, 1, 1, 1)
                .texOffs(38, 60).addBox(-0.5f, 12f, 1.7f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, -1.15f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-4.5f, -8f, -4f, 9, 8, 8)
                .texOffs(74, 38).addBox(-5f, -9f, -3f, 10, 3, 8)
                .texOffs(96, 0).addBox(-5.5f, -7f, 2.5f, 11, 10, 3)
                .texOffs(0, 31).addBox(-5.5f, -7f, -3f, 1, 6, 6)
                .texOffs(14, 31).addBox(4.5f, -7f, -3f, 1, 6, 6)
                .texOffs(72, 56).addBox(-4.5f, -11f, -2f, 2, 2, 2)
                .texOffs(20, 43).addBox(-2.5f, -12f, -1f, 2, 3, 2)
                .texOffs(80, 56).addBox(-0.5f, -11f, 0f, 2, 2, 2)
                .texOffs(98, 49).addBox(1.5f, -12f, -2f, 2, 3, 2)
                .texOffs(88, 56).addBox(3.5f, -11f, -1f, 2, 2, 2)
                .texOffs(80, 49).addBox(-4f, -7.5f, -5f, 8, 6, 1)
                .texOffs(38, 57).addBox(-3f, -1.5f, -4.5f, 6, 2, 1)
                .texOffs(120, 35).addBox(-7f, -5.5f, -0.5f, 2, 1, 2)
                .texOffs(120, 35).addBox(5f, -5.5f, -0.5f, 2, 1, 2)
                .texOffs(18, 59).addBox(3f, -8.5f, -3.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 2f, -4.5f, 0f, 0f, 0f));
        PartDefinition beak = head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(98, 54).addBox(-1.5f, -1.5f, -4f, 3, 3, 4)
                .texOffs(10, 43).addBox(-1f, -1f, -6.5f, 2, 2, 3)
                .texOffs(42, 60).addBox(-0.5f, -0.5f, -7.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -3.5f, -5f, 0.5f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(112, 54).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-3.2f, -8.5f, -1.5f, -0.2f, 0f, -0.35f));
        PartDefinition hornRTip = hornR.addOrReplaceChild("horn_r_tip", CubeListBuilder.create()
                .texOffs(64, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, 0.6f));
        PartDefinition featherR = head.addOrReplaceChild("feather_r", CubeListBuilder.create()
                .texOffs(58, 16).addBox(-1f, -8f, -0.5f, 2, 8, 1)
                .texOffs(46, 60).addBox(-0.5f, -9f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-2f, -9f, 2f, -0.5f, 0f, -0.3f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(120, 54).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(3.2f, -8.5f, -1.5f, -0.2f, 0f, 0.35f));
        PartDefinition hornLTip = hornL.addOrReplaceChild("horn_l_tip", CubeListBuilder.create()
                .texOffs(64, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, -0.6f));
        PartDefinition featherL = head.addOrReplaceChild("feather_l", CubeListBuilder.create()
                .texOffs(120, 26).addBox(-1f, -8f, -0.5f, 2, 8, 1)
                .texOffs(50, 60).addBox(-0.5f, -9f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(2f, -9f, 2f, -0.5f, 0f, 0.3f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "leg_r" -> root.getChild("leg_r");
            case "shin_r" -> root.getChild("leg_r").getChild("shin_r");
            case "leg_l" -> root.getChild("leg_l");
            case "shin_l" -> root.getChild("leg_l").getChild("shin_l");
            case "body" -> root.getChild("body");
            case "tail0" -> root.getChild("body").getChild("tail0");
            case "tail1" -> root.getChild("body").getChild("tail0").getChild("tail1");
            case "tail2" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2");
            case "tail3" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3");
            case "tail_tip" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail_tip");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "club" -> root.getChild("arm_r").getChild("forearm_r").getChild("club");
            case "head" -> root.getChild("head");
            case "beak" -> root.getChild("head").getChild("beak");
            case "horn_r" -> root.getChild("head").getChild("horn_r");
            case "horn_r_tip" -> root.getChild("head").getChild("horn_r").getChild("horn_r_tip");
            case "feather_r" -> root.getChild("head").getChild("feather_r");
            case "horn_l" -> root.getChild("head").getChild("horn_l");
            case "horn_l_tip" -> root.getChild("head").getChild("horn_l").getChild("horn_l_tip");
            case "feather_l" -> root.getChild("head").getChild("feather_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
