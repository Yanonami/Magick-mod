package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_frozen_brambles): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FrozenBramblesMesh
{
    private FrozenBramblesMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -2f, -3f, 6, 5, 6)
                .texOffs(24, 0).addBox(-3.5f, 3f, -3.5f, 7, 2, 7)
                .texOffs(52, 0).addBox(-3f, 5f, -3f, 6, 2, 6, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 3.4f, 0f, 0f, 0.7853982f));
        PartDefinition finger0 = weapon.addOrReplaceChild("finger0", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.7f, -2f, -0.5f, 0f, 0f, -0.2443461f));
        PartDefinition s1 = finger0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0.13962634f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1f, 1f, -1.0471976f, 0f, 0f));
        PartDefinition finger5 = s1.addOrReplaceChild("finger5", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s3 = finger5.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -1.6f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.2443461f, 0f, 0f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition finger1 = weapon.addOrReplaceChild("finger1", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.9f, -2f, -0.5f, 0f, 0f, -0.06981317f));
        PartDefinition s6 = finger1.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0.13962634f, 0f, 0f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1f, 1f, -1.0471976f, 0f, 0f));
        PartDefinition finger6 = s6.addOrReplaceChild("finger6", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s8 = finger6.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -1.6f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.2443461f, 0f, 0f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition finger2 = weapon.addOrReplaceChild("finger2", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.9f, -2f, -0.5f, 0f, 0f, 0.08726646f));
        PartDefinition s11 = finger2.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0.13962634f, 0f, 0f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1f, 1f, -1.0471976f, 0f, 0f));
        PartDefinition finger7 = s11.addOrReplaceChild("finger7", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s13 = finger7.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -1.6f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.2443461f, 0f, 0f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition finger3 = weapon.addOrReplaceChild("finger3", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.7f, -2f, -0.5f, 0f, 0f, 0.2617994f));
        PartDefinition s16 = finger3.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0.13962634f, 0f, 0f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1f, 1f, -1.0471976f, 0f, 0f));
        PartDefinition finger8 = s16.addOrReplaceChild("finger8", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s18 = finger8.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -1.6f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.2443461f, 0f, 0f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition finger4 = weapon.addOrReplaceChild("finger4", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(3.2f, 1f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s21 = finger4.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, -2f, -1f, 2, 2, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0.13962634f, 0f, 0f));
        PartDefinition s22 = s21.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1f, 1f, -1.0471976f, 0f, 0f));
        PartDefinition finger9 = s21.addOrReplaceChild("finger9", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s23 = finger9.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -1.6f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s24 = s23.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.2443461f, 0f, 0f));
        PartDefinition s25 = s24.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s26 = weapon.addOrReplaceChild("s26", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.1628685f, 4f, 3.1949549f, 0f, 0.34906584f, 0f));
        PartDefinition s27 = s26.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, -2.0071287f, 0f, 0f));
        PartDefinition s28 = weapon.addOrReplaceChild("s28", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3.3483462f, 4f, 0.5904039f, 0f, 1.3962634f, 0f));
        PartDefinition s29 = s28.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, -2.3561945f, 0f, 0f));
        PartDefinition s30 = weapon.addOrReplaceChild("s30", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.185478f, 4f, -2.604551f, 0f, 2.443461f, 0f));
        PartDefinition s31 = s30.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, -2.0071287f, 0f, 0f));
        PartDefinition s32 = weapon.addOrReplaceChild("s32", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.1628685f, 4f, -3.1949549f, 0f, 3.4906585f, 0f));
        PartDefinition s33 = s32.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, -2.3561945f, 0f, 0f));
        PartDefinition s34 = weapon.addOrReplaceChild("s34", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3.3483465f, 4f, -0.5904037f, 0f, 4.537856f, 0f));
        PartDefinition s35 = s34.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, -2.0071287f, 0f, 0f));
        PartDefinition s36 = weapon.addOrReplaceChild("s36", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.1854782f, 4f, 2.6045508f, 0f, 5.5850534f, 0f));
        PartDefinition s37 = s36.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, -2.3561945f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "finger0" -> root.getChild("weapon").getChild("finger0");
            case "s1" -> root.getChild("weapon").getChild("finger0").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("finger0").getChild("s1").getChild("s2");
            case "finger5" -> root.getChild("weapon").getChild("finger0").getChild("s1").getChild("finger5");
            case "s3" -> root.getChild("weapon").getChild("finger0").getChild("s1").getChild("finger5").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("finger0").getChild("s1").getChild("finger5").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("finger0").getChild("s1").getChild("finger5").getChild("s3").getChild("s4").getChild("s5");
            case "finger1" -> root.getChild("weapon").getChild("finger1");
            case "s6" -> root.getChild("weapon").getChild("finger1").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("finger1").getChild("s6").getChild("s7");
            case "finger6" -> root.getChild("weapon").getChild("finger1").getChild("s6").getChild("finger6");
            case "s8" -> root.getChild("weapon").getChild("finger1").getChild("s6").getChild("finger6").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("finger1").getChild("s6").getChild("finger6").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("finger1").getChild("s6").getChild("finger6").getChild("s8").getChild("s9").getChild("s10");
            case "finger2" -> root.getChild("weapon").getChild("finger2");
            case "s11" -> root.getChild("weapon").getChild("finger2").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("finger2").getChild("s11").getChild("s12");
            case "finger7" -> root.getChild("weapon").getChild("finger2").getChild("s11").getChild("finger7");
            case "s13" -> root.getChild("weapon").getChild("finger2").getChild("s11").getChild("finger7").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("finger2").getChild("s11").getChild("finger7").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("finger2").getChild("s11").getChild("finger7").getChild("s13").getChild("s14").getChild("s15");
            case "finger3" -> root.getChild("weapon").getChild("finger3");
            case "s16" -> root.getChild("weapon").getChild("finger3").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("finger3").getChild("s16").getChild("s17");
            case "finger8" -> root.getChild("weapon").getChild("finger3").getChild("s16").getChild("finger8");
            case "s18" -> root.getChild("weapon").getChild("finger3").getChild("s16").getChild("finger8").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("finger3").getChild("s16").getChild("finger8").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("finger3").getChild("s16").getChild("finger8").getChild("s18").getChild("s19").getChild("s20");
            case "finger4" -> root.getChild("weapon").getChild("finger4");
            case "s21" -> root.getChild("weapon").getChild("finger4").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("finger4").getChild("s21").getChild("s22");
            case "finger9" -> root.getChild("weapon").getChild("finger4").getChild("s21").getChild("finger9");
            case "s23" -> root.getChild("weapon").getChild("finger4").getChild("s21").getChild("finger9").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("finger4").getChild("s21").getChild("finger9").getChild("s23").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("finger4").getChild("s21").getChild("finger9").getChild("s23").getChild("s24").getChild("s25");
            case "s26" -> root.getChild("weapon").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("s26").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("s28");
            case "s29" -> root.getChild("weapon").getChild("s28").getChild("s29");
            case "s30" -> root.getChild("weapon").getChild("s30");
            case "s31" -> root.getChild("weapon").getChild("s30").getChild("s31");
            case "s32" -> root.getChild("weapon").getChild("s32");
            case "s33" -> root.getChild("weapon").getChild("s32").getChild("s33");
            case "s34" -> root.getChild("weapon").getChild("s34");
            case "s35" -> root.getChild("weapon").getChild("s34").getChild("s35");
            case "s36" -> root.getChild("weapon").getChild("s36");
            case "s37" -> root.getChild("weapon").getChild("s36").getChild("s37");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
