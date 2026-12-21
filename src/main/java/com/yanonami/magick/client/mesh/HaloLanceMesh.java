package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_halo_lance): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class HaloLanceMesh
{
    private HaloLanceMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -14f, -1f, 2, 24, 2, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.6f, 4f, 0f, 0f, 0f, -0.6632251f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.2f, 1.8f, 0f, 0f, 0f, 0.6632251f));
        PartDefinition s2 = weapon.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.6f, 4f, 0f, 0f, 0f, 0.6632251f));
        PartDefinition s3 = weapon.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.2f, 1.8f, 0f, 0f, 0f, -0.6632251f));
        PartDefinition s4 = weapon.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.6f, -1.2f, 0f, 0f, 0.7853982f, -0.6632251f));
        PartDefinition s5 = weapon.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.2f, -3.4f, 0f, 0f, 0.7853982f, 0.6632251f));
        PartDefinition s6 = weapon.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.6f, -1.2f, 0f, 0f, 0.7853982f, 0.6632251f));
        PartDefinition s7 = weapon.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.2f, -3.4f, 0f, 0f, 0.7853982f, -0.6632251f));
        PartDefinition s8 = weapon.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.6f, -6.4f, 0f, 0f, 1.5707964f, -0.6632251f));
        PartDefinition s9 = weapon.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.2f, -8.6f, 0f, 0f, 1.5707964f, 0.6632251f));
        PartDefinition s10 = weapon.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.6f, -6.4f, 0f, 0f, 1.5707964f, 0.6632251f));
        PartDefinition s11 = weapon.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.2f, -8.6f, 0f, 0f, 1.5707964f, -0.6632251f));
        PartDefinition s12 = weapon.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.6f, -11.6f, 0f, 0f, 2.3561945f, -0.6632251f));
        PartDefinition s13 = weapon.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.2f, -13.8f, 0f, 0f, 2.3561945f, 0.6632251f));
        PartDefinition s14 = weapon.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.6f, -11.6f, 0f, 0f, 2.3561945f, 0.6632251f));
        PartDefinition s15 = weapon.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.2f, -13.8f, 0f, 0f, 2.3561945f, -0.6632251f));
        PartDefinition s16 = weapon.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, -13f, 0f, 0f, 0f, 0f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0f, 0f, 0f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2f, -5f, -1f, 4, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0f, 0f, 0f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, 0f));
        PartDefinition s21 = s17.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-2f, -1f, 0f, 0f, 0f, -2.1816616f));
        PartDefinition s22 = s18.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.6f, -2f, 0f, 0f, 0f, -1.0471976f));
        PartDefinition s23 = s17.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(2f, -1f, 0f, 0f, 0f, 2.1816616f));
        PartDefinition s24 = s18.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.6f, -2f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition halo0 = weapon.addOrReplaceChild("halo0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -11f, 0f, 0.13962634f, 0f, 0f));
        PartDefinition s25 = halo0.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 6f, 0f, 0f, 0f));
        PartDefinition s26 = s25.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0.6f, -1.5707964f, 0f, 0f));
        PartDefinition s27 = halo0.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(3f, 0f, 5.196152f, 0f, 0.5235988f, 0f));
        PartDefinition s28 = halo0.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(5.1961527f, 0f, 2.9999998f, 0f, 1.0471976f, 0f));
        PartDefinition s29 = s28.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0.6f, -1.5707964f, 0f, 0f));
        PartDefinition s30 = halo0.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(6f, 0f, -2.6226834E-7f, 0f, 1.5707964f, 0f));
        PartDefinition s31 = halo0.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(5.196152f, 0f, -3.0000002f, 0f, 2.0943952f, 0f));
        PartDefinition s32 = s31.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0.6f, -1.5707964f, 0f, 0f));
        PartDefinition s33 = halo0.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(3.0000002f, 0f, -5.196152f, 0f, 2.6179938f, 0f));
        PartDefinition s34 = halo0.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(-5.245367E-7f, 0f, -6f, 0f, 3.1415927f, 0f));
        PartDefinition s35 = s34.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0.6f, -1.5707964f, 0f, 0f));
        PartDefinition s36 = halo0.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-3f, 0f, -5.1961527f, 0f, 3.6651914f, 0f));
        PartDefinition s37 = halo0.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(-5.1961527f, 0f, -2.9999993f, 0f, 4.1887903f, 0f));
        PartDefinition s38 = s37.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0.6f, -1.5707964f, 0f, 0f));
        PartDefinition s39 = halo0.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-6f, 0f, 7.154928E-8f, 0f, 4.712389f, 0f));
        PartDefinition s40 = halo0.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2),
                PartPose.offsetAndRotation(-5.1961527f, 0f, 2.9999995f, 0f, 5.2359877f, 0f));
        PartDefinition s41 = s40.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0.6f, -1.5707964f, 0f, 0f));
        PartDefinition s42 = halo0.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-2f, -1f, -1f, 4, 2, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-3.000001f, 0f, 5.1961517f, 0f, 5.7595863f, 0f));
        PartDefinition wingLeft = weapon.addOrReplaceChild("wing_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition s43 = wingLeft.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -9f, -0.5f, 3, 9, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition s44 = wingLeft.addOrReplaceChild("s44", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1.5f, -7f, -0.5f, 3, 7, 1, new CubeDeformation(-0.32000002f)),
                PartPose.offsetAndRotation(0f, 1.2f, 0f, 0f, 0f, -1.43117f));
        PartDefinition s45 = wingLeft.addOrReplaceChild("s45", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -5f, -0.5f, 3, 5, 1, new CubeDeformation(-0.34f)),
                PartPose.offsetAndRotation(0f, 2.4f, 0f, 0f, 0f, -1.9896754f));
        PartDefinition wingRight = weapon.addOrReplaceChild("wing_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition s46 = wingRight.addOrReplaceChild("s46", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1.5f, -9f, -0.5f, 3, 9, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition s47 = wingRight.addOrReplaceChild("s47", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1.5f, -7f, -0.5f, 3, 7, 1, new CubeDeformation(-0.32000002f)),
                PartPose.offsetAndRotation(0f, 1.2f, 0f, 0f, 0f, 1.43117f));
        PartDefinition s48 = wingRight.addOrReplaceChild("s48", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -5f, -0.5f, 3, 5, 1, new CubeDeformation(-0.34f)),
                PartPose.offsetAndRotation(0f, 2.4f, 0f, 0f, 0f, 1.9896754f));
        PartDefinition s49 = weapon.addOrReplaceChild("s49", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 3.1415927f));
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
            case "s2" -> root.getChild("weapon").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s5");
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
            case "s17" -> root.getChild("weapon").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s16").getChild("s17").getChild("s18").getChild("s24");
            case "halo0" -> root.getChild("weapon").getChild("halo0");
            case "s25" -> root.getChild("weapon").getChild("halo0").getChild("s25");
            case "s26" -> root.getChild("weapon").getChild("halo0").getChild("s25").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("halo0").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("halo0").getChild("s28");
            case "s29" -> root.getChild("weapon").getChild("halo0").getChild("s28").getChild("s29");
            case "s30" -> root.getChild("weapon").getChild("halo0").getChild("s30");
            case "s31" -> root.getChild("weapon").getChild("halo0").getChild("s31");
            case "s32" -> root.getChild("weapon").getChild("halo0").getChild("s31").getChild("s32");
            case "s33" -> root.getChild("weapon").getChild("halo0").getChild("s33");
            case "s34" -> root.getChild("weapon").getChild("halo0").getChild("s34");
            case "s35" -> root.getChild("weapon").getChild("halo0").getChild("s34").getChild("s35");
            case "s36" -> root.getChild("weapon").getChild("halo0").getChild("s36");
            case "s37" -> root.getChild("weapon").getChild("halo0").getChild("s37");
            case "s38" -> root.getChild("weapon").getChild("halo0").getChild("s37").getChild("s38");
            case "s39" -> root.getChild("weapon").getChild("halo0").getChild("s39");
            case "s40" -> root.getChild("weapon").getChild("halo0").getChild("s40");
            case "s41" -> root.getChild("weapon").getChild("halo0").getChild("s40").getChild("s41");
            case "s42" -> root.getChild("weapon").getChild("halo0").getChild("s42");
            case "wing_left" -> root.getChild("weapon").getChild("wing_left");
            case "s43" -> root.getChild("weapon").getChild("wing_left").getChild("s43");
            case "s44" -> root.getChild("weapon").getChild("wing_left").getChild("s44");
            case "s45" -> root.getChild("weapon").getChild("wing_left").getChild("s45");
            case "wing_right" -> root.getChild("weapon").getChild("wing_right");
            case "s46" -> root.getChild("weapon").getChild("wing_right").getChild("s46");
            case "s47" -> root.getChild("weapon").getChild("wing_right").getChild("s47");
            case "s48" -> root.getChild("weapon").getChild("wing_right").getChild("s48");
            case "s49" -> root.getChild("weapon").getChild("s49");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
