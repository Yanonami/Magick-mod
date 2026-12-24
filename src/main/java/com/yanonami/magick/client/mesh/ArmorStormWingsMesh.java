package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_storm_wings): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorStormWingsMesh
{
    private ArmorStormWingsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(0.8f)),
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
                .texOffs(64, 0).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 0.5f, 0f, 0f, 0f));
        PartDefinition s1 = wingRight.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1),
                PartPose.offsetAndRotation(-1.5f, 0f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition flame0 = s1.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -15f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s2 = wingRight.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -16f, -0.5f, 3, 16, 1, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(-1.5f, 0.3f, 0.25f, 0f, 0f, -0.54105204f));
        PartDefinition s3 = wingRight.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5f, -18f, -0.5f, 3, 18, 1, new CubeDeformation(-0.04f)),
                PartPose.offsetAndRotation(-1.5f, 0.6f, 0.5f, 0f, 0f, -0.82030475f));
        PartDefinition flame1 = s3.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -19f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s4 = wingRight.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -16f, -0.5f, 3, 16, 1, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(-1.5f, 0.9f, 0.75f, 0f, 0f, -1.0995574f));
        PartDefinition s5 = wingRight.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1, new CubeDeformation(-0.08f)),
                PartPose.offsetAndRotation(-1.5f, 1.2f, 1f, 0f, 0f, -1.3788102f));
        PartDefinition flame2 = s5.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -15f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s6 = wingRight.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.5f, -12f, -0.5f, 3, 12, 1, new CubeDeformation(-0.099999994f)),
                PartPose.offsetAndRotation(-1.5f, 1.5f, 1.25f, 0f, 0f, -1.6580628f));
        PartDefinition s7 = wingRight.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -10f, -0.5f, 3, 10, 1, new CubeDeformation(-0.12f)),
                PartPose.offsetAndRotation(-1.5f, 1.8f, 1.5f, 0f, 0f, -1.9373155f));
        PartDefinition flame3 = s7.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -11f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s8 = wingRight.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-6f, -6f, 1.2f, 0f, 0f, -0.5235988f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s10 = s8.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-2.4f, -5.5f, 0f, 0f, 0f, -0.17453292f));
        PartDefinition wingLeft = body.addOrReplaceChild("wing_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.5f, 3f, 3f, 0f, -0.38397244f, 0f));
        PartDefinition s11 = wingLeft.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 0.5f, 0f, 0f, 0f));
        PartDefinition s12 = wingLeft.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1),
                PartPose.offsetAndRotation(1.5f, 0f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition flame4 = s12.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -15f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s13 = wingLeft.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -16f, -0.5f, 3, 16, 1, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(1.5f, 0.3f, 0.25f, 0f, 0f, 0.54105204f));
        PartDefinition s14 = wingLeft.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5f, -18f, -0.5f, 3, 18, 1, new CubeDeformation(-0.04f)),
                PartPose.offsetAndRotation(1.5f, 0.6f, 0.5f, 0f, 0f, 0.82030475f));
        PartDefinition flame5 = s14.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -19f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s15 = wingLeft.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -16f, -0.5f, 3, 16, 1, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(1.5f, 0.9f, 0.75f, 0f, 0f, 1.0995574f));
        PartDefinition s16 = wingLeft.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1, new CubeDeformation(-0.08f)),
                PartPose.offsetAndRotation(1.5f, 1.2f, 1f, 0f, 0f, 1.3788102f));
        PartDefinition flame6 = s16.addOrReplaceChild("flame6", CubeListBuilder.create()
                .texOffs(100, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -15f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s17 = wingLeft.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.5f, -12f, -0.5f, 3, 12, 1, new CubeDeformation(-0.099999994f)),
                PartPose.offsetAndRotation(1.5f, 1.5f, 1.25f, 0f, 0f, 1.6580628f));
        PartDefinition s18 = wingLeft.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -10f, -0.5f, 3, 10, 1, new CubeDeformation(-0.12f)),
                PartPose.offsetAndRotation(1.5f, 1.8f, 1.5f, 0f, 0f, 1.9373155f));
        PartDefinition flame7 = s18.addOrReplaceChild("flame7", CubeListBuilder.create()
                .texOffs(104, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -11f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s19 = wingLeft.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(6f, -6f, 1.2f, 0f, 0f, 0.5235988f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(108, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, -1.0471976f));
        PartDefinition s21 = s19.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(2.4f, -5.5f, 0f, 0f, 0f, 0.17453292f));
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
            case "flame0" -> root.getChild("body").getChild("wing_right").getChild("s1").getChild("flame0");
            case "s2" -> root.getChild("body").getChild("wing_right").getChild("s2");
            case "s3" -> root.getChild("body").getChild("wing_right").getChild("s3");
            case "flame1" -> root.getChild("body").getChild("wing_right").getChild("s3").getChild("flame1");
            case "s4" -> root.getChild("body").getChild("wing_right").getChild("s4");
            case "s5" -> root.getChild("body").getChild("wing_right").getChild("s5");
            case "flame2" -> root.getChild("body").getChild("wing_right").getChild("s5").getChild("flame2");
            case "s6" -> root.getChild("body").getChild("wing_right").getChild("s6");
            case "s7" -> root.getChild("body").getChild("wing_right").getChild("s7");
            case "flame3" -> root.getChild("body").getChild("wing_right").getChild("s7").getChild("flame3");
            case "s8" -> root.getChild("body").getChild("wing_right").getChild("s8");
            case "s9" -> root.getChild("body").getChild("wing_right").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("body").getChild("wing_right").getChild("s8").getChild("s10");
            case "wing_left" -> root.getChild("body").getChild("wing_left");
            case "s11" -> root.getChild("body").getChild("wing_left").getChild("s11");
            case "s12" -> root.getChild("body").getChild("wing_left").getChild("s12");
            case "flame4" -> root.getChild("body").getChild("wing_left").getChild("s12").getChild("flame4");
            case "s13" -> root.getChild("body").getChild("wing_left").getChild("s13");
            case "s14" -> root.getChild("body").getChild("wing_left").getChild("s14");
            case "flame5" -> root.getChild("body").getChild("wing_left").getChild("s14").getChild("flame5");
            case "s15" -> root.getChild("body").getChild("wing_left").getChild("s15");
            case "s16" -> root.getChild("body").getChild("wing_left").getChild("s16");
            case "flame6" -> root.getChild("body").getChild("wing_left").getChild("s16").getChild("flame6");
            case "s17" -> root.getChild("body").getChild("wing_left").getChild("s17");
            case "s18" -> root.getChild("body").getChild("wing_left").getChild("s18");
            case "flame7" -> root.getChild("body").getChild("wing_left").getChild("s18").getChild("flame7");
            case "s19" -> root.getChild("body").getChild("wing_left").getChild("s19");
            case "s20" -> root.getChild("body").getChild("wing_left").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("body").getChild("wing_left").getChild("s19").getChild("s21");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
