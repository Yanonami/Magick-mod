package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_ember_wings): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorEmberWingsMesh
{
    private ArmorEmberWingsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(0.8f)),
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
                PartPose.offsetAndRotation(-1.5f, 3f, 3f, 0f, 0.34906584f, 0f));
        PartDefinition s0 = wingRight.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 0.5f, 0f, 0f, 0f));
        PartDefinition s1 = wingRight.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-0.5f, -14f, -0.5f, 1, 14, 1),
                PartPose.offsetAndRotation(-1.2f, 0f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(114, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -13.5f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition s3 = wingRight.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-2.5f, -11f, -0.5f, 5, 11, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-1.2f, 0f, 0.1f, 0f, 0f, -0.567232f));
        PartDefinition flame0 = s1.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -16f, 0f, 0f, 0f, 0f));
        PartDefinition s4 = wingRight.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -18f, -0.5f, 1, 18, 1),
                PartPose.offsetAndRotation(-1.2f, 0f, 0.2f, 0f, 0f, -0.7853982f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(118, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -17.5f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition s6 = wingRight.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.5f, -15f, -0.5f, 5, 15, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-1.2f, 0f, 0.3f, 0f, 0f, -1.0210177f));
        PartDefinition flame1 = s4.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -20f, 0f, 0f, 0f, 0f));
        PartDefinition s7 = wingRight.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-0.5f, -16f, -0.5f, 1, 16, 1),
                PartPose.offsetAndRotation(-1.2f, 0f, 0.4f, 0f, 0f, -1.2566371f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -15.5f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition s9 = wingRight.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2.5f, -13f, -0.5f, 5, 13, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-1.2f, 0f, 0.5f, 0f, 0f, -1.5009831f));
        PartDefinition flame2 = s7.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -18f, 0f, 0f, 0f, 0f));
        PartDefinition s10 = wingRight.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-0.5f, -12f, -0.5f, 1, 12, 1),
                PartPose.offsetAndRotation(-1.2f, 0f, 0.6f, 0f, 0f, -1.7453293f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(76, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -11.5f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition flame3 = s10.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, 0f));
        PartDefinition wingLeft = body.addOrReplaceChild("wing_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.5f, 3f, 3f, 0f, -0.34906584f, 0f));
        PartDefinition s12 = wingLeft.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 0.5f, 0f, 0f, 0f));
        PartDefinition s13 = wingLeft.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-0.5f, -14f, -0.5f, 1, 14, 1),
                PartPose.offsetAndRotation(1.2f, 0f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(80, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -13.5f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition s15 = wingLeft.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-2.5f, -11f, -0.5f, 5, 11, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(1.2f, 0f, 0.1f, 0f, 0f, 0.567232f));
        PartDefinition flame4 = s13.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -16f, 0f, 0f, 0f, 0f));
        PartDefinition s16 = wingLeft.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -18f, -0.5f, 1, 18, 1),
                PartPose.offsetAndRotation(1.2f, 0f, 0.2f, 0f, 0f, 0.7853982f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(84, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -17.5f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition s18 = wingLeft.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.5f, -15f, -0.5f, 5, 15, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(1.2f, 0f, 0.3f, 0f, 0f, 1.0210177f));
        PartDefinition flame5 = s16.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(96, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -20f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = wingLeft.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-0.5f, -16f, -0.5f, 1, 16, 1),
                PartPose.offsetAndRotation(1.2f, 0f, 0.4f, 0f, 0f, 1.2566371f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(88, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -15.5f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition s21 = wingLeft.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2.5f, -13f, -0.5f, 5, 13, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(1.2f, 0f, 0.5f, 0f, 0f, 1.5009831f));
        PartDefinition flame6 = s19.addOrReplaceChild("flame6", CubeListBuilder.create()
                .texOffs(102, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -18f, 0f, 0f, 0f, 0f));
        PartDefinition s22 = wingLeft.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-0.5f, -12f, -0.5f, 1, 12, 1),
                PartPose.offsetAndRotation(1.2f, 0f, 0.6f, 0f, 0f, 1.7453293f));
        PartDefinition s23 = s22.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(92, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -11.5f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition flame7 = s22.addOrReplaceChild("flame7", CubeListBuilder.create()
                .texOffs(108, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, 0f));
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
            case "s1" -> root.getChild("body").getChild("wing_right").getChild("s1");
            case "s2" -> root.getChild("body").getChild("wing_right").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("body").getChild("wing_right").getChild("s3");
            case "flame0" -> root.getChild("body").getChild("wing_right").getChild("s1").getChild("flame0");
            case "s4" -> root.getChild("body").getChild("wing_right").getChild("s4");
            case "s5" -> root.getChild("body").getChild("wing_right").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("body").getChild("wing_right").getChild("s6");
            case "flame1" -> root.getChild("body").getChild("wing_right").getChild("s4").getChild("flame1");
            case "s7" -> root.getChild("body").getChild("wing_right").getChild("s7");
            case "s8" -> root.getChild("body").getChild("wing_right").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("body").getChild("wing_right").getChild("s9");
            case "flame2" -> root.getChild("body").getChild("wing_right").getChild("s7").getChild("flame2");
            case "s10" -> root.getChild("body").getChild("wing_right").getChild("s10");
            case "s11" -> root.getChild("body").getChild("wing_right").getChild("s10").getChild("s11");
            case "flame3" -> root.getChild("body").getChild("wing_right").getChild("s10").getChild("flame3");
            case "wing_left" -> root.getChild("body").getChild("wing_left");
            case "s12" -> root.getChild("body").getChild("wing_left").getChild("s12");
            case "s13" -> root.getChild("body").getChild("wing_left").getChild("s13");
            case "s14" -> root.getChild("body").getChild("wing_left").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("body").getChild("wing_left").getChild("s15");
            case "flame4" -> root.getChild("body").getChild("wing_left").getChild("s13").getChild("flame4");
            case "s16" -> root.getChild("body").getChild("wing_left").getChild("s16");
            case "s17" -> root.getChild("body").getChild("wing_left").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("body").getChild("wing_left").getChild("s18");
            case "flame5" -> root.getChild("body").getChild("wing_left").getChild("s16").getChild("flame5");
            case "s19" -> root.getChild("body").getChild("wing_left").getChild("s19");
            case "s20" -> root.getChild("body").getChild("wing_left").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("body").getChild("wing_left").getChild("s21");
            case "flame6" -> root.getChild("body").getChild("wing_left").getChild("s19").getChild("flame6");
            case "s22" -> root.getChild("body").getChild("wing_left").getChild("s22");
            case "s23" -> root.getChild("body").getChild("wing_left").getChild("s22").getChild("s23");
            case "flame7" -> root.getChild("body").getChild("wing_left").getChild("s22").getChild("flame7");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
