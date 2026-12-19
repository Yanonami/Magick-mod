package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (fire_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FirePatronMesh
{
    private FirePatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(76, 16).addBox(-2.5f, -1f, -2.5f, 5, 7, 5),
                PartPose.offsetAndRotation(-4f, 13.8f, 5f, -0.35f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(48, 38).addBox(-2f, 0f, -2f, 4, 4, 4)
                .texOffs(0, 40).addBox(-2.5f, 1f, -2.5f, 5, 2, 5)
                .texOffs(64, 38).addBox(-2.5f, 4f, -4.5f, 5, 1, 6)
                .texOffs(48, 31).addBox(-2.2f, 4f, -7f, 1, 1, 3)
                .texOffs(48, 31).addBox(-0.5f, 4f, -7f, 1, 1, 3)
                .texOffs(48, 31).addBox(1.2f, 4f, -7f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0.35f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(76, 16).addBox(-2.5f, -1f, -2.5f, 5, 7, 5),
                PartPose.offsetAndRotation(4f, 13.8f, 5f, -0.35f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(48, 38).addBox(-2f, 0f, -2f, 4, 4, 4)
                .texOffs(20, 40).addBox(-2.5f, 1f, -2.5f, 5, 2, 5)
                .texOffs(64, 38).addBox(-2.5f, 4f, -4.5f, 5, 1, 6)
                .texOffs(48, 31).addBox(-2.2f, 4f, -7f, 1, 1, 3)
                .texOffs(48, 31).addBox(-0.5f, 4f, -7f, 1, 1, 3)
                .texOffs(48, 31).addBox(1.2f, 4f, -7f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0.35f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -12f, -4f, 10, 12, 8)
                .texOffs(36, 0).addBox(-6.5f, -15f, -4.5f, 13, 6, 10)
                .texOffs(96, 27).addBox(-4.5f, -1f, -3.5f, 9, 3, 7)
                .texOffs(56, 29).addBox(-7f, -15.5f, -5f, 14, 3, 6)
                .texOffs(96, 52).addBox(-4.5f, -14f, -5.5f, 9, 5, 1)
                .texOffs(0, 59).addBox(-3.5f, -9f, -5.5f, 7, 3, 1)
                .texOffs(106, 62).addBox(-2.5f, -6f, -5.3f, 5, 2, 1)
                .texOffs(122, 16).addBox(-1f, -4f, -5.1f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 13f, 5f, 1.05f, 0f, 0f));
        PartDefinition tail0 = root.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(116, 37).addBox(-1f, -1f, 0f, 2, 2, 4),
                PartPose.offsetAndRotation(0f, 12f, 8f, -0.3f, 0.3f, 0f));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(84, 45).addBox(-1f, -1f, 0f, 2, 2, 5),
                PartPose.offsetAndRotation(0f, 0f, 4f, 0.5f, 0f, 0f));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(84, 45).addBox(-1f, -1f, 0f, 2, 2, 5),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0.5f, 0f, 0f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(84, 45).addBox(-1f, -1f, 0f, 2, 2, 5),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0.45f, 0f, 0f));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(116, 37).addBox(-1f, -1f, 0f, 2, 2, 4),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0.4f, 0f, 0f));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(116, 37).addBox(-1f, -1f, 0f, 2, 2, 4),
                PartPose.offsetAndRotation(0f, 0f, 4f, 0.35f, 0f, 0f));
        PartDefinition tailTip = tail5.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(28, 47).addBox(-1.5f, -1.5f, 0f, 3, 3, 3)
                .texOffs(26, 20).addBox(-1f, -1f, 2.5f, 2, 2, 3)
                .texOffs(122, 19).addBox(-0.5f, -2.5f, 3.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 4f, 0.5f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(36, 16).addBox(-2.5f, -2f, -2.5f, 5, 10, 5)
                .texOffs(96, 16).addBox(-3.5f, -3f, -3f, 7, 5, 6),
                PartPose.offsetAndRotation(-7.5f, 7f, -6f, 0f, 0f, 0.1f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-2.5f, 0f, -2.5f, 5, 8, 5)
                .texOffs(106, 58).addBox(-2f, 0.5f, 2f, 4, 3, 1)
                .texOffs(0, 31).addBox(-3f, 4f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(64, 45).addBox(-2.5f, 0f, -3f, 5, 2, 5)
                .texOffs(122, 25).addBox(-2.4f, 0.5f, -4f, 1, 1, 1)
                .texOffs(122, 25).addBox(-1.0500001f, 0.5f, -4f, 1, 1, 1)
                .texOffs(122, 25).addBox(0.29999995f, 0.5f, -4f, 1, 1, 1)
                .texOffs(122, 25).addBox(1.6500001f, 0.5f, -4f, 1, 1, 1)
                .texOffs(86, 43).addBox(-2.5f, 0f, -3.8f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(36, 16).addBox(-2.5f, -2f, -2.5f, 5, 10, 5)
                .texOffs(0, 20).addBox(-3.5f, -3f, -3f, 7, 5, 6),
                PartPose.offsetAndRotation(7.5f, 7f, -6f, 0f, 0f, -0.1f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-2.5f, 0f, -2.5f, 5, 8, 5)
                .texOffs(78, 59).addBox(-2f, 0.5f, 2f, 4, 3, 1)
                .texOffs(24, 31).addBox(-3f, 4f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(64, 45).addBox(-2.5f, 0f, -3f, 5, 2, 5)
                .texOffs(122, 25).addBox(-2.4f, 0.5f, -4f, 1, 1, 1)
                .texOffs(122, 25).addBox(-1.0500001f, 0.5f, -4f, 1, 1, 1)
                .texOffs(122, 25).addBox(0.29999995f, 0.5f, -4f, 1, 1, 1)
                .texOffs(122, 25).addBox(1.6500001f, 0.5f, -4f, 1, 1, 1)
                .texOffs(86, 43).addBox(1.5f, 0f, -3.8f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-4.5f, -8f, -4f, 9, 8, 8)
                .texOffs(0, 54).addBox(-2.5f, -3.5f, -5.5f, 5, 3, 2)
                .texOffs(96, 37).addBox(-2.5f, -11f, -2.5f, 5, 3, 5)
                .texOffs(54, 59).addBox(-1.5f, -12f, -1.5f, 3, 1, 3)
                .texOffs(122, 22).addBox(-0.5f, -13f, -0.5f, 1, 1, 2)
                .texOffs(28, 53).addBox(-3.5f, -0.5f, -4.5f, 7, 2, 3)
                .texOffs(66, 59).addBox(-2f, 1f, -4f, 4, 2, 2)
                .texOffs(116, 0).addBox(-5.5f, -4.5f, -2.5f, 1, 4, 4)
                .texOffs(116, 8).addBox(4.5f, -4.5f, -2.5f, 1, 4, 4)
                .texOffs(48, 35).addBox(-7f, -5.5f, 1f, 2, 2, 1)
                .texOffs(40, 40).addBox(5f, -5.5f, 1f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 8f, -9f, 0f, 0f, 0f));
        PartDefinition hornR0 = head.addOrReplaceChild("horn_r0", CubeListBuilder.create()
                .texOffs(98, 45).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-3.516283f, -7.8f, -0.5f, 0f, 0f, 1.0471976f));
        PartDefinition hornR1 = head.addOrReplaceChild("horn_r1", CubeListBuilder.create()
                .texOffs(112, 45).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-5.8891916f, -9.486891f, -0.19999999f, 0f, 0f, 0.38397244f));
        PartDefinition hornR2 = head.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(40, 46).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-8.60255f, -9.345047f, 0.100000024f, 0f, 0f, -0.27925268f));
        PartDefinition hornR3 = head.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(0, 47).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-10.493362f, -7.6748056f, 0.40000004f, 0f, 0f, -0.9424778f));
        PartDefinition hornR4 = head.addOrReplaceChild("horn_r4", CubeListBuilder.create()
                .texOffs(26, 25).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-10.897929f, -5.381342f, 0.70000005f, 0f, 0f, -1.6057029f));
        PartDefinition hornR5 = head.addOrReplaceChild("horn_r5", CubeListBuilder.create()
                .texOffs(86, 38).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-9.874738f, -3.5073583f, 1f, 0f, 0f, -2.268928f));
        PartDefinition hornR6 = head.addOrReplaceChild("horn_r6", CubeListBuilder.create()
                .texOffs(54, 46).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-8.082152f, -2.7611866f, 1.3000001f, 0f, 0f, -2.9321532f));
        PartDefinition hornR7 = head.addOrReplaceChild("horn_r7", CubeListBuilder.create()
                .texOffs(116, 52).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-6.4040723f, -3.2530148f, 1.6000001f, 0f, 0f, -3.5953782f));
        PartDefinition hornR8 = head.addOrReplaceChild("horn_r8", CubeListBuilder.create()
                .texOffs(14, 54).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-5.522653f, -4.5355835f, 1.9000001f, 0f, 0f, -4.2586036f));
        PartDefinition hornR9 = head.addOrReplaceChild("horn_r9", CubeListBuilder.create()
                .texOffs(40, 43).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 2, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-5.6415195f, -5.8950324f, 2.2f, 0f, 0f, -4.9218283f));
        PartDefinition hornR10 = head.addOrReplaceChild("horn_r10", CubeListBuilder.create()
                .texOffs(48, 53).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 2, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(-6.47154f, -6.7256713f, 2.5f, 0f, 0f, -5.5850534f));
        PartDefinition hornL0 = head.addOrReplaceChild("horn_l0", CubeListBuilder.create()
                .texOffs(14, 47).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(3.516283f, -7.8f, -0.5f, 0f, 0f, -1.0471976f));
        PartDefinition hornL1 = head.addOrReplaceChild("horn_l1", CubeListBuilder.create()
                .texOffs(54, 52).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(5.8891916f, -9.486891f, -0.19999999f, 0f, 0f, -0.38397244f));
        PartDefinition hornL2 = head.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(68, 52).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(8.60255f, -9.345047f, 0.100000024f, 0f, 0f, 0.27925268f));
        PartDefinition hornL3 = head.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(82, 52).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 4, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(10.493362f, -7.6748056f, 0.40000004f, 0f, 0f, 0.9424778f));
        PartDefinition hornL4 = head.addOrReplaceChild("horn_l4", CubeListBuilder.create()
                .texOffs(116, 57).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(10.897929f, -5.381342f, 0.70000005f, 0f, 0f, 1.6057029f));
        PartDefinition hornL5 = head.addOrReplaceChild("horn_l5", CubeListBuilder.create()
                .texOffs(24, 58).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(9.874738f, -3.5073583f, 1f, 0f, 0f, 2.268928f));
        PartDefinition hornL6 = head.addOrReplaceChild("horn_l6", CubeListBuilder.create()
                .texOffs(34, 58).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(8.082152f, -2.7611866f, 1.3000001f, 0f, 0f, 2.9321532f));
        PartDefinition hornL7 = head.addOrReplaceChild("horn_l7", CubeListBuilder.create()
                .texOffs(44, 58).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(6.4040723f, -3.2530148f, 1.6000001f, 0f, 0f, 3.5953782f));
        PartDefinition hornL8 = head.addOrReplaceChild("horn_l8", CubeListBuilder.create()
                .texOffs(96, 58).addBox(-1f, -1f, -1f, 2, 2, 3, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(5.522653f, -4.5355835f, 1.9000001f, 0f, 0f, 4.2586036f));
        PartDefinition hornL9 = head.addOrReplaceChild("horn_l9", CubeListBuilder.create()
                .texOffs(16, 59).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 2, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(5.6415195f, -5.8950324f, 2.2f, 0f, 0f, 4.9218283f));
        PartDefinition hornL10 = head.addOrReplaceChild("horn_l10", CubeListBuilder.create()
                .texOffs(88, 59).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 2, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(6.47154f, -6.7256713f, 2.5f, 0f, 0f, 5.5850534f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "right_leg" -> root.getChild("right_leg");
            case "right_shin" -> root.getChild("right_leg").getChild("right_shin");
            case "left_leg" -> root.getChild("left_leg");
            case "left_shin" -> root.getChild("left_leg").getChild("left_shin");
            case "body" -> root.getChild("body");
            case "tail0" -> root.getChild("tail0");
            case "tail1" -> root.getChild("tail0").getChild("tail1");
            case "tail2" -> root.getChild("tail0").getChild("tail1").getChild("tail2");
            case "tail3" -> root.getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3");
            case "tail4" -> root.getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4");
            case "tail5" -> root.getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5");
            case "tail_tip" -> root.getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail_tip");
            case "right_arm" -> root.getChild("right_arm");
            case "right_forearm" -> root.getChild("right_arm").getChild("right_forearm");
            case "right_hand" -> root.getChild("right_arm").getChild("right_forearm").getChild("right_hand");
            case "left_arm" -> root.getChild("left_arm");
            case "left_forearm" -> root.getChild("left_arm").getChild("left_forearm");
            case "left_hand" -> root.getChild("left_arm").getChild("left_forearm").getChild("left_hand");
            case "head" -> root.getChild("head");
            case "horn_r0" -> root.getChild("head").getChild("horn_r0");
            case "horn_r1" -> root.getChild("head").getChild("horn_r1");
            case "horn_r2" -> root.getChild("head").getChild("horn_r2");
            case "horn_r3" -> root.getChild("head").getChild("horn_r3");
            case "horn_r4" -> root.getChild("head").getChild("horn_r4");
            case "horn_r5" -> root.getChild("head").getChild("horn_r5");
            case "horn_r6" -> root.getChild("head").getChild("horn_r6");
            case "horn_r7" -> root.getChild("head").getChild("horn_r7");
            case "horn_r8" -> root.getChild("head").getChild("horn_r8");
            case "horn_r9" -> root.getChild("head").getChild("horn_r9");
            case "horn_r10" -> root.getChild("head").getChild("horn_r10");
            case "horn_l0" -> root.getChild("head").getChild("horn_l0");
            case "horn_l1" -> root.getChild("head").getChild("horn_l1");
            case "horn_l2" -> root.getChild("head").getChild("horn_l2");
            case "horn_l3" -> root.getChild("head").getChild("horn_l3");
            case "horn_l4" -> root.getChild("head").getChild("horn_l4");
            case "horn_l5" -> root.getChild("head").getChild("horn_l5");
            case "horn_l6" -> root.getChild("head").getChild("horn_l6");
            case "horn_l7" -> root.getChild("head").getChild("horn_l7");
            case "horn_l8" -> root.getChild("head").getChild("horn_l8");
            case "horn_l9" -> root.getChild("head").getChild("horn_l9");
            case "horn_l10" -> root.getChild("head").getChild("horn_l10");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
