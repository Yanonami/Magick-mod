package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (grave_vulture): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GraveVultureMesh
{
    private GraveVultureMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5f, -3f, -4f, 7, 7, 9)
                .texOffs(68, 0).addBox(-3f, -3.5f, 0f, 6, 1, 5)
                .texOffs(44, 7).addBox(-4f, -1.125f, -1.75f, 1, 1, 4)
                .texOffs(44, 7).addBox(-4f, 0.375f, -1.75f, 1, 1, 4)
                .texOffs(44, 7).addBox(-4f, 1.875f, -1.75f, 1, 1, 4)
                .texOffs(44, 7).addBox(3f, -1.125f, -1.75f, 1, 1, 4)
                .texOffs(44, 7).addBox(3f, 0.375f, -1.75f, 1, 1, 4)
                .texOffs(44, 7).addBox(3f, 1.875f, -1.75f, 1, 1, 4)
                .texOffs(100, 6).addBox(-4f, -4f, -4.5f, 8, 2, 3)
                .texOffs(124, 0).addBox(-4f, -4.5f, -3.5f, 1, 2, 1)
                .texOffs(124, 0).addBox(-3.5310888f, -4.5f, -4.25f, 1, 2, 1)
                .texOffs(124, 0).addBox(-2.25f, -4.5f, -4.799038f, 1, 2, 1)
                .texOffs(124, 0).addBox(-0.5f, -4.5f, -5f, 1, 2, 1)
                .texOffs(124, 0).addBox(1.25f, -4.5f, -4.799038f, 1, 2, 1)
                .texOffs(124, 0).addBox(2.5310888f, -4.5f, -4.25f, 1, 2, 1)
                .texOffs(124, 0).addBox(3f, -4.5f, -3.5f, 1, 2, 1)
                .texOffs(124, 3).addBox(-0.5f, -2.5f, -5.25f, 1, 2, 1)
                .texOffs(74, 11).addBox(-1f, -0.75f, -5.75f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1f, -4f, -1.5f, 2, 4, 2)
                .texOffs(96, 11).addBox(-1.5f, -2.125f, -2f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, -2f, -4f, 0f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2f, -3f, -3f, 4, 3, 4)
                .texOffs(82, 11).addBox(-2f, -3.5f, -2.25f, 4, 1, 3)
                .texOffs(60, 12).addBox(-2.1f, -2.25f, -2.125f, 1, 1, 1)
                .texOffs(60, 14).addBox(1.1f, -2.25f, -2.125f, 1, 1, 1)
                .texOffs(54, 7).addBox(-1f, -2.25f, -6f, 2, 2, 3)
                .texOffs(64, 7).addBox(-0.5f, -1.375f, -6.75f, 1, 2, 1)
                .texOffs(108, 11).addBox(-1f, -0.625f, -5.75f, 2, 1, 3)
                .texOffs(32, 15).addBox(-0.5f, -0.625f, -1.25f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -4f, -0.5f, 0f, 0f, 0f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(68, 6).addBox(-13f, -1f, -1.5f, 13, 2, 3)
                .texOffs(32, 12).addBox(-12f, -0.5f, 1.5f, 12, 1, 2)
                .texOffs(48, 0).addBox(-12.825f, -0.5f, 3f, 2, 1, 6)
                .texOffs(122, 9).addBox(-12.825f, -0.5f, 8f, 2, 1, 1)
                .texOffs(90, 0).addBox(-10.224999f, -0.5f, 3.2f, 2, 1, 5)
                .texOffs(122, 9).addBox(-10.224999f, -0.5f, 7.3999996f, 2, 1, 1)
                .texOffs(90, 0).addBox(-7.625f, -0.5f, 2.9f, 2, 1, 5)
                .texOffs(122, 9).addBox(-7.625f, -0.5f, 6.8f, 2, 1, 1)
                .texOffs(32, 7).addBox(-5.0250006f, -0.5f, 3.1f, 2, 1, 4)
                .texOffs(122, 9).addBox(-5.0250006f, -0.5f, 6.2f, 2, 1, 1)
                .texOffs(32, 7).addBox(-2.4250004f, -0.5f, 2.8f, 2, 1, 4)
                .texOffs(122, 9).addBox(-2.4250004f, -0.5f, 5.6f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(68, 6).addBox(0f, -1f, -1.5f, 13, 2, 3)
                .texOffs(32, 12).addBox(0f, -0.5f, 1.5f, 12, 1, 2)
                .texOffs(48, 0).addBox(10.575f, -0.5f, 3f, 2, 1, 6)
                .texOffs(122, 9).addBox(10.575f, -0.5f, 8f, 2, 1, 1)
                .texOffs(90, 0).addBox(7.9750004f, -0.5f, 3.2f, 2, 1, 5)
                .texOffs(122, 9).addBox(7.9750004f, -0.5f, 7.3999996f, 2, 1, 1)
                .texOffs(90, 0).addBox(5.375f, -0.5f, 2.9f, 2, 1, 5)
                .texOffs(122, 9).addBox(5.375f, -0.5f, 6.8f, 2, 1, 1)
                .texOffs(32, 7).addBox(2.7750003f, -0.5f, 3.1f, 2, 1, 4)
                .texOffs(122, 9).addBox(2.7750003f, -0.5f, 6.2f, 2, 1, 1)
                .texOffs(32, 7).addBox(0.17499995f, -0.5f, 2.8f, 2, 1, 4)
                .texOffs(122, 9).addBox(0.17499995f, -0.5f, 5.6f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(64, 11).addBox(-2.9f, -0.625f, 0f, 1, 1, 4)
                .texOffs(104, 0).addBox(-1.7f, -0.625f, -0.25f, 1, 1, 5)
                .texOffs(104, 0).addBox(-0.5f, -0.625f, 0f, 1, 1, 5)
                .texOffs(104, 0).addBox(0.70000005f, -0.625f, -0.25f, 1, 1, 5)
                .texOffs(64, 11).addBox(1.9000001f, -0.625f, 0f, 1, 1, 4),
                PartPose.offsetAndRotation(0f, -1f, 5f, 0f, 0f, 0f));
        PartDefinition legR = body.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(118, 11).addBox(-0.5f, 5.25f, -2.5f, 1, 1, 3)
                .texOffs(122, 6).addBox(-1.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(122, 6).addBox(0.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(36, 15).addBox(-0.5f, 5.25f, -3.25f, 1, 1, 1),
                PartPose.offsetAndRotation(-2f, 4f, 1f, 0f, 0f, 0f));
        PartDefinition legL = body.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1)
                .texOffs(118, 11).addBox(-0.5f, 5.25f, -2.5f, 1, 1, 3)
                .texOffs(122, 6).addBox(-1.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(122, 6).addBox(0.5f, 5.25f, -2f, 1, 1, 2)
                .texOffs(40, 15).addBox(-0.5f, 5.25f, -3.25f, 1, 1, 1),
                PartPose.offsetAndRotation(2f, 4f, 1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "wing_r" -> root.getChild("body").getChild("wing_r");
            case "wing_l" -> root.getChild("body").getChild("wing_l");
            case "tail" -> root.getChild("body").getChild("tail");
            case "leg_r" -> root.getChild("body").getChild("leg_r");
            case "leg_l" -> root.getChild("body").getChild("leg_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
