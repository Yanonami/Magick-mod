package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (tome_golem): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class TomeGolemMesh
{
    private TomeGolemMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(164, 21).addBox(-2.5f, 0f, -2.5f, 5, 3, 5),
                PartPose.offsetAndRotation(-3.4f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition rlB1 = rightLeg.addOrReplaceChild("rl_b1", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-3f, 0f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 3f, 0f, 0f, 0.18f, -0.04f));
        PartDefinition rlB2 = rightLeg.addOrReplaceChild("rl_b2", CubeListBuilder.create()
                .texOffs(20, 23).addBox(-2.5f, 0f, -2.5f, 5, 2, 5),
                PartPose.offsetAndRotation(-0.3f, 6f, 0f, 0f, -0.28f, 0f));
        PartDefinition rlB3 = rightLeg.addOrReplaceChild("rl_b3", CubeListBuilder.create()
                .texOffs(116, 21).addBox(-3f, 0f, -3f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0.12f, 0f));
        PartDefinition rlFoot = rightLeg.addOrReplaceChild("rl_foot", CubeListBuilder.create()
                .texOffs(126, 0).addBox(-3.5f, 0f, -4.5f, 7, 2, 9),
                PartPose.offsetAndRotation(0f, 10f, -0.5f, 0f, -0.08f, 0f));
        PartDefinition rlFlap = rightLeg.addOrReplaceChild("rl_flap", CubeListBuilder.create()
                .texOffs(118, 29).addBox(-4f, 0f, -2.5f, 4, 1, 5),
                PartPose.offsetAndRotation(-2.6f, 4f, 0f, 0f, 0f, -0.45f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-2.5f, 0f, -2.5f, 5, 3, 5),
                PartPose.offsetAndRotation(3.4f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition llB1 = leftLeg.addOrReplaceChild("ll_b1", CubeListBuilder.create()
                .texOffs(186, 20).addBox(-3f, 0f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 3f, 0f, 0f, -0.18f, 0.04f));
        PartDefinition llB2 = leftLeg.addOrReplaceChild("ll_b2", CubeListBuilder.create()
                .texOffs(64, 29).addBox(-2.5f, 0f, -2.5f, 5, 2, 5),
                PartPose.offsetAndRotation(0.3f, 6f, 0f, 0f, 0.28f, 0f));
        PartDefinition llB3 = leftLeg.addOrReplaceChild("ll_b3", CubeListBuilder.create()
                .texOffs(140, 21).addBox(-3f, 0f, -3f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, -0.12f, 0f));
        PartDefinition llFoot = leftLeg.addOrReplaceChild("ll_foot", CubeListBuilder.create()
                .texOffs(158, 0).addBox(-3.5f, 0f, -4.5f, 7, 2, 9),
                PartPose.offsetAndRotation(0f, 10f, -0.5f, 0f, 0.08f, 0f));
        PartDefinition llFlap = leftLeg.addOrReplaceChild("ll_flap", CubeListBuilder.create()
                .texOffs(136, 29).addBox(0f, 0f, -2.5f, 4, 1, 5),
                PartPose.offsetAndRotation(2.6f, 4f, 0f, 0f, 0f, 0.45f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition hips = body.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(88, 11).addBox(-5f, -3f, -3.5f, 10, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.1f, 0f));
        PartDefinition waist = body.addOrReplaceChild("waist", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-5.5f, -3f, -4f, 11, 3, 8),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, -0.12f, -0.04f));
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6.5f, -5f, -4.5f, 13, 5, 9),
                PartPose.offsetAndRotation(0f, -6f, 0.3f, 0f, 0.06f, 0.03f));
        PartDefinition shoulders = body.addOrReplaceChild("shoulders", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-7f, -4f, -4f, 14, 4, 8),
                PartPose.offsetAndRotation(0f, -11f, 0f, 0f, -0.08f, 0f));
        PartDefinition jut0 = body.addOrReplaceChild("jut0", CubeListBuilder.create()
                .texOffs(102, 29).addBox(-1.5f, -1f, -4f, 3, 2, 5),
                PartPose.offsetAndRotation(-5f, -7f, -4f, 0.4f, 0.6f, 0.2f));
        PartDefinition jut1 = body.addOrReplaceChild("jut1", CubeListBuilder.create()
                .texOffs(70, 12).addBox(-1.5f, -1f, -1f, 4, 2, 5),
                PartPose.offsetAndRotation(5.5f, -9f, 2f, -0.3f, -0.5f, -0.4f));
        PartDefinition jut2 = body.addOrReplaceChild("jut2", CubeListBuilder.create()
                .texOffs(84, 29).addBox(-2f, -1f, 0f, 4, 2, 5),
                PartPose.offsetAndRotation(-3f, -13f, 3.5f, -0.6f, 0.3f, 0.2f));
        PartDefinition jut3 = body.addOrReplaceChild("jut3", CubeListBuilder.create()
                .texOffs(154, 29).addBox(-1.5f, -1f, -4f, 3, 2, 4),
                PartPose.offsetAndRotation(4f, -2f, -3.5f, 0.2f, -0.4f, 0.3f));
        PartDefinition standL = body.addOrReplaceChild("stand_l", CubeListBuilder.create()
                .texOffs(174, 11).addBox(-1f, -6f, -2f, 2, 6, 4),
                PartPose.offsetAndRotation(5f, -15f, 1f, 0f, 0.3f, 0.25f));
        PartDefinition standR = body.addOrReplaceChild("stand_r", CubeListBuilder.create()
                .texOffs(242, 11).addBox(-1f, -5f, -2f, 2, 5, 4),
                PartPose.offsetAndRotation(-4.5f, -15f, -1f, 0.15f, -0.2f, -0.3f));
        PartDefinition sheet0 = body.addOrReplaceChild("sheet0", CubeListBuilder.create()
                .texOffs(248, 29).addBox(0f, 0f, 0f, 3, 4, 0),
                PartPose.offsetAndRotation(2f, -5f, -4.8f, 0.3f, 0.2f, 0.5f));
        PartDefinition sheet1 = body.addOrReplaceChild("sheet1", CubeListBuilder.create()
                .texOffs(248, 29).addBox(0f, 0f, 0f, 3, 4, 0),
                PartPose.offsetAndRotation(-4f, -9f, 4.6f, -0.4f, 0f, -0.4f));
        PartDefinition sheet2 = body.addOrReplaceChild("sheet2", CubeListBuilder.create()
                .texOffs(52, 30).addBox(0f, 0f, 0f, 3, 3, 0),
                PartPose.offsetAndRotation(6f, -12f, -2f, 0.2f, 1.2f, 0.6f));
        PartDefinition scroll = body.addOrReplaceChild("scroll", CubeListBuilder.create()
                .texOffs(80, 19).addBox(-1.5f, 0f, -1f, 3, 1, 1)
                .texOffs(246, 0).addBox(-1.5f, 1f, -0.5f, 3, 11, 0)
                .texOffs(70, 19).addBox(-2f, 12f, -1f, 4, 1, 1),
                PartPose.offsetAndRotation(1.5f, -3f, -4.5f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(44, 12).addBox(-3.5f, -3f, -3f, 7, 3, 6),
                PartPose.offsetAndRotation(0f, -15f, 0f, 0f, 0f, 0f));
        PartDefinition pageRight = head.addOrReplaceChild("page_right", CubeListBuilder.create()
                .texOffs(186, 11).addBox(-6f, -1f, -4f, 6, 1, 8)
                .texOffs(64, 21).addBox(-5.5f, -2f, -3.5f, 6, 1, 7),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, 0.45f));
        PartDefinition pageLeft = head.addOrReplaceChild("page_left", CubeListBuilder.create()
                .texOffs(214, 11).addBox(0f, -1f, -4f, 6, 1, 8)
                .texOffs(90, 21).addBox(0f, -2f, -3.5f, 6, 1, 7),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, -0.45f));
        PartDefinition ribbon = pageLeft.addOrReplaceChild("ribbon", CubeListBuilder.create()
                .texOffs(252, 0).addBox(0f, 0f, 0f, 1, 7, 0),
                PartPose.offsetAndRotation(3f, -1f, -4f, 0.3f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(190, 0).addBox(-3.5f, -2.5f, -3.5f, 7, 4, 7),
                PartPose.offsetAndRotation(-8.5f, -13f, 0f, 0f, 0f, 0f));
        PartDefinition raB1 = rightArm.addOrReplaceChild("ra_b1", CubeListBuilder.create()
                .texOffs(24, 14).addBox(-2.5f, 0f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(0f, 1.5f, 0f, 0f, -0.22f, -0.05f));
        PartDefinition raB2 = rightArm.addOrReplaceChild("ra_b2", CubeListBuilder.create()
                .texOffs(210, 20).addBox(-2.5f, 0f, -3f, 5, 3, 6),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0f, 0.3f, 0f));
        PartDefinition raHand = rightArm.addOrReplaceChild("ra_hand", CubeListBuilder.create()
                .texOffs(122, 11).addBox(-3f, 0f, -3.5f, 6, 3, 7),
                PartPose.offsetAndRotation(0f, 8.5f, 0f, 0f, -0.15f, 0f));
        PartDefinition raSheet0 = raHand.addOrReplaceChild("ra_sheet0", CubeListBuilder.create()
                .texOffs(248, 29).addBox(0f, 0f, 0f, 3, 4, 0),
                PartPose.offsetAndRotation(-1f, 3f, -2f, 0.3f, 0f, 0.3f));
        PartDefinition raSheet1 = raHand.addOrReplaceChild("ra_sheet1", CubeListBuilder.create()
                .texOffs(248, 29).addBox(0f, 0f, 0f, 3, 4, 0),
                PartPose.offsetAndRotation(0.5f, 3f, 0f, -0.2f, 0.4f, -0.2f));
        PartDefinition raSheet2 = raHand.addOrReplaceChild("ra_sheet2", CubeListBuilder.create()
                .texOffs(52, 30).addBox(0f, 0f, 0f, 3, 3, 0),
                PartPose.offsetAndRotation(-0.5f, 3f, 2f, -0.4f, -0.3f, 0.1f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(218, 0).addBox(-3.5f, -2.5f, -3.5f, 7, 4, 7),
                PartPose.offsetAndRotation(8.5f, -13f, 0f, 0f, 0f, 0f));
        PartDefinition laB1 = leftArm.addOrReplaceChild("la_b1", CubeListBuilder.create()
                .texOffs(44, 21).addBox(-2.5f, 0f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(0f, 1.5f, 0f, 0f, 0.22f, 0.05f));
        PartDefinition laB2 = leftArm.addOrReplaceChild("la_b2", CubeListBuilder.create()
                .texOffs(232, 20).addBox(-2.5f, 0f, -3f, 5, 3, 6),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0f, -0.3f, 0f));
        PartDefinition laHand = leftArm.addOrReplaceChild("la_hand", CubeListBuilder.create()
                .texOffs(148, 11).addBox(-3f, 0f, -3.5f, 6, 3, 7),
                PartPose.offsetAndRotation(0f, 8.5f, 0f, 0f, 0.15f, 0f));
        PartDefinition laSheet0 = laHand.addOrReplaceChild("la_sheet0", CubeListBuilder.create()
                .texOffs(248, 29).addBox(0f, 0f, 0f, 3, 4, 0),
                PartPose.offsetAndRotation(-1f, 3f, -2f, 0.3f, 0f, 0.3f));
        PartDefinition laSheet1 = laHand.addOrReplaceChild("la_sheet1", CubeListBuilder.create()
                .texOffs(248, 29).addBox(0f, 0f, 0f, 3, 4, 0),
                PartPose.offsetAndRotation(0.5f, 3f, 0f, -0.2f, 0.4f, -0.2f));
        PartDefinition laSheet2 = laHand.addOrReplaceChild("la_sheet2", CubeListBuilder.create()
                .texOffs(52, 30).addBox(0f, 0f, 0f, 3, 3, 0),
                PartPose.offsetAndRotation(-0.5f, 3f, 2f, -0.4f, -0.3f, 0.1f));
        PartDefinition orbit0 = body.addOrReplaceChild("orbit0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition orbit0A = orbit0.addOrReplaceChild("orbit0_a", CubeListBuilder.create()
                .texOffs(168, 29).addBox(0f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.5f));
        PartDefinition orbit0B = orbit0.addOrReplaceChild("orbit0_b", CubeListBuilder.create()
                .texOffs(184, 29).addBox(-4f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.5f));
        PartDefinition orbit1 = body.addOrReplaceChild("orbit1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition orbit1A = orbit1.addOrReplaceChild("orbit1_a", CubeListBuilder.create()
                .texOffs(200, 29).addBox(0f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.5f));
        PartDefinition orbit1B = orbit1.addOrReplaceChild("orbit1_b", CubeListBuilder.create()
                .texOffs(216, 29).addBox(-4f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.5f));
        PartDefinition orbit2 = body.addOrReplaceChild("orbit2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition orbit2A = orbit2.addOrReplaceChild("orbit2_a", CubeListBuilder.create()
                .texOffs(232, 29).addBox(0f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.5f));
        PartDefinition orbit2B = orbit2.addOrReplaceChild("orbit2_b", CubeListBuilder.create()
                .texOffs(20, 30).addBox(-4f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.5f));
        PartDefinition orbit3 = body.addOrReplaceChild("orbit3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition orbit3A = orbit3.addOrReplaceChild("orbit3_a", CubeListBuilder.create()
                .texOffs(36, 30).addBox(0f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.5f));
        PartDefinition orbit3B = orbit3.addOrReplaceChild("orbit3_b", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-4f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.5f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "right_leg" -> root.getChild("right_leg");
            case "rl_b1" -> root.getChild("right_leg").getChild("rl_b1");
            case "rl_b2" -> root.getChild("right_leg").getChild("rl_b2");
            case "rl_b3" -> root.getChild("right_leg").getChild("rl_b3");
            case "rl_foot" -> root.getChild("right_leg").getChild("rl_foot");
            case "rl_flap" -> root.getChild("right_leg").getChild("rl_flap");
            case "left_leg" -> root.getChild("left_leg");
            case "ll_b1" -> root.getChild("left_leg").getChild("ll_b1");
            case "ll_b2" -> root.getChild("left_leg").getChild("ll_b2");
            case "ll_b3" -> root.getChild("left_leg").getChild("ll_b3");
            case "ll_foot" -> root.getChild("left_leg").getChild("ll_foot");
            case "ll_flap" -> root.getChild("left_leg").getChild("ll_flap");
            case "body" -> root.getChild("body");
            case "hips" -> root.getChild("body").getChild("hips");
            case "waist" -> root.getChild("body").getChild("waist");
            case "chest" -> root.getChild("body").getChild("chest");
            case "shoulders" -> root.getChild("body").getChild("shoulders");
            case "jut0" -> root.getChild("body").getChild("jut0");
            case "jut1" -> root.getChild("body").getChild("jut1");
            case "jut2" -> root.getChild("body").getChild("jut2");
            case "jut3" -> root.getChild("body").getChild("jut3");
            case "stand_l" -> root.getChild("body").getChild("stand_l");
            case "stand_r" -> root.getChild("body").getChild("stand_r");
            case "sheet0" -> root.getChild("body").getChild("sheet0");
            case "sheet1" -> root.getChild("body").getChild("sheet1");
            case "sheet2" -> root.getChild("body").getChild("sheet2");
            case "scroll" -> root.getChild("body").getChild("scroll");
            case "head" -> root.getChild("body").getChild("head");
            case "page_right" -> root.getChild("body").getChild("head").getChild("page_right");
            case "page_left" -> root.getChild("body").getChild("head").getChild("page_left");
            case "ribbon" -> root.getChild("body").getChild("head").getChild("page_left").getChild("ribbon");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "ra_b1" -> root.getChild("body").getChild("right_arm").getChild("ra_b1");
            case "ra_b2" -> root.getChild("body").getChild("right_arm").getChild("ra_b2");
            case "ra_hand" -> root.getChild("body").getChild("right_arm").getChild("ra_hand");
            case "ra_sheet0" -> root.getChild("body").getChild("right_arm").getChild("ra_hand").getChild("ra_sheet0");
            case "ra_sheet1" -> root.getChild("body").getChild("right_arm").getChild("ra_hand").getChild("ra_sheet1");
            case "ra_sheet2" -> root.getChild("body").getChild("right_arm").getChild("ra_hand").getChild("ra_sheet2");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "la_b1" -> root.getChild("body").getChild("left_arm").getChild("la_b1");
            case "la_b2" -> root.getChild("body").getChild("left_arm").getChild("la_b2");
            case "la_hand" -> root.getChild("body").getChild("left_arm").getChild("la_hand");
            case "la_sheet0" -> root.getChild("body").getChild("left_arm").getChild("la_hand").getChild("la_sheet0");
            case "la_sheet1" -> root.getChild("body").getChild("left_arm").getChild("la_hand").getChild("la_sheet1");
            case "la_sheet2" -> root.getChild("body").getChild("left_arm").getChild("la_hand").getChild("la_sheet2");
            case "orbit0" -> root.getChild("body").getChild("orbit0");
            case "orbit0_a" -> root.getChild("body").getChild("orbit0").getChild("orbit0_a");
            case "orbit0_b" -> root.getChild("body").getChild("orbit0").getChild("orbit0_b");
            case "orbit1" -> root.getChild("body").getChild("orbit1");
            case "orbit1_a" -> root.getChild("body").getChild("orbit1").getChild("orbit1_a");
            case "orbit1_b" -> root.getChild("body").getChild("orbit1").getChild("orbit1_b");
            case "orbit2" -> root.getChild("body").getChild("orbit2");
            case "orbit2_a" -> root.getChild("body").getChild("orbit2").getChild("orbit2_a");
            case "orbit2_b" -> root.getChild("body").getChild("orbit2").getChild("orbit2_b");
            case "orbit3" -> root.getChild("body").getChild("orbit3");
            case "orbit3_a" -> root.getChild("body").getChild("orbit3").getChild("orbit3_a");
            case "orbit3_b" -> root.getChild("body").getChild("orbit3").getChild("orbit3_b");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
