package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_cinder_pike): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class CinderPikeMesh
{
    private CinderPikeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -22f, -1f, 2, 34, 2)
                .texOffs(78, 0).addBox(-1.5f, -20f, -1.5f, 3, 1, 3)
                .texOffs(78, 0).addBox(-1.5f, -8f, -1.5f, 3, 1, 3)
                .texOffs(78, 0).addBox(-1.5f, 4f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-3f, -2f, -1.5f, 6, 2, 3),
                PartPose.offsetAndRotation(0f, -22f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-2.5f, -3f, -0.5f, 5, 3, 1),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-2.5f, -3f, -0.5f, 5, 3, 1, new CubeDeformation(-0.003f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2f, -3f, -0.5f, 4, 3, 1, new CubeDeformation(-0.006f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.009f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(78, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.015000001f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(82, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s9 = s1.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1),
                PartPose.offsetAndRotation(-2.5f, -1f, 0f, 0f, 0f, -2.0071287f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition s12 = s1.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1),
                PartPose.offsetAndRotation(2.5f, -1f, 0f, 0f, 0f, 2.0071287f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition flame0 = s1.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(86, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.6f, -3f, 0f, 0f, 0f, 0.31415927f));
        PartDefinition flame1 = s1.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(90, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0f, 0f, -0.31415927f));
        PartDefinition flame2 = s1.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(94, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.6f, -6.2f, 0f, 0f, 0f, 0.31415927f));
        PartDefinition flame3 = s1.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(98, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.6f, -7.8f, 0f, 0f, 0f, -0.31415927f));
        PartDefinition flame4 = s1.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(102, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -9.4f, 0f, 0f, 0f, 0.31415927f));
        PartDefinition flame5 = s1.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(106, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.6f, -11f, 0f, 0f, 0f, -0.31415927f));
        PartDefinition ribbon0 = weapon.addOrReplaceChild("ribbon0", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-0.5f, 0f, -0.5f, 1, 7, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -19f, 0f, 0f, 0f, 2.7925267f));
        PartDefinition ribbon1 = weapon.addOrReplaceChild("ribbon1", CubeListBuilder.create()
                .texOffs(12, 0).addBox(-0.5f, 0f, -0.5f, 1, 7, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, -19f, 0f, 0f, 0f, -2.7925267f));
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
            case "s9" -> root.getChild("weapon").getChild("s1").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s1").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s1").getChild("s9").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s1").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s1").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s1").getChild("s12").getChild("s13").getChild("s14");
            case "flame0" -> root.getChild("weapon").getChild("s1").getChild("flame0");
            case "flame1" -> root.getChild("weapon").getChild("s1").getChild("flame1");
            case "flame2" -> root.getChild("weapon").getChild("s1").getChild("flame2");
            case "flame3" -> root.getChild("weapon").getChild("s1").getChild("flame3");
            case "flame4" -> root.getChild("weapon").getChild("s1").getChild("flame4");
            case "flame5" -> root.getChild("weapon").getChild("s1").getChild("flame5");
            case "ribbon0" -> root.getChild("weapon").getChild("ribbon0");
            case "ribbon1" -> root.getChild("weapon").getChild("ribbon1");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
