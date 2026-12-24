package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (glass_sentinel): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GlassSentinelMesh
{
    private GlassSentinelMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -8f, -3f, 10, 9, 6)
                .texOffs(60, 0).addBox(-5.5f, -9.25f, -3.5f, 11, 2, 7)
                .texOffs(60, 9).addBox(-4f, 1f, -2.5f, 8, 2, 5)
                .texOffs(56, 0).addBox(-5.5f, -8f, -3.25f, 1, 9, 1)
                .texOffs(56, 0).addBox(4.5f, -8f, -3.25f, 1, 9, 1)
                .texOffs(56, 0).addBox(-0.5f, -8f, -3.5f, 1, 9, 1)
                .texOffs(124, 6).addBox(2f, -5f, -3.75f, 1, 1, 1)
                .texOffs(56, 10).addBox(1.5225425f, -3.530537f, -3.75f, 1, 1, 1)
                .texOffs(124, 6).addBox(0.27254248f, -2.6223588f, -3.75f, 1, 1, 1)
                .texOffs(56, 10).addBox(-1.2725425f, -2.6223588f, -3.75f, 1, 1, 1)
                .texOffs(124, 6).addBox(-2.5225425f, -3.530537f, -3.75f, 1, 1, 1)
                .texOffs(56, 10).addBox(-3f, -5f, -3.75f, 1, 1, 1)
                .texOffs(124, 6).addBox(-2.5225425f, -6.4694633f, -3.75f, 1, 1, 1)
                .texOffs(56, 10).addBox(-1.2725425f, -7.377641f, -3.75f, 1, 1, 1)
                .texOffs(124, 6).addBox(0.27254248f, -7.377641f, -3.75f, 1, 1, 1)
                .texOffs(56, 10).addBox(1.5225425f, -6.4694633f, -3.75f, 1, 1, 1)
                .texOffs(120, 13).addBox(-1f, -5.5f, -3.875f, 2, 2, 1)
                .texOffs(108, 0).addBox(-8f, -10.25f, -2.5f, 3, 3, 5)
                .texOffs(108, 16).addBox(-7.5f, -12f, -0.5f, 2, 2, 1)
                .texOffs(56, 10).addBox(-7f, -12.875f, -0.5f, 1, 1, 1)
                .texOffs(108, 0).addBox(5f, -10.25f, -2.5f, 3, 3, 5)
                .texOffs(108, 16).addBox(5.5f, -12f, -0.5f, 2, 2, 1)
                .texOffs(56, 10).addBox(6f, -12.875f, -0.5f, 1, 1, 1)
                .texOffs(54, 12).addBox(-3.5f, -11f, 3.75f, 2, 3, 1)
                .texOffs(54, 12).addBox(1.5f, -12.25f, 4f, 2, 3, 1)
                .texOffs(114, 16).addBox(-1f, -13f, 4.25f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3f, -6f, -3f, 6, 6, 6)
                .texOffs(86, 9).addBox(-2.5f, -8f, -2.5f, 5, 2, 5)
                .texOffs(86, 16).addBox(-1.5f, -9.75f, -1.5f, 3, 2, 3)
                .texOffs(98, 16).addBox(-2f, -5f, -3.5f, 4, 4, 1)
                .texOffs(44, 12).addBox(-3.5f, -5f, -2f, 1, 3, 4)
                .texOffs(44, 12).addBox(2.5f, -5f, -2f, 1, 3, 4)
                .texOffs(120, 8).addBox(-1f, -12.25f, -1f, 2, 3, 2)
                .texOffs(124, 0).addBox(-2.5f, -10.75f, -0.5f, 1, 2, 1)
                .texOffs(124, 0).addBox(1.5f, -10.75f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition armR = body.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(70, 16).addBox(-2f, 4f, -2f, 4, 1, 4)
                .texOffs(32, 12).addBox(-1.5f, 5f, -1.5f, 3, 4, 3)
                .texOffs(54, 16).addBox(-2f, 8.5f, -2f, 4, 2, 4)
                .texOffs(124, 3).addBox(-1.625f, 10.25f, -1.875f, 1, 2, 1)
                .texOffs(124, 3).addBox(-0.525f, 10.25f, -1.875f, 1, 2, 1)
                .texOffs(124, 3).addBox(0.57500005f, 10.25f, -1.875f, 1, 2, 1),
                PartPose.offsetAndRotation(-6.5f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition legR = body.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(108, 8).addBox(-1.5f, -0.25f, -1.5f, 3, 5, 3)
                .texOffs(70, 16).addBox(-2f, 4.5f, -2f, 4, 1, 4)
                .texOffs(18, 15).addBox(-1.5f, 5.25f, -1.5f, 3, 3, 3)
                .texOffs(0, 15).addBox(-2f, 8f, -3f, 4, 1, 5),
                PartPose.offsetAndRotation(-2.5f, 3f, 0f, 0f, 0f, 0f));
        PartDefinition armL = body.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(70, 16).addBox(-2f, 4f, -2f, 4, 1, 4)
                .texOffs(32, 12).addBox(-1.5f, 5f, -1.5f, 3, 4, 3)
                .texOffs(54, 16).addBox(-2f, 8.5f, -2f, 4, 2, 4)
                .texOffs(124, 3).addBox(-1.625f, 10.25f, -1.875f, 1, 2, 1)
                .texOffs(124, 3).addBox(-0.525f, 10.25f, -1.875f, 1, 2, 1)
                .texOffs(124, 3).addBox(0.57500005f, 10.25f, -1.875f, 1, 2, 1),
                PartPose.offsetAndRotation(6.5f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition legL = body.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(108, 8).addBox(-1.5f, -0.25f, -1.5f, 3, 5, 3)
                .texOffs(70, 16).addBox(-2f, 4.5f, -2f, 4, 1, 4)
                .texOffs(18, 15).addBox(-1.5f, 5.25f, -1.5f, 3, 3, 3)
                .texOffs(0, 15).addBox(-2f, 8f, -3f, 4, 1, 5),
                PartPose.offsetAndRotation(2.5f, 3f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "arm_r" -> root.getChild("body").getChild("arm_r");
            case "leg_r" -> root.getChild("body").getChild("leg_r");
            case "arm_l" -> root.getChild("body").getChild("arm_l");
            case "leg_l" -> root.getChild("body").getChild("leg_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
