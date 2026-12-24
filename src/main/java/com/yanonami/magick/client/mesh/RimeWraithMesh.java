package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (rime_wraith): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class RimeWraithMesh
{
    private RimeWraithMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-4f, 0f, -2.5f, 8, 9, 5)
                .texOffs(88, 0).addBox(-5f, 9f, -3f, 10, 7, 6)
                .texOffs(32, 14).addBox(-4.5f, -0.5f, -3f, 9, 2, 6)
                .texOffs(120, 0).addBox(-1f, 2f, -3.25f, 2, 5, 1)
                .texOffs(0, 16).addBox(-4.5f, 6f, -3f, 9, 1, 6)
                .texOffs(24, 23).addBox(-1f, 5.5f, -3.5f, 2, 2, 1)
                .texOffs(108, 23).addBox(-4.5f, 16f, -3f, 1, 2, 1)
                .texOffs(38, 22).addBox(-3f, 16f, 2f, 1, 3, 1)
                .texOffs(120, 6).addBox(-1.5f, 16f, -3f, 1, 4, 1)
                .texOffs(78, 24).addBox(0f, 16f, 2f, 1, 2, 1)
                .texOffs(42, 22).addBox(1.5f, 16f, -3f, 1, 3, 1)
                .texOffs(124, 6).addBox(3f, 16f, 2f, 1, 4, 1)
                .texOffs(82, 24).addBox(4.5f, 16f, -3f, 1, 2, 1)
                .texOffs(8, 23).addBox(-3f, 16f, -1f, 6, 1, 2),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8)
                .texOffs(32, 0).addBox(-4.5f, -8.5f, -2f, 9, 8, 6)
                .texOffs(112, 13).addBox(-3f, -6.5f, -4.5f, 6, 6, 1)
                .texOffs(12, 26).addBox(-3.5f, -7.5f, -4.75f, 7, 1, 1)
                .texOffs(8, 26).addBox(-2.5f, -9.5f, -4.5f, 1, 2, 1)
                .texOffs(46, 22).addBox(-0.5f, -10.5f, -4.5f, 1, 3, 1)
                .texOffs(8, 26).addBox(1.5f, -9.5f, -4.5f, 1, 2, 1)
                .texOffs(78, 14).addBox(-1f, -10f, 0f, 2, 2, 3)
                .texOffs(102, 23).addBox(-0.5f, -10.5f, 3f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 13).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(62, 14).addBox(-2f, -0.5f, -2f, 4, 2, 4)
                .texOffs(62, 20).addBox(-2f, 5f, -2f, 4, 2, 4)
                .texOffs(86, 23).addBox(-1f, 6.5f, -1f, 2, 1, 2)
                .texOffs(78, 19).addBox(-1.3000001f, 7f, -0.6f, 1, 4, 1)
                .texOffs(50, 22).addBox(-0.20000002f, 7f, -0.6f, 1, 3, 1)
                .texOffs(82, 19).addBox(0.9f, 7f, -0.6f, 1, 4, 1),
                PartPose.offsetAndRotation(-5f, 6f, 0f, 0f, 0f, -0.15f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(100, 13).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(62, 14).addBox(-2f, -0.5f, -2f, 4, 2, 4)
                .texOffs(112, 20).addBox(-2f, 5f, -2f, 4, 2, 4)
                .texOffs(94, 23).addBox(-1f, 6.5f, -1f, 2, 1, 2)
                .texOffs(30, 22).addBox(-1.3000001f, 7f, -0.6f, 1, 4, 1)
                .texOffs(54, 22).addBox(-0.20000002f, 7f, -0.6f, 1, 3, 1)
                .texOffs(34, 22).addBox(0.9f, 7f, -0.6f, 1, 4, 1),
                PartPose.offsetAndRotation(5f, 6f, 0f, 0f, 0f, 0.15f));
        PartDefinition shard0 = root.addOrReplaceChild("shard0", CubeListBuilder.create()
                .texOffs(58, 22).addBox(-0.5f, -1.5f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f))
                .texOffs(120, 11).addBox(-1f, -0.5f, -0.5f, 2, 1, 1)
                .texOffs(50, 26).addBox(-0.5f, -2.375f, -0.5f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition shard1 = root.addOrReplaceChild("shard1", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-0.5f, -1.5f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f))
                .texOffs(38, 26).addBox(-1f, -0.5f, -0.5f, 2, 1, 1)
                .texOffs(54, 26).addBox(-0.5f, -2.375f, -0.5f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition shard2 = root.addOrReplaceChild("shard2", CubeListBuilder.create()
                .texOffs(4, 23).addBox(-0.5f, -1.5f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f))
                .texOffs(44, 26).addBox(-1f, -0.5f, -0.5f, 2, 1, 1)
                .texOffs(58, 26).addBox(-0.5f, -2.375f, -0.5f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("head");
            case "arm_r" -> root.getChild("arm_r");
            case "arm_l" -> root.getChild("arm_l");
            case "shard0" -> root.getChild("shard0");
            case "shard1" -> root.getChild("shard1");
            case "shard2" -> root.getChild("shard2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
