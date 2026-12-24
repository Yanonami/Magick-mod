package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (abyss_angler): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class AbyssAnglerMesh
{
    private AbyssAnglerMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -5f, -5f, 10, 9, 10)
                .texOffs(86, 0).addBox(-4f, -6.75f, -4f, 8, 2, 8)
                .texOffs(50, 0).addBox(-5.5f, -3f, -3.5f, 11, 5, 7)
                .texOffs(50, 12).addBox(-4f, 3.5f, -4f, 8, 1, 8)
                .texOffs(120, 10).addBox(-6f, -2.25f, 0.25f, 1, 1, 3)
                .texOffs(120, 14).addBox(-6f, -1.05f, 0.25f, 1, 1, 3)
                .texOffs(68, 21).addBox(-6f, 0.1500001f, 0.25f, 1, 1, 3)
                .texOffs(68, 25).addBox(5f, -2.25f, 0.25f, 1, 1, 3)
                .texOffs(76, 25).addBox(5f, -1.05f, 0.25f, 1, 1, 3)
                .texOffs(84, 25).addBox(5f, 0.1500001f, 0.25f, 1, 1, 3)
                .texOffs(118, 0).addBox(-5f, -4.25f, -5.75f, 3, 3, 2)
                .texOffs(118, 5).addBox(2f, -4.25f, -5.75f, 3, 3, 2)
                .texOffs(82, 12).addBox(-4.375f, 0.75f, -5.625f, 1, 3, 1)
                .texOffs(82, 16).addBox(-2.975f, 0.75f, -5.625f, 1, 2, 1)
                .texOffs(82, 12).addBox(-1.575f, 0.75f, -5.625f, 1, 3, 1)
                .texOffs(82, 16).addBox(-0.17500019f, 0.75f, -5.625f, 1, 2, 1)
                .texOffs(82, 12).addBox(1.2249999f, 0.75f, -5.625f, 1, 3, 1)
                .texOffs(82, 16).addBox(2.625f, 0.75f, -5.625f, 1, 2, 1)
                .texOffs(82, 12).addBox(4.0249996f, 0.75f, -5.625f, 1, 3, 1)
                .texOffs(124, 18).addBox(-0.5f, -8.75f, -0.75f, 1, 3, 1)
                .texOffs(124, 22).addBox(-0.5f, -8f, 0.85f, 1, 2, 1)
                .texOffs(124, 22).addBox(-0.5f, -7.75f, 2.45f, 1, 2, 1)
                .texOffs(42, 19).addBox(-0.5f, -7f, 4.05f, 1, 1, 1)
                .texOffs(106, 25).addBox(2.75f, -5.5f, 1.75f, 2, 1, 2)
                .texOffs(106, 25).addBox(-4.75f, -2f, 3.25f, 2, 1, 2)
                .texOffs(46, 19).addBox(-2f, -7f, 2.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition jaw = body.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(86, 10).addBox(-5.5f, -0.25f, -3f, 11, 3, 6)
                .texOffs(82, 19).addBox(-5f, 2f, -2.5f, 10, 1, 5)
                .texOffs(42, 21).addBox(-4.5f, -0.5f, -2.5f, 9, 1, 4)
                .texOffs(82, 12).addBox(-4.875f, -2.625f, -3.125f, 1, 3, 1)
                .texOffs(82, 16).addBox(-3.075f, -1.75f, -3.125f, 1, 2, 1)
                .texOffs(82, 12).addBox(-1.2750001f, -2.625f, -3.125f, 1, 3, 1)
                .texOffs(82, 16).addBox(0.5249996f, -1.75f, -3.125f, 1, 2, 1)
                .texOffs(82, 12).addBox(2.3249998f, -2.625f, -3.125f, 1, 3, 1)
                .texOffs(82, 16).addBox(4.125f, -1.75f, -3.125f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 2f, -4f, 0f, 0f, 0f));
        PartDefinition lure = body.addOrReplaceChild("lure", CubeListBuilder.create()
                .texOffs(114, 25).addBox(-0.5f, -2f, -0.5f, 1, 2, 1)
                .texOffs(118, 25).addBox(-0.5f, -4f, -0.5f, 1, 2, 1)
                .texOffs(122, 25).addBox(-0.5f, -6f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -6.5f, -2f, 0f, 0f, 0f));
        PartDefinition lureTip = lure.addOrReplaceChild("lure_tip", CubeListBuilder.create()
                .texOffs(40, 14).addBox(-0.5f, -0.5f, -4f, 1, 1, 4)
                .texOffs(12, 26).addBox(-0.5f, -0.6f, -4.6f, 1, 2, 1)
                .texOffs(112, 19).addBox(-1.5f, 0.5f, -6.5f, 3, 3, 3)
                .texOffs(92, 25).addBox(-1f, 1f, -6f, 2, 2, 2, new CubeDeformation(0.6f))
                .texOffs(16, 26).addBox(-0.5f, 3.25f, -5.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition finR = body.addOrReplaceChild("fin_r", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-2f, 0f, -2f, 2, 5, 4)
                .texOffs(12, 19).addBox(-3.75f, 4f, -3f, 3, 1, 6)
                .texOffs(42, 19).addBox(-3.875f, 4.125f, -2.5f, 1, 1, 1)
                .texOffs(42, 19).addBox(-3.875f, 4.125f, -0.5f, 1, 1, 1)
                .texOffs(42, 19).addBox(-3.875f, 4.125f, 1.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-5f, 3f, 0f, 0f, 0f, 0f));
        PartDefinition finL = body.addOrReplaceChild("fin_l", CubeListBuilder.create()
                .texOffs(0, 19).addBox(0f, 0f, -2f, 2, 5, 4)
                .texOffs(12, 19).addBox(0.75f, 4f, -3f, 3, 1, 6)
                .texOffs(42, 19).addBox(2.875f, 4.125f, -2.5f, 1, 1, 1)
                .texOffs(42, 19).addBox(2.875f, 4.125f, -0.5f, 1, 1, 1)
                .texOffs(42, 19).addBox(2.875f, 4.125f, 1.5f, 1, 1, 1),
                PartPose.offsetAndRotation(5f, 3f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(30, 19).addBox(-1.5f, -2f, 0f, 3, 4, 3)
                .texOffs(40, 0).addBox(-0.5f, -5f, 2.5f, 1, 10, 4)
                .texOffs(76, 21).addBox(-0.5f, -5.5f, 5.25f, 1, 2, 2)
                .texOffs(100, 25).addBox(-0.5f, 3.5f, 5.25f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, -1f, 5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "jaw" -> root.getChild("body").getChild("jaw");
            case "lure" -> root.getChild("body").getChild("lure");
            case "lure_tip" -> root.getChild("body").getChild("lure").getChild("lure_tip");
            case "fin_r" -> root.getChild("body").getChild("fin_r");
            case "fin_l" -> root.getChild("body").getChild("fin_l");
            case "tail" -> root.getChild("body").getChild("tail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
