package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (light_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class LightPatronMesh
{
    private LightPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -5f, -3.5f, 8, 9, 7)
                .texOffs(90, 0).addBox(-3.5f, 4f, -3f, 7, 4, 6),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(102, 10).addBox(-2.5f, 0f, 0f, 5, 1, 6),
                PartPose.offsetAndRotation(0f, 4f, 3f, 0.4f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(30, 0).addBox(-4f, -7f, -4f, 8, 7, 8)
                .texOffs(124, 10).addBox(-0.5f, -3f, -4.5f, 1, 2, 1)
                .texOffs(42, 15).addBox(-4f, -9f, -1f, 2, 2, 2)
                .texOffs(42, 15).addBox(2f, -9f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition halo = head.addOrReplaceChild("halo", CubeListBuilder.create()
                .texOffs(124, 13).addBox(4f, -0.5f, -0.5f, 1, 1, 1)
                .texOffs(58, 15).addBox(3.3971143f, -0.5f, 1.75f, 1, 1, 1)
                .texOffs(124, 15).addBox(1.75f, -0.5f, 3.3971143f, 1, 1, 1)
                .texOffs(0, 16).addBox(-0.5f, -0.5f, 4f, 1, 1, 1)
                .texOffs(4, 16).addBox(-2.75f, -0.5f, 3.3971143f, 1, 1, 1)
                .texOffs(8, 16).addBox(-4.3971143f, -0.5f, 1.75f, 1, 1, 1)
                .texOffs(12, 16).addBox(-5f, -0.5f, -0.5f, 1, 1, 1)
                .texOffs(16, 16).addBox(-4.3971143f, -0.5f, -2.75f, 1, 1, 1)
                .texOffs(20, 16).addBox(-2.75f, -0.5f, -4.3971143f, 1, 1, 1)
                .texOffs(24, 16).addBox(-0.5f, -0.5f, -5f, 1, 1, 1)
                .texOffs(58, 17).addBox(1.75f, -0.5f, -4.3971143f, 1, 1, 1)
                .texOffs(102, 17).addBox(3.3971143f, -0.5f, -2.75f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -10f, 1f, 0f, 0f, 0f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-0.75f, 0f, -2.5f, 1, 8, 6),
                PartPose.offsetAndRotation(-4.5f, 6f, 0.5f, 0f, 0f, 0.08f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.75f, 0f, -2f, 1, 5, 5),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.75f, 0f, -2.5f, 1, 8, 6),
                PartPose.offsetAndRotation(4.5f, 6f, 0.5f, 0f, 0f, -0.08f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(90, 10).addBox(-0.75f, 0f, -2f, 1, 5, 5),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition mirror = root.addOrReplaceChild("mirror", CubeListBuilder.create()
                .texOffs(62, 14).addBox(-3f, -3f, -0.5f, 6, 6, 1)
                .texOffs(106, 17).addBox(3.5f, -0.5f, -0.5f, 1, 1, 1)
                .texOffs(110, 17).addBox(2.328427f, 2.328427f, -0.5f, 1, 1, 1)
                .texOffs(114, 17).addBox(-0.5f, 3.5f, -0.5f, 1, 1, 1)
                .texOffs(118, 17).addBox(-3.328427f, 2.328427f, -0.5f, 1, 1, 1)
                .texOffs(122, 17).addBox(-4.5f, -0.5f, -0.5f, 1, 1, 1)
                .texOffs(0, 18).addBox(-3.328427f, -3.328427f, -0.5f, 1, 1, 1)
                .texOffs(4, 18).addBox(-0.5f, -4.5f, -0.5f, 1, 1, 1)
                .texOffs(8, 18).addBox(2.328427f, -3.328427f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 11f, -5.5f, 0f, 0f, 0f));
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(50, 15).addBox(-1f, 0f, -1f, 2, 2, 2)
                .texOffs(76, 14).addBox(-1.5f, 2f, -2f, 3, 1, 3),
                PartPose.offsetAndRotation(-1.5f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(50, 15).addBox(-1f, 0f, -1f, 2, 2, 2)
                .texOffs(30, 15).addBox(-1.5f, 2f, -2f, 3, 1, 3),
                PartPose.offsetAndRotation(1.5f, 18f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "tail" -> root.getChild("body").getChild("tail");
            case "head" -> root.getChild("head");
            case "halo" -> root.getChild("head").getChild("halo");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "mirror" -> root.getChild("mirror");
            case "leg_r" -> root.getChild("leg_r");
            case "leg_l" -> root.getChild("leg_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
