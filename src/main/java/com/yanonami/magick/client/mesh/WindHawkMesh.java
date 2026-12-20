package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (wind_hawk): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class WindHawkMesh
{
    private WindHawkMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -3f, -5f, 6, 5, 10),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(100, 8).addBox(-2f, -3f, -4f, 4, 4, 4)
                .texOffs(92, 14).addBox(-1f, -1f, -6f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -2f, -5f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-3f, 0f, 0f, 6, 1, 7),
                PartPose.offsetAndRotation(0f, -1f, 5f, 0f, 0f, 0f));
        PartDefinition rightWing = body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-9f, 0f, -3f, 9, 1, 8),
                PartPose.offsetAndRotation(-3f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition rightWingTip = rightWing.addOrReplaceChild("right_wing_tip", CubeListBuilder.create()
                .texOffs(32, 9).addBox(-9f, 0f, -2f, 9, 1, 6),
                PartPose.offsetAndRotation(-9f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(116, 8).addBox(-1f, 0f, -1f, 2, 3, 2)
                .texOffs(116, 13).addBox(-1f, 3f, -2f, 2, 1, 3),
                PartPose.offsetAndRotation(-1.5f, 2f, 1f, 0f, 0f, 0f));
        PartDefinition leftWing = body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(66, 0).addBox(0f, 0f, -3f, 9, 1, 8),
                PartPose.offsetAndRotation(3f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition leftWingTip = leftWing.addOrReplaceChild("left_wing_tip", CubeListBuilder.create()
                .texOffs(62, 9).addBox(0f, 0f, -2f, 9, 1, 6),
                PartPose.offsetAndRotation(9f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(92, 9).addBox(-1f, 0f, -1f, 2, 3, 2)
                .texOffs(116, 13).addBox(-1f, 3f, -2f, 2, 1, 3),
                PartPose.offsetAndRotation(1.5f, 2f, 1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "tail" -> root.getChild("body").getChild("tail");
            case "right_wing" -> root.getChild("body").getChild("right_wing");
            case "right_wing_tip" -> root.getChild("body").getChild("right_wing").getChild("right_wing_tip");
            case "right_leg" -> root.getChild("body").getChild("right_leg");
            case "left_wing" -> root.getChild("body").getChild("left_wing");
            case "left_wing_tip" -> root.getChild("body").getChild("left_wing").getChild("left_wing_tip");
            case "left_leg" -> root.getChild("body").getChild("left_leg");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
