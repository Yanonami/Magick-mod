package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (gravity_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GravityPatronMesh
{
    private GravityPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -9f, -3.5f, 8, 9, 7)
                .texOffs(98, 0).addBox(-3.5f, -8.5f, -4.5f, 7, 8, 1)
                .texOffs(72, 0).addBox(-3.5f, -1f, -3f, 7, 3, 6)
                .texOffs(16, 21).addBox(-0.5f, -8f, 3.5f, 1, 1, 2)
                .texOffs(22, 21).addBox(-0.5f, -5.8f, 3.5f, 1, 1, 2)
                .texOffs(38, 21).addBox(-0.5f, -3.6f, 3.5f, 1, 1, 2)
                .texOffs(44, 21).addBox(-0.5f, -1.3999996f, 3.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 12f, 1f, 0.3f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(72, 9).addBox(-2f, -4f, -2f, 4, 5, 4)
                .texOffs(66, 14).addBox(-0.5f, -3.5f, 2f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -9f, -1f, -0.5f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-3f, -4f, -3.5f, 6, 4, 6)
                .texOffs(30, 11).addBox(-2f, -2.5f, -7.5f, 4, 2, 4)
                .texOffs(94, 21).addBox(-1.5f, -0.6f, -7.2f, 3, 1, 1)
                .texOffs(56, 16).addBox(-4f, -2.5f, -1f, 1, 2, 3)
                .texOffs(64, 16).addBox(3f, -2.5f, -1f, 1, 2, 3),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0.5f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(48, 10).addBox(-2f, 0f, -5f, 4, 1, 5),
                PartPose.offsetAndRotation(0f, -0.5f, -2.5f, 0.1f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-2f, -4f, 0.5f, -0.9f, 0f, -0.25f));
        PartDefinition hornRTip = hornR.addOrReplaceChild("horn_r_tip", CubeListBuilder.create()
                .texOffs(66, 10).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0.6f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(2f, -4f, 0.5f, -0.9f, 0f, 0.25f));
        PartDefinition hornLTip = hornL.addOrReplaceChild("horn_l_tip", CubeListBuilder.create()
                .texOffs(66, 10).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0.6f, 0f, 0f));
        PartDefinition armR = body.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(8, 16).addBox(-1f, -1f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-4.5f, -7f, -1f, -0.2f, 0f, 0.15f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(30, 17).addBox(-1f, 0f, -1f, 2, 3, 2)
                .texOffs(104, 17).addBox(-1f, 3f, -1.5f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 3.5f, 0f, -0.9f, 0f, 0f));
        PartDefinition armL = body.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(8, 16).addBox(-1f, -1f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(4.5f, -7f, -1f, -0.2f, 0f, -0.15f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(30, 17).addBox(-1f, 0f, -1f, 2, 3, 2)
                .texOffs(104, 20).addBox(-1f, 3f, -1.5f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 3.5f, 0f, -0.9f, 0f, 0f));
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1.5f, -1f, -2f, 3, 5, 4),
                PartPose.offsetAndRotation(-3f, 13f, 2f, -0.3f, 0f, 0f));
        PartDefinition shinR = legR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(8, 16).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 4f, 1f, 0.8f, 0f, 0f));
        PartDefinition footR = shinR.addOrReplaceChild("foot_r", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-1.5f, 0f, -3f, 3, 1, 4)
                .texOffs(116, 21).addBox(-1.4f, 0f, -4f, 1, 1, 1)
                .texOffs(120, 21).addBox(-0.29999995f, 0f, -4f, 1, 1, 1)
                .texOffs(124, 21).addBox(0.8000001f, 0f, -4f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.2f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1.5f, -1f, -2f, 3, 5, 4),
                PartPose.offsetAndRotation(3f, 13f, 2f, -0.3f, 0f, 0f));
        PartDefinition shinL = legL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(8, 16).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 4f, 1f, 0.8f, 0f, 0f));
        PartDefinition footL = shinL.addOrReplaceChild("foot_l", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-1.5f, 0f, -3f, 3, 1, 4)
                .texOffs(0, 22).addBox(-1.4f, 0f, -4f, 1, 1, 1)
                .texOffs(4, 22).addBox(-0.29999995f, 0f, -4f, 1, 1, 1)
                .texOffs(8, 22).addBox(0.8000001f, 0f, -4f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.2f, 0f, 0f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(72, 18).addBox(-9f, -1f, -1f, 9, 2, 2)
                .texOffs(96, 9).addBox(-9f, 1f, -0.5f, 9, 7, 1)
                .texOffs(112, 17).addBox(-9.5f, -2.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3f, -8f, 2.5f, 0f, 0.45f, -0.15f));
        PartDefinition wingR2 = wingR.addOrReplaceChild("wing_r2", CubeListBuilder.create()
                .texOffs(68, 22).addBox(-8f, -0.5f, -0.5f, 8, 1, 1)
                .texOffs(30, 0).addBox(-8f, 0.5f, 0f, 8, 10, 1)
                .texOffs(88, 9).addBox(-5f, 0.5f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(-9f, 0f, 0f, 0f, 0.35f, 0f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(72, 18).addBox(0f, -1f, -1f, 9, 2, 2)
                .texOffs(96, 9).addBox(0f, 1f, -0.5f, 9, 7, 1)
                .texOffs(112, 20).addBox(8.5f, -2.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(3f, -8f, 2.5f, 0f, -0.45f, 0.15f));
        PartDefinition wingL2 = wingL.addOrReplaceChild("wing_l2", CubeListBuilder.create()
                .texOffs(68, 22).addBox(0f, -0.5f, -0.5f, 8, 1, 1)
                .texOffs(30, 0).addBox(0f, 0.5f, 0f, 8, 10, 1)
                .texOffs(92, 9).addBox(4f, 0.5f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(9f, 0f, 0f, 0f, -0.35f, 0f));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(116, 9).addBox(-1f, -1f, 0f, 2, 2, 4, new CubeDeformation(0.1f))
                .texOffs(50, 21).addBox(-0.5f, -2f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0.5f, 2.5f, 0.9f, 0f, 0f));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(116, 9).addBox(-1f, -1f, 0f, 2, 2, 4, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.3f, 0f, 0f));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(46, 16).addBox(-0.5f, -0.5f, 0f, 1, 1, 4, new CubeDeformation(0.25f))
                .texOffs(56, 21).addBox(-0.5f, -1.5f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.3f, 0f, 0f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(46, 16).addBox(-0.5f, -0.5f, 0f, 1, 1, 4, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.25f, 0f, 0f));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(46, 16).addBox(-0.5f, -0.5f, 0f, 1, 1, 4, new CubeDeformation(0.25f))
                .texOffs(62, 21).addBox(-0.5f, -1.5f, 1f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.2f, 0f, 0f));
        PartDefinition tailTip = tail4.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(38, 17).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(116, 15).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 4.5f, 0f, 0f, 0f));
        PartDefinition rock0 = root.addOrReplaceChild("rock0", CubeListBuilder.create()
                .texOffs(96, 17).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition rock1 = root.addOrReplaceChild("rock1", CubeListBuilder.create()
                .texOffs(96, 17).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition rock2 = root.addOrReplaceChild("rock2", CubeListBuilder.create()
                .texOffs(96, 17).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "jaw" -> root.getChild("body").getChild("neck").getChild("head").getChild("jaw");
            case "horn_r" -> root.getChild("body").getChild("neck").getChild("head").getChild("horn_r");
            case "horn_r_tip" -> root.getChild("body").getChild("neck").getChild("head").getChild("horn_r").getChild("horn_r_tip");
            case "horn_l" -> root.getChild("body").getChild("neck").getChild("head").getChild("horn_l");
            case "horn_l_tip" -> root.getChild("body").getChild("neck").getChild("head").getChild("horn_l").getChild("horn_l_tip");
            case "arm_r" -> root.getChild("body").getChild("arm_r");
            case "forearm_r" -> root.getChild("body").getChild("arm_r").getChild("forearm_r");
            case "arm_l" -> root.getChild("body").getChild("arm_l");
            case "forearm_l" -> root.getChild("body").getChild("arm_l").getChild("forearm_l");
            case "leg_r" -> root.getChild("leg_r");
            case "shin_r" -> root.getChild("leg_r").getChild("shin_r");
            case "foot_r" -> root.getChild("leg_r").getChild("shin_r").getChild("foot_r");
            case "leg_l" -> root.getChild("leg_l");
            case "shin_l" -> root.getChild("leg_l").getChild("shin_l");
            case "foot_l" -> root.getChild("leg_l").getChild("shin_l").getChild("foot_l");
            case "wing_r" -> root.getChild("body").getChild("wing_r");
            case "wing_r2" -> root.getChild("body").getChild("wing_r").getChild("wing_r2");
            case "wing_l" -> root.getChild("body").getChild("wing_l");
            case "wing_l2" -> root.getChild("body").getChild("wing_l").getChild("wing_l2");
            case "tail0" -> root.getChild("body").getChild("tail0");
            case "tail1" -> root.getChild("body").getChild("tail0").getChild("tail1");
            case "tail2" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2");
            case "tail3" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3");
            case "tail4" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4");
            case "tail_tip" -> root.getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail_tip");
            case "rock0" -> root.getChild("rock0");
            case "rock1" -> root.getChild("rock1");
            case "rock2" -> root.getChild("rock2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
