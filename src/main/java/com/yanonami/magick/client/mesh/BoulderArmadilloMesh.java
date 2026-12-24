package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (boulder_armadillo): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class BoulderArmadilloMesh
{
    private BoulderArmadilloMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-3.5f, 2f, -5f, 7, 1, 10)
                .texOffs(44, 11).addBox(-4.5f, -3.25f, -6f, 9, 8, 2)
                .texOffs(78, 0).addBox(-4.5f, -4.25f, -4f, 9, 9, 2)
                .texOffs(100, 0).addBox(-4.5f, -4.5f, -2f, 9, 9, 2)
                .texOffs(78, 0).addBox(-4.5f, -4.5f, 0f, 9, 9, 2)
                .texOffs(100, 0).addBox(-4.5f, -4.25f, 2f, 9, 9, 2)
                .texOffs(66, 11).addBox(-4.5f, -3.25f, 4f, 9, 8, 2)
                .texOffs(0, 0).addBox(-5f, 0.75f, -6f, 10, 2, 12)
                .texOffs(104, 17).addBox(-2f, -5.5f, -2f, 4, 1, 3)
                .texOffs(36, 19).addBox(1f, -5.125f, 1f, 2, 1, 2)
                .texOffs(32, 14).addBox(-1f, -7.75f, -1.25f, 2, 3, 2)
                .texOffs(122, 3).addBox(0.75f, -6.75f, -0.5f, 1, 2, 1)
                .texOffs(40, 14).addBox(-1.75f, -6.125f, 0f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(88, 11).addBox(-2f, -2f, -4f, 4, 4, 4)
                .texOffs(104, 11).addBox(-2.5f, -2.75f, -4.25f, 5, 2, 4)
                .texOffs(0, 14).addBox(-1.5f, -0.5f, -6.75f, 3, 2, 3)
                .texOffs(122, 12).addBox(-1f, 0f, -7.25f, 2, 1, 1)
                .texOffs(40, 16).addBox(-2.5f, -0.75f, -3.5f, 1, 1, 1)
                .texOffs(100, 19).addBox(1.5f, -0.75f, -3.5f, 1, 1, 1)
                .texOffs(122, 6).addBox(-2.5f, -4f, -1.5f, 1, 2, 1)
                .texOffs(122, 9).addBox(1.5f, -4f, -1.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, -6f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(12, 14).addBox(-1.5f, -1.5f, 0f, 3, 3, 2)
                .texOffs(22, 14).addBox(-1.5f, -1.5f, 2f, 3, 3, 2)
                .texOffs(118, 17).addBox(-1f, -1f, 4f, 2, 2, 2)
                .texOffs(122, 0).addBox(-0.5f, -0.5f, 5.75f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 6f, 0f, 0f, 0f));
        PartDefinition legFr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(44, 21).addBox(-1f, 1.125f, -1f, 2, 1, 2)
                .texOffs(0, 19).addBox(-1.5f, 2f, -1.75f, 3, 1, 3)
                .texOffs(52, 21).addBox(-1.3f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(-0.5f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(0.3f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(122, 14).addBox(-1f, 2.125f, -2.625f, 2, 1, 1),
                PartPose.offsetAndRotation(-3f, 3f, -4f, 0f, 0f, 0f));
        PartDefinition legFl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(44, 21).addBox(-1f, 1.125f, -1f, 2, 1, 2)
                .texOffs(12, 19).addBox(-1.5f, 2f, -1.75f, 3, 1, 3)
                .texOffs(52, 21).addBox(-1.3f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(-0.5f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(0.3f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(122, 14).addBox(-1f, 2.125f, -2.625f, 2, 1, 1),
                PartPose.offsetAndRotation(3f, 3f, -4f, 0f, 0f, 0f));
        PartDefinition legBr = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(44, 21).addBox(-1f, 1.125f, -1f, 2, 1, 2)
                .texOffs(24, 19).addBox(-1.5f, 2f, -1.75f, 3, 1, 3)
                .texOffs(52, 21).addBox(-1.3f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(-0.5f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(0.3f, 2.25f, -2.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-3f, 3f, 4f, 0f, 0f, 0f));
        PartDefinition legBl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(44, 21).addBox(-1f, 1.125f, -1f, 2, 1, 2)
                .texOffs(88, 19).addBox(-1.5f, 2f, -1.75f, 3, 1, 3)
                .texOffs(52, 21).addBox(-1.3f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(-0.5f, 2.25f, -2.5f, 1, 1, 1)
                .texOffs(52, 21).addBox(0.3f, 2.25f, -2.5f, 1, 1, 1),
                PartPose.offsetAndRotation(3f, 3f, 4f, 0f, 0f, 0f));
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
            case "leg_fr" -> root.getChild("body").getChild("leg_fr");
            case "leg_fl" -> root.getChild("body").getChild("leg_fl");
            case "leg_br" -> root.getChild("body").getChild("leg_br");
            case "leg_bl" -> root.getChild("body").getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
