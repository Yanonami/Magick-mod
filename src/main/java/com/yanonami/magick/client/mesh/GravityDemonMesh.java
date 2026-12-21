package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (gravity_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GravityDemonMesh
{
    private GravityDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-11f, -20f, -7f, 22, 16, 14)
                .texOffs(176, 19).addBox(-8f, -4f, -5f, 16, 6, 10)
                .texOffs(72, 28).addBox(-5f, 2f, -3f, 10, 4, 6),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition frag0 = body.addOrReplaceChild("frag0", CubeListBuilder.create()
                .texOffs(160, 22).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-6f, 9f, -2f, 0f, 0f, 0f));
        PartDefinition frag1 = body.addOrReplaceChild("frag1", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-1.5f, -1.5f, -1.5f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 9f, 2f, 0f, 0f, 0f));
        PartDefinition frag2 = body.addOrReplaceChild("frag2", CubeListBuilder.create()
                .texOffs(104, 28).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(6f, 9f, -2f, 0f, 0f, 0f));
        PartDefinition frag3 = body.addOrReplaceChild("frag3", CubeListBuilder.create()
                .texOffs(168, 28).addBox(-1.5f, -1.5f, -1.5f, 2, 3, 2),
                PartPose.offsetAndRotation(-6f, 14f, 2f, 0f, 0f, 0f));
        PartDefinition frag4 = body.addOrReplaceChild("frag4", CubeListBuilder.create()
                .texOffs(116, 28).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 14f, -2f, 0f, 0f, 0f));
        PartDefinition frag5 = body.addOrReplaceChild("frag5", CubeListBuilder.create()
                .texOffs(60, 30).addBox(-1.5f, -1.5f, -1.5f, 2, 3, 2),
                PartPose.offsetAndRotation(6f, 14f, 2f, 0f, 0f, 0f));
        PartDefinition eye = body.addOrReplaceChild("eye", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-7f, -7f, -7f, 14, 14, 14),
                PartPose.offsetAndRotation(0f, -28f, -1f, 0f, 0f, 0f));
        PartDefinition lid = eye.addOrReplaceChild("lid", CubeListBuilder.create()
                .texOffs(28, 30).addBox(-7.5f, -0.5f, -0.6f, 15, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, -7f, 0f, 0f, 0f));
        PartDefinition ring0 = eye.addOrReplaceChild("ring0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.5f, 0f, 0f));
        PartDefinition ring00 = ring0.addOrReplaceChild("ring0_0", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring01 = ring0.addOrReplaceChild("ring0_1", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition ring02 = ring0.addOrReplaceChild("ring0_2", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition ring03 = ring0.addOrReplaceChild("ring0_3", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition ring04 = ring0.addOrReplaceChild("ring0_4", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition ring05 = ring0.addOrReplaceChild("ring0_5", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition ring06 = ring0.addOrReplaceChild("ring0_6", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition ring07 = ring0.addOrReplaceChild("ring0_7", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.6651914f, 0f));
        PartDefinition ring08 = ring0.addOrReplaceChild("ring0_8", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition ring09 = ring0.addOrReplaceChild("ring0_9", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition ring010 = ring0.addOrReplaceChild("ring0_10", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition ring011 = ring0.addOrReplaceChild("ring0_11", CubeListBuilder.create()
                .texOffs(180, 35).addBox(-3.5f, -0.5f, 9f, 7, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        PartDefinition ring1 = eye.addOrReplaceChild("ring1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 1.1f, 1.1f, 0.45f));
        PartDefinition ring10 = ring1.addOrReplaceChild("ring1_0", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring11 = ring1.addOrReplaceChild("ring1_1", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition ring12 = ring1.addOrReplaceChild("ring1_2", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition ring13 = ring1.addOrReplaceChild("ring1_3", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition ring14 = ring1.addOrReplaceChild("ring1_4", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition ring15 = ring1.addOrReplaceChild("ring1_5", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition ring16 = ring1.addOrReplaceChild("ring1_6", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition ring17 = ring1.addOrReplaceChild("ring1_7", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.6651914f, 0f));
        PartDefinition ring18 = ring1.addOrReplaceChild("ring1_8", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition ring19 = ring1.addOrReplaceChild("ring1_9", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition ring110 = ring1.addOrReplaceChild("ring1_10", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition ring111 = ring1.addOrReplaceChild("ring1_11", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-4f, -0.5f, 12f, 8, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        PartDefinition ring2 = eye.addOrReplaceChild("ring2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 1.7f, 2.2f, 0.9f));
        PartDefinition ring20 = ring2.addOrReplaceChild("ring2_0", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring21 = ring2.addOrReplaceChild("ring2_1", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition ring22 = ring2.addOrReplaceChild("ring2_2", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition ring23 = ring2.addOrReplaceChild("ring2_3", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition ring24 = ring2.addOrReplaceChild("ring2_4", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition ring25 = ring2.addOrReplaceChild("ring2_5", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition ring26 = ring2.addOrReplaceChild("ring2_6", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition ring27 = ring2.addOrReplaceChild("ring2_7", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.6651914f, 0f));
        PartDefinition ring28 = ring2.addOrReplaceChild("ring2_8", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition ring29 = ring2.addOrReplaceChild("ring2_9", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition ring210 = ring2.addOrReplaceChild("ring2_10", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition ring211 = ring2.addOrReplaceChild("ring2_11", CubeListBuilder.create()
                .texOffs(104, 34).addBox(-5f, -0.5f, 15f, 10, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(224, 0).addBox(-4f, -4f, -4f, 8, 7, 8)
                .texOffs(128, 0).addBox(-3f, 0f, -3f, 6, 16, 6),
                PartPose.offsetAndRotation(-14f, -17f, 0f, 0f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(176, 0).addBox(-2.5f, 0f, -2.5f, 5, 14, 5)
                .texOffs(228, 15).addBox(-3.5f, 4f, -3.5f, 7, 3, 7),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.3f, 0f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(228, 25).addBox(-3.5f, 0f, -3.5f, 7, 3, 7)
                .texOffs(172, 22).addBox(-3f, 3f, -3f, 1, 5, 1)
                .texOffs(172, 22).addBox(-1f, 3f, -3f, 1, 5, 1)
                .texOffs(172, 22).addBox(1f, 3f, -3f, 1, 5, 1)
                .texOffs(172, 22).addBox(3f, 3f, -3f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(216, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-3.5f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(128, 22).addBox(-4f, -4f, -4f, 8, 7, 8)
                .texOffs(152, 0).addBox(-3f, 0f, -3f, 6, 16, 6),
                PartPose.offsetAndRotation(14f, -17f, 0f, 0f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(196, 0).addBox(-2.5f, 0f, -2.5f, 5, 14, 5)
                .texOffs(228, 15).addBox(-3.5f, 4f, -3.5f, 7, 3, 7),
                PartPose.offsetAndRotation(0f, 16f, 0f, -0.3f, 0f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-3.5f, 0f, -3.5f, 7, 3, 7)
                .texOffs(172, 22).addBox(-3f, 3f, -3f, 1, 5, 1)
                .texOffs(172, 22).addBox(-1f, 3f, -3f, 1, 5, 1)
                .texOffs(172, 22).addBox(1f, 3f, -3f, 1, 5, 1)
                .texOffs(172, 22).addBox(3f, 3f, -3f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(216, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(3.5f, 6f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "frag0" -> root.getChild("body").getChild("frag0");
            case "frag1" -> root.getChild("body").getChild("frag1");
            case "frag2" -> root.getChild("body").getChild("frag2");
            case "frag3" -> root.getChild("body").getChild("frag3");
            case "frag4" -> root.getChild("body").getChild("frag4");
            case "frag5" -> root.getChild("body").getChild("frag5");
            case "eye" -> root.getChild("body").getChild("eye");
            case "lid" -> root.getChild("body").getChild("eye").getChild("lid");
            case "ring0" -> root.getChild("body").getChild("eye").getChild("ring0");
            case "ring0_0" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_0");
            case "ring0_1" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_1");
            case "ring0_2" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_2");
            case "ring0_3" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_3");
            case "ring0_4" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_4");
            case "ring0_5" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_5");
            case "ring0_6" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_6");
            case "ring0_7" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_7");
            case "ring0_8" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_8");
            case "ring0_9" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_9");
            case "ring0_10" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_10");
            case "ring0_11" -> root.getChild("body").getChild("eye").getChild("ring0").getChild("ring0_11");
            case "ring1" -> root.getChild("body").getChild("eye").getChild("ring1");
            case "ring1_0" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_0");
            case "ring1_1" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_1");
            case "ring1_2" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_2");
            case "ring1_3" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_3");
            case "ring1_4" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_4");
            case "ring1_5" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_5");
            case "ring1_6" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_6");
            case "ring1_7" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_7");
            case "ring1_8" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_8");
            case "ring1_9" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_9");
            case "ring1_10" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_10");
            case "ring1_11" -> root.getChild("body").getChild("eye").getChild("ring1").getChild("ring1_11");
            case "ring2" -> root.getChild("body").getChild("eye").getChild("ring2");
            case "ring2_0" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_0");
            case "ring2_1" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_1");
            case "ring2_2" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_2");
            case "ring2_3" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_3");
            case "ring2_4" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_4");
            case "ring2_5" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_5");
            case "ring2_6" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_6");
            case "ring2_7" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_7");
            case "ring2_8" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_8");
            case "ring2_9" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_9");
            case "ring2_10" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_10");
            case "ring2_11" -> root.getChild("body").getChild("eye").getChild("ring2").getChild("ring2_11");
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
