package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (mole_sapper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class MoleSapperMesh
{
    private MoleSapperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-4f, -7f, -3f, 8, 8, 6)
                .texOffs(104, 0).addBox(-3.5f, 0f, -2.5f, 7, 3, 5)
                .texOffs(100, 17).addBox(-3f, -2f, 3f, 6, 3, 1)
                .texOffs(0, 0).addBox(-4.5f, -7.25f, -3.5f, 2, 8, 7)
                .texOffs(0, 0).addBox(2.5f, -7.25f, -3.5f, 2, 8, 7)
                .texOffs(72, 0).addBox(-4.5f, -0.75f, -3.5f, 9, 2, 7)
                .texOffs(30, 20).addBox(-3f, -1f, -4.5f, 1, 3, 1)
                .texOffs(34, 20).addBox(-1.6f, -1f, -4.5f, 1, 3, 1)
                .texOffs(0, 21).addBox(2f, -1.5f, -4.25f, 2, 2, 1)
                .texOffs(46, 10).addBox(-3f, -6f, 3f, 6, 6, 2),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.3f, 0f, 0f));
        PartDefinition shovel = body.addOrReplaceChild("shovel", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-0.5f, -6f, -0.5f, 1, 9, 1)
                .texOffs(46, 18).addBox(-1.5f, -9f, -1f, 3, 3, 1),
                PartPose.offsetAndRotation(1.5f, -6f, 4.5f, 0f, 0f, 0.5f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(46, 0).addBox(-3f, -4f, -4f, 6, 5, 5)
                .texOffs(114, 17).addBox(-2f, -1f, -5.5f, 4, 2, 2)
                .texOffs(62, 10).addBox(-1f, -1.5f, -7f, 2, 2, 3)
                .texOffs(42, 20).addBox(0.9f, -1f, -7.75f, 1, 1, 1)
                .texOffs(42, 20).addBox(0.19999999f, 0.039230466f, -7.75f, 1, 1, 1)
                .texOffs(42, 20).addBox(-1.2f, 0.039230466f, -7.75f, 1, 1, 1)
                .texOffs(42, 20).addBox(-1.9f, -1f, -7.75f, 1, 1, 1)
                .texOffs(42, 20).addBox(-1.2f, -2.0392303f, -7.75f, 1, 1, 1)
                .texOffs(42, 20).addBox(0.19999999f, -2.0392303f, -7.75f, 1, 1, 1)
                .texOffs(62, 15).addBox(-1.5f, 0.5f, -5f, 3, 1, 1)
                .texOffs(102, 9).addBox(-3.5f, -5.5f, -4.5f, 7, 2, 6)
                .texOffs(82, 17).addBox(-2.5f, -6.5f, -3.5f, 5, 1, 4)
                .texOffs(72, 9).addBox(-4f, -4.25f, -5f, 8, 1, 7)
                .texOffs(54, 18).addBox(-1.5f, -5.75f, -5.25f, 3, 3, 1)
                .texOffs(6, 21).addBox(-1f, -5.25f, -6f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, -7f, -1f, 0.3f, 0f, 0f));
        PartDefinition armR = body.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(18, 14).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)
                .texOffs(30, 14).addBox(-2f, -0.5f, -2f, 4, 2, 4)
                .texOffs(62, 17).addBox(-2.5f, 5f, -3f, 5, 1, 5)
                .texOffs(38, 20).addBox(-2.3f, 5.25f, -3.75f, 1, 3, 1)
                .texOffs(38, 20).addBox(-1.0999999f, 5.25f, -3.75f, 1, 3, 1)
                .texOffs(38, 20).addBox(0.10000008f, 5.25f, -3.75f, 1, 3, 1)
                .texOffs(38, 20).addBox(1.3000002f, 5.25f, -3.75f, 1, 3, 1),
                PartPose.offsetAndRotation(-4.5f, -5f, -1f, 0f, 0f, -0.2f));
        PartDefinition armL = body.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(18, 14).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)
                .texOffs(30, 14).addBox(-2f, -0.5f, -2f, 4, 2, 4)
                .texOffs(62, 17).addBox(-2.5f, 5f, -3f, 5, 1, 5)
                .texOffs(38, 20).addBox(-2.3f, 5.25f, -3.75f, 1, 3, 1)
                .texOffs(38, 20).addBox(-1.0999999f, 5.25f, -3.75f, 1, 3, 1)
                .texOffs(38, 20).addBox(0.10000008f, 5.25f, -3.75f, 1, 3, 1)
                .texOffs(38, 20).addBox(1.3000002f, 5.25f, -3.75f, 1, 3, 1),
                PartPose.offsetAndRotation(4.5f, -5f, -1f, 0f, 0f, 0.2f));
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(18, 14).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)
                .texOffs(0, 15).addBox(-2f, 5f, -3f, 4, 1, 5)
                .texOffs(12, 21).addBox(-1.375f, 5.125f, -3.375f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(100, 21).addBox(-0.27499998f, 5.125f, -3.375f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(104, 21).addBox(0.82500005f, 5.125f, -3.375f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(-2f, 18f, 1f, 0f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(18, 14).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)
                .texOffs(0, 15).addBox(-2f, 5f, -3f, 4, 1, 5)
                .texOffs(108, 21).addBox(-1.375f, 5.125f, -3.375f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(112, 21).addBox(-0.27499998f, 5.125f, -3.375f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(116, 21).addBox(0.82500005f, 5.125f, -3.375f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(2f, 18f, 1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "shovel" -> root.getChild("body").getChild("shovel");
            case "head" -> root.getChild("body").getChild("head");
            case "arm_r" -> root.getChild("body").getChild("arm_r");
            case "arm_l" -> root.getChild("body").getChild("arm_l");
            case "leg_r" -> root.getChild("leg_r");
            case "leg_l" -> root.getChild("leg_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
