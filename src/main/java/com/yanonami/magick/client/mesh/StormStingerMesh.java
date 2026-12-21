package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_storm_stinger): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class StormStingerMesh
{
    private StormStingerMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -4f, -1f, 2, 13, 2)
                .texOffs(52, 0).addBox(-1.5f, 9f, -1.5f, 3, 2, 3)
                .texOffs(38, 0).addBox(-2f, -6f, -1.5f, 4, 2, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-1f, -5f, 0f, 0f, 0f, -1.3089969f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.096f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.092f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.088f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s5 = weapon.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-0.5f, -6f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.096f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.092f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s8 = weapon.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1f, -5f, 0f, 0f, 0f, 1.3089969f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.096f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.092f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.088f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s13 = weapon.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0.5f, -6f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.096f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.092f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s16 = weapon.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0.06981317f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s22 = s21.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s23 = s22.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.028f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition s24 = s23.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, -0.13962634f));
        PartDefinition s25 = weapon.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.6f, -9f, 0f, 0f, 0f, -0.83775806f));
        PartDefinition s26 = weapon.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-1.67f, -12.3f, 0f, 0f, 0f, -0.9250245f));
        PartDefinition s27 = weapon.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-1.88f, -15.6f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s28 = weapon.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(-2.23f, -18.9f, 0f, 0f, 0f, -1.0995574f));
        PartDefinition s29 = weapon.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-2.72f, -22.2f, 0f, 0f, 0f, -1.1868238f));
        PartDefinition s30 = weapon.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-3.35f, -25.5f, 0f, 0f, 0f, -1.2740904f));
        PartDefinition wingLeft = weapon.addOrReplaceChild("wing_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -5f, -1.4f, 0f, 1.5707964f, 0f));
        PartDefinition s31 = wingLeft.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -9f, -0.5f, 3, 9, 1, new CubeDeformation(-0.4f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 1.012291f));
        PartDefinition s32 = wingLeft.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-1f, -7f, -0.5f, 2, 7, 1, new CubeDeformation(-0.4f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 1.6580628f));
        PartDefinition wingRight = weapon.addOrReplaceChild("wing_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -5f, 1.4f, 0f, -1.5707964f, 0f));
        PartDefinition s33 = wingRight.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -9f, -0.5f, 3, 9, 1, new CubeDeformation(-0.4f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 1.012291f));
        PartDefinition s34 = wingRight.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-1f, -7f, -0.5f, 2, 7, 1, new CubeDeformation(-0.4f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 1.6580628f));
        PartDefinition ribbon0 = weapon.addOrReplaceChild("ribbon0", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0.43633232f));
        PartDefinition ribbon2 = ribbon0.addOrReplaceChild("ribbon2", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 4.6f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition ribbon1 = weapon.addOrReplaceChild("ribbon1", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition ribbon3 = ribbon1.addOrReplaceChild("ribbon3", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 4.6f, 0f, 0f, 0f, 0.5235988f));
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
            case "s3" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s8").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s8").getChild("s9").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s13").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20").getChild("s21").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20").getChild("s21").getChild("s22").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20").getChild("s21").getChild("s22").getChild("s23").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("s25");
            case "s26" -> root.getChild("weapon").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("s28");
            case "s29" -> root.getChild("weapon").getChild("s29");
            case "s30" -> root.getChild("weapon").getChild("s30");
            case "wing_left" -> root.getChild("weapon").getChild("wing_left");
            case "s31" -> root.getChild("weapon").getChild("wing_left").getChild("s31");
            case "s32" -> root.getChild("weapon").getChild("wing_left").getChild("s32");
            case "wing_right" -> root.getChild("weapon").getChild("wing_right");
            case "s33" -> root.getChild("weapon").getChild("wing_right").getChild("s33");
            case "s34" -> root.getChild("weapon").getChild("wing_right").getChild("s34");
            case "ribbon0" -> root.getChild("weapon").getChild("ribbon0");
            case "ribbon2" -> root.getChild("weapon").getChild("ribbon0").getChild("ribbon2");
            case "ribbon1" -> root.getChild("weapon").getChild("ribbon1");
            case "ribbon3" -> root.getChild("weapon").getChild("ribbon1").getChild("ribbon3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
