package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_thorn_sabre): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ThornSabreMesh
{
    private ThornSabreMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -4f, -1f, 2, 13, 2)
                .texOffs(8, 0).addBox(-1.5f, 9f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1f, -2.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 0f));
        PartDefinition petal0 = s0.addOrReplaceChild("petal0", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -1f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0f, -1f, 1.6f, 0f, 0f, 0f));
        PartDefinition petal1 = s0.addOrReplaceChild("petal1", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -1f, -0.5f, 3, 3, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.3856406f, -1f, 0.79999995f, 0f, 1.0471976f, 0f));
        PartDefinition petal2 = s0.addOrReplaceChild("petal2", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -1f, -0.5f, 3, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(1.3856406f, -1f, -0.8000001f, 0f, 2.0943952f, 0f));
        PartDefinition petal3 = s0.addOrReplaceChild("petal3", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -1f, -0.5f, 3, 3, 1, new CubeDeformation(0.03f)),
                PartPose.offsetAndRotation(-1.3987645E-7f, -1f, -1.6f, 0f, 3.1415927f, 0f));
        PartDefinition petal4 = s0.addOrReplaceChild("petal4", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -1f, -0.5f, 3, 3, 1, new CubeDeformation(0.04f)),
                PartPose.offsetAndRotation(-1.3856407f, -1f, -0.79999983f, 0f, 4.1887903f, 0f));
        PartDefinition petal5 = s0.addOrReplaceChild("petal5", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -1f, -0.5f, 3, 3, 1, new CubeDeformation(0.049999997f)),
                PartPose.offsetAndRotation(-1.3856407f, -1f, 0.7999999f, 0f, 5.2359877f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1),
                PartPose.offsetAndRotation(0f, -2.5f, 0f, 0f, 0f, 0.034906585f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.028f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.06981317f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, -0.17453292f));
        PartDefinition s10 = s0.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-1.8f, -4f, 0f, 0f, 0f, 0.6981317f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, -1.3962634f));
        PartDefinition s12 = s0.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(1.8f, -7.3f, 0f, 0f, 0.6981317f, -0.6981317f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, 1.3962634f));
        PartDefinition s14 = s0.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-1.8f, -10.6f, 0f, 0f, 1.3962634f, 0.6981317f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, -1.3962634f));
        PartDefinition s16 = s0.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(1.8f, -13.9f, 0f, 0f, 2.0943952f, -0.6981317f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, 1.3962634f));
        PartDefinition s18 = s0.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-1.8f, -17.2f, 0f, 0f, 2.7925267f, 0.6981317f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, -1.3962634f));
        PartDefinition s20 = s0.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(1.8f, -20.5f, 0f, 0f, 3.4906585f, -0.6981317f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, 1.3962634f));
        PartDefinition s22 = s0.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-1.8f, -23.8f, 0f, 0f, 4.1887903f, 0.6981317f));
        PartDefinition s23 = s22.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, -1.3962634f));
        PartDefinition s24 = s0.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(1.8f, -27.1f, 0f, 0f, 4.886922f, -0.6981317f));
        PartDefinition s25 = s24.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, 1.3962634f));
        PartDefinition s26 = s0.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(-1.8f, -30.4f, 0f, 0f, 5.5850534f, 0.6981317f));
        PartDefinition s27 = s26.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -1.5f, 0f, 0f, 0f, -1.3962634f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "petal0" -> root.getChild("weapon").getChild("s0").getChild("petal0");
            case "petal1" -> root.getChild("weapon").getChild("s0").getChild("petal1");
            case "petal2" -> root.getChild("weapon").getChild("s0").getChild("petal2");
            case "petal3" -> root.getChild("weapon").getChild("s0").getChild("petal3");
            case "petal4" -> root.getChild("weapon").getChild("s0").getChild("petal4");
            case "petal5" -> root.getChild("weapon").getChild("s0").getChild("petal5");
            case "s1" -> root.getChild("weapon").getChild("s0").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s0").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s0").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s0").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s0").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s0").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s0").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s0").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s0").getChild("s20").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s0").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("s0").getChild("s22").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s0").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("s0").getChild("s24").getChild("s25");
            case "s26" -> root.getChild("weapon").getChild("s0").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("s0").getChild("s26").getChild("s27");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
