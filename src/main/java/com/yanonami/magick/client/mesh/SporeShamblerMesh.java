package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (spore_shambler): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class SporeShamblerMesh
{
    private SporeShamblerMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(56, 16).addBox(-3.5f, -10f, -2.5f, 7, 10, 5)
                .texOffs(24, 27).addBox(-4f, -8.25f, -3f, 8, 2, 6)
                .texOffs(24, 18).addBox(-4f, -2f, -3f, 8, 3, 6)
                .texOffs(120, 16).addBox(-3f, -5f, 2.25f, 3, 3, 1)
                .texOffs(16, 28).addBox(1f, -3f, -3f, 2, 2, 1)
                .texOffs(52, 26).addBox(-2f, -7f, 2.5f, 1, 2, 1)
                .texOffs(52, 31).addBox(-3f, -8f, 2f, 3, 1, 2),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition cap = body.addOrReplaceChild("cap", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7f, -4f, -7f, 14, 4, 14)
                .texOffs(56, 0).addBox(-7.5f, -1f, -7.5f, 15, 1, 15)
                .texOffs(80, 16).addBox(-5f, -6f, -5f, 10, 2, 10)
                .texOffs(80, 28).addBox(-3f, -7f, -3f, 6, 1, 6)
                .texOffs(74, 31).addBox(6f, -0.25f, -0.5f, 1, 2, 1)
                .texOffs(120, 31).addBox(4.0961943f, -0.25f, 4.0961943f, 1, 2, 1)
                .texOffs(124, 31).addBox(-0.5f, -0.25f, 6f, 1, 2, 1)
                .texOffs(104, 33).addBox(-5.0961943f, -0.25f, 4.0961943f, 1, 2, 1)
                .texOffs(108, 33).addBox(-7f, -0.25f, -0.5f, 1, 2, 1)
                .texOffs(112, 33).addBox(-5.0961943f, -0.25f, -5.0961943f, 1, 2, 1)
                .texOffs(116, 33).addBox(-0.5f, -0.25f, -7f, 1, 2, 1)
                .texOffs(16, 34).addBox(4.0961943f, -0.25f, -5.0961943f, 1, 2, 1)
                .texOffs(120, 20).addBox(3f, -8f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, 0f));
        PartDefinition armR = body.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(120, 24).addBox(-1f, -2f, -1f, 2, 2, 2)
                .texOffs(116, 12).addBox(-1.5f, -2.75f, -1.5f, 3, 1, 3)
                .texOffs(20, 34).addBox(-1.375f, 9f, -0.625f, 1, 2, 1)
                .texOffs(52, 18).addBox(-0.375f, 9f, -0.625f, 1, 3, 1)
                .texOffs(52, 34).addBox(0.625f, 9f, -0.625f, 1, 2, 1),
                PartPose.offsetAndRotation(-4.5f, -9f, 0f, 0f, 0f, -0.1f));
        PartDefinition armL = body.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(0, 18).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(120, 24).addBox(-1f, -2f, -1f, 2, 2, 2)
                .texOffs(116, 12).addBox(-1.5f, -2.75f, -1.5f, 3, 1, 3)
                .texOffs(56, 34).addBox(-1.375f, 9f, -0.625f, 1, 2, 1)
                .texOffs(52, 22).addBox(-0.375f, 9f, -0.625f, 1, 3, 1)
                .texOffs(60, 34).addBox(0.625f, 9f, -0.625f, 1, 2, 1),
                PartPose.offsetAndRotation(4.5f, -9f, 0f, 0f, 0f, 0.1f));
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(12, 18).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(104, 28).addBox(-2f, 7f, -2.5f, 4, 1, 4)
                .texOffs(120, 28).addBox(-2.5f, 7.125f, -3.5f, 1, 1, 2)
                .texOffs(16, 31).addBox(1.5f, 7.125f, 0.75f, 1, 1, 2),
                PartPose.offsetAndRotation(-2f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(12, 18).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(0, 30).addBox(-2f, 7f, -2.5f, 4, 1, 4)
                .texOffs(62, 31).addBox(-2.5f, 7.125f, -3.5f, 1, 1, 2)
                .texOffs(68, 31).addBox(1.5f, 7.125f, 0.75f, 1, 1, 2),
                PartPose.offsetAndRotation(2f, 16f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "cap" -> root.getChild("body").getChild("cap");
            case "arm_r" -> root.getChild("body").getChild("arm_r");
            case "arm_l" -> root.getChild("body").getChild("arm_l");
            case "leg_r" -> root.getChild("leg_r");
            case "leg_l" -> root.getChild("leg_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
