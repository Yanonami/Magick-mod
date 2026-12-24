package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (spark_ferret): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class SparkFerretMesh
{
    private SparkFerretMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2f, -2f, -6f, 4, 4, 12)
                .texOffs(32, 0).addBox(-2.5f, -2.25f, -6.5f, 5, 3, 4)
                .texOffs(92, 0).addBox(-1.5f, 0.5f, -7f, 3, 2, 3)
                .texOffs(44, 7).addBox(-1.1f, -3.75f, -4.5f, 1, 2, 1)
                .texOffs(48, 7).addBox(0.100000024f, -3.25f, -2.3f, 1, 2, 1)
                .texOffs(52, 7).addBox(-1.1f, -3.75f, -0.099999905f, 1, 2, 1)
                .texOffs(56, 7).addBox(0.100000024f, -3.25f, 2.1000004f, 1, 2, 1)
                .texOffs(60, 7).addBox(-1.1f, -3.75f, 4.3f, 1, 2, 1)
                .texOffs(64, 7).addBox(-2.5f, -2.5f, -6.25f, 5, 1, 1)
                .texOffs(80, 6).addBox(-1f, -2f, -6.75f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-2f, -2f, -4f, 4, 3, 4)
                .texOffs(112, 5).addBox(-2.5f, -1f, -3f, 1, 2, 2)
                .texOffs(112, 5).addBox(1.5f, -1f, -3f, 1, 2, 2)
                .texOffs(104, 5).addBox(-1f, -0.5f, -5.5f, 2, 2, 2)
                .texOffs(76, 7).addBox(-0.5f, -0.875f, -6f, 1, 1, 1)
                .texOffs(124, 8).addBox(-1.875f, -2.875f, -2f, 1, 1, 1)
                .texOffs(82, 9).addBox(-1.875f, -4f, -2f, 1, 1, 1)
                .texOffs(118, 8).addBox(-3.5f, -0.125f, -5.375f, 2, 1, 1)
                .texOffs(64, 9).addBox(-3.5f, 0.375f, -5.375f, 2, 1, 1)
                .texOffs(86, 9).addBox(0.875f, -2.875f, -2f, 1, 1, 1)
                .texOffs(90, 9).addBox(0.875f, -4f, -2f, 1, 1, 1)
                .texOffs(70, 9).addBox(1.5f, -0.125f, -5.375f, 2, 1, 1)
                .texOffs(76, 9).addBox(1.5f, 0.375f, -5.375f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, -1f, -6f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -1f, 0f, 2, 2, 4)
                .texOffs(116, 0).addBox(-1.5f, -1.5f, 2f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, -1f, 6f, -0.3f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-1.5f, -1.5f, 0f, 3, 3, 4)
                .texOffs(86, 6).addBox(-1f, -1f, 4f, 2, 2, 1)
                .texOffs(32, 7).addBox(-0.5f, -2.5f, 1f, 1, 1, 2)
                .texOffs(38, 7).addBox(-0.5f, 1.5f, 2.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 4f, 0f, 0f, 0f));
        PartDefinition legFr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(118, 5).addBox(-1f, 1f, -1f, 2, 1, 2)
                .texOffs(92, 5).addBox(-1.5f, 2f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(-1.5f, 21f, -4.5f, 0f, 0f, 0f));
        PartDefinition legFl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(118, 5).addBox(-1f, 1f, -1f, 2, 1, 2)
                .texOffs(92, 5).addBox(-1.5f, 2f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(1.5f, 21f, -4.5f, 0f, 0f, 0f));
        PartDefinition legBr = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(118, 5).addBox(-1f, 1f, -1f, 2, 1, 2)
                .texOffs(92, 5).addBox(-1.5f, 2f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(-1.5f, 21f, 4.5f, 0f, 0f, 0f));
        PartDefinition legBl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(118, 5).addBox(-1f, 1f, -1f, 2, 1, 2)
                .texOffs(92, 5).addBox(-1.5f, 2f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(1.5f, 21f, 4.5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("tail").getChild("tail_tip");
            case "leg_fr" -> root.getChild("leg_fr");
            case "leg_fl" -> root.getChild("leg_fl");
            case "leg_br" -> root.getChild("leg_br");
            case "leg_bl" -> root.getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
