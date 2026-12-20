package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ice_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class IcePatronMesh
{
    private IcePatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-3f, -6f, -2f, 6, 6, 4)
                .texOffs(76, 20).addBox(-3.5f, -1.5f, -2.5f, 7, 2, 5, new CubeDeformation(0.1f))
                .texOffs(52, 14).addBox(-3.5f, 0.5f, -2.5f, 7, 4, 5)
                .texOffs(82, 10).addBox(-4f, 4.5f, -3f, 8, 4, 6)
                .texOffs(20, 14).addBox(-4.5f, 8.5f, -3.5f, 9, 2, 7)
                .texOffs(112, 26).addBox(-3.5f, 10.5f, -3f, 1, 2, 1)
                .texOffs(36, 23).addBox(-2.1f, 10.5f, 2f, 1, 3, 1)
                .texOffs(6, 27).addBox(-0.70000005f, 10.5f, -3f, 1, 2, 1)
                .texOffs(40, 23).addBox(0.6999998f, 10.5f, 2f, 1, 3, 1)
                .texOffs(10, 27).addBox(2.1f, 10.5f, -3f, 1, 2, 1)
                .texOffs(44, 23).addBox(3.5f, 10.5f, 2f, 1, 3, 1)
                .texOffs(116, 20).addBox(-2f, -2.5f, 2f, 4, 3, 2)
                .texOffs(68, 26).addBox(-4f, -2f, 2.5f, 2, 2, 1)
                .texOffs(100, 26).addBox(2f, -2f, 2.5f, 2, 2, 1)
                .texOffs(0, 24).addBox(-2.5f, -6.5f, -2.3f, 5, 2, 1),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(100, 20).addBox(-1f, -0.5f, -1f, 2, 4, 2)
                .texOffs(114, 0).addBox(-1.5f, 2f, -1.5f, 3, 7, 3),
                PartPose.offsetAndRotation(-3.8f, 3.5f, 0f, 0f, 0f, 0.12f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(122, 10).addBox(-0.5f, 0f, -0.5f, 1, 4, 1)
                .texOffs(68, 23).addBox(-1f, 4f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 3.5f, -0.5f, -0.7f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(108, 20).addBox(-1f, -0.5f, -1f, 2, 4, 2)
                .texOffs(110, 10).addBox(-1.5f, 2f, -1.5f, 3, 7, 3),
                PartPose.offsetAndRotation(3.8f, 3.5f, 0f, 0f, 0f, -0.12f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(76, 13).addBox(-0.5f, 0f, -0.5f, 1, 4, 1)
                .texOffs(12, 24).addBox(-1f, 4f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 3.5f, -0.5f, -0.7f, 0f, 0f));
        PartDefinition heart = root.addOrReplaceChild("heart", CubeListBuilder.create()
                .texOffs(20, 23).addBox(-2f, -2f, -1f, 2, 3, 2)
                .texOffs(28, 23).addBox(0f, -2f, -1f, 2, 3, 2)
                .texOffs(116, 25).addBox(-1.5f, 1f, -1f, 3, 1, 2)
                .texOffs(106, 26).addBox(-0.5f, 2f, -1f, 1, 1, 2)
                .texOffs(76, 18).addBox(-1f, -1f, -1.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 8.5f, -5f, 0f, 0f, 0f));
        PartDefinition shard0 = root.addOrReplaceChild("shard0", CubeListBuilder.create()
                .texOffs(48, 23).addBox(-0.5f, -1.5f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition shard1 = root.addOrReplaceChild("shard1", CubeListBuilder.create()
                .texOffs(52, 23).addBox(-0.5f, -1.5f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition shard2 = root.addOrReplaceChild("shard2", CubeListBuilder.create()
                .texOffs(56, 23).addBox(-0.5f, -1.5f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5f, -7f, -3.5f, 7, 7, 7)
                .texOffs(82, 0).addBox(-4f, -7.5f, -3.5f, 8, 2, 8)
                .texOffs(48, 0).addBox(-4f, -5.5f, -3f, 1, 9, 5)
                .texOffs(60, 0).addBox(3f, -5.5f, -3f, 1, 9, 5)
                .texOffs(28, 0).addBox(-4f, -5.5f, 2.5f, 8, 12, 2)
                .texOffs(122, 15).addBox(-0.5f, -11f, -2.5f, 1, 4, 1)
                .texOffs(60, 23).addBox(-2.5f, -10f, -2.5f, 1, 3, 1)
                .texOffs(64, 23).addBox(1.5f, -10f, -2.5f, 1, 3, 1)
                .texOffs(14, 27).addBox(-4f, -9f, -1.5f, 1, 2, 1)
                .texOffs(36, 27).addBox(3f, -9f, -1.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, 0f, 0f, 0f, 0f));
        PartDefinition ponytail = head.addOrReplaceChild("ponytail", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-1f, -1f, -0.5f, 2, 2, 1)
                .texOffs(72, 0).addBox(-1.5f, 0f, 0f, 3, 11, 2),
                PartPose.offsetAndRotation(0f, -6f, 4.5f, 0.12f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "heart" -> root.getChild("heart");
            case "shard0" -> root.getChild("shard0");
            case "shard1" -> root.getChild("shard1");
            case "shard2" -> root.getChild("shard2");
            case "head" -> root.getChild("head");
            case "ponytail" -> root.getChild("head").getChild("ponytail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
