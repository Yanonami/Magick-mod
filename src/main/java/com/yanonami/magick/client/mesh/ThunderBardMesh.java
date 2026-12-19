package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (thunder_bard): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ThunderBardMesh
{
    private ThunderBardMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-2f, -1f, -2.5f, 4, 7, 5)
                .texOffs(72, 12).addBox(-2f, 0f, -2.5f, 4, 2, 5, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(-2.8f, 11f, 0.5f, 0f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(238, 9).addBox(-1.5f, 0f, -1.5f, 3, 6, 3),
                PartPose.offsetAndRotation(0f, 6f, 1.5f, 0.5f, 0f, 0f));
        PartDefinition rightFoot = rightShin.addOrReplaceChild("right_foot", CubeListBuilder.create()
                .texOffs(90, 12).addBox(-2f, 0f, -4f, 4, 2, 5)
                .texOffs(222, 18).addBox(-2f, 1f, -5f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, -0.5f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-2f, -1f, -2.5f, 4, 7, 5)
                .texOffs(72, 12).addBox(-2f, 0f, -2.5f, 4, 2, 5, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(2.8f, 11f, 0.5f, 0f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(196, 10).addBox(-1.5f, 0f, -1.5f, 3, 6, 3),
                PartPose.offsetAndRotation(0f, 6f, 1.5f, 0.5f, 0f, 0f));
        PartDefinition leftFoot = leftShin.addOrReplaceChild("left_foot", CubeListBuilder.create()
                .texOffs(108, 12).addBox(-2f, 0f, -4f, 4, 2, 5)
                .texOffs(222, 18).addBox(-2f, 1f, -5f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, -0.5f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(170, 10).addBox(-4f, -4f, -2.5f, 8, 4, 5)
                .texOffs(0, 0).addBox(-5f, -13f, -3f, 10, 9, 6),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0f));
        PartDefinition strap = body.addOrReplaceChild("strap", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1f, -7f, -3.3f, 2, 14, 1),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0.6f));
        PartDefinition chain = body.addOrReplaceChild("chain", CubeListBuilder.create()
                .texOffs(208, 18).addBox(0f, 0f, -0.5f, 6, 1, 1),
                PartPose.offsetAndRotation(-3f, -2.5f, -2.8f, 0f, 0f, 0.25f));
        PartDefinition clothFront = body.addOrReplaceChild("cloth_front", CubeListBuilder.create()
                .texOffs(148, 11).addBox(-3f, 0f, 0f, 6, 8, 0),
                PartPose.offsetAndRotation(0f, 0f, -2.6f, 0f, 0f, 0f));
        PartDefinition clothBack = body.addOrReplaceChild("cloth_back", CubeListBuilder.create()
                .texOffs(238, 0).addBox(-3.5f, 0f, 0f, 7, 9, 0),
                PartPose.offsetAndRotation(0f, 0f, 2.6f, 0f, 0f, 0f));
        PartDefinition spine0 = body.addOrReplaceChild("spine0", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2.5f, 0f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -12f, 3f, -0.6f, 0f, 0f));
        PartDefinition spine1 = body.addOrReplaceChild("spine1", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2.5f, 0f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -8.5f, 3f, -0.6f, 0f, 0f));
        PartDefinition spine2 = body.addOrReplaceChild("spine2", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2.5f, 0f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -5f, 3f, -0.6f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-2f, -2f, 0f, 4, 4, 8)
                .texOffs(32, 15).addBox(-0.5f, -3f, 2f, 1, 1, 4),
                PartPose.offsetAndRotation(0f, -1f, 2.5f, 0.9f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(170, 0).addBox(-1.5f, -1.5f, 0f, 3, 3, 7)
                .texOffs(160, 17).addBox(-0.5f, -0.5f, 7f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 8f, -0.4f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-3.5f, -6f, -4f, 7, 6, 7)
                .texOffs(44, 13).addBox(-2.5f, -4f, -8f, 5, 3, 4),
                PartPose.offsetAndRotation(0f, -13f, -0.5f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(208, 10).addBox(-2.5f, 0f, -7f, 5, 2, 6),
                PartPose.offsetAndRotation(0f, -1f, -1f, 0f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(62, 13).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-3f, -6f, -1f, -0.3f, 0f, -0.55f));
        PartDefinition hornR1 = hornR.addOrReplaceChild("horn_r1", CubeListBuilder.create()
                .texOffs(62, 13).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -4f, 0f, -0.7f, 0f, 0.15f));
        PartDefinition hornR2 = hornR1.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(252, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4f, 0f, -0.7f, 0f, 0f));
        PartDefinition frillR = head.addOrReplaceChild("frill_r", CubeListBuilder.create()
                .texOffs(230, 10).addBox(-0.5f, -2f, 0f, 1, 4, 3),
                PartPose.offsetAndRotation(-3.6f, -3f, 1f, 0f, -0.5f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(62, 13).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(3f, -6f, -1f, -0.3f, 0f, 0.55f));
        PartDefinition hornL1 = hornL.addOrReplaceChild("horn_l1", CubeListBuilder.create()
                .texOffs(62, 13).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -4f, 0f, -0.7f, 0f, -0.15f));
        PartDefinition hornL2 = hornL1.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(252, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4f, 0f, -0.7f, 0f, 0f));
        PartDefinition frillL = head.addOrReplaceChild("frill_l", CubeListBuilder.create()
                .texOffs(230, 10).addBox(-0.5f, -2f, 0f, 1, 4, 3),
                PartPose.offsetAndRotation(3.6f, -3f, 1f, 0f, 0.5f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(132, 0).addBox(-3f, -2.5f, -3.5f, 6, 4, 7)
                .texOffs(190, 0).addBox(-2f, 1.5f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(-6.5f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition rightPauldronSpike = rightArm.addOrReplaceChild("right_pauldron_spike", CubeListBuilder.create()
                .texOffs(252, 8).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.5f, -2.5f, 0f, 0f, 0f, -0.5f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(206, 0).addBox(-2f, 0f, -2f, 4, 6, 4)
                .texOffs(16, 15).addBox(-2f, 1f, -2f, 4, 2, 4, new CubeDeformation(0.3f))
                .texOffs(0, 15).addBox(-2f, 6f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(132, 0).addBox(-3f, -2.5f, -3.5f, 6, 4, 7)
                .texOffs(222, 0).addBox(-2f, 1.5f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(6.5f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition leftPauldronSpike = leftArm.addOrReplaceChild("left_pauldron_spike", CubeListBuilder.create()
                .texOffs(252, 8).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.5f, -2.5f, 0f, 0f, 0f, 0.5f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(206, 0).addBox(-2f, 0f, -2f, 4, 6, 4)
                .texOffs(16, 15).addBox(-2f, 1f, -2f, 4, 2, 4, new CubeDeformation(0.3f))
                .texOffs(0, 15).addBox(-2f, 6f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0f, 0f, 0f));
        PartDefinition lute = body.addOrReplaceChild("lute", CubeListBuilder.create()
                .texOffs(132, 11).addBox(-3f, -3f, -1f, 6, 6, 2)
                .texOffs(158, 0).addBox(-8f, -5f, -0.5f, 5, 10, 1)
                .texOffs(158, 0).addBox(3f, -5f, -0.5f, 5, 10, 1)
                .texOffs(38, 0).addBox(-1f, -17f, -0.5f, 2, 14, 1)
                .texOffs(160, 11).addBox(-1.5f, -21f, -1f, 3, 4, 2)
                .texOffs(126, 12).addBox(-0.5f, 3f, -1.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -7f, -4.5f, 0f, 0f, 0.75f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "right_leg" -> root.getChild("right_leg");
            case "right_shin" -> root.getChild("right_leg").getChild("right_shin");
            case "right_foot" -> root.getChild("right_leg").getChild("right_shin").getChild("right_foot");
            case "left_leg" -> root.getChild("left_leg");
            case "left_shin" -> root.getChild("left_leg").getChild("left_shin");
            case "left_foot" -> root.getChild("left_leg").getChild("left_shin").getChild("left_foot");
            case "body" -> root.getChild("body");
            case "strap" -> root.getChild("body").getChild("strap");
            case "chain" -> root.getChild("body").getChild("chain");
            case "cloth_front" -> root.getChild("body").getChild("cloth_front");
            case "cloth_back" -> root.getChild("body").getChild("cloth_back");
            case "spine0" -> root.getChild("body").getChild("spine0");
            case "spine1" -> root.getChild("body").getChild("spine1");
            case "spine2" -> root.getChild("body").getChild("spine2");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("tail").getChild("tail_tip");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "horn_r" -> root.getChild("body").getChild("head").getChild("horn_r");
            case "horn_r1" -> root.getChild("body").getChild("head").getChild("horn_r").getChild("horn_r1");
            case "horn_r2" -> root.getChild("body").getChild("head").getChild("horn_r").getChild("horn_r1").getChild("horn_r2");
            case "frill_r" -> root.getChild("body").getChild("head").getChild("frill_r");
            case "horn_l" -> root.getChild("body").getChild("head").getChild("horn_l");
            case "horn_l1" -> root.getChild("body").getChild("head").getChild("horn_l").getChild("horn_l1");
            case "horn_l2" -> root.getChild("body").getChild("head").getChild("horn_l").getChild("horn_l1").getChild("horn_l2");
            case "frill_l" -> root.getChild("body").getChild("head").getChild("frill_l");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "right_pauldron_spike" -> root.getChild("body").getChild("right_arm").getChild("right_pauldron_spike");
            case "right_forearm" -> root.getChild("body").getChild("right_arm").getChild("right_forearm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "left_pauldron_spike" -> root.getChild("body").getChild("left_arm").getChild("left_pauldron_spike");
            case "left_forearm" -> root.getChild("body").getChild("left_arm").getChild("left_forearm");
            case "lute" -> root.getChild("body").getChild("lute");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
