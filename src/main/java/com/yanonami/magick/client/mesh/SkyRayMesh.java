package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (sky_ray): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class SkyRayMesh
{
    private SkyRayMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -1.5f, -6f, 8, 3, 12)
                .texOffs(96, 0).addBox(-3f, -2.125f, -4f, 6, 1, 8)
                .texOffs(76, 10).addBox(-0.5f, -2.625f, -3f, 1, 1, 7)
                .texOffs(14, 15).addBox(-3f, -1f, -7.5f, 6, 2, 2)
                .texOffs(64, 12).addBox(-3.75f, -1f, -10f, 2, 2, 3)
                .texOffs(124, 0).addBox(-3.25f, -0.25f, -10.625f, 1, 1, 1)
                .texOffs(124, 2).addBox(-4.25f, -1.25f, -6.5f, 1, 1, 1)
                .texOffs(64, 12).addBox(1.75f, -1f, -10f, 2, 2, 3)
                .texOffs(124, 0).addBox(2.25f, -0.25f, -10.625f, 1, 1, 1)
                .texOffs(124, 4).addBox(3.25f, -1.25f, -6.5f, 1, 1, 1)
                .texOffs(72, 18).addBox(-2.75f, 1f, -3.25f, 1, 1, 2)
                .texOffs(78, 18).addBox(-1.25f, 1f, -3.25f, 1, 1, 2)
                .texOffs(84, 18).addBox(0.25f, 1f, -3.25f, 1, 1, 2)
                .texOffs(90, 18).addBox(1.75f, 1f, -3.25f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-8f, -1f, -5f, 8, 2, 10)
                .texOffs(96, 18).addBox(-8f, -0.5f, 5f, 8, 1, 1)
                .texOffs(0, 15).addBox(-6f, 0.75f, -3f, 4, 2, 3),
                PartPose.offsetAndRotation(-4f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition wingTipR = wingR.addOrReplaceChild("wing_tip_r", CubeListBuilder.create()
                .texOffs(40, 12).addBox(-6f, -0.5f, -3f, 6, 1, 6)
                .texOffs(30, 15).addBox(-7f, -0.5f, -1.5f, 1, 1, 3)
                .texOffs(14, 19).addBox(-6f, -0.5f, 3f, 6, 1, 1),
                PartPose.offsetAndRotation(-8f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(40, 0).addBox(0f, -1f, -5f, 8, 2, 10)
                .texOffs(96, 18).addBox(0f, -0.5f, 5f, 8, 1, 1)
                .texOffs(0, 15).addBox(2f, 0.75f, -3f, 4, 2, 3),
                PartPose.offsetAndRotation(4f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition wingTipL = wingL.addOrReplaceChild("wing_tip_l", CubeListBuilder.create()
                .texOffs(40, 12).addBox(0f, -0.5f, -3f, 6, 1, 6)
                .texOffs(30, 15).addBox(6f, -0.5f, -1.5f, 1, 1, 3)
                .texOffs(14, 19).addBox(0f, -0.5f, 3f, 6, 1, 1),
                PartPose.offsetAndRotation(8f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1f, -1f, 0f, 2, 2, 8)
                .texOffs(114, 9).addBox(-2.75f, -0.5f, 1f, 2, 1, 5)
                .texOffs(114, 9).addBox(0.75f, -0.5f, 1f, 2, 1, 5),
                PartPose.offsetAndRotation(0f, 0f, 6f, 0f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(96, 9).addBox(-0.5f, -0.5f, 0f, 1, 1, 8)
                .texOffs(114, 15).addBox(-1.5f, -0.5f, 6f, 3, 1, 3)
                .texOffs(64, 17).addBox(-1f, -1f, 8.25f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 8f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "wing_r" -> root.getChild("body").getChild("wing_r");
            case "wing_tip_r" -> root.getChild("body").getChild("wing_r").getChild("wing_tip_r");
            case "wing_l" -> root.getChild("body").getChild("wing_l");
            case "wing_tip_l" -> root.getChild("body").getChild("wing_l").getChild("wing_tip_l");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("tail").getChild("tail_tip");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
