package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (thunder_crow): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ThunderCrowMesh
{
    private ThunderCrowMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -3f, -4f, 6, 6, 9)
                .texOffs(104, 0).addBox(-2.5f, -1f, -4.75f, 5, 4, 2)
                .texOffs(50, 0).addBox(-3.5f, -3.25f, -1f, 7, 2, 5)
                .texOffs(62, 12).addBox(-2f, -3.5f, 1f, 4, 1, 3),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-2.5f, -3f, -4f, 5, 5, 5)
                .texOffs(90, 7).addBox(-2f, -0.75f, -4.75f, 4, 3, 2)
                .texOffs(118, 11).addBox(-1f, -1.375f, -7f, 2, 1, 3)
                .texOffs(108, 12).addBox(-0.5f, -0.875f, -8f, 1, 1, 1)
                .texOffs(76, 12).addBox(-1f, -0.375f, -6.75f, 2, 1, 3)
                .texOffs(112, 12).addBox(-2.75f, -1.75f, -3f, 1, 1, 1)
                .texOffs(50, 13).addBox(1.75f, -1.75f, -3f, 1, 1, 1)
                .texOffs(122, 3).addBox(-0.5f, -4.75f, -2.5f, 1, 2, 1)
                .texOffs(54, 13).addBox(-0.5f, -5.5f, -2f, 1, 1, 1)
                .texOffs(54, 13).addBox(-0.5f, -6.25f, -1f, 1, 1, 1)
                .texOffs(54, 13).addBox(-0.5f, -5.125f, 0f, 1, 1, 1)
                .texOffs(122, 3).addBox(-0.5f, -7f, 0.75f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2f, -4f, 0f, 0f, 0f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(62, 7).addBox(-11f, -1f, -1.5f, 11, 2, 3)
                .texOffs(0, 15).addBox(-10f, -0.5f, 1.5f, 10, 1, 2)
                .texOffs(74, 0).addBox(-11.025f, -0.5f, 3f, 2, 1, 6)
                .texOffs(102, 12).addBox(-11.025f, -0.5f, 8f, 2, 1, 1)
                .texOffs(104, 6).addBox(-8.825f, -0.5f, 3.2f, 2, 1, 5)
                .texOffs(102, 12).addBox(-8.825f, -0.5f, 7.3999996f, 2, 1, 1)
                .texOffs(104, 6).addBox(-6.625f, -0.5f, 2.9f, 2, 1, 5)
                .texOffs(102, 12).addBox(-6.625f, -0.5f, 6.8f, 2, 1, 1)
                .texOffs(30, 10).addBox(-4.4249997f, -0.5f, 3.1f, 2, 1, 4)
                .texOffs(102, 12).addBox(-4.4249997f, -0.5f, 6.2f, 2, 1, 1)
                .texOffs(30, 10).addBox(-2.225f, -0.5f, 2.8f, 2, 1, 4)
                .texOffs(102, 12).addBox(-2.225f, -0.5f, 5.6f, 2, 1, 1),
                PartPose.offsetAndRotation(-3f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(62, 7).addBox(0f, -1f, -1.5f, 11, 2, 3)
                .texOffs(0, 15).addBox(0f, -0.5f, 1.5f, 10, 1, 2)
                .texOffs(74, 0).addBox(8.775001f, -0.5f, 3f, 2, 1, 6)
                .texOffs(102, 12).addBox(8.775001f, -0.5f, 8f, 2, 1, 1)
                .texOffs(104, 6).addBox(6.575f, -0.5f, 3.2f, 2, 1, 5)
                .texOffs(102, 12).addBox(6.575f, -0.5f, 7.3999996f, 2, 1, 1)
                .texOffs(104, 6).addBox(4.3749995f, -0.5f, 2.9f, 2, 1, 5)
                .texOffs(102, 12).addBox(4.3749995f, -0.5f, 6.8f, 2, 1, 1)
                .texOffs(30, 10).addBox(2.1749997f, -0.5f, 3.1f, 2, 1, 4)
                .texOffs(102, 12).addBox(2.1749997f, -0.5f, 6.2f, 2, 1, 1)
                .texOffs(30, 10).addBox(-0.024999976f, -0.5f, 2.8f, 2, 1, 4)
                .texOffs(102, 12).addBox(-0.024999976f, -0.5f, 5.6f, 2, 1, 1),
                PartPose.offsetAndRotation(3f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(118, 6).addBox(-2.7f, -0.425f, 0f, 1, 1, 4)
                .texOffs(54, 13).addBox(-2.7f, -0.425f, 3f, 1, 1, 1)
                .texOffs(50, 7).addBox(-1.6f, -0.525f, 0f, 1, 1, 5)
                .texOffs(54, 13).addBox(-1.6f, -0.525f, 4f, 1, 1, 1)
                .texOffs(90, 0).addBox(-0.5f, -0.625f, 0f, 1, 1, 6)
                .texOffs(54, 13).addBox(-0.5f, -0.625f, 5f, 1, 1, 1)
                .texOffs(50, 7).addBox(0.6f, -0.525f, 0f, 1, 1, 5)
                .texOffs(54, 13).addBox(0.6f, -0.525f, 4f, 1, 1, 1)
                .texOffs(118, 6).addBox(1.7f, -0.425f, 0f, 1, 1, 4)
                .texOffs(54, 13).addBox(1.7f, -0.425f, 3f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -1f, 5f, 0f, 0f, 0f));
        PartDefinition legR = body.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(42, 10).addBox(-1f, -0.5f, -1f, 2, 2, 2)
                .texOffs(118, 0).addBox(-0.5f, 1.25f, -0.5f, 1, 5, 1)
                .texOffs(86, 12).addBox(-0.5f, 5.25f, -2.5f, 1, 1, 3)
                .texOffs(122, 0).addBox(-1.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(122, 0).addBox(0.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(122, 0).addBox(-0.5f, 5.25f, 0.25f, 1, 1, 2)
                .texOffs(58, 13).addBox(-0.5f, 5.25f, -3.25f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.5f, 3f, 1f, 0f, 0f, 0f));
        PartDefinition legL = body.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(94, 12).addBox(-1f, -0.5f, -1f, 2, 2, 2)
                .texOffs(118, 0).addBox(-0.5f, 1.25f, -0.5f, 1, 5, 1)
                .texOffs(86, 12).addBox(-0.5f, 5.25f, -2.5f, 1, 1, 3)
                .texOffs(122, 0).addBox(-1.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(122, 0).addBox(0.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(122, 0).addBox(-0.5f, 5.25f, 0.25f, 1, 1, 2)
                .texOffs(58, 13).addBox(-0.5f, 5.25f, -3.25f, 1, 1, 1),
                PartPose.offsetAndRotation(1.5f, 3f, 1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "wing_r" -> root.getChild("body").getChild("wing_r");
            case "wing_l" -> root.getChild("body").getChild("wing_l");
            case "tail" -> root.getChild("body").getChild("tail");
            case "leg_r" -> root.getChild("body").getChild("leg_r");
            case "leg_l" -> root.getChild("body").getChild("leg_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
