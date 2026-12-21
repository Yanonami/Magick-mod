package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (air_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class AirDemonMesh
{
    private AirDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, -20f, -8f, 18, 20, 16)
                .texOffs(68, 30).addBox(-7f, -18f, -9f, 14, 14, 1)
                .texOffs(136, 27).addBox(-10f, -12f, -9f, 20, 3, 18),
                PartPose.offsetAndRotation(0f, 3.5f, 2f, 0.5f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(104, 30).addBox(-3f, 0f, -3f, 6, 8, 6),
                PartPose.offsetAndRotation(-5f, 0f, 2f, -0.9f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(244, 16).addBox(-1.5f, 0f, -1.5f, 3, 12, 3),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.4f, 0f, 0f));
        PartDefinition rightFoot = rightShin.addOrReplaceChild("right_foot", CubeListBuilder.create()
                .texOffs(70, 45).addBox(-2.5f, 0f, -7f, 1, 2, 7)
                .texOffs(70, 45).addBox(-0.5f, 0f, -7f, 1, 2, 7)
                .texOffs(70, 45).addBox(1.5f, 0f, -7f, 1, 2, 7)
                .texOffs(86, 45).addBox(-0.5f, 0f, 0f, 1, 2, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(212, 35).addBox(-3f, 0f, -3f, 6, 8, 6),
                PartPose.offsetAndRotation(5f, 0f, 2f, -0.9f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(244, 16).addBox(-1.5f, 0f, -1.5f, 3, 12, 3),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0.4f, 0f, 0f));
        PartDefinition leftFoot = leftShin.addOrReplaceChild("left_foot", CubeListBuilder.create()
                .texOffs(70, 45).addBox(-2.5f, 0f, -7f, 1, 2, 7)
                .texOffs(70, 45).addBox(-0.5f, 0f, -7f, 1, 2, 7)
                .texOffs(70, 45).addBox(1.5f, 0f, -7f, 1, 2, 7)
                .texOffs(86, 45).addBox(-0.5f, 0f, 0f, 1, 2, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-5f, 0f, -1f, 2, 12, 1)
                .texOffs(250, 0).addBox(-3f, 0f, -1f, 2, 14, 1)
                .texOffs(236, 0).addBox(-1f, 0f, -1f, 2, 16, 1)
                .texOffs(98, 30).addBox(1f, 0f, -1f, 2, 14, 1)
                .texOffs(6, 36).addBox(3f, 0f, -1f, 2, 12, 1),
                PartPose.offsetAndRotation(0f, -2f, 7f, 0.9f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(212, 19).addBox(-4f, -8f, -4f, 8, 8, 8),
                PartPose.offsetAndRotation(0f, -18f, -6f, -0.6f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(196, 0).addBox(-5f, -9f, -6f, 10, 9, 10)
                .texOffs(64, 36).addBox(-0.5f, -12f, 1f, 1, 4, 1)
                .texOffs(96, 45).addBox(-0.5f, -11f, 2.5f, 1, 4, 1)
                .texOffs(100, 45).addBox(-0.5f, -10f, 4f, 1, 4, 1)
                .texOffs(12, 47).addBox(-0.5f, -9f, 5.5f, 1, 4, 1)
                .texOffs(12, 36).addBox(-2.5f, -6f, -14f, 5, 3, 8)
                .texOffs(242, 45).addBox(-1.5f, -4f, -17f, 3, 2, 3),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0.4f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(38, 36).addBox(-2f, 0f, -9f, 4, 2, 9),
                PartPose.offsetAndRotation(0f, -3f, -6f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-3f, -2f, -6f, 3, 16, 14),
                PartPose.offsetAndRotation(-9f, -18f, 0f, 0.2f, 0f, -0.15f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(136, 0).addBox(-2.5f, 0f, -5f, 2, 14, 13)
                .texOffs(196, 19).addBox(-3.5f, 5f, -3f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 15f, 0f, 0.2f, 0f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(104, 44).addBox(-2f, 0f, -4f, 1, 9, 2)
                .texOffs(128, 30).addBox(-2f, 0f, -1.5999999f, 1, 12, 2)
                .texOffs(110, 44).addBox(-2f, 0f, 0.8000002f, 1, 9, 2)
                .texOffs(244, 31).addBox(-2f, 0f, 3.2000003f, 1, 12, 2)
                .texOffs(116, 44).addBox(-2f, 0f, 5.6000004f, 1, 9, 2),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(242, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-3f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(102, 0).addBox(0f, -2f, -6f, 3, 16, 14),
                PartPose.offsetAndRotation(9f, -18f, 0f, 0.2f, 0f, 0.15f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(166, 0).addBox(0f, 0f, -5f, 2, 14, 13)
                .texOffs(196, 19).addBox(0.5f, 5f, -3f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 15f, 0f, 0.2f, 0f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(122, 44).addBox(0f, 0f, -4f, 1, 9, 2)
                .texOffs(250, 31).addBox(0f, 0f, -1.5999999f, 1, 12, 2)
                .texOffs(128, 44).addBox(0f, 0f, 0.8000002f, 1, 9, 2)
                .texOffs(236, 35).addBox(0f, 0f, 3.2000003f, 1, 12, 2)
                .texOffs(64, 45).addBox(0f, 0f, 5.6000004f, 1, 9, 2),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(242, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(3f, 7f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "right_leg" -> root.getChild("body").getChild("right_leg");
            case "right_shin" -> root.getChild("body").getChild("right_leg").getChild("right_shin");
            case "right_foot" -> root.getChild("body").getChild("right_leg").getChild("right_shin").getChild("right_foot");
            case "left_leg" -> root.getChild("body").getChild("left_leg");
            case "left_shin" -> root.getChild("body").getChild("left_leg").getChild("left_shin");
            case "left_foot" -> root.getChild("body").getChild("left_leg").getChild("left_shin").getChild("left_foot");
            case "tail" -> root.getChild("body").getChild("tail");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "jaw" -> root.getChild("body").getChild("neck").getChild("head").getChild("jaw");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "right_forearm" -> root.getChild("body").getChild("right_arm").getChild("right_forearm");
            case "right_hand" -> root.getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_hand");
            case "right_chain" -> root.getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_chain");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "left_forearm" -> root.getChild("body").getChild("left_arm").getChild("left_forearm");
            case "left_hand" -> root.getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_hand");
            case "left_chain" -> root.getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_chain");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
