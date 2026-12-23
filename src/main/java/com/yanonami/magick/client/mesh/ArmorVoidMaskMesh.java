package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_void_mask): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorVoidMaskMesh
{
    private ArmorVoidMaskMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(0.6f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition mask = head.addOrReplaceChild("mask", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4.5f, -4.5f, 0f, 9, 9, 1)
                .texOffs(62, 9).addBox(-4f, -3.2f, -0.8f, 8, 1, 1)
                .texOffs(112, 6).addBox(-0.5f, -1.5f, -0.9f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4f, -5.2f, 0f, 0f, 0f));
        PartDefinition s0 = mask.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(80, 8).addBox(-1f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-2.8f, 1.2f, -0.5f, 0f, -0.34906584f, 0f));
        PartDefinition s1 = mask.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(80, 8).addBox(-1f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(2.8f, 1.2f, -0.5f, 0f, 0.34906584f, 0f));
        PartDefinition s2 = head.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(104, 6).addBox(-1f, -2f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-3.4f, -8.4f, -4.2f, -0.20943952f, 0f, -0.4886922f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(96, 7).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.8f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition s4 = head.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-1.7f, -8.4f, -4.2f, -0.20943952f, 0f, -0.2443461f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(88, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition s6 = head.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -8.4f, -4.2f, -0.20943952f, 0f, 0f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(124, 5).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition s8 = head.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(1.7f, -8.4f, -4.2f, -0.20943952f, 0f, 0.2443461f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(88, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition s10 = head.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(104, 6).addBox(-1f, -2f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(3.4f, -8.4f, -4.2f, -0.20943952f, 0f, 0.4886922f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(96, 7).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.8f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition flame0 = head.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-3f, -8f, 1f, -0.34906584f, 0f, -0.2617994f));
        PartDefinition s12 = flame0.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(118, 5).addBox(-1f, -4f, -0.5f, 2, 4, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.2443461f, 0f, 0.20943952f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0.27925268f, 0f, 0.2443461f));
        PartDefinition flame1 = head.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -6f, -1f, 3, 6, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -8.6f, 1.5f, -0.5235988f, 0f, 0f));
        PartDefinition s14 = flame1.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.2443461f, 0f, -0.20943952f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.27925268f, 0f, -0.2443461f));
        PartDefinition flame2 = head.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(3f, -8f, 1f, -0.34906584f, 0f, 0.2617994f));
        PartDefinition s16 = flame2.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(118, 5).addBox(-1f, -4f, -0.5f, 2, 4, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.2443461f, 0f, 0.20943952f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0.27925268f, 0f, 0.2443461f));
        PartDefinition flame3 = head.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -6f, -1f, 3, 6, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-4.6f, -5f, 2f, -1.0471976f, 0f, -0.43633232f));
        PartDefinition s18 = flame3.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.2443461f, 0f, -0.20943952f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.27925268f, 0f, -0.2443461f));
        PartDefinition flame4 = head.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -6f, -1f, 3, 6, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(4.6f, -5f, 2f, -1.0471976f, 0f, 0.43633232f));
        PartDefinition s20 = flame4.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.2443461f, 0f, 0.20943952f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.27925268f, 0f, 0.2443461f));
        PartDefinition flame5 = head.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1.5f, -7f, -1f, 3, 7, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-3f, -6f, 4.6f, -1.3089969f, 0f, -0.17453292f));
        PartDefinition s22 = flame5.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(0f, -6.7f, 0f, 0.2443461f, 0f, -0.20943952f));
        PartDefinition s23 = s22.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.27925268f, 0f, -0.2443461f));
        PartDefinition flame6 = head.addOrReplaceChild("flame6", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -8f, -1f, 3, 8, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -7f, 4.6f, -1.1868238f, 0f, 0f));
        PartDefinition s24 = flame6.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-1f, -7f, -0.5f, 2, 7, 1),
                PartPose.offsetAndRotation(0f, -7.7f, 0f, 0.2443461f, 0f, 0.20943952f));
        PartDefinition s25 = s24.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -6.7f, 0f, 0.27925268f, 0f, 0.2443461f));
        PartDefinition flame7 = head.addOrReplaceChild("flame7", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1.5f, -7f, -1f, 3, 7, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(3f, -6f, 4.6f, -1.3089969f, 0f, 0.17453292f));
        PartDefinition s26 = flame7.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(0f, -6.7f, 0f, 0.2443461f, 0f, -0.20943952f));
        PartDefinition s27 = s26.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.27925268f, 0f, -0.2443461f));
        PartDefinition flame8 = head.addOrReplaceChild("flame8", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -6f, -1f, 3, 6, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-2f, -2f, 4.6f, -1.7453293f, 0f, -0.20943952f));
        PartDefinition s28 = flame8.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.2443461f, 0f, 0.20943952f));
        PartDefinition s29 = s28.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.27925268f, 0f, 0.2443461f));
        PartDefinition flame9 = head.addOrReplaceChild("flame9", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -6f, -1f, 3, 6, 2, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(2f, -2f, 4.6f, -1.7453293f, 0f, 0.20943952f));
        PartDefinition s30 = flame9.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(0f, -5.7f, 0f, 0.2443461f, 0f, -0.20943952f));
        PartDefinition s31 = s30.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.27925268f, 0f, -0.2443461f));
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
            case "mask" -> root.getChild("head").getChild("mask");
            case "s0" -> root.getChild("head").getChild("mask").getChild("s0");
            case "s1" -> root.getChild("head").getChild("mask").getChild("s1");
            case "s2" -> root.getChild("head").getChild("s2");
            case "s3" -> root.getChild("head").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("head").getChild("s4");
            case "s5" -> root.getChild("head").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("head").getChild("s6");
            case "s7" -> root.getChild("head").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("head").getChild("s8");
            case "s9" -> root.getChild("head").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("head").getChild("s10");
            case "s11" -> root.getChild("head").getChild("s10").getChild("s11");
            case "flame0" -> root.getChild("head").getChild("flame0");
            case "s12" -> root.getChild("head").getChild("flame0").getChild("s12");
            case "s13" -> root.getChild("head").getChild("flame0").getChild("s12").getChild("s13");
            case "flame1" -> root.getChild("head").getChild("flame1");
            case "s14" -> root.getChild("head").getChild("flame1").getChild("s14");
            case "s15" -> root.getChild("head").getChild("flame1").getChild("s14").getChild("s15");
            case "flame2" -> root.getChild("head").getChild("flame2");
            case "s16" -> root.getChild("head").getChild("flame2").getChild("s16");
            case "s17" -> root.getChild("head").getChild("flame2").getChild("s16").getChild("s17");
            case "flame3" -> root.getChild("head").getChild("flame3");
            case "s18" -> root.getChild("head").getChild("flame3").getChild("s18");
            case "s19" -> root.getChild("head").getChild("flame3").getChild("s18").getChild("s19");
            case "flame4" -> root.getChild("head").getChild("flame4");
            case "s20" -> root.getChild("head").getChild("flame4").getChild("s20");
            case "s21" -> root.getChild("head").getChild("flame4").getChild("s20").getChild("s21");
            case "flame5" -> root.getChild("head").getChild("flame5");
            case "s22" -> root.getChild("head").getChild("flame5").getChild("s22");
            case "s23" -> root.getChild("head").getChild("flame5").getChild("s22").getChild("s23");
            case "flame6" -> root.getChild("head").getChild("flame6");
            case "s24" -> root.getChild("head").getChild("flame6").getChild("s24");
            case "s25" -> root.getChild("head").getChild("flame6").getChild("s24").getChild("s25");
            case "flame7" -> root.getChild("head").getChild("flame7");
            case "s26" -> root.getChild("head").getChild("flame7").getChild("s26");
            case "s27" -> root.getChild("head").getChild("flame7").getChild("s26").getChild("s27");
            case "flame8" -> root.getChild("head").getChild("flame8");
            case "s28" -> root.getChild("head").getChild("flame8").getChild("s28");
            case "s29" -> root.getChild("head").getChild("flame8").getChild("s28").getChild("s29");
            case "flame9" -> root.getChild("head").getChild("flame9");
            case "s30" -> root.getChild("head").getChild("flame9").getChild("s30");
            case "s31" -> root.getChild("head").getChild("flame9").getChild("s30").getChild("s31");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
