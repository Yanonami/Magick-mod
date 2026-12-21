package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (oubliath_eye): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class OubliathEyeMesh
{
    private OubliathEyeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition eye = root.addOrReplaceChild("eye", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7f, -7f, -7f, 14, 14, 14),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition lid = eye.addOrReplaceChild("lid", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-7.5f, -0.4f, -7.5f, 15, 1, 15),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition ring0 = eye.addOrReplaceChild("ring0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring00 = ring0.addOrReplaceChild("ring0_0", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring01 = ring0.addOrReplaceChild("ring0_1", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition ring02 = ring0.addOrReplaceChild("ring0_2", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition ring03 = ring0.addOrReplaceChild("ring0_3", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition ring04 = ring0.addOrReplaceChild("ring0_4", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition ring05 = ring0.addOrReplaceChild("ring0_5", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition ring06 = ring0.addOrReplaceChild("ring0_6", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition ring07 = ring0.addOrReplaceChild("ring0_7", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.6651914f, 0f));
        PartDefinition ring08 = ring0.addOrReplaceChild("ring0_8", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition ring09 = ring0.addOrReplaceChild("ring0_9", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition ring010 = ring0.addOrReplaceChild("ring0_10", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition ring011 = ring0.addOrReplaceChild("ring0_11", CubeListBuilder.create()
                .texOffs(100, 16).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        PartDefinition ring1 = eye.addOrReplaceChild("ring1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.5f, 1.1f, 0.4f));
        PartDefinition ring10 = ring1.addOrReplaceChild("ring1_0", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring11 = ring1.addOrReplaceChild("ring1_1", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition ring12 = ring1.addOrReplaceChild("ring1_2", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition ring13 = ring1.addOrReplaceChild("ring1_3", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition ring14 = ring1.addOrReplaceChild("ring1_4", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition ring15 = ring1.addOrReplaceChild("ring1_5", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition ring16 = ring1.addOrReplaceChild("ring1_6", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition ring17 = ring1.addOrReplaceChild("ring1_7", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.6651914f, 0f));
        PartDefinition ring18 = ring1.addOrReplaceChild("ring1_8", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition ring19 = ring1.addOrReplaceChild("ring1_9", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition ring110 = ring1.addOrReplaceChild("ring1_10", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition ring111 = ring1.addOrReplaceChild("ring1_11", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        PartDefinition ring2 = eye.addOrReplaceChild("ring2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 1f, 2.2f, 0.8f));
        PartDefinition ring20 = ring2.addOrReplaceChild("ring2_0", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring21 = ring2.addOrReplaceChild("ring2_1", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition ring22 = ring2.addOrReplaceChild("ring2_2", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition ring23 = ring2.addOrReplaceChild("ring2_3", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition ring24 = ring2.addOrReplaceChild("ring2_4", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition ring25 = ring2.addOrReplaceChild("ring2_5", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition ring26 = ring2.addOrReplaceChild("ring2_6", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition ring27 = ring2.addOrReplaceChild("ring2_7", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.6651914f, 0f));
        PartDefinition ring28 = ring2.addOrReplaceChild("ring2_8", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition ring29 = ring2.addOrReplaceChild("ring2_9", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition ring210 = ring2.addOrReplaceChild("ring2_10", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition ring211 = ring2.addOrReplaceChild("ring2_11", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "eye" -> root.getChild("eye");
            case "lid" -> root.getChild("eye").getChild("lid");
            case "ring0" -> root.getChild("eye").getChild("ring0");
            case "ring0_0" -> root.getChild("eye").getChild("ring0").getChild("ring0_0");
            case "ring0_1" -> root.getChild("eye").getChild("ring0").getChild("ring0_1");
            case "ring0_2" -> root.getChild("eye").getChild("ring0").getChild("ring0_2");
            case "ring0_3" -> root.getChild("eye").getChild("ring0").getChild("ring0_3");
            case "ring0_4" -> root.getChild("eye").getChild("ring0").getChild("ring0_4");
            case "ring0_5" -> root.getChild("eye").getChild("ring0").getChild("ring0_5");
            case "ring0_6" -> root.getChild("eye").getChild("ring0").getChild("ring0_6");
            case "ring0_7" -> root.getChild("eye").getChild("ring0").getChild("ring0_7");
            case "ring0_8" -> root.getChild("eye").getChild("ring0").getChild("ring0_8");
            case "ring0_9" -> root.getChild("eye").getChild("ring0").getChild("ring0_9");
            case "ring0_10" -> root.getChild("eye").getChild("ring0").getChild("ring0_10");
            case "ring0_11" -> root.getChild("eye").getChild("ring0").getChild("ring0_11");
            case "ring1" -> root.getChild("eye").getChild("ring1");
            case "ring1_0" -> root.getChild("eye").getChild("ring1").getChild("ring1_0");
            case "ring1_1" -> root.getChild("eye").getChild("ring1").getChild("ring1_1");
            case "ring1_2" -> root.getChild("eye").getChild("ring1").getChild("ring1_2");
            case "ring1_3" -> root.getChild("eye").getChild("ring1").getChild("ring1_3");
            case "ring1_4" -> root.getChild("eye").getChild("ring1").getChild("ring1_4");
            case "ring1_5" -> root.getChild("eye").getChild("ring1").getChild("ring1_5");
            case "ring1_6" -> root.getChild("eye").getChild("ring1").getChild("ring1_6");
            case "ring1_7" -> root.getChild("eye").getChild("ring1").getChild("ring1_7");
            case "ring1_8" -> root.getChild("eye").getChild("ring1").getChild("ring1_8");
            case "ring1_9" -> root.getChild("eye").getChild("ring1").getChild("ring1_9");
            case "ring1_10" -> root.getChild("eye").getChild("ring1").getChild("ring1_10");
            case "ring1_11" -> root.getChild("eye").getChild("ring1").getChild("ring1_11");
            case "ring2" -> root.getChild("eye").getChild("ring2");
            case "ring2_0" -> root.getChild("eye").getChild("ring2").getChild("ring2_0");
            case "ring2_1" -> root.getChild("eye").getChild("ring2").getChild("ring2_1");
            case "ring2_2" -> root.getChild("eye").getChild("ring2").getChild("ring2_2");
            case "ring2_3" -> root.getChild("eye").getChild("ring2").getChild("ring2_3");
            case "ring2_4" -> root.getChild("eye").getChild("ring2").getChild("ring2_4");
            case "ring2_5" -> root.getChild("eye").getChild("ring2").getChild("ring2_5");
            case "ring2_6" -> root.getChild("eye").getChild("ring2").getChild("ring2_6");
            case "ring2_7" -> root.getChild("eye").getChild("ring2").getChild("ring2_7");
            case "ring2_8" -> root.getChild("eye").getChild("ring2").getChild("ring2_8");
            case "ring2_9" -> root.getChild("eye").getChild("ring2").getChild("ring2_9");
            case "ring2_10" -> root.getChild("eye").getChild("ring2").getChild("ring2_10");
            case "ring2_11" -> root.getChild("eye").getChild("ring2").getChild("ring2_11");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
