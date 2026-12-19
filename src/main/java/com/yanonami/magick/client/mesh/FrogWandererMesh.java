package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (frog_wanderer): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FrogWandererMesh
{
    private FrogWandererMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 14).addBox(-4f, -7f, -3f, 8, 7, 6),
                PartPose.offsetAndRotation(0f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition cloak = body.addOrReplaceChild("cloak", CubeListBuilder.create()
                .texOffs(28, 25).addBox(-5f, 0f, 3f, 10, 9, 1)
                .texOffs(34, 0).addBox(-5f, 0f, -3f, 1, 8, 6)
                .texOffs(34, 0).addBox(4f, 0f, -3f, 1, 8, 6),
                PartPose.offsetAndRotation(0f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(28, 14).addBox(-4.5f, -4f, -4.5f, 9, 4, 7)
                .texOffs(0, 0).addBox(-5f, -7f, -3.5f, 10, 7, 7, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition rightEye = head.addOrReplaceChild("right_eye", CubeListBuilder.create()
                .texOffs(50, 25).addBox(-1.5f, -2f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-2.5f, -4f, -2.5f, 0f, 0f, 0f));
        PartDefinition leftEye = head.addOrReplaceChild("left_eye", CubeListBuilder.create()
                .texOffs(50, 25).addBox(-1.5f, -2f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(2.5f, -4f, -2.5f, 0f, 0f, 0f));
        PartDefinition throat = head.addOrReplaceChild("throat", CubeListBuilder.create()
                .texOffs(50, 31).addBox(-2.5f, -0.5f, -0.5f, 5, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, -3.5f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -1f, -1.5f, 3, 8, 3),
                PartPose.offsetAndRotation(-5.5f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -1f, -1.5f, 3, 8, 3),
                PartPose.offsetAndRotation(5.5f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition handSword = rightArm.addOrReplaceChild("hand_sword", CubeListBuilder.create()
                .texOffs(60, 11).addBox(-0.5f, -1f, -0.5f, 1, 3, 1)
                .texOffs(52, 11).addBox(-1f, -2f, -1f, 2, 1, 2)
                .texOffs(48, 0).addBox(-0.5f, -13f, -0.5f, 1, 11, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, 1.5f, 0f, 0f));
        PartDefinition backSword = body.addOrReplaceChild("back_sword", CubeListBuilder.create()
                .texOffs(60, 11).addBox(-0.5f, -9f, -0.5f, 1, 3, 1)
                .texOffs(52, 11).addBox(-1f, -6f, -1f, 2, 1, 2)
                .texOffs(48, 0).addBox(-0.5f, -5f, -0.5f, 1, 11, 1),
                PartPose.offsetAndRotation(0f, -3f, 3.8f, 0f, 0f, 0.75f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-1.5f, 0f, -2.5f, 3, 4, 5)
                .texOffs(16, 35).addBox(-2f, 4f, -4.5f, 4, 2, 5),
                PartPose.offsetAndRotation(-2.5f, 18f, 0.5f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-1.5f, 0f, -2.5f, 3, 4, 5)
                .texOffs(16, 35).addBox(-2f, 4f, -4.5f, 4, 2, 5),
                PartPose.offsetAndRotation(2.5f, 18f, 0.5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "cloak" -> root.getChild("body").getChild("cloak");
            case "head" -> root.getChild("body").getChild("head");
            case "right_eye" -> root.getChild("body").getChild("head").getChild("right_eye");
            case "left_eye" -> root.getChild("body").getChild("head").getChild("left_eye");
            case "throat" -> root.getChild("body").getChild("head").getChild("throat");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "hand_sword" -> root.getChild("body").getChild("right_arm").getChild("hand_sword");
            case "back_sword" -> root.getChild("body").getChild("back_sword");
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
