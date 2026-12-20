package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (winter_dragon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class WinterDragonMesh
{
    private WinterDragonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition neck = root.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-4f, -4f, 0f, 8, 8, 10)
                .texOffs(32, 18).addBox(-1f, -7f, 1f, 2, 3, 3)
                .texOffs(32, 18).addBox(-1f, -7f, 6f, 2, 3, 3),
                PartPose.offsetAndRotation(0f, 8f, 6f, 0f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -5f, -8f, 10, 9, 9)
                .texOffs(0, 18).addBox(-5.5f, -6f, -7f, 3, 2, 6)
                .texOffs(0, 18).addBox(2.5f, -6f, -7f, 3, 2, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition snout = head.addOrReplaceChild("snout", CubeListBuilder.create()
                .texOffs(74, 15).addBox(-3.5f, -2f, -10f, 7, 5, 10)
                .texOffs(42, 18).addBox(-3f, -3f, -9f, 2, 1, 2)
                .texOffs(42, 18).addBox(1f, -3f, -9f, 2, 1, 2)
                .texOffs(50, 18).addBox(-3.5f, 3f, -9f, 1, 2, 1)
                .texOffs(50, 18).addBox(2.5f, 3f, -9f, 1, 2, 1)
                .texOffs(50, 18).addBox(-3.5f, 3f, -6.5f, 1, 2, 1)
                .texOffs(50, 18).addBox(2.5f, 3f, -6.5f, 1, 2, 1)
                .texOffs(50, 18).addBox(-3.5f, 3f, -4f, 1, 2, 1)
                .texOffs(50, 18).addBox(2.5f, 3f, -4f, 1, 2, 1)
                .texOffs(50, 18).addBox(-3.5f, 3f, -1.5f, 1, 2, 1)
                .texOffs(50, 18).addBox(2.5f, 3f, -1.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2f, -8f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-3f, 0f, -12f, 6, 3, 12)
                .texOffs(50, 18).addBox(-3f, -2f, -11f, 1, 2, 1)
                .texOffs(50, 18).addBox(2f, -2f, -11f, 1, 2, 1)
                .texOffs(50, 18).addBox(-3f, -2f, -8.5f, 1, 2, 1)
                .texOffs(50, 18).addBox(2f, -2f, -8.5f, 1, 2, 1)
                .texOffs(50, 18).addBox(-3f, -2f, -6f, 1, 2, 1)
                .texOffs(50, 18).addBox(2f, -2f, -6f, 1, 2, 1)
                .texOffs(50, 18).addBox(-3f, -2f, -3.5f, 1, 2, 1)
                .texOffs(50, 18).addBox(2f, -2f, -3.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, -6f, 0f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(108, 15).addBox(-1f, -1f, 0f, 2, 2, 8),
                PartPose.offsetAndRotation(-4f, -4f, -1f, 0.6f, -0.25f, 0f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(18, 18).addBox(-0.5f, -0.5f, 0f, 1, 1, 6),
                PartPose.offsetAndRotation(0f, 0f, 8f, 0.35f, 0f, 0f));
        PartDefinition frillR = head.addOrReplaceChild("frill_r", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1f, -4f, 0f, 1, 7, 7),
                PartPose.offsetAndRotation(-5f, 0f, -1f, 0f, -0.5f, 0f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(108, 15).addBox(-1f, -1f, 0f, 2, 2, 8),
                PartPose.offsetAndRotation(4f, -4f, -1f, 0.6f, 0.25f, 0f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(18, 18).addBox(-0.5f, -0.5f, 0f, 1, 1, 6),
                PartPose.offsetAndRotation(0f, 0f, 8f, 0.35f, 0f, 0f));
        PartDefinition frillL = head.addOrReplaceChild("frill_l", CubeListBuilder.create()
                .texOffs(110, 0).addBox(0f, -4f, 0f, 1, 7, 7),
                PartPose.offsetAndRotation(5f, 0f, -1f, 0f, 0.5f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "neck" -> root.getChild("neck");
            case "head" -> root.getChild("neck").getChild("head");
            case "snout" -> root.getChild("neck").getChild("head").getChild("snout");
            case "jaw" -> root.getChild("neck").getChild("head").getChild("jaw");
            case "horn_r" -> root.getChild("neck").getChild("head").getChild("horn_r");
            case "horn_r2" -> root.getChild("neck").getChild("head").getChild("horn_r").getChild("horn_r2");
            case "frill_r" -> root.getChild("neck").getChild("head").getChild("frill_r");
            case "horn_l" -> root.getChild("neck").getChild("head").getChild("horn_l");
            case "horn_l2" -> root.getChild("neck").getChild("head").getChild("horn_l").getChild("horn_l2");
            case "frill_l" -> root.getChild("neck").getChild("head").getChild("frill_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
