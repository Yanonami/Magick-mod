package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (wandering_lantern): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class WanderingLanternMesh
{
    private WanderingLanternMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-3.5f, -1f, -3.5f, 7, 2, 7)
                .texOffs(0, 0).addBox(-3f, -9f, -3f, 6, 8, 6)
                .texOffs(24, 0).addBox(-3.5f, -11f, -3.5f, 7, 2, 7)
                .texOffs(24, 9).addBox(-2f, -12f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition handle = body.addOrReplaceChild("handle", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-2f, -3f, -0.5f, 1, 3, 1)
                .texOffs(60, 0).addBox(1f, -3f, -0.5f, 1, 3, 1)
                .texOffs(40, 9).addBox(-2f, -4f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition flame = body.addOrReplaceChild("flame", CubeListBuilder.create()
                .texOffs(56, 6).addBox(-1.5f, -5f, -3.2f, 3, 5, 0),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition leg0 = root.addOrReplaceChild("leg0", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-2.5f, 14f, -2f, -0.3f, 0f, 0.35f));
        PartDefinition shin0 = leg0.addOrReplaceChild("shin0", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0.48000002f, 0f, -0.56f));
        PartDefinition leg1 = root.addOrReplaceChild("leg1", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(2.5f, 14f, -2f, -0.3f, 0f, -0.35f));
        PartDefinition shin1 = leg1.addOrReplaceChild("shin1", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0.48000002f, 0f, 0.56f));
        PartDefinition leg2 = root.addOrReplaceChild("leg2", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, 14f, 3f, 0.4f, 0f, 0f));
        PartDefinition shin2 = leg2.addOrReplaceChild("shin2", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, -0.64000005f, 0f, -0f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "handle" -> root.getChild("body").getChild("handle");
            case "flame" -> root.getChild("body").getChild("flame");
            case "leg0" -> root.getChild("leg0");
            case "shin0" -> root.getChild("leg0").getChild("shin0");
            case "leg1" -> root.getChild("leg1");
            case "shin1" -> root.getChild("leg1").getChild("shin1");
            case "leg2" -> root.getChild("leg2");
            case "shin2" -> root.getChild("leg2").getChild("shin2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
