package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_rift_prism): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class RiftPrismMesh
{
    private RiftPrismMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -3f, -1f, 2, 11, 2)
                .texOffs(96, 0).addBox(-1.5f, 8f, -1.5f, 3, 1, 3)
                .texOffs(8, 0).addBox(-3f, -5f, -2f, 6, 2, 4)
                .texOffs(82, 0).addBox(-2f, -6f, -1.5f, 4, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -5.6f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.5f, -4f, -1f, 3, 4, 2, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0.4f, 0f, 0f, 0f, 0f, 0.06981317f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.19f)),
                PartPose.offsetAndRotation(-0.4f, -3.7f, 0f, 0f, 0.15707964f, -0.06981317f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.18f)),
                PartPose.offsetAndRotation(0.4f, -3.7f, 0f, 0f, 0.15707964f, 0.06981317f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.17f)),
                PartPose.offsetAndRotation(-0.4f, -3.7f, 0f, 0f, 0.15707964f, -0.06981317f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.16f)),
                PartPose.offsetAndRotation(0.4f, -3.7f, 0f, 0f, 0.15707964f, 0.06981317f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(-0.4f, -3.7f, 0f, 0f, 0.15707964f, -0.06981317f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.5f, -4f, -1f, 3, 4, 2, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(1f, -3.4f, 0f, 0f, 0f, 0.17453292f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.254f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.4886922f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -4f, -1f, 1, 4, 2, new CubeDeformation(-0.258f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.4886922f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.6981317f));
        PartDefinition s11 = s6.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(-1f, -3.4f, 0f, 0f, 0f, -0.13962634f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.30400002f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.41887903f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.7853982f));
        PartDefinition s14 = weapon.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(2f, -10f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.054f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.4886922f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.058000002f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.4886922f));
        PartDefinition s17 = weapon.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-2f, -13f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.054f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.058000002f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s20 = weapon.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(2.4f, -19f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.054f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5934119f));
        PartDefinition s22 = s21.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.058000002f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.5934119f));
        PartDefinition s23 = weapon.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-2.4f, -22f, 0f, 0f, 0f, -1.0821041f));
        PartDefinition s24 = s23.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.054f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.4537856f));
        PartDefinition s25 = s24.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.058000002f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.4537856f));
        PartDefinition s26 = weapon.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(2.2f, -26f, 0f, 0f, 0f, 1.134464f));
        PartDefinition s27 = s26.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.054f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.43633232f));
        PartDefinition s28 = s27.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.058000002f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.43633232f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(6f, -14f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition orbit1 = weapon.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-6f, -18f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition orbit2 = weapon.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(6.5f, -24f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition orbit3 = weapon.addOrReplaceChild("orbit3", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-6.5f, -28f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition orbit4 = weapon.addOrReplaceChild("orbit4", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4.5f, -8f, 0f, 0f, 0f, -0.61086524f));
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
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s11").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s14").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s17").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s20").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s20").getChild("s21").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s23").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("s23").getChild("s24").getChild("s25");
            case "s26" -> root.getChild("weapon").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("s26").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("s26").getChild("s27").getChild("s28");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "orbit1" -> root.getChild("weapon").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("orbit2");
            case "orbit3" -> root.getChild("weapon").getChild("orbit3");
            case "orbit4" -> root.getChild("weapon").getChild("orbit4");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
