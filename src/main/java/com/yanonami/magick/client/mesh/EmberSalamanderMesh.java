package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ember_salamander): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class EmberSalamanderMesh
{
    private EmberSalamanderMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -2f, -6f, 6, 4, 12)
                .texOffs(84, 0).addBox(-3.5f, -1.75f, -5f, 7, 3, 4)
                .texOffs(64, 9).addBox(-3.5f, -1.75f, 2f, 7, 3, 3)
                .texOffs(36, 0).addBox(-2f, 1.5f, -5f, 4, 1, 10)
                .texOffs(8, 16).addBox(-1f, -2.75f, -5.25f, 2, 1, 2)
                .texOffs(14, 19).addBox(-0.5f, -4.5f, -4.75f, 1, 2, 1)
                .texOffs(16, 16).addBox(-1f, -2.75f, -3.35f, 2, 1, 2)
                .texOffs(0, 16).addBox(-0.5f, -5.5f, -2.85f, 1, 3, 1)
                .texOffs(24, 16).addBox(-1f, -2.75f, -1.45f, 2, 1, 2)
                .texOffs(52, 11).addBox(-0.5f, -6.5f, -0.95000005f, 1, 4, 1)
                .texOffs(32, 17).addBox(-1f, -2.75f, 0.4499998f, 2, 1, 2)
                .texOffs(52, 11).addBox(-0.5f, -6.5f, 0.9499998f, 1, 4, 1)
                .texOffs(40, 17).addBox(-1f, -2.75f, 2.35f, 2, 1, 2)
                .texOffs(0, 16).addBox(-0.5f, -5.5f, 2.85f, 1, 3, 1)
                .texOffs(48, 17).addBox(-1f, -2.75f, 4.25f, 2, 1, 2)
                .texOffs(14, 19).addBox(-0.5f, -4.5f, 4.75f, 1, 2, 1)
                .texOffs(18, 19).addBox(-3.65f, -1.25f, -3.25f, 1, 2, 1)
                .texOffs(22, 19).addBox(-3.65f, -0.25f, -0.25f, 1, 2, 1)
                .texOffs(26, 19).addBox(-3.65f, -1.25f, 2.75f, 1, 2, 1)
                .texOffs(56, 19).addBox(2.65f, -1.25f, -3.25f, 1, 2, 1)
                .texOffs(60, 19).addBox(2.65f, -0.25f, -0.25f, 1, 2, 1)
                .texOffs(64, 19).addBox(2.65f, -1.25f, 2.75f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 20.5f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(84, 7).addBox(-2.5f, -1.5f, -4f, 5, 3, 4)
                .texOffs(100, 14).addBox(-2f, -1.125f, -6.75f, 4, 2, 3)
                .texOffs(84, 14).addBox(-2f, 0.75f, -4.5f, 4, 1, 4)
                .texOffs(118, 12).addBox(-1.5f, -1.75f, -7f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(122, 12).addBox(0.5f, -1.75f, -7f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(114, 18).addBox(-2.75f, -1.25f, -3.25f, 1, 1, 2)
                .texOffs(120, 18).addBox(1.75f, -1.25f, -3.25f, 1, 1, 2)
                .texOffs(8, 19).addBox(-2.625f, -2.25f, -3.25f, 1, 1, 2)
                .texOffs(8, 19).addBox(1.625f, -2.25f, -3.25f, 1, 1, 2)
                .texOffs(68, 19).addBox(-2.25f, -2.5f, -1.75f, 1, 1, 1)
                .texOffs(4, 16).addBox(-3.5f, -2f, -1.25f, 1, 3, 1)
                .texOffs(72, 19).addBox(1.25f, -2.5f, -1.75f, 1, 1, 1)
                .texOffs(4, 16).addBox(2.5f, -2f, -1.25f, 1, 3, 1)
                .texOffs(76, 19).addBox(-1.85f, 0.625f, -6.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(76, 19).addBox(-0.8000001f, 0.625f, -6.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(76, 19).addBox(0.24999988f, 0.625f, -6.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(76, 19).addBox(1.2999998f, 0.625f, -6.5f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(0f, -0.5f, -6f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(106, 0).addBox(-2f, 0f, -5.75f, 4, 1, 6)
                .texOffs(36, 11).addBox(-1.5f, -0.5f, -5.25f, 3, 1, 5)
                .texOffs(56, 11).addBox(-0.5f, -0.75f, -4f, 1, 1, 3)
                .texOffs(76, 19).addBox(-1.65f, -0.875f, -5.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(76, 19).addBox(-0.44999993f, -0.875f, -5.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(76, 19).addBox(0.7500001f, -0.875f, -5.5f, 1, 1, 1, new CubeDeformation(-0.125f)),
                PartPose.offsetAndRotation(0f, 1.5f, -0.5f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-2f, -1.5f, 0f, 4, 3, 6)
                .texOffs(14, 19).addBox(-0.5f, -3.25f, 1f, 1, 2, 1)
                .texOffs(80, 19).addBox(-0.5f, -2.625f, 3.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -0.5f, 6f, 0f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(102, 7).addBox(-1.5f, -1f, 0f, 3, 2, 5)
                .texOffs(8, 19).addBox(-0.5f, -0.5f, 5f, 1, 1, 2)
                .texOffs(66, 15).addBox(-1f, -2.5f, 5.5f, 2, 2, 2)
                .texOffs(74, 15).addBox(-1f, -4.25f, 5.5f, 2, 2, 2)
                .texOffs(84, 19).addBox(-0.5f, -5f, 6f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 6f, 0f, 0f, 0f));
        PartDefinition legFr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(56, 15).addBox(-2.75f, -1f, -1f, 3, 2, 2)
                .texOffs(118, 7).addBox(-3.25f, 0f, -1.5f, 2, 3, 2)
                .texOffs(114, 14).addBox(-3.75f, 2.25f, -2f, 3, 1, 3)
                .texOffs(88, 19).addBox(-3.55f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(-2.75f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(-1.95f, 2.25f, -2.75f, 1, 1, 1),
                PartPose.offsetAndRotation(-3f, 0.5f, -4f, 0f, 0f, 0f));
        PartDefinition legFl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(56, 15).addBox(-0.25f, -1f, -1f, 3, 2, 2)
                .texOffs(118, 7).addBox(1.25f, 0f, -1.5f, 2, 3, 2)
                .texOffs(114, 14).addBox(0.75f, 2.25f, -2f, 3, 1, 3)
                .texOffs(88, 19).addBox(0.95000005f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(1.75f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(2.55f, 2.25f, -2.75f, 1, 1, 1),
                PartPose.offsetAndRotation(3f, 0.5f, -4f, 0f, 0f, 0f));
        PartDefinition legBr = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(56, 15).addBox(-2.75f, -1f, -1f, 3, 2, 2)
                .texOffs(118, 7).addBox(-3.25f, 0f, -1.5f, 2, 3, 2)
                .texOffs(114, 14).addBox(-3.75f, 2.25f, -2f, 3, 1, 3)
                .texOffs(88, 19).addBox(-3.55f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(-2.75f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(-1.95f, 2.25f, -2.75f, 1, 1, 1),
                PartPose.offsetAndRotation(-3f, 0.5f, 4f, 0f, 0f, 0f));
        PartDefinition legBl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(56, 15).addBox(-0.25f, -1f, -1f, 3, 2, 2)
                .texOffs(118, 7).addBox(1.25f, 0f, -1.5f, 2, 3, 2)
                .texOffs(114, 14).addBox(0.75f, 2.25f, -2f, 3, 1, 3)
                .texOffs(88, 19).addBox(0.95000005f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(1.75f, 2.25f, -2.75f, 1, 1, 1)
                .texOffs(88, 19).addBox(2.55f, 2.25f, -2.75f, 1, 1, 1),
                PartPose.offsetAndRotation(3f, 0.5f, 4f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("tail").getChild("tail_tip");
            case "leg_fr" -> root.getChild("body").getChild("leg_fr");
            case "leg_fl" -> root.getChild("body").getChild("leg_fl");
            case "leg_br" -> root.getChild("body").getChild("leg_br");
            case "leg_bl" -> root.getChild("body").getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
