package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (frost_beetle): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FrostBeetleMesh
{
    private FrostBeetleMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(56, 9).addBox(-3f, -2.25f, -5f, 6, 4, 4)
                .texOffs(30, 0).addBox(-3.5f, -2f, -1f, 7, 4, 6)
                .texOffs(56, 0).addBox(-3f, 1.375f, -4f, 6, 1, 8),
                PartPose.offsetAndRotation(0f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-2.5f, -1.5f, -3f, 5, 3, 3)
                .texOffs(88, 9).addBox(-2.625f, -1.25f, -2.75f, 1, 2, 2)
                .texOffs(94, 9).addBox(1.625f, -1.25f, -2.75f, 1, 2, 2)
                .texOffs(80, 9).addBox(-2.5f, 0.5f, -5.25f, 1, 1, 3)
                .texOffs(38, 10).addBox(-1.75f, 0.5f, -5.875f, 1, 1, 1)
                .texOffs(42, 10).addBox(-1.875f, -2.25f, -3.125f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(100, 9).addBox(-2.75f, -3.5f, -4.25f, 1, 2, 1)
                .texOffs(38, 10).addBox(-2.75f, -4.25f, -4.75f, 1, 1, 1)
                .texOffs(80, 9).addBox(1.5f, 0.5f, -5.25f, 1, 1, 3)
                .texOffs(38, 10).addBox(0.75f, 0.5f, -5.875f, 1, 1, 1)
                .texOffs(42, 10).addBox(0.875f, -2.25f, -3.125f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(100, 9).addBox(1.5f, -3.5f, -4.25f, 1, 2, 1)
                .texOffs(38, 10).addBox(1.5f, -4.25f, -4.75f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, -5f, 0f, 0f, 0f));
        PartDefinition shellR = body.addOrReplaceChild("shell_r", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.75f, -2f, 0f, 5, 2, 10)
                .texOffs(84, 0).addBox(-4.875f, -0.875f, 1f, 5, 1, 8)
                .texOffs(118, 6).addBox(-3.5f, -5f, 1.25f, 2, 3, 2)
                .texOffs(104, 9).addBox(-3.25f, -4f, 4f, 1, 2, 1)
                .texOffs(110, 6).addBox(-3.5f, -5.75f, 6.25f, 2, 4, 2)
                .texOffs(104, 9).addBox(-3.25f, -4f, 8.5f, 1, 2, 1)
                .texOffs(38, 10).addBox(-1.625f, -3f, 2.375f, 1, 1, 1)
                .texOffs(38, 10).addBox(-4.625f, 0f, 1.375f, 1, 1, 1)
                .texOffs(104, 9).addBox(-4.625f, 0f, 3.575f, 1, 2, 1)
                .texOffs(38, 10).addBox(-4.625f, 0f, 5.775f, 1, 1, 1)
                .texOffs(104, 9).addBox(-4.625f, 0f, 7.9750004f, 1, 2, 1),
                PartPose.offsetAndRotation(-0.25f, -2f, -4.5f, 0f, 0f, 0f));
        PartDefinition shellL = body.addOrReplaceChild("shell_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.25f, -2f, 0f, 5, 2, 10)
                .texOffs(84, 0).addBox(-0.125f, -0.875f, 1f, 5, 1, 8)
                .texOffs(118, 6).addBox(1.5f, -5f, 1.25f, 2, 3, 2)
                .texOffs(104, 9).addBox(1.75f, -4f, 4f, 1, 2, 1)
                .texOffs(110, 6).addBox(1.5f, -5.75f, 6.25f, 2, 4, 2)
                .texOffs(104, 9).addBox(1.75f, -4f, 8.5f, 1, 2, 1)
                .texOffs(38, 10).addBox(0.625f, -3f, 2.375f, 1, 1, 1)
                .texOffs(38, 10).addBox(3.625f, 0f, 1.375f, 1, 1, 1)
                .texOffs(104, 9).addBox(3.625f, 0f, 3.575f, 1, 2, 1)
                .texOffs(38, 10).addBox(3.625f, 0f, 5.775f, 1, 1, 1)
                .texOffs(104, 9).addBox(3.625f, 0f, 7.9750004f, 1, 2, 1),
                PartPose.offsetAndRotation(0.25f, -2f, -4.5f, 0f, 0f, 0f));
        PartDefinition legFr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(30, 10).addBox(-3f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(76, 9).addBox(-3.5f, -0.5f, -0.5f, 1, 4, 1)
                .texOffs(38, 10).addBox(-3.75f, 3.125f, -0.75f, 1, 1, 1)
                .texOffs(38, 10).addBox(-3.25f, 0.25f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 1f, -3f, 0f, 0f, 0f));
        PartDefinition legFl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(30, 10).addBox(0f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(76, 9).addBox(2.5f, -0.5f, -0.5f, 1, 4, 1)
                .texOffs(38, 10).addBox(2.75f, 3.125f, -0.75f, 1, 1, 1)
                .texOffs(38, 10).addBox(2.25f, 0.25f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(3.5f, 1f, -3f, 0f, 0f, 0f));
        PartDefinition legMr = body.addOrReplaceChild("leg_mr", CubeListBuilder.create()
                .texOffs(30, 10).addBox(-3f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(76, 9).addBox(-3.5f, -0.5f, -0.5f, 1, 4, 1)
                .texOffs(38, 10).addBox(-3.75f, 3.125f, -0.75f, 1, 1, 1)
                .texOffs(38, 10).addBox(-3.25f, 0.25f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition legMl = body.addOrReplaceChild("leg_ml", CubeListBuilder.create()
                .texOffs(30, 10).addBox(0f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(76, 9).addBox(2.5f, -0.5f, -0.5f, 1, 4, 1)
                .texOffs(38, 10).addBox(2.75f, 3.125f, -0.75f, 1, 1, 1)
                .texOffs(38, 10).addBox(2.25f, 0.25f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(3.5f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition legBr = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(30, 10).addBox(-3f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(76, 9).addBox(-3.5f, -0.5f, -0.5f, 1, 4, 1)
                .texOffs(38, 10).addBox(-3.75f, 3.125f, -0.75f, 1, 1, 1)
                .texOffs(38, 10).addBox(-3.25f, 0.25f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 1f, 3f, 0f, 0f, 0f));
        PartDefinition legBl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(30, 10).addBox(0f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(76, 9).addBox(2.5f, -0.5f, -0.5f, 1, 4, 1)
                .texOffs(38, 10).addBox(2.75f, 3.125f, -0.75f, 1, 1, 1)
                .texOffs(38, 10).addBox(2.25f, 0.25f, -1f, 1, 1, 1),
                PartPose.offsetAndRotation(3.5f, 1f, 3f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "shell_r" -> root.getChild("body").getChild("shell_r");
            case "shell_l" -> root.getChild("body").getChild("shell_l");
            case "leg_fr" -> root.getChild("body").getChild("leg_fr");
            case "leg_fl" -> root.getChild("body").getChild("leg_fl");
            case "leg_mr" -> root.getChild("body").getChild("leg_mr");
            case "leg_ml" -> root.getChild("body").getChild("leg_ml");
            case "leg_br" -> root.getChild("body").getChild("leg_br");
            case "leg_bl" -> root.getChild("body").getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
