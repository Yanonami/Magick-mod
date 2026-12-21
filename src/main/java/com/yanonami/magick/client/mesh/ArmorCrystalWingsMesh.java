package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_crystal_wings): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorCrystalWingsMesh
{
    private ArmorCrystalWingsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(0.8f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition wingRight = body.addOrReplaceChild("wing_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.5f, 3f, 3f, 0f, 0.38397244f, 0f));
        PartDefinition s0 = wingRight.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2f, -23f, -0.5f, 4, 23, 1),
                PartPose.offsetAndRotation(-1.5f, 0f, 0f, 0f, 0f, -0.2443461f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(0f, -22.6f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = wingRight.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(10, 0).addBox(-2f, -21f, -0.5f, 4, 21, 1, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(-1.5f, 0.4f, 0.3f, 0f, 0f, -0.62831855f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.049999997f)),
                PartPose.offsetAndRotation(0f, -20.6f, 0f, 0f, 0f, 0f));
        PartDefinition s4 = wingRight.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1.5f, -18f, -0.5f, 3, 18, 1, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(-1.5f, 0.8f, 0.6f, 0f, 0f, -1.012291f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.08f)),
                PartPose.offsetAndRotation(0f, -17.6f, 0f, 0f, 0f, 0f));
        PartDefinition s6 = wingRight.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -15f, -0.5f, 3, 15, 1, new CubeDeformation(-0.089999996f)),
                PartPose.offsetAndRotation(-1.5f, 1.2f, 0.9f, 0f, 0f, -1.3962634f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(106, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.11f)),
                PartPose.offsetAndRotation(0f, -14.6f, 0f, 0f, 0f, 0f));
        PartDefinition s8 = wingRight.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.12f)),
                PartPose.offsetAndRotation(-1.5f, 1.6f, 1.2f, 0f, 0f, -1.7802359f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(112, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.14f)),
                PartPose.offsetAndRotation(0f, -10.6f, 0f, 0f, 0f, 0f));
        PartDefinition s10 = wingRight.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1f, -8f, -0.5f, 2, 8, 1, new CubeDeformation(-0.14999999f)),
                PartPose.offsetAndRotation(-1.5f, 2f, 1.5f, 0f, 0f, -2.1642082f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(124, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.16999999f)),
                PartPose.offsetAndRotation(0f, -7.6f, 0f, 0f, 0f, 0f));
        PartDefinition s12 = wingRight.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-1f, 0f, 0.5f, 0f, 0f, 0.7853982f));
        PartDefinition wingLeft = body.addOrReplaceChild("wing_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.5f, 3f, 3f, 0f, -0.38397244f, 0f));
        PartDefinition s13 = wingLeft.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2f, -23f, -0.5f, 4, 23, 1),
                PartPose.offsetAndRotation(1.5f, 0f, 0f, 0f, 0f, 0.2443461f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(0f, -22.6f, 0f, 0f, 0f, 0f));
        PartDefinition s15 = wingLeft.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(10, 0).addBox(-2f, -21f, -0.5f, 4, 21, 1, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(1.5f, 0.4f, 0.3f, 0f, 0f, 0.62831855f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(98, 4).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.049999997f)),
                PartPose.offsetAndRotation(0f, -20.6f, 0f, 0f, 0f, 0f));
        PartDefinition s17 = wingLeft.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1.5f, -18f, -0.5f, 3, 18, 1, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(1.5f, 0.8f, 0.6f, 0f, 0f, 1.012291f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(118, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.08f)),
                PartPose.offsetAndRotation(0f, -17.6f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = wingLeft.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -15f, -0.5f, 3, 15, 1, new CubeDeformation(-0.089999996f)),
                PartPose.offsetAndRotation(1.5f, 1.2f, 0.9f, 0f, 0f, 1.3962634f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(74, 6).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.11f)),
                PartPose.offsetAndRotation(0f, -14.6f, 0f, 0f, 0f, 0f));
        PartDefinition s21 = wingLeft.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.12f)),
                PartPose.offsetAndRotation(1.5f, 1.6f, 1.2f, 0f, 0f, 1.7802359f));
        PartDefinition s22 = s21.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(80, 6).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.14f)),
                PartPose.offsetAndRotation(0f, -10.6f, 0f, 0f, 0f, 0f));
        PartDefinition s23 = wingLeft.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1f, -8f, -0.5f, 2, 8, 1, new CubeDeformation(-0.14999999f)),
                PartPose.offsetAndRotation(1.5f, 2f, 1.5f, 0f, 0f, 2.1642082f));
        PartDefinition s24 = s23.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(86, 6).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.16999999f)),
                PartPose.offsetAndRotation(0f, -7.6f, 0f, 0f, 0f, 0f));
        PartDefinition s25 = wingLeft.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(1f, 0f, 0.5f, 0f, 0f, 0.7853982f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "hat" -> root.getChild("hat");
            case "body" -> root.getChild("body");
            case "right_arm" -> root.getChild("right_arm");
            case "left_arm" -> root.getChild("left_arm");
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "wing_right" -> root.getChild("body").getChild("wing_right");
            case "s0" -> root.getChild("body").getChild("wing_right").getChild("s0");
            case "s1" -> root.getChild("body").getChild("wing_right").getChild("s0").getChild("s1");
            case "s2" -> root.getChild("body").getChild("wing_right").getChild("s2");
            case "s3" -> root.getChild("body").getChild("wing_right").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("body").getChild("wing_right").getChild("s4");
            case "s5" -> root.getChild("body").getChild("wing_right").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("body").getChild("wing_right").getChild("s6");
            case "s7" -> root.getChild("body").getChild("wing_right").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("body").getChild("wing_right").getChild("s8");
            case "s9" -> root.getChild("body").getChild("wing_right").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("body").getChild("wing_right").getChild("s10");
            case "s11" -> root.getChild("body").getChild("wing_right").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("body").getChild("wing_right").getChild("s12");
            case "wing_left" -> root.getChild("body").getChild("wing_left");
            case "s13" -> root.getChild("body").getChild("wing_left").getChild("s13");
            case "s14" -> root.getChild("body").getChild("wing_left").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("body").getChild("wing_left").getChild("s15");
            case "s16" -> root.getChild("body").getChild("wing_left").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("body").getChild("wing_left").getChild("s17");
            case "s18" -> root.getChild("body").getChild("wing_left").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("body").getChild("wing_left").getChild("s19");
            case "s20" -> root.getChild("body").getChild("wing_left").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("body").getChild("wing_left").getChild("s21");
            case "s22" -> root.getChild("body").getChild("wing_left").getChild("s21").getChild("s22");
            case "s23" -> root.getChild("body").getChild("wing_left").getChild("s23");
            case "s24" -> root.getChild("body").getChild("wing_left").getChild("s23").getChild("s24");
            case "s25" -> root.getChild("body").getChild("wing_left").getChild("s25");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
