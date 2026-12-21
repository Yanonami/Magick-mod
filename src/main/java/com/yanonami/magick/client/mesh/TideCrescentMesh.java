package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_tide_crescent): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class TideCrescentMesh
{
    private TideCrescentMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -14f, -1f, 2, 26, 2)
                .texOffs(116, 0).addBox(-1.5f, -13f, -1.5f, 3, 1, 3)
                .texOffs(116, 0).addBox(-1.5f, -3f, -1.5f, 3, 1, 3)
                .texOffs(116, 0).addBox(-1.5f, 7f, -1.5f, 3, 1, 3)
                .texOffs(8, 0).addBox(-3f, -17f, -2f, 6, 4, 4)
                .texOffs(28, 0).addBox(-3.5f, -17.5f, -2.5f, 7, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2),
                PartPose.offsetAndRotation(-2f, -14.5f, 0f, 0f, 0f, -1.43117f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.29670596f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.29670596f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.29670596f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.29670596f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -4f, -1f, 3, 4, 2, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.29670596f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.29670596f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(116, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -1.0471976f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(112, 5).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -1.0471976f));
        PartDefinition flame1 = s7.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, 0.4886922f));
        PartDefinition s11 = weapon.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-4.5f, -13.2f, 0f, 0f, 0f, -2.6179938f));
        PartDefinition s12 = weapon.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-8.1f, -14.8f, 0f, 0f, 0f, -2.3038347f));
        PartDefinition s13 = weapon.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2),
                PartPose.offsetAndRotation(2f, -14.5f, 0f, 0f, 0f, 1.43117f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.29670596f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.29670596f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.29670596f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.29670596f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -4f, -1f, 3, 4, 2, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.29670596f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.29670596f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(116, 4).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s22 = s21.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(112, 5).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition flame0 = s19.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, -0.4886922f));
        PartDefinition s23 = weapon.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(4.5f, -13.2f, 0f, 0f, 0f, 2.6179938f));
        PartDefinition s24 = weapon.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(8.1f, -14.8f, 0f, 0f, 0f, 2.3038347f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -24f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit1 = weapon.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(28, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(2.6f, -28f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit2 = weapon.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(32, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-2.4f, -20.5f, 0f, 0f, 0f, 0.7853982f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "s1" -> root.getChild("weapon").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9").getChild("s10");
            case "flame1" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("flame1");
            case "s11" -> root.getChild("weapon").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20").getChild("s21").getChild("s22");
            case "flame0" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("flame0");
            case "s23" -> root.getChild("weapon").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s24");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "orbit1" -> root.getChild("weapon").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("orbit2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
