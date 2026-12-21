package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (nhalgor_head): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class NhalgorHeadMesh
{
    private NhalgorHeadMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-9f, -10f, -14f, 18, 10, 14)
                .texOffs(190, 22).addBox(-10f, -12f, -11f, 20, 3, 8)
                .texOffs(148, 22).addBox(-7f, -8f, -21f, 14, 8, 7)
                .texOffs(148, 0).addBox(-7f, -1f, -21f, 14, 1, 21)
                .texOffs(234, 13).addBox(-9.4f, -7f, -10f, 1, 2, 2)
                .texOffs(234, 13).addBox(8.4f, -7f, -10f, 1, 2, 2)
                .texOffs(244, 9).addBox(-6f, 0f, -20.5f, 1, 4, 1)
                .texOffs(252, 8).addBox(-3.6f, 0f, -19.9f, 1, 5, 1)
                .texOffs(248, 8).addBox(-1.1999998f, 0f, -20.5f, 1, 6, 1)
                .texOffs(244, 9).addBox(1.2000003f, 0f, -19.9f, 1, 4, 1)
                .texOffs(252, 8).addBox(3.6000004f, 0f, -20.5f, 1, 5, 1)
                .texOffs(248, 8).addBox(6f, 0f, -19.9f, 1, 6, 1)
                .texOffs(240, 13).addBox(-6.8f, 0f, -14f, 1, 3, 1)
                .texOffs(240, 13).addBox(5.8f, 0f, -14f, 1, 3, 1)
                .texOffs(244, 9).addBox(-6.8f, 0f, -11.4f, 1, 4, 1)
                .texOffs(244, 9).addBox(5.8f, 0f, -11.4f, 1, 4, 1)
                .texOffs(240, 13).addBox(-6.8f, 0f, -8.8f, 1, 3, 1)
                .texOffs(240, 13).addBox(5.8f, 0f, -8.8f, 1, 3, 1)
                .texOffs(244, 9).addBox(-6.8f, 0f, -6.2000003f, 1, 4, 1)
                .texOffs(244, 9).addBox(5.8f, 0f, -6.2000003f, 1, 4, 1)
                .texOffs(240, 13).addBox(-6.8f, 0f, -3.6000004f, 1, 3, 1)
                .texOffs(240, 13).addBox(5.8f, 0f, -3.6000004f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 20f, 6f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, 0f, -24f, 18, 5, 24)
                .texOffs(84, 24).addBox(-10f, 2f, -26f, 20, 4, 4)
                .texOffs(248, 8).addBox(-8.5f, -6f, -25f, 1, 6, 1)
                .texOffs(248, 0).addBox(-6.1f, -7f, -24.4f, 1, 7, 1)
                .texOffs(244, 0).addBox(-3.6999998f, -8f, -25f, 1, 8, 1)
                .texOffs(248, 8).addBox(-1.2999997f, -6f, -24.4f, 1, 6, 1)
                .texOffs(248, 0).addBox(1.1000004f, -7f, -25f, 1, 7, 1)
                .texOffs(244, 0).addBox(3.5f, -8f, -24.4f, 1, 8, 1)
                .texOffs(248, 8).addBox(5.9000006f, -6f, -25f, 1, 6, 1)
                .texOffs(248, 0).addBox(8.300001f, -7f, -24.4f, 1, 7, 1)
                .texOffs(244, 9).addBox(-8.5f, -4f, -20f, 1, 4, 1)
                .texOffs(244, 9).addBox(7.5f, -4f, -20f, 1, 4, 1)
                .texOffs(252, 8).addBox(-8.5f, -4f, -17f, 1, 5, 1)
                .texOffs(252, 8).addBox(7.5f, -4f, -17f, 1, 5, 1)
                .texOffs(244, 9).addBox(-8.5f, -4f, -14f, 1, 4, 1)
                .texOffs(244, 9).addBox(7.5f, -4f, -14f, 1, 4, 1)
                .texOffs(252, 8).addBox(-8.5f, -4f, -11f, 1, 5, 1)
                .texOffs(252, 8).addBox(7.5f, -4f, -11f, 1, 5, 1)
                .texOffs(244, 9).addBox(-8.5f, -4f, -8f, 1, 4, 1)
                .texOffs(244, 9).addBox(7.5f, -4f, -8f, 1, 4, 1)
                .texOffs(252, 8).addBox(-8.5f, -4f, -5f, 1, 5, 1)
                .texOffs(252, 8).addBox(7.5f, -4f, -5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition rightFin = head.addOrReplaceChild("right_fin", CubeListBuilder.create()
                .texOffs(218, 0).addBox(-10f, -6f, -1f, 10, 12, 1),
                PartPose.offsetAndRotation(-9f, -5f, -4f, 0f, -0.5f, 0f));
        PartDefinition leftFin = head.addOrReplaceChild("left_fin", CubeListBuilder.create()
                .texOffs(218, 0).addBox(0f, -6f, -1f, 10, 12, 1),
                PartPose.offsetAndRotation(9f, -5f, -4f, 0f, 0.5f, 0f));
        PartDefinition lure = head.addOrReplaceChild("lure", CubeListBuilder.create()
                .texOffs(240, 0).addBox(-0.5f, -12f, -0.5f, 1, 12, 1),
                PartPose.offsetAndRotation(0f, -11f, -12f, 0.4f, 0f, 0f));
        PartDefinition lure2 = lure.addOrReplaceChild("lure2", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(0f, -12f, 0f, 1.3f, 0f, 0f));
        PartDefinition bulb = lure2.addOrReplaceChild("bulb", CubeListBuilder.create()
                .texOffs(218, 13).addBox(-2f, -2f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(0f, -7f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "jaw" -> root.getChild("head").getChild("jaw");
            case "right_fin" -> root.getChild("head").getChild("right_fin");
            case "left_fin" -> root.getChild("head").getChild("left_fin");
            case "lure" -> root.getChild("head").getChild("lure");
            case "lure2" -> root.getChild("head").getChild("lure").getChild("lure2");
            case "bulb" -> root.getChild("head").getChild("lure").getChild("lure2").getChild("bulb");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
