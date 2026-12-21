package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (nature_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class NatureDemonMesh
{
    private NatureDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, -42f, -7f, 18, 44, 14)
                .texOffs(64, 0).addBox(-11f, -6f, -9f, 22, 8, 18)
                .texOffs(156, 69).addBox(-10f, -34f, -8f, 20, 3, 16)
                .texOffs(80, 102).addBox(-6f, -24f, -7.5f, 3, 3, 1)
                .texOffs(10, 85).addBox(4f, -38f, -7.5f, 2, 2, 1)
                .texOffs(212, 88).addBox(8f, -30f, -3f, 2, 3, 3)
                .texOffs(212, 88).addBox(-11f, -14f, -2f, 2, 3, 3)
                .texOffs(244, 80).addBox(3f, -10f, -9.5f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, 22f, 2f, 0.12f, 0f, 0f));
        PartDefinition root0 = body.addOrReplaceChild("root0", CubeListBuilder.create()
                .texOffs(156, 49).addBox(-3f, -3f, -2f, 6, 6, 14)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(1.3906853f, -10f, 4.900333f, -0.4f, 0.2f, 0f));
        PartDefinition root0b = root0.addOrReplaceChild("root0b", CubeListBuilder.create()
                .texOffs(16, 58).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 12f, -0.45f, 0.2f, 0f));
        PartDefinition root0c = root0b.addOrReplaceChild("root0c", CubeListBuilder.create()
                .texOffs(168, 88).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root1 = body.addOrReplaceChild("root1", CubeListBuilder.create()
                .texOffs(116, 26).addBox(-3f, -3f, -2f, 6, 6, 17)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(5.834445f, -8f, 2.7626565f, -0.4f, 0.9853982f, 0f));
        PartDefinition root1b = root1.addOrReplaceChild("root1b", CubeListBuilder.create()
                .texOffs(48, 70).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 15f, -0.45f, -0.2f, 0f));
        PartDefinition root1c = root1b.addOrReplaceChild("root1c", CubeListBuilder.create()
                .texOffs(190, 88).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root2 = body.addOrReplaceChild("root2", CubeListBuilder.create()
                .texOffs(144, 0).addBox(-3f, -3f, -2f, 6, 6, 20)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(6.860466f, -10f, -0.99334663f, -0.4f, 1.7707963f, 0f));
        PartDefinition root2b = root2.addOrReplaceChild("root2b", CubeListBuilder.create()
                .texOffs(80, 70).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 18f, -0.45f, 0.2f, 0f));
        PartDefinition root2c = root2b.addOrReplaceChild("root2c", CubeListBuilder.create()
                .texOffs(0, 90).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root3 = body.addOrReplaceChild("root3", CubeListBuilder.create()
                .texOffs(196, 49).addBox(-3f, -3f, -2f, 6, 6, 14)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(3.8677192f, -8f, -4.167461f, -0.4f, 2.5561945f, 0f));
        PartDefinition root3b = root3.addOrReplaceChild("root3b", CubeListBuilder.create()
                .texOffs(112, 71).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 12f, -0.45f, -0.2f, 0f));
        PartDefinition root3c = root3b.addOrReplaceChild("root3c", CubeListBuilder.create()
                .texOffs(22, 90).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root4 = body.addOrReplaceChild("root4", CubeListBuilder.create()
                .texOffs(162, 26).addBox(-3f, -3f, -2f, 6, 6, 17)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(-1.3906853f, -10f, -4.900333f, -0.4f, 3.3415926f, 0f));
        PartDefinition root4b = root4.addOrReplaceChild("root4b", CubeListBuilder.create()
                .texOffs(16, 74).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 15f, -0.45f, 0.2f, 0f));
        PartDefinition root4c = root4b.addOrReplaceChild("root4c", CubeListBuilder.create()
                .texOffs(212, 95).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root5 = body.addOrReplaceChild("root5", CubeListBuilder.create()
                .texOffs(196, 0).addBox(-3f, -3f, -2f, 6, 6, 20)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(-5.834445f, -8f, -2.7626565f, -0.4f, 4.126991f, 0f));
        PartDefinition root5b = root5.addOrReplaceChild("root5b", CubeListBuilder.create()
                .texOffs(48, 86).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 18f, -0.45f, -0.2f, 0f));
        PartDefinition root5c = root5b.addOrReplaceChild("root5c", CubeListBuilder.create()
                .texOffs(234, 95).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root6 = body.addOrReplaceChild("root6", CubeListBuilder.create()
                .texOffs(64, 50).addBox(-3f, -3f, -2f, 6, 6, 14)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(-6.860466f, -10f, 0.99334663f, -0.4f, 4.912389f, 0f));
        PartDefinition root6b = root6.addOrReplaceChild("root6b", CubeListBuilder.create()
                .texOffs(80, 86).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 12f, -0.45f, 0.2f, 0f));
        PartDefinition root6c = root6b.addOrReplaceChild("root6c", CubeListBuilder.create()
                .texOffs(168, 99).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition root7 = body.addOrReplaceChild("root7", CubeListBuilder.create()
                .texOffs(208, 26).addBox(-3f, -3f, -2f, 6, 6, 17)
                .texOffs(0, 85).addBox(-2f, -4f, 2f, 2, 1, 3),
                PartPose.offsetAndRotation(-3.8677192f, -8f, 4.167461f, -0.4f, 5.6977873f, 0f));
        PartDefinition root7b = root7.addOrReplaceChild("root7b", CubeListBuilder.create()
                .texOffs(112, 87).addBox(-2.5f, -2.5f, 0f, 5, 5, 11),
                PartPose.offsetAndRotation(0f, 0f, 15f, -0.45f, -0.2f, 0f));
        PartDefinition root7c = root7b.addOrReplaceChild("root7c", CubeListBuilder.create()
                .texOffs(190, 99).addBox(-1.5f, -1.5f, 0f, 3, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, 10f, -0.5f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(64, 26).addBox(-7f, -12f, -6f, 14, 12, 12),
                PartPose.offsetAndRotation(0f, -42f, -2f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 101).addBox(-5f, 0f, -4.5f, 10, 3, 6),
                PartPose.offsetAndRotation(0f, -1f, -2f, 0f, 0f, 0f));
        PartDefinition branch0 = head.addOrReplaceChild("branch0", CubeListBuilder.create()
                .texOffs(104, 50).addBox(-1f, -12f, -1f, 2, 12, 2)
                .texOffs(88, 102).addBox(-5f, -8f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(-6f, -11f, 0f, -0.2f, 0f, -1f));
        PartDefinition branch0b = branch0.addOrReplaceChild("branch0b", CubeListBuilder.create()
                .texOffs(248, 16).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, -1.4f));
        PartDefinition moss0 = branch0.addOrReplaceChild("moss0", CubeListBuilder.create()
                .texOffs(148, 71).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-4f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition branch1 = head.addOrReplaceChild("branch1", CubeListBuilder.create()
                .texOffs(48, 58).addBox(-1f, -9f, -1f, 2, 9, 2)
                .texOffs(98, 102).addBox(-5f, -8f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(-3.6000001f, -11f, 2f, 0.10000001f, 0f, -0.6f));
        PartDefinition branch1b = branch1.addOrReplaceChild("branch1b", CubeListBuilder.create()
                .texOffs(252, 16).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, -0.84000003f));
        PartDefinition moss1 = branch1.addOrReplaceChild("moss1", CubeListBuilder.create()
                .texOffs(112, 50).addBox(-0.5f, 0f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(-4f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition branch2 = head.addOrReplaceChild("branch2", CubeListBuilder.create()
                .texOffs(228, 69).addBox(-1f, -12f, -1f, 2, 12, 2)
                .texOffs(108, 103).addBox(-5f, -8f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(-1.2f, -11f, 0f, -0.2f, 0f, -0.2f));
        PartDefinition branch2b = branch2.addOrReplaceChild("branch2b", CubeListBuilder.create()
                .texOffs(112, 59).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, -0.28f));
        PartDefinition moss2 = branch2.addOrReplaceChild("moss2", CubeListBuilder.create()
                .texOffs(252, 49).addBox(-0.5f, 0f, -0.5f, 1, 10, 1),
                PartPose.offsetAndRotation(-4f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition branch3 = head.addOrReplaceChild("branch3", CubeListBuilder.create()
                .texOffs(56, 58).addBox(-1f, -9f, -1f, 2, 9, 2)
                .texOffs(118, 103).addBox(1f, -8f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(1.2f, -11f, 2f, 0.10000001f, 0f, 0.2f));
        PartDefinition branch3b = branch3.addOrReplaceChild("branch3b", CubeListBuilder.create()
                .texOffs(252, 60).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0.28f));
        PartDefinition moss3 = branch3.addOrReplaceChild("moss3", CubeListBuilder.create()
                .texOffs(148, 71).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(4f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition branch4 = head.addOrReplaceChild("branch4", CubeListBuilder.create()
                .texOffs(236, 69).addBox(-1f, -12f, -1f, 2, 12, 2)
                .texOffs(128, 103).addBox(1f, -8f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(3.6000001f, -11f, 0f, -0.2f, 0f, 0.6f));
        PartDefinition branch4b = branch4.addOrReplaceChild("branch4b", CubeListBuilder.create()
                .texOffs(252, 69).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, 0.84000003f));
        PartDefinition moss4 = branch4.addOrReplaceChild("moss4", CubeListBuilder.create()
                .texOffs(112, 50).addBox(-0.5f, 0f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(4f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition branch5 = head.addOrReplaceChild("branch5", CubeListBuilder.create()
                .texOffs(244, 69).addBox(-1f, -9f, -1f, 2, 9, 2)
                .texOffs(88, 104).addBox(1f, -8f, -0.5f, 4, 1, 1),
                PartPose.offsetAndRotation(6f, -11f, 2f, 0.10000001f, 0f, 1f));
        PartDefinition branch5b = branch5.addOrReplaceChild("branch5b", CubeListBuilder.create()
                .texOffs(144, 71).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 1.4f));
        PartDefinition moss5 = branch5.addOrReplaceChild("moss5", CubeListBuilder.create()
                .texOffs(252, 49).addBox(-0.5f, 0f, -0.5f, 1, 10, 1),
                PartPose.offsetAndRotation(4f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(228, 83).addBox(-3f, -3f, -3f, 6, 6, 6)
                .texOffs(116, 49).addBox(-2.5f, 0f, -2.5f, 5, 17, 5)
                .texOffs(104, 64).addBox(-4f, -4f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-11f, -39f, -1f, -0.35f, 0f, -0.15f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(236, 49).addBox(-2f, 0f, -2f, 4, 16, 4)
                .texOffs(144, 100).addBox(-3f, 5f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 17f, 0f, -0.3f, 0f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(32, 102).addBox(-3f, 0f, -3f, 6, 3, 6)
                .texOffs(152, 71).addBox(-3f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(-3f, 8f, -4f, 1, 1, 2)
                .texOffs(0, 78).addBox(-1.2f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(-1.2f, 8f, -4f, 1, 1, 2)
                .texOffs(4, 78).addBox(0.5999999f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(0.5999999f, 8f, -4f, 1, 1, 2)
                .texOffs(8, 78).addBox(2.3999996f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(2.3999996f, 8f, -4f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-3f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(144, 88).addBox(-3f, -3f, -3f, 6, 6, 6)
                .texOffs(136, 49).addBox(-2.5f, 0f, -2.5f, 5, 17, 5)
                .texOffs(104, 64).addBox(2f, -4f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(11f, -39f, -1f, -0.35f, 0f, 0.15f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-2f, 0f, -2f, 4, 16, 4)
                .texOffs(144, 100).addBox(-3f, 5f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, 17f, 0f, -0.3f, 0f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(56, 102).addBox(-3f, 0f, -3f, 6, 3, 6)
                .texOffs(12, 78).addBox(-3f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(-3f, 8f, -4f, 1, 1, 2)
                .texOffs(148, 78).addBox(-1.2f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(-1.2f, 8f, -4f, 1, 1, 2)
                .texOffs(152, 78).addBox(0.5999999f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(0.5999999f, 8f, -4f, 1, 1, 2)
                .texOffs(252, 78).addBox(2.3999996f, 3f, -3f, 1, 6, 1)
                .texOffs(144, 85).addBox(2.3999996f, 8f, -4f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(248, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(3f, 7f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "root0" -> root.getChild("body").getChild("root0");
            case "root0b" -> root.getChild("body").getChild("root0").getChild("root0b");
            case "root0c" -> root.getChild("body").getChild("root0").getChild("root0b").getChild("root0c");
            case "root1" -> root.getChild("body").getChild("root1");
            case "root1b" -> root.getChild("body").getChild("root1").getChild("root1b");
            case "root1c" -> root.getChild("body").getChild("root1").getChild("root1b").getChild("root1c");
            case "root2" -> root.getChild("body").getChild("root2");
            case "root2b" -> root.getChild("body").getChild("root2").getChild("root2b");
            case "root2c" -> root.getChild("body").getChild("root2").getChild("root2b").getChild("root2c");
            case "root3" -> root.getChild("body").getChild("root3");
            case "root3b" -> root.getChild("body").getChild("root3").getChild("root3b");
            case "root3c" -> root.getChild("body").getChild("root3").getChild("root3b").getChild("root3c");
            case "root4" -> root.getChild("body").getChild("root4");
            case "root4b" -> root.getChild("body").getChild("root4").getChild("root4b");
            case "root4c" -> root.getChild("body").getChild("root4").getChild("root4b").getChild("root4c");
            case "root5" -> root.getChild("body").getChild("root5");
            case "root5b" -> root.getChild("body").getChild("root5").getChild("root5b");
            case "root5c" -> root.getChild("body").getChild("root5").getChild("root5b").getChild("root5c");
            case "root6" -> root.getChild("body").getChild("root6");
            case "root6b" -> root.getChild("body").getChild("root6").getChild("root6b");
            case "root6c" -> root.getChild("body").getChild("root6").getChild("root6b").getChild("root6c");
            case "root7" -> root.getChild("body").getChild("root7");
            case "root7b" -> root.getChild("body").getChild("root7").getChild("root7b");
            case "root7c" -> root.getChild("body").getChild("root7").getChild("root7b").getChild("root7c");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "branch0" -> root.getChild("body").getChild("head").getChild("branch0");
            case "branch0b" -> root.getChild("body").getChild("head").getChild("branch0").getChild("branch0b");
            case "moss0" -> root.getChild("body").getChild("head").getChild("branch0").getChild("moss0");
            case "branch1" -> root.getChild("body").getChild("head").getChild("branch1");
            case "branch1b" -> root.getChild("body").getChild("head").getChild("branch1").getChild("branch1b");
            case "moss1" -> root.getChild("body").getChild("head").getChild("branch1").getChild("moss1");
            case "branch2" -> root.getChild("body").getChild("head").getChild("branch2");
            case "branch2b" -> root.getChild("body").getChild("head").getChild("branch2").getChild("branch2b");
            case "moss2" -> root.getChild("body").getChild("head").getChild("branch2").getChild("moss2");
            case "branch3" -> root.getChild("body").getChild("head").getChild("branch3");
            case "branch3b" -> root.getChild("body").getChild("head").getChild("branch3").getChild("branch3b");
            case "moss3" -> root.getChild("body").getChild("head").getChild("branch3").getChild("moss3");
            case "branch4" -> root.getChild("body").getChild("head").getChild("branch4");
            case "branch4b" -> root.getChild("body").getChild("head").getChild("branch4").getChild("branch4b");
            case "moss4" -> root.getChild("body").getChild("head").getChild("branch4").getChild("moss4");
            case "branch5" -> root.getChild("body").getChild("head").getChild("branch5");
            case "branch5b" -> root.getChild("body").getChild("head").getChild("branch5").getChild("branch5b");
            case "moss5" -> root.getChild("body").getChild("head").getChild("branch5").getChild("moss5");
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
