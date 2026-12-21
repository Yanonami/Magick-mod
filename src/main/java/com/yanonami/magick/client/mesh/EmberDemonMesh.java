package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ember_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class EmberDemonMesh
{
    private EmberDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10f, -20f, -6f, 20, 20, 13)
                .texOffs(0, 54).addBox(-11f, -2f, -7f, 22, 4, 15),
                PartPose.offsetAndRotation(0f, 4f, 2f, 0f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(160, 48).addBox(-4.5f, 0f, -4.5f, 9, 11, 9),
                PartPose.offsetAndRotation(-7f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(222, 25).addBox(-4f, 0f, -4f, 8, 8, 8)
                .texOffs(0, 73).addBox(-5f, 7f, -8f, 10, 2, 12),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(196, 48).addBox(-4.5f, 0f, -4.5f, 9, 11, 9),
                PartPose.offsetAndRotation(7f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(116, 32).addBox(-4f, 0f, -4f, 8, 8, 8)
                .texOffs(194, 83).addBox(-5f, 7f, -8f, 10, 2, 12),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0f));
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-14f, -13f, -9f, 28, 14, 18)
                .texOffs(194, 68).addBox(-9f, -16f, -6f, 18, 3, 12)
                .texOffs(238, 0).addBox(-4f, -10f, -9.6f, 8, 8, 1),
                PartPose.offsetAndRotation(0f, -20f, 0f, 0.18f, 0f, 0f));
        PartDefinition core = chest.addOrReplaceChild("core", CubeListBuilder.create()
                .texOffs(238, 9).addBox(-2f, -2f, -0.6f, 4, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, -9.8f, 0f, 0f, 0f));
        PartDefinition head = chest.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(66, 32).addBox(-7f, -11f, -8f, 14, 11, 11)
                .texOffs(162, 84).addBox(-4f, -6f, -14f, 8, 6, 6)
                .texOffs(0, 87).addBox(-4.5f, -1f, -14f, 9, 1, 10),
                PartPose.offsetAndRotation(0f, -13f, -10f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(72, 86).addBox(-4.5f, 0f, -10f, 9, 3, 10),
                PartPose.offsetAndRotation(0f, 0f, -4f, 0f, 0f, 0f));
        PartDefinition rightHorn = head.addOrReplaceChild("right_horn", CubeListBuilder.create()
                .texOffs(232, 54).addBox(-6f, -2f, -3f, 6, 6, 6)
                .texOffs(44, 33).addBox(-9f, -3f, 1f, 5, 7, 6)
                .texOffs(230, 14).addBox(-9f, 4f, 3f, 5, 6, 5)
                .texOffs(38, 87).addBox(-8.5f, 8f, -3f, 4, 4, 6)
                .texOffs(44, 46).addBox(-8f, 9f, -6f, 3, 3, 3),
                PartPose.offsetAndRotation(-6f, -9f, -3f, 0f, 0f, 0f));
        PartDefinition leftHorn = head.addOrReplaceChild("left_horn", CubeListBuilder.create()
                .texOffs(110, 86).addBox(0f, -2f, -3f, 6, 6, 6)
                .texOffs(232, 41).addBox(4f, -3f, 1f, 5, 7, 6)
                .texOffs(134, 86).addBox(4f, 4f, 3f, 5, 6, 5)
                .texOffs(154, 96).addBox(4.5f, 8f, -3f, 4, 4, 6)
                .texOffs(238, 83).addBox(5f, 9f, -6f, 3, 3, 3),
                PartPose.offsetAndRotation(6f, -9f, -3f, 0f, 0f, 0f));
        PartDefinition rightArm = chest.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 33).addBox(-5f, -5f, -6f, 10, 8, 12)
                .texOffs(158, 0).addBox(-4.5f, 0f, -4.5f, 9, 16, 9),
                PartPose.offsetAndRotation(-18f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(158, 25).addBox(-4f, 0f, -4f, 8, 15, 8)
                .texOffs(74, 54).addBox(-5f, 6f, -5f, 10, 4, 10)
                .texOffs(74, 68).addBox(-5.5f, 14f, -6.5f, 11, 7, 11),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.2f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(230, 0).addBox(-1f, 0f, -1f, 2, 12, 2),
                PartPose.offsetAndRotation(-4.5f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = chest.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(116, 48).addBox(-5f, -5f, -6f, 10, 8, 12)
                .texOffs(194, 0).addBox(-4.5f, 0f, -4.5f, 9, 16, 9),
                PartPose.offsetAndRotation(18f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(190, 25).addBox(-4f, 0f, -4f, 8, 15, 8)
                .texOffs(74, 54).addBox(-5f, 6f, -5f, 10, 4, 10)
                .texOffs(118, 68).addBox(-5.5f, 14f, -6.5f, 11, 7, 11),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.2f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(230, 0).addBox(-1f, 0f, -1f, 2, 12, 2),
                PartPose.offsetAndRotation(4.5f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(162, 68).addBox(-3f, -3f, 0f, 6, 6, 10),
                PartPose.offsetAndRotation(0f, -3f, 7f, -0.6f, 0f, 0f));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(44, 73).addBox(-2f, -2f, 0f, 4, 4, 10),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0.5f, 0f, 0f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(174, 96).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 9f, 0.4f, 0f, 0f));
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
            case "left_leg" -> root.getChild("body").getChild("left_leg");
            case "left_shin" -> root.getChild("body").getChild("left_leg").getChild("left_shin");
            case "chest" -> root.getChild("body").getChild("chest");
            case "core" -> root.getChild("body").getChild("chest").getChild("core");
            case "head" -> root.getChild("body").getChild("chest").getChild("head");
            case "jaw" -> root.getChild("body").getChild("chest").getChild("head").getChild("jaw");
            case "right_horn" -> root.getChild("body").getChild("chest").getChild("head").getChild("right_horn");
            case "left_horn" -> root.getChild("body").getChild("chest").getChild("head").getChild("left_horn");
            case "right_arm" -> root.getChild("body").getChild("chest").getChild("right_arm");
            case "right_forearm" -> root.getChild("body").getChild("chest").getChild("right_arm").getChild("right_forearm");
            case "right_chain" -> root.getChild("body").getChild("chest").getChild("right_arm").getChild("right_forearm").getChild("right_chain");
            case "left_arm" -> root.getChild("body").getChild("chest").getChild("left_arm");
            case "left_forearm" -> root.getChild("body").getChild("chest").getChild("left_arm").getChild("left_forearm");
            case "left_chain" -> root.getChild("body").getChild("chest").getChild("left_arm").getChild("left_forearm").getChild("left_chain");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail2" -> root.getChild("body").getChild("tail").getChild("tail2");
            case "tail3" -> root.getChild("body").getChild("tail").getChild("tail2").getChild("tail3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
