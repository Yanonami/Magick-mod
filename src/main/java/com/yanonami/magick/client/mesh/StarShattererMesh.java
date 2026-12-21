package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_star_shatterer): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class StarShattererMesh
{
    private StarShattererMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -16f, -1f, 2, 28, 2)
                .texOffs(76, 7).addBox(-1.5f, -15f, -1.5f, 3, 1, 3)
                .texOffs(76, 7).addBox(-1.5f, -5f, -1.5f, 3, 1, 3)
                .texOffs(76, 7).addBox(-1.5f, 5f, -1.5f, 3, 1, 3)
                .texOffs(116, 0).addBox(-1.5f, 11f, -1.5f, 3, 3, 3, new CubeDeformation(0.2f))
                .texOffs(108, 7).addBox(-0.5f, 14f, -0.5f, 1, 1, 1, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(116, 6).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-1f, -15f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(116, 6).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.6632251f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(62, 7).addBox(-0.5f, -4f, -1f, 1, 4, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.6632251f));
        PartDefinition s3 = weapon.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(116, 6).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(1f, -15f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(116, 6).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.6632251f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(62, 7).addBox(-0.5f, -4f, -1f, 1, 4, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.6632251f));
        PartDefinition s6 = weapon.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-3f, -3f, -3f, 6, 6, 6, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, -21f, 0f, 0f, 0f, 0f));
        PartDefinition s7 = weapon.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-3f, -3f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(0f, -21f, 0f, 0f, 0.7853982f, 0.7853982f));
        PartDefinition s8 = weapon.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-0.5f, -2.5f, -1f, 1, 5, 2),
                PartPose.offsetAndRotation(5.553823f, -16.33979f, 0f, 0f, 0f, -5.5850534f));
        PartDefinition s9 = weapon.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -2.5f, -1f, 2, 5, 2, new CubeDeformation(0.006f)),
                PartPose.offsetAndRotation(3.0086293f, -13.912112f, 0f, 0f, 0f, -5.113815f));
        PartDefinition s10 = weapon.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -2.5f, -1f, 2, 5, 2, new CubeDeformation(0.012f)),
                PartPose.offsetAndRotation(-0.5371248f, -13.318757f, 0f, 0f, 0f, -4.6425757f));
        PartDefinition s11 = weapon.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1.5f, -2.5f, -1f, 3, 5, 2, new CubeDeformation(0.018f)),
                PartPose.offsetAndRotation(-4.19756f, -14.014087f, 0f, 0f, 0f, -4.171337f));
        PartDefinition s12 = weapon.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1.5f, -2.5f, -1f, 3, 5, 2, new CubeDeformation(0.024f)),
                PartPose.offsetAndRotation(-6.9115915f, -16.681158f, 0f, 0f, 0f, -3.700098f));
        PartDefinition s13 = weapon.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2f, -2.5f, -1.5f, 4, 5, 3, new CubeDeformation(0.030000001f)),
                PartPose.offsetAndRotation(-8.567274f, -20.25046f, 0f, 0f, 0f, -3.2288592f));
        PartDefinition s14 = weapon.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2f, -2.5f, -1.5f, 4, 5, 3, new CubeDeformation(0.036f)),
                PartPose.offsetAndRotation(-7.973781f, -24.221617f, 0f, 0f, 0f, -2.7576203f));
        PartDefinition s15 = weapon.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.5f, -2.5f, -1.5f, 5, 5, 3, new CubeDeformation(0.042f)),
                PartPose.offsetAndRotation(-5.937334f, -27.830122f, 0f, 0f, 0f, -2.2863812f));
        PartDefinition s16 = weapon.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.5f, -2.5f, -1.5f, 5, 5, 3, new CubeDeformation(0.048f)),
                PartPose.offsetAndRotation(-2.1893933f, -29.781176f, 0f, 0f, 0f, -1.8151424f));
        PartDefinition s17 = weapon.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2.5f, -2.5f, -1.5f, 5, 5, 3, new CubeDeformation(0.054f)),
                PartPose.offsetAndRotation(2.035807f, -29.818048f, 0f, 0f, 0f, -1.3439035f));
        PartDefinition s18 = weapon.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2f, -2.5f, -1.5f, 4, 5, 3, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(5.527973f, -27.587982f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition flame0 = weapon.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(124, 6).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.3809462f, -13.749537f, 0f, 0f, 0f, -4.310963f));
        PartDefinition flame1 = weapon.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(68, 7).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-1.0237019f, -12.662612f, 0f, 0f, 0f, -3.7524579f));
        PartDefinition flame2 = weapon.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(72, 7).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-5.53802f, -14.161117f, 0f, 0f, 0f, -3.1939526f));
        PartDefinition flame3 = weapon.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(-8.698771f, -18.004774f, 0f, 0f, 0f, -2.6354473f));
        PartDefinition s19 = flame3.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(88, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -5.6f, 0f, 0f, 0f, -0.38397244f));
        PartDefinition flame4 = weapon.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(-9.353952f, -23.15953f, 0f, 0f, 0f, -2.0769417f));
        PartDefinition s20 = flame4.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(92, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -5.6f, 0f, 0f, 0f, -0.38397244f));
        PartDefinition flame5 = weapon.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(-7.071068f, -28.071068f, 0f, 0f, 0f, -1.5184364f));
        PartDefinition s21 = flame5.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(96, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -5.6f, 0f, 0f, 0f, -0.38397244f));
        PartDefinition flame6 = weapon.addOrReplaceChild("flame6", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(-2.339491f, -31.13345f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition s22 = flame6.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(100, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -5.6f, 0f, 0f, 0f, -0.38397244f));
        PartDefinition flame7 = weapon.addOrReplaceChild("flame7", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(3.3859088f, -30.833393f, 0f, 0f, 0f, -0.40142572f));
        PartDefinition s23 = flame7.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(104, 7).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -5.6f, 0f, 0f, 0f, -0.38397244f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(112, 7).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(5f, -34f, 0f, 0.34906584f, 0.5235988f, 0.7853982f));
        PartDefinition orbit1 = weapon.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(32, 8).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(-1f, -32f, 0f, 0.34906584f, 0.5235988f, 0.7853982f));
        PartDefinition orbit2 = weapon.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(36, 8).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.4f)),
                PartPose.offsetAndRotation(-7f, -30f, 0f, 0.34906584f, 0.5235988f, 0.7853982f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "s1" -> root.getChild("weapon").getChild("s0").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s18");
            case "flame0" -> root.getChild("weapon").getChild("flame0");
            case "flame1" -> root.getChild("weapon").getChild("flame1");
            case "flame2" -> root.getChild("weapon").getChild("flame2");
            case "flame3" -> root.getChild("weapon").getChild("flame3");
            case "s19" -> root.getChild("weapon").getChild("flame3").getChild("s19");
            case "flame4" -> root.getChild("weapon").getChild("flame4");
            case "s20" -> root.getChild("weapon").getChild("flame4").getChild("s20");
            case "flame5" -> root.getChild("weapon").getChild("flame5");
            case "s21" -> root.getChild("weapon").getChild("flame5").getChild("s21");
            case "flame6" -> root.getChild("weapon").getChild("flame6");
            case "s22" -> root.getChild("weapon").getChild("flame6").getChild("s22");
            case "flame7" -> root.getChild("weapon").getChild("flame7");
            case "s23" -> root.getChild("weapon").getChild("flame7").getChild("s23");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "orbit1" -> root.getChild("weapon").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("orbit2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
