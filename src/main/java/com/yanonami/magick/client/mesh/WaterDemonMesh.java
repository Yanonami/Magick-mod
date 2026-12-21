package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (water_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class WaterDemonMesh
{
    private WaterDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition coil = root.addOrReplaceChild("coil", CubeListBuilder.create()
                .texOffs(146, 0).addBox(-15f, -7f, -11f, 30, 7, 24)
                .texOffs(0, 36).addBox(-12f, -11f, -8f, 24, 4, 18),
                PartPose.offsetAndRotation(0f, 24f, 2f, 0f, 0f, 0f));
        PartDefinition tail = coil.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(84, 51).addBox(-4f, -3f, 0f, 8, 6, 12),
                PartPose.offsetAndRotation(13f, -4f, 10f, 0f, -0.6f, 0f));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-3f, -2.5f, 0f, 6, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 11f, 0f, -0.7f, 0f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(124, 67).addBox(-2f, -2f, 0f, 4, 4, 9)
                .texOffs(124, 50).addBox(-0.5f, -5f, 4f, 1, 10, 7),
                PartPose.offsetAndRotation(0f, 0f, 10f, 0f, -0.7f, 0f));
        PartDefinition body = coil.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, -22f, -7f, 18, 22, 14)
                .texOffs(146, 31).addBox(-1f, -26f, 4f, 2, 22, 7),
                PartPose.offsetAndRotation(0f, -10f, -2f, 0f, 0f, 0f));
        PartDefinition rightGill = body.addOrReplaceChild("right_gill", CubeListBuilder.create()
                .texOffs(66, 58).addBox(-1f, 0f, -3f, 1, 8, 6),
                PartPose.offsetAndRotation(-9f, -18f, -2f, 0f, 0f, 0f));
        PartDefinition leftGill = body.addOrReplaceChild("left_gill", CubeListBuilder.create()
                .texOffs(66, 58).addBox(0f, 0f, -3f, 1, 8, 6),
                PartPose.offsetAndRotation(9f, -18f, -2f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-11f, -14f, -17f, 22, 13, 19)
                .texOffs(164, 57).addBox(-11f, -1f, -17f, 22, 1, 19)
                .texOffs(246, 57).addBox(-9.5f, -1f, -16.5f, 1, 4, 1)
                .texOffs(140, 56).addBox(-7.2f, -1f, -15.5f, 1, 5, 1)
                .texOffs(252, 53).addBox(-4.9f, -1f, -16.5f, 1, 6, 1)
                .texOffs(246, 57).addBox(-2.6000004f, -1f, -15.5f, 1, 4, 1)
                .texOffs(140, 56).addBox(-0.3000002f, -1f, -16.5f, 1, 5, 1)
                .texOffs(252, 53).addBox(2f, -1f, -15.5f, 1, 6, 1)
                .texOffs(246, 57).addBox(4.299999f, -1f, -16.5f, 1, 4, 1)
                .texOffs(140, 56).addBox(6.6000004f, -1f, -15.5f, 1, 5, 1)
                .texOffs(252, 53).addBox(8.9f, -1f, -16.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -21f, -2f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(164, 31).addBox(-11.5f, 0f, -20f, 23, 5, 21)
                .texOffs(140, 56).addBox(-10.5f, -5f, -19.5f, 1, 5, 1)
                .texOffs(252, 53).addBox(-8.2f, -6f, -18.5f, 1, 6, 1)
                .texOffs(140, 48).addBox(-5.9f, -7f, -19.5f, 1, 7, 1)
                .texOffs(140, 56).addBox(-3.6000004f, -5f, -18.5f, 1, 5, 1)
                .texOffs(252, 53).addBox(-1.3000002f, -6f, -19.5f, 1, 6, 1)
                .texOffs(140, 48).addBox(1f, -7f, -18.5f, 1, 7, 1)
                .texOffs(140, 56).addBox(3.2999992f, -5f, -19.5f, 1, 5, 1)
                .texOffs(252, 53).addBox(5.6000004f, -6f, -18.5f, 1, 6, 1)
                .texOffs(140, 48).addBox(7.8999996f, -7f, -19.5f, 1, 7, 1)
                .texOffs(140, 56).addBox(10.199999f, -5f, -18.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -1f, 1f, 0f, 0f, 0f));
        PartDefinition lure = head.addOrReplaceChild("lure", CubeListBuilder.create()
                .texOffs(252, 31).addBox(-0.5f, -11f, -0.5f, 1, 11, 1),
                PartPose.offsetAndRotation(0f, -14f, -12f, -0.4f, 0f, 0f));
        PartDefinition lure2 = lure.addOrReplaceChild("lure2", CubeListBuilder.create()
                .texOffs(252, 43).addBox(-0.5f, -9f, -0.5f, 1, 9, 1),
                PartPose.offsetAndRotation(0f, -11f, 0f, -1.2f, 0f, 0f));
        PartDefinition bulb = lure2.addOrReplaceChild("bulb", CubeListBuilder.create()
                .texOffs(58, 73).addBox(-2f, -2f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(84, 32).addBox(-2.5f, -2f, -2.5f, 5, 14, 5)
                .texOffs(124, 32).addBox(-3f, 0f, 1f, 1, 12, 6),
                PartPose.offsetAndRotation(-11f, -19f, -1f, 0f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(34, 58).addBox(-2f, 0f, -2f, 4, 11, 4)
                .texOffs(34, 73).addBox(-3f, 4f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 12f, 0f, -0.5f, 0f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(80, 69).addBox(-4.5f, 0f, -5f, 9, 2, 9)
                .texOffs(144, 60).addBox(-4f, 1f, -7f, 1, 1, 4)
                .texOffs(144, 60).addBox(-1.5f, 1f, -7f, 1, 1, 4)
                .texOffs(144, 60).addBox(1f, 1f, -7f, 1, 1, 4)
                .texOffs(144, 60).addBox(3.5f, 1f, -7f, 1, 1, 4),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0.5f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(138, 32).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-3.5f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(104, 32).addBox(-2.5f, -2f, -2.5f, 5, 14, 5)
                .texOffs(124, 32).addBox(2f, 0f, 1f, 1, 12, 6),
                PartPose.offsetAndRotation(11f, -19f, -1f, 0f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(50, 58).addBox(-2f, 0f, -2f, 4, 11, 4)
                .texOffs(34, 73).addBox(-3f, 4f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 12f, 0f, -0.5f, 0f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(80, 69).addBox(-4.5f, 0f, -5f, 9, 2, 9)
                .texOffs(144, 60).addBox(-4f, 1f, -7f, 1, 1, 4)
                .texOffs(144, 60).addBox(-1.5f, 1f, -7f, 1, 1, 4)
                .texOffs(144, 60).addBox(1f, 1f, -7f, 1, 1, 4)
                .texOffs(144, 60).addBox(3.5f, 1f, -7f, 1, 1, 4),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0.5f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(138, 32).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(3.5f, 6f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "coil" -> root.getChild("coil");
            case "tail" -> root.getChild("coil").getChild("tail");
            case "tail2" -> root.getChild("coil").getChild("tail").getChild("tail2");
            case "tail3" -> root.getChild("coil").getChild("tail").getChild("tail2").getChild("tail3");
            case "body" -> root.getChild("coil").getChild("body");
            case "right_gill" -> root.getChild("coil").getChild("body").getChild("right_gill");
            case "left_gill" -> root.getChild("coil").getChild("body").getChild("left_gill");
            case "head" -> root.getChild("coil").getChild("body").getChild("head");
            case "jaw" -> root.getChild("coil").getChild("body").getChild("head").getChild("jaw");
            case "lure" -> root.getChild("coil").getChild("body").getChild("head").getChild("lure");
            case "lure2" -> root.getChild("coil").getChild("body").getChild("head").getChild("lure").getChild("lure2");
            case "bulb" -> root.getChild("coil").getChild("body").getChild("head").getChild("lure").getChild("lure2").getChild("bulb");
            case "right_arm" -> root.getChild("coil").getChild("body").getChild("right_arm");
            case "right_forearm" -> root.getChild("coil").getChild("body").getChild("right_arm").getChild("right_forearm");
            case "right_hand" -> root.getChild("coil").getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_hand");
            case "right_chain" -> root.getChild("coil").getChild("body").getChild("right_arm").getChild("right_forearm").getChild("right_chain");
            case "left_arm" -> root.getChild("coil").getChild("body").getChild("left_arm");
            case "left_forearm" -> root.getChild("coil").getChild("body").getChild("left_arm").getChild("left_forearm");
            case "left_hand" -> root.getChild("coil").getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_hand");
            case "left_chain" -> root.getChild("coil").getChild("body").getChild("left_arm").getChild("left_forearm").getChild("left_chain");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
