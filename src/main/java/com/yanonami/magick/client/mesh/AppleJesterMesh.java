package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (apple_jester): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class AppleJesterMesh
{
    private AppleJesterMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(8, 16).addBox(-1f, 0f, -1f, 2, 4, 2)
                .texOffs(24, 17).addBox(-1.5f, 4f, -2.5f, 3, 1, 4)
                .texOffs(60, 3).addBox(-0.5f, 3f, -3.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.5f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(16, 16).addBox(-1f, 0f, -1f, 2, 4, 2)
                .texOffs(38, 17).addBox(-1.5f, 4f, -2.5f, 3, 1, 4)
                .texOffs(60, 3).addBox(-0.5f, 3f, -3.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1.5f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3f, -6f, -2f, 6, 6, 4)
                .texOffs(32, 10).addBox(-4f, -7f, -3f, 8, 1, 6),
                PartPose.offsetAndRotation(0f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8)
                .texOffs(60, 0).addBox(-0.5f, -10f, -0.5f, 1, 2, 1)
                .texOffs(52, 7).addBox(0.5f, -10f, -1f, 3, 1, 2),
                PartPose.offsetAndRotation(0f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition hatRight = head.addOrReplaceChild("hat_right", CubeListBuilder.create()
                .texOffs(8, 22).addBox(-5f, -2f, -1f, 5, 2, 2),
                PartPose.offsetAndRotation(-2.5f, -8f, 0f, 0f, 0f, 0.6f));
        PartDefinition bellRight = hatRight.addOrReplaceChild("bell_right", CubeListBuilder.create()
                .texOffs(52, 17).addBox(-1f, 0f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-5f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition hatLeft = head.addOrReplaceChild("hat_left", CubeListBuilder.create()
                .texOffs(22, 22).addBox(0f, -2f, -1f, 5, 2, 2),
                PartPose.offsetAndRotation(2.5f, -8f, 0f, 0f, 0f, -0.6f));
        PartDefinition bellLeft = hatLeft.addOrReplaceChild("bell_left", CubeListBuilder.create()
                .texOffs(52, 17).addBox(-1f, 0f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(5f, -1f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1f, 0f, -1f, 2, 5, 2)
                .texOffs(36, 22).addBox(-1f, 5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(-4f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-1f, 0f, -1f, 2, 5, 2)
                .texOffs(36, 22).addBox(-1f, 5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(4f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition juggle0 = root.addOrReplaceChild("juggle0", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 10f, -4f, 0f, 0f, 0f));
        PartDefinition juggle1 = root.addOrReplaceChild("juggle1", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 10f, -4f, 0f, 0f, 0f));
        PartDefinition juggle2 = root.addOrReplaceChild("juggle2", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 10f, -4f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "hat_right" -> root.getChild("body").getChild("head").getChild("hat_right");
            case "bell_right" -> root.getChild("body").getChild("head").getChild("hat_right").getChild("bell_right");
            case "hat_left" -> root.getChild("body").getChild("head").getChild("hat_left");
            case "bell_left" -> root.getChild("body").getChild("head").getChild("hat_left").getChild("bell_left");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "juggle0" -> root.getChild("juggle0");
            case "juggle1" -> root.getChild("juggle1");
            case "juggle2" -> root.getChild("juggle2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
