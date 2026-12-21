package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_azure_bow): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class AzureBowMesh
{
    private AzureBowMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-1f, -4f, -1.5f, 2, 8, 3)
                .texOffs(60, 0).addBox(-1.5f, -5f, -2f, 3, 1, 4)
                .texOffs(60, 0).addBox(-1.5f, 4f, -2f, 3, 1, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-1f, -1f, -2f, 2, 2, 4, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1.4f, 0f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -4.5f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(14, 0).addBox(-2f, -5f, -1f, 4, 5, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.4886922f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(14, 0).addBox(-2f, -5f, -1f, 4, 5, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, 1.3089969f));
        PartDefinition s8 = s1.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(3f, -2.5f, 0f, 0f, 0f, 1.0821041f));
        PartDefinition s9 = s1.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.9f, -6.7f, 0f, 0f, 0f, 0.83775806f));
        PartDefinition s10 = s1.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4.8f, -10.9f, 0f, 0f, 0f, 0.5934119f));
        PartDefinition s11 = weapon.addOrReplaceChild("s11", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, 3.1415927f, 0f, 0f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(14, 0).addBox(-2f, -5f, -1f, 4, 5, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.4886922f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(14, 0).addBox(-2f, -5f, -1f, 4, 5, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.4f, 0f, 0f, 0f, 1.3089969f));
        PartDefinition s18 = s11.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(3f, -2.5f, 0f, 0f, 0f, 1.0821041f));
        PartDefinition s19 = s11.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.9f, -6.7f, 0f, 0f, 0f, 0.83775806f));
        PartDefinition s20 = s11.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4.8f, -10.9f, 0f, 0f, 0f, 0.5934119f));
        PartDefinition cord0 = weapon.addOrReplaceChild("cord0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, 0f, -0.5f, 1, 21, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(-4f, -21f, 0f, 0f, 0f, 0f));
        PartDefinition cord1 = weapon.addOrReplaceChild("cord1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -21f, -0.5f, 1, 21, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(-4f, 21f, 0f, 0f, 0f, 0f));
        PartDefinition nock0 = weapon.addOrReplaceChild("nock0", CubeListBuilder.create()
                .texOffs(60, 5).addBox(0f, -0.5f, -0.5f, 18, 1, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-4f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s21 = nock0.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(18f, -0.2f, 0f, 0f, 0f, -1.0471976f));
        PartDefinition s22 = nock0.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1f, 0f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition s23 = nock0.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(18f, 0.2f, 0f, 0f, 0f, 4.1887903f));
        PartDefinition s24 = nock0.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1f, 0f, 0f, 0f, 0f, -2.268928f));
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
            case "s8" -> root.getChild("weapon").getChild("s1").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s1").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s1").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s11").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s11").getChild("s12").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s11").getChild("s12").getChild("s13").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s11").getChild("s12").getChild("s13").getChild("s14").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s11").getChild("s12").getChild("s13").getChild("s14").getChild("s15").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s11").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s11").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s11").getChild("s20");
            case "cord0" -> root.getChild("weapon").getChild("cord0");
            case "cord1" -> root.getChild("weapon").getChild("cord1");
            case "nock0" -> root.getChild("weapon").getChild("nock0");
            case "s21" -> root.getChild("weapon").getChild("nock0").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("nock0").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("nock0").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("nock0").getChild("s24");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
