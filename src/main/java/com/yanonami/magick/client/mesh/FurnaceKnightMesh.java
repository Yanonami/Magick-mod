package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (furnace_knight): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FurnaceKnightMesh
{
    private FurnaceKnightMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-5f, -10f, -4f, 10, 10, 8),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition hatch = body.addOrReplaceChild("hatch", CubeListBuilder.create()
                .texOffs(78, 11).addBox(-3f, -5f, -1f, 6, 5, 1),
                PartPose.offsetAndRotation(0f, -3f, -4f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-5.5f, -1.5f, -4.5f, 11, 2, 9),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, 0f));
        PartDefinition chimney = head.addOrReplaceChild("chimney", CubeListBuilder.create()
                .texOffs(102, 10).addBox(-1f, -7f, -1f, 2, 7, 2)
                .texOffs(90, 17).addBox(-1.5f, -8f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(3f, -1.5f, 2f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(62, 11).addBox(-2f, -1.5f, -2f, 4, 3, 4)
                .texOffs(114, 0).addBox(-1f, 1.5f, -1f, 2, 8, 2)
                .texOffs(78, 17).addBox(-1.5f, 9.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-6.5f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(62, 11).addBox(-2f, -1.5f, -2f, 4, 3, 4)
                .texOffs(114, 0).addBox(-1f, 1.5f, -1f, 2, 8, 2)
                .texOffs(78, 17).addBox(-1.5f, 9.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(6.5f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition fork = rightArm.addOrReplaceChild("fork", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-0.5f, -12f, -0.5f, 1, 20, 1)
                .texOffs(92, 11).addBox(-1f, 6f, -1f, 2, 2, 2)
                .texOffs(26, 18).addBox(-1f, -14f, -1f, 2, 2, 2)
                .texOffs(34, 18).addBox(-4f, -16f, -0.5f, 8, 2, 1)
                .texOffs(122, 0).addBox(-4f, -24f, -0.5f, 1, 8, 1)
                .texOffs(122, 0).addBox(-1.6700001f, -24f, -0.5f, 1, 8, 1)
                .texOffs(122, 0).addBox(0.65999985f, -24f, -0.5f, 1, 8, 1)
                .texOffs(122, 0).addBox(2.9899998f, -24f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, 11f, 0f, 1.4f, 0f, 0f));
        PartDefinition shield = leftArm.addOrReplaceChild("shield", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0f, -6f, -5f, 1, 12, 10),
                PartPose.offsetAndRotation(2.5f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(110, 10).addBox(-2f, 7f, -3f, 4, 3, 5),
                PartPose.offsetAndRotation(-2.6f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(110, 10).addBox(-2f, 7f, -3f, 4, 3, 5),
                PartPose.offsetAndRotation(2.6f, 14f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "hatch" -> root.getChild("body").getChild("hatch");
            case "head" -> root.getChild("body").getChild("head");
            case "chimney" -> root.getChild("body").getChild("head").getChild("chimney");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "fork" -> root.getChild("body").getChild("right_arm").getChild("fork");
            case "shield" -> root.getChild("body").getChild("left_arm").getChild("shield");
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
