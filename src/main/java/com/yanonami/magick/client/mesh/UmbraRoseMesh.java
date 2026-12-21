package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_umbra_rose): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class UmbraRoseMesh
{
    private UmbraRoseMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -26f, -0.5f, 1, 32, 1, new CubeDeformation(0.1f))
                .texOffs(100, 0).addBox(-1f, -5f, -1f, 2, 1, 2, new CubeDeformation(0.2f))
                .texOffs(40, 0).addBox(-1.5f, -28f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(-0.204f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.62831855f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(-0.208f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.62831855f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -3f, -1f, 2, 3, 2, new CubeDeformation(-0.212f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.62831855f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -3f, -1f, 1, 3, 2, new CubeDeformation(-0.216f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.62831855f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 0f, 0f, 0f));
        PartDefinition s6 = weapon.addOrReplaceChild("s6", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -6.5f, 0f, 0f, 0.38397244f, 0f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -0.6f, 1.0821041f, 0f, 0f));
        PartDefinition s8 = weapon.addOrReplaceChild("s8", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -6.5f, 0f, 0f, 1.9547688f, 0f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -0.6f, 1.0821041f, 0f, 0f));
        PartDefinition s10 = weapon.addOrReplaceChild("s10", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -6.5f, 0f, 0f, 3.5255651f, 0f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -0.6f, 1.0821041f, 0f, 0f));
        PartDefinition s12 = weapon.addOrReplaceChild("s12", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -6.5f, 0f, 0f, 5.0963616f, 0f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -0.6f, 1.0821041f, 0f, 0f));
        PartDefinition s14 = weapon.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -27.5f, 0f, 0f, 0f, 0f));
        PartDefinition s15 = weapon.addOrReplaceChild("s15", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 0f, 0f));
        PartDefinition petal0 = s15.addOrReplaceChild("petal0", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip0 = petal0.addOrReplaceChild("tip0", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s16 = weapon.addOrReplaceChild("s16", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition petal1 = s16.addOrReplaceChild("petal1", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip1 = petal1.addOrReplaceChild("tip1", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s17 = weapon.addOrReplaceChild("s17", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition petal2 = s17.addOrReplaceChild("petal2", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip2 = petal2.addOrReplaceChild("tip2", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s18 = weapon.addOrReplaceChild("s18", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 2.3561945f, 0f));
        PartDefinition petal3 = s18.addOrReplaceChild("petal3", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip3 = petal3.addOrReplaceChild("tip3", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s19 = weapon.addOrReplaceChild("s19", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition petal4 = s19.addOrReplaceChild("petal4", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip4 = petal4.addOrReplaceChild("tip4", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s20 = weapon.addOrReplaceChild("s20", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 3.9269907f, 0f));
        PartDefinition petal5 = s20.addOrReplaceChild("petal5", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip5 = petal5.addOrReplaceChild("tip5", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s21 = weapon.addOrReplaceChild("s21", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 4.712389f, 0f));
        PartDefinition petal6 = s21.addOrReplaceChild("petal6", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip6 = petal6.addOrReplaceChild("tip6", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s22 = weapon.addOrReplaceChild("s22", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -25.6f, 0f, 0f, 5.497787f, 0f));
        PartDefinition petal7 = s22.addOrReplaceChild("petal7", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-3f, 0f, -0.5f, 6, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip7 = petal7.addOrReplaceChild("tip7", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-5f, 0f, -0.5f, 10, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 7.5f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s23 = weapon.addOrReplaceChild("s23", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -26.6f, 0f, 0f, 0.38397244f, 0f));
        PartDefinition petal8 = s23.addOrReplaceChild("petal8", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2f, 0f, -0.5f, 4, 5, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip8 = petal8.addOrReplaceChild("tip8", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-3f, 0f, -0.5f, 6, 4, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 4.6f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s24 = weapon.addOrReplaceChild("s24", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -26.6f, 0f, 0f, 1.9547688f, 0f));
        PartDefinition petal9 = s24.addOrReplaceChild("petal9", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2f, 0f, -0.5f, 4, 5, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip9 = petal9.addOrReplaceChild("tip9", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-3f, 0f, -0.5f, 6, 4, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 4.6f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s25 = weapon.addOrReplaceChild("s25", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -26.6f, 0f, 0f, 3.5255651f, 0f));
        PartDefinition petal10 = s25.addOrReplaceChild("petal10", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2f, 0f, -0.5f, 4, 5, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip10 = petal10.addOrReplaceChild("tip10", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-3f, 0f, -0.5f, 6, 4, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 4.6f, 0f, 0.05235988f, 0f, 0f));
        PartDefinition s26 = weapon.addOrReplaceChild("s26", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -26.6f, 0f, 0f, 5.0963616f, 0f));
        PartDefinition petal11 = s26.addOrReplaceChild("petal11", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-2f, 0f, -0.5f, 4, 5, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 0f, -1f, -0.06981317f, 0f, 0f));
        PartDefinition tip11 = petal11.addOrReplaceChild("tip11", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-3f, 0f, -0.5f, 6, 4, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, 4.6f, 0f, 0.05235988f, 0f, 0f));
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
            case "s5" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s15");
            case "petal0" -> root.getChild("weapon").getChild("s15").getChild("petal0");
            case "tip0" -> root.getChild("weapon").getChild("s15").getChild("petal0").getChild("tip0");
            case "s16" -> root.getChild("weapon").getChild("s16");
            case "petal1" -> root.getChild("weapon").getChild("s16").getChild("petal1");
            case "tip1" -> root.getChild("weapon").getChild("s16").getChild("petal1").getChild("tip1");
            case "s17" -> root.getChild("weapon").getChild("s17");
            case "petal2" -> root.getChild("weapon").getChild("s17").getChild("petal2");
            case "tip2" -> root.getChild("weapon").getChild("s17").getChild("petal2").getChild("tip2");
            case "s18" -> root.getChild("weapon").getChild("s18");
            case "petal3" -> root.getChild("weapon").getChild("s18").getChild("petal3");
            case "tip3" -> root.getChild("weapon").getChild("s18").getChild("petal3").getChild("tip3");
            case "s19" -> root.getChild("weapon").getChild("s19");
            case "petal4" -> root.getChild("weapon").getChild("s19").getChild("petal4");
            case "tip4" -> root.getChild("weapon").getChild("s19").getChild("petal4").getChild("tip4");
            case "s20" -> root.getChild("weapon").getChild("s20");
            case "petal5" -> root.getChild("weapon").getChild("s20").getChild("petal5");
            case "tip5" -> root.getChild("weapon").getChild("s20").getChild("petal5").getChild("tip5");
            case "s21" -> root.getChild("weapon").getChild("s21");
            case "petal6" -> root.getChild("weapon").getChild("s21").getChild("petal6");
            case "tip6" -> root.getChild("weapon").getChild("s21").getChild("petal6").getChild("tip6");
            case "s22" -> root.getChild("weapon").getChild("s22");
            case "petal7" -> root.getChild("weapon").getChild("s22").getChild("petal7");
            case "tip7" -> root.getChild("weapon").getChild("s22").getChild("petal7").getChild("tip7");
            case "s23" -> root.getChild("weapon").getChild("s23");
            case "petal8" -> root.getChild("weapon").getChild("s23").getChild("petal8");
            case "tip8" -> root.getChild("weapon").getChild("s23").getChild("petal8").getChild("tip8");
            case "s24" -> root.getChild("weapon").getChild("s24");
            case "petal9" -> root.getChild("weapon").getChild("s24").getChild("petal9");
            case "tip9" -> root.getChild("weapon").getChild("s24").getChild("petal9").getChild("tip9");
            case "s25" -> root.getChild("weapon").getChild("s25");
            case "petal10" -> root.getChild("weapon").getChild("s25").getChild("petal10");
            case "tip10" -> root.getChild("weapon").getChild("s25").getChild("petal10").getChild("tip10");
            case "s26" -> root.getChild("weapon").getChild("s26");
            case "petal11" -> root.getChild("weapon").getChild("s26").getChild("petal11");
            case "tip11" -> root.getChild("weapon").getChild("s26").getChild("petal11").getChild("tip11");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
