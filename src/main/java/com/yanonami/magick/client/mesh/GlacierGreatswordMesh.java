package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_glacier_greatsword): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GlacierGreatswordMesh
{
    private GlacierGreatswordMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -6f, -1f, 2, 18, 2)
                .texOffs(108, 0).addBox(-1.5f, 12f, -1.5f, 3, 3, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-6f, -2f, -2f, 12, 2, 4),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-6f, -1f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition s2 = s0.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(18, 6).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(6f, -1f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition s3 = s0.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-4f, -4f, -1f, 8, 4, 2),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-4f, -4f, -1f, 8, 4, 2, new CubeDeformation(-0.003f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-4f, -4f, -1f, 8, 4, 2, new CubeDeformation(-0.006f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-3.5f, -4f, -1f, 7, 4, 2, new CubeDeformation(-0.009f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-3.5f, -4f, -1f, 7, 4, 2, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-3f, -4f, -1f, 6, 4, 2, new CubeDeformation(-0.015000001f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.018f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(8, 6).addBox(-1.5f, -4f, -1f, 3, 4, 2, new CubeDeformation(-0.021f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(26, 6).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.98f, 0f, 0f, 0f, 0f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(72, 6).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, 0f));
        PartDefinition s13 = s0.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(54, 6).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-4f, -6f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition s14 = s0.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(34, 6).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(4f, -12f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition s15 = s0.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(60, 6).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-4f, -18f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition s16 = s0.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(40, 6).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(4f, -24f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition s17 = s0.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(66, 6).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-4f, -30f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(46, 6).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-6f, -30f, 0f, 0f, 0f, 0.7853982f));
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
            case "s2" -> root.getChild("weapon").getChild("s0").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s0").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s0").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s0").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s0").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s0").getChild("s17");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
