package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (pale_kraken): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class PaleKrakenMesh
{
    private PaleKrakenMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -5f, -8f, 12, 10, 14)
                .texOffs(96, 0).addBox(-1.5f, -7f, -7f, 3, 2, 12),
                PartPose.offsetAndRotation(0f, 13f, -4f, 0f, 0f, 0f));
        PartDefinition abdomen = body.addOrReplaceChild("abdomen", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-5f, -4.5f, 0f, 10, 9, 12)
                .texOffs(0, 24).addBox(-1f, -6f, 1f, 2, 2, 10),
                PartPose.offsetAndRotation(0f, 0.5f, 6f, 0f, 0f, 0f));
        PartDefinition tail = abdomen.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(88, 21).addBox(-4f, -3.5f, 0f, 8, 7, 9),
                PartPose.offsetAndRotation(0f, 0.5f, 12f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(52, 21).addBox(-5f, -4f, -8f, 10, 8, 8)
                .texOffs(24, 24).addBox(-3f, -2.5f, -13f, 6, 5, 5)
                .texOffs(68, 37).addBox(-9f, -6f, -7f, 18, 3, 4),
                PartPose.offsetAndRotation(0f, -1f, -8f, 0f, 0f, 0f));
        PartDefinition jawLeft = head.addOrReplaceChild("jaw_left", CubeListBuilder.create()
                .texOffs(96, 14).addBox(-1f, 0f, -2f, 2, 4, 3),
                PartPose.offsetAndRotation(2f, 2.5f, -12f, 0f, 0f, 0f));
        PartDefinition jawRight = head.addOrReplaceChild("jaw_right", CubeListBuilder.create()
                .texOffs(96, 14).addBox(-1f, 0f, -2f, 2, 4, 3),
                PartPose.offsetAndRotation(-2f, 2.5f, -12f, 0f, 0f, 0f));
        PartDefinition tentacle00 = tail.addOrReplaceChild("tentacle0_0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(-3f, -1.5f, 8f, 0f, 0f, 0f));
        PartDefinition tentacle01 = tentacle00.addOrReplaceChild("tentacle0_1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle02 = tentacle01.addOrReplaceChild("tentacle0_2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle03 = tentacle02.addOrReplaceChild("tentacle0_3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle04 = tentacle03.addOrReplaceChild("tentacle0_4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(44, 37).addBox(-2.5f, -0.5f, 4f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle10 = tail.addOrReplaceChild("tentacle1_0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(3f, -1.5f, 8f, 0f, 0f, 0f));
        PartDefinition tentacle11 = tentacle10.addOrReplaceChild("tentacle1_1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle12 = tentacle11.addOrReplaceChild("tentacle1_2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle13 = tentacle12.addOrReplaceChild("tentacle1_3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle14 = tentacle13.addOrReplaceChild("tentacle1_4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(44, 37).addBox(-2.5f, -0.5f, 4f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle20 = tail.addOrReplaceChild("tentacle2_0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(-3.5f, 2f, 8f, 0f, 0f, 0f));
        PartDefinition tentacle21 = tentacle20.addOrReplaceChild("tentacle2_1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle22 = tentacle21.addOrReplaceChild("tentacle2_2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle23 = tentacle22.addOrReplaceChild("tentacle2_3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle24 = tentacle23.addOrReplaceChild("tentacle2_4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(44, 37).addBox(-2.5f, -0.5f, 4f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle30 = tail.addOrReplaceChild("tentacle3_0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(3.5f, 2f, 8f, 0f, 0f, 0f));
        PartDefinition tentacle31 = tentacle30.addOrReplaceChild("tentacle3_1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle32 = tentacle31.addOrReplaceChild("tentacle3_2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle33 = tentacle32.addOrReplaceChild("tentacle3_3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle34 = tentacle33.addOrReplaceChild("tentacle3_4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(44, 37).addBox(-2.5f, -0.5f, 4f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle40 = tail.addOrReplaceChild("tentacle4_0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(-1.2f, 3f, 8f, 0f, 0f, 0f));
        PartDefinition tentacle41 = tentacle40.addOrReplaceChild("tentacle4_1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle42 = tentacle41.addOrReplaceChild("tentacle4_2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle43 = tentacle42.addOrReplaceChild("tentacle4_3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle44 = tentacle43.addOrReplaceChild("tentacle4_4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(44, 37).addBox(-2.5f, -0.5f, 4f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle50 = tail.addOrReplaceChild("tentacle5_0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(1.2f, 3f, 8f, 0f, 0f, 0f));
        PartDefinition tentacle51 = tentacle50.addOrReplaceChild("tentacle5_1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle52 = tentacle51.addOrReplaceChild("tentacle5_2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle53 = tentacle52.addOrReplaceChild("tentacle5_3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tentacle54 = tentacle53.addOrReplaceChild("tentacle5_4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(44, 37).addBox(-2.5f, -0.5f, 4f, 5, 1, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition rightArm0 = body.addOrReplaceChild("right_arm0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(-6f, 3f, -3f, 0f, 0f, 0f));
        PartDefinition rightArm1 = rightArm0.addOrReplaceChild("right_arm1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition rightArm2 = rightArm1.addOrReplaceChild("right_arm2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition rightArm3 = rightArm2.addOrReplaceChild("right_arm3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition rightArm4 = rightArm3.addOrReplaceChild("right_arm4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition rightArm5 = rightArm4.addOrReplaceChild("right_arm5", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(106, 14).addBox(-1.5f, -1.5f, 7f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition leftArm0 = body.addOrReplaceChild("left_arm0", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(6f, 3f, -3f, 0f, 0f, 0f));
        PartDefinition leftArm1 = leftArm0.addOrReplaceChild("left_arm1", CubeListBuilder.create()
                .texOffs(24, 34).addBox(-1.5f, -1.5f, 0f, 3, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition leftArm2 = leftArm1.addOrReplaceChild("left_arm2", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition leftArm3 = leftArm2.addOrReplaceChild("left_arm3", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition leftArm4 = leftArm3.addOrReplaceChild("left_arm4", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition leftArm5 = leftArm4.addOrReplaceChild("left_arm5", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-1f, -1f, 0f, 2, 2, 7)
                .texOffs(106, 14).addBox(-1.5f, -1.5f, 7f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "abdomen" -> root.getChild("body").getChild("abdomen");
            case "tail" -> root.getChild("body").getChild("abdomen").getChild("tail");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw_left" -> root.getChild("body").getChild("head").getChild("jaw_left");
            case "jaw_right" -> root.getChild("body").getChild("head").getChild("jaw_right");
            case "tentacle0_0" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle0_0");
            case "tentacle0_1" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle0_0").getChild("tentacle0_1");
            case "tentacle0_2" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle0_0").getChild("tentacle0_1").getChild("tentacle0_2");
            case "tentacle0_3" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle0_0").getChild("tentacle0_1").getChild("tentacle0_2").getChild("tentacle0_3");
            case "tentacle0_4" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle0_0").getChild("tentacle0_1").getChild("tentacle0_2").getChild("tentacle0_3").getChild("tentacle0_4");
            case "tentacle1_0" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle1_0");
            case "tentacle1_1" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle1_0").getChild("tentacle1_1");
            case "tentacle1_2" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle1_0").getChild("tentacle1_1").getChild("tentacle1_2");
            case "tentacle1_3" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle1_0").getChild("tentacle1_1").getChild("tentacle1_2").getChild("tentacle1_3");
            case "tentacle1_4" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle1_0").getChild("tentacle1_1").getChild("tentacle1_2").getChild("tentacle1_3").getChild("tentacle1_4");
            case "tentacle2_0" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle2_0");
            case "tentacle2_1" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle2_0").getChild("tentacle2_1");
            case "tentacle2_2" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle2_0").getChild("tentacle2_1").getChild("tentacle2_2");
            case "tentacle2_3" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle2_0").getChild("tentacle2_1").getChild("tentacle2_2").getChild("tentacle2_3");
            case "tentacle2_4" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle2_0").getChild("tentacle2_1").getChild("tentacle2_2").getChild("tentacle2_3").getChild("tentacle2_4");
            case "tentacle3_0" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle3_0");
            case "tentacle3_1" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle3_0").getChild("tentacle3_1");
            case "tentacle3_2" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle3_0").getChild("tentacle3_1").getChild("tentacle3_2");
            case "tentacle3_3" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle3_0").getChild("tentacle3_1").getChild("tentacle3_2").getChild("tentacle3_3");
            case "tentacle3_4" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle3_0").getChild("tentacle3_1").getChild("tentacle3_2").getChild("tentacle3_3").getChild("tentacle3_4");
            case "tentacle4_0" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle4_0");
            case "tentacle4_1" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle4_0").getChild("tentacle4_1");
            case "tentacle4_2" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle4_0").getChild("tentacle4_1").getChild("tentacle4_2");
            case "tentacle4_3" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle4_0").getChild("tentacle4_1").getChild("tentacle4_2").getChild("tentacle4_3");
            case "tentacle4_4" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle4_0").getChild("tentacle4_1").getChild("tentacle4_2").getChild("tentacle4_3").getChild("tentacle4_4");
            case "tentacle5_0" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle5_0");
            case "tentacle5_1" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle5_0").getChild("tentacle5_1");
            case "tentacle5_2" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle5_0").getChild("tentacle5_1").getChild("tentacle5_2");
            case "tentacle5_3" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle5_0").getChild("tentacle5_1").getChild("tentacle5_2").getChild("tentacle5_3");
            case "tentacle5_4" -> root.getChild("body").getChild("abdomen").getChild("tail").getChild("tentacle5_0").getChild("tentacle5_1").getChild("tentacle5_2").getChild("tentacle5_3").getChild("tentacle5_4");
            case "right_arm0" -> root.getChild("body").getChild("right_arm0");
            case "right_arm1" -> root.getChild("body").getChild("right_arm0").getChild("right_arm1");
            case "right_arm2" -> root.getChild("body").getChild("right_arm0").getChild("right_arm1").getChild("right_arm2");
            case "right_arm3" -> root.getChild("body").getChild("right_arm0").getChild("right_arm1").getChild("right_arm2").getChild("right_arm3");
            case "right_arm4" -> root.getChild("body").getChild("right_arm0").getChild("right_arm1").getChild("right_arm2").getChild("right_arm3").getChild("right_arm4");
            case "right_arm5" -> root.getChild("body").getChild("right_arm0").getChild("right_arm1").getChild("right_arm2").getChild("right_arm3").getChild("right_arm4").getChild("right_arm5");
            case "left_arm0" -> root.getChild("body").getChild("left_arm0");
            case "left_arm1" -> root.getChild("body").getChild("left_arm0").getChild("left_arm1");
            case "left_arm2" -> root.getChild("body").getChild("left_arm0").getChild("left_arm1").getChild("left_arm2");
            case "left_arm3" -> root.getChild("body").getChild("left_arm0").getChild("left_arm1").getChild("left_arm2").getChild("left_arm3");
            case "left_arm4" -> root.getChild("body").getChild("left_arm0").getChild("left_arm1").getChild("left_arm2").getChild("left_arm3").getChild("left_arm4");
            case "left_arm5" -> root.getChild("body").getChild("left_arm0").getChild("left_arm1").getChild("left_arm2").getChild("left_arm3").getChild("left_arm4").getChild("left_arm5");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
