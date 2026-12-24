package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (geode_tortoise): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GeodeTortoiseMesh
{
    private GeodeTortoiseMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7f, -4f, -8f, 14, 5, 16)
                .texOffs(60, 0).addBox(-7.5f, -1f, -8.5f, 15, 1, 17)
                .texOffs(60, 18).addBox(-6f, -7f, -7f, 12, 3, 14)
                .texOffs(52, 35).addBox(-4f, -8f, -5f, 8, 1, 10)
                .texOffs(0, 21).addBox(-6f, 1f, -7f, 12, 1, 14)
                .texOffs(108, 35).addBox(-6.5f, -6f, 3f, 3, 2, 3)
                .texOffs(108, 35).addBox(3.5f, -5.5f, -6f, 3, 2, 3)
                .texOffs(120, 35).addBox(4f, -7.5f, 2f, 2, 1, 2)
                .texOffs(124, 8).addBox(-6f, 0f, -8.875f, 1, 2, 1)
                .texOffs(124, 8).addBox(-3.6f, 0f, 7.875f, 1, 2, 1)
                .texOffs(124, 8).addBox(-1.1999998f, 0f, -8.875f, 1, 2, 1)
                .texOffs(124, 8).addBox(1.2000003f, 0f, 7.875f, 1, 2, 1)
                .texOffs(124, 8).addBox(3.6000004f, 0f, -8.875f, 1, 2, 1)
                .texOffs(124, 8).addBox(6f, 0f, 7.875f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 17f, 0f, 0f, 0f, 0f));
        PartDefinition crystals = body.addOrReplaceChild("crystals", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-1f, -5f, -2f, 2, 5, 2)
                .texOffs(124, 0).addBox(1f, -3f, 1f, 1, 3, 1)
                .texOffs(124, 11).addBox(-2f, -2f, 2f, 1, 2, 1)
                .texOffs(124, 14).addBox(0f, -2f, -4f, 1, 2, 1)
                .texOffs(52, 28).addBox(-1f, -4f, 3f, 2, 4, 1)
                .texOffs(32, 40).addBox(1f, -2f, -2f, 1, 2, 1)
                .texOffs(124, 4).addBox(-2f, -3f, -1f, 1, 3, 1)
                .texOffs(36, 40).addBox(0f, -1f, 4f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(88, 35).addBox(-2.5f, -2.5f, -5f, 5, 4, 5)
                .texOffs(38, 36).addBox(-2f, -3.5f, -4f, 4, 1, 3)
                .texOffs(22, 40).addBox(-1.5f, 0.5f, -6.25f, 3, 1, 2)
                .texOffs(52, 33).addBox(-1f, 1.25f, -5.5f, 2, 1, 1)
                .texOffs(22, 36).addBox(-2.5f, 1.5f, -4f, 5, 1, 3)
                .texOffs(112, 25).addBox(-3f, -1f, -2f, 6, 3, 2),
                PartPose.offsetAndRotation(0f, -1f, -8f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(12, 36).addBox(-1f, -1f, 0f, 2, 2, 3)
                .texOffs(120, 38).addBox(-0.5f, -0.5f, 3f, 1, 1, 2)
                .texOffs(40, 40).addBox(-0.5f, -1.5f, 0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -1f, 8f, 0f, 0f, 0f));
        PartDefinition legFr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(112, 18).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(0, 36).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(112, 30).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(-5f, 19f, -5f, 0f, 0f, 0f));
        PartDefinition legFl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(112, 18).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(0, 36).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(112, 30).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(5f, 19f, -5f, 0f, 0f, 0f));
        PartDefinition legBr = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(112, 18).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(0, 36).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(112, 30).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(-5f, 19f, 5f, 0f, 0f, 0f));
        PartDefinition legBl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(112, 18).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(0, 36).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(112, 30).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(5f, 19f, 5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "crystals" -> root.getChild("body").getChild("crystals");
            case "head" -> root.getChild("body").getChild("head");
            case "tail" -> root.getChild("body").getChild("tail");
            case "leg_fr" -> root.getChild("leg_fr");
            case "leg_fl" -> root.getChild("leg_fl");
            case "leg_br" -> root.getChild("leg_br");
            case "leg_bl" -> root.getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
