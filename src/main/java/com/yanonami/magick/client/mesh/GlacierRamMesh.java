package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (glacier_ram): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GlacierRamMesh
{
    private GlacierRamMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -5f, -8f, 10, 9, 16)
                .texOffs(88, 0).addBox(-5.5f, -4f, -6f, 11, 7, 4)
                .texOffs(88, 0).addBox(-5.5f, -4f, 2f, 11, 7, 4)
                .texOffs(52, 0).addBox(-3f, -6f, -6f, 6, 1, 12)
                .texOffs(52, 13).addBox(-4f, -5.5f, -9f, 8, 7, 2)
                .texOffs(48, 25).addBox(-3f, 3.75f, -4f, 1, 2, 1)
                .texOffs(122, 20).addBox(-1.5f, 3.75f, 2f, 1, 3, 1)
                .texOffs(72, 26).addBox(0f, 3.75f, -4f, 1, 2, 1)
                .texOffs(122, 24).addBox(1.5f, 3.75f, 2f, 1, 3, 1)
                .texOffs(76, 26).addBox(3f, 3.75f, -4f, 1, 2, 1)
                .texOffs(118, 7).addBox(-1f, 1f, -10.25f, 2, 2, 2)
                .texOffs(80, 27).addBox(-3f, -1f, -9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(88, 11).addBox(-2.5f, -3f, -6f, 5, 5, 6)
                .texOffs(88, 22).addBox(-2f, -1f, -7.25f, 4, 3, 2)
                .texOffs(0, 25).addBox(-1.5f, 1.75f, -6.5f, 3, 2, 3)
                .texOffs(52, 22).addBox(-3f, -4f, -3f, 6, 2, 4)
                .texOffs(22, 25).addBox(-2f, -5f, -2f, 4, 1, 2)
                .texOffs(34, 25).addBox(-4.5f, -1.5f, -2.75f, 2, 1, 2)
                .texOffs(34, 25).addBox(2.5f, -1.5f, -2.75f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, -3f, -8f, 0f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(72, 13).addBox(-2.25f, -2.75f, -1.75f, 3, 3, 5)
                .texOffs(118, 0).addBox(-3f, -1.75f, 2.5f, 2, 5, 2)
                .texOffs(100, 22).addBox(-3.5f, 2.5f, -0.5f, 2, 2, 3)
                .texOffs(118, 7).addBox(-3.25f, 2.75f, -2.5f, 2, 2, 2)
                .texOffs(110, 26).addBox(-2.75f, 3.25f, -3.5f, 1, 1, 1)
                .texOffs(110, 26).addBox(-2.5f, -3.25f, 0f, 1, 1, 1),
                PartPose.offsetAndRotation(-2.5f, -3f, -1f, 0f, 0f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(72, 13).addBox(-0.25f, -2.75f, -1.75f, 3, 3, 5)
                .texOffs(118, 0).addBox(1f, -1.75f, 2.5f, 2, 5, 2)
                .texOffs(100, 22).addBox(1.5f, 2.5f, -0.5f, 2, 2, 3)
                .texOffs(118, 7).addBox(0.75f, 2.75f, -2.5f, 2, 2, 2)
                .texOffs(110, 26).addBox(1.75f, 3.25f, -3.5f, 1, 1, 1)
                .texOffs(110, 26).addBox(0.5f, -3.25f, 0f, 1, 1, 1),
                PartPose.offsetAndRotation(2.5f, -3f, -1f, 0f, 0f, 0f));
        PartDefinition legFr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-2f, -1f, -2f, 4, 5, 4)
                .texOffs(110, 20).addBox(-1.5f, 4f, -1.5f, 3, 3, 3)
                .texOffs(72, 21).addBox(-2f, 7f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(-3f, 16f, -5.5f, 0f, 0f, 0f));
        PartDefinition legFl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-2f, -1f, -2f, 4, 5, 4)
                .texOffs(110, 20).addBox(-1.5f, 4f, -1.5f, 3, 3, 3)
                .texOffs(72, 21).addBox(-2f, 7f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(3f, 16f, -5.5f, 0f, 0f, 0f));
        PartDefinition legBr = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-2f, -1f, -2f, 4, 5, 4)
                .texOffs(110, 20).addBox(-1.5f, 4f, -1.5f, 3, 3, 3)
                .texOffs(72, 21).addBox(-2f, 7f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(-3f, 16f, 5.5f, 0f, 0f, 0f));
        PartDefinition legBl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-2f, -1f, -2f, 4, 5, 4)
                .texOffs(110, 20).addBox(-1.5f, 4f, -1.5f, 3, 3, 3)
                .texOffs(72, 21).addBox(-2f, 7f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(3f, 16f, 5.5f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(12, 25).addBox(-1.5f, 0f, 0f, 3, 3, 2)
                .texOffs(42, 25).addBox(-1f, 0.5f, 1.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, 8f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "horn_r" -> root.getChild("body").getChild("head").getChild("horn_r");
            case "horn_l" -> root.getChild("body").getChild("head").getChild("horn_l");
            case "leg_fr" -> root.getChild("leg_fr");
            case "leg_fl" -> root.getChild("leg_fl");
            case "leg_br" -> root.getChild("leg_br");
            case "leg_bl" -> root.getChild("leg_bl");
            case "tail" -> root.getChild("body").getChild("tail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
