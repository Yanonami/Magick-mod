package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (light_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class LightDemonMesh
{
    private LightDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7f, -22f, -4.5f, 14, 22, 9)
                .texOffs(46, 0).addBox(-8f, -22f, -5.5f, 16, 12, 11)
                .texOffs(216, 57).addBox(-5f, -19f, -6.2f, 10, 8, 1)
                .texOffs(202, 31).addBox(-7.5f, -10f, -5f, 15, 4, 10)
                .texOffs(106, 34).addBox(-8f, -6f, -5.5f, 16, 2, 11)
                .texOffs(0, 64).addBox(-3f, -6f, -6.5f, 6, 3, 1)
                .texOffs(16, 31).addBox(-12f, -24f, -5f, 5, 4, 10)
                .texOffs(16, 45).addBox(-12.5f, -21f, -4.5f, 4, 3, 9)
                .texOffs(206, 24).addBox(-13f, -28f, -1f, 2, 5, 1)
                .texOffs(160, 32).addBox(7f, -24f, -5f, 5, 4, 10)
                .texOffs(190, 45).addBox(8.5f, -21f, -4.5f, 4, 3, 9)
                .texOffs(206, 24).addBox(11f, -28f, -1f, 2, 5, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0.12f, 0f, 0f));
        PartDefinition tabard = body.addOrReplaceChild("tabard", CubeListBuilder.create()
                .texOffs(142, 19).addBox(-4f, 0f, -0.5f, 8, 14, 1),
                PartPose.offsetAndRotation(0f, -4f, -5.5f, 0f, 0f, 0f));
        PartDefinition tabardBack = body.addOrReplaceChild("tabard_back", CubeListBuilder.create()
                .texOffs(188, 0).addBox(-5f, 0f, -0.5f, 10, 16, 1),
                PartPose.offsetAndRotation(0f, -4f, 5f, 0f, 0f, 0f));
        PartDefinition rightLeg = body.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(164, 0).addBox(-3f, 0f, -3f, 6, 11, 6)
                .texOffs(46, 38).addBox(-3.5f, 2f, -3.5f, 7, 6, 7)
                .texOffs(238, 57).addBox(-3f, 10f, -4f, 6, 3, 3),
                PartPose.offsetAndRotation(-4.5f, 0f, 0f, -1.45f, 0f, 0f));
        PartDefinition rightShin = rightLeg.addOrReplaceChild("right_shin", CubeListBuilder.create()
                .texOffs(222, 0).addBox(-2.5f, 0f, -2.5f, 5, 3, 12)
                .texOffs(78, 62).addBox(-2f, -1f, 8f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 11f, 0f, 1.45f, 0f, 0f));
        PartDefinition leftLeg = body.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(164, 0).addBox(-3f, 0f, -3f, 6, 11, 6)
                .texOffs(74, 38).addBox(-3.5f, 2f, -3.5f, 7, 6, 7)
                .texOffs(166, 58).addBox(-3f, 10f, -4f, 6, 3, 3),
                PartPose.offsetAndRotation(4.5f, 0f, 0f, -1.45f, 0f, 0f));
        PartDefinition leftShin = leftLeg.addOrReplaceChild("left_shin", CubeListBuilder.create()
                .texOffs(108, 19).addBox(-2.5f, 0f, -2.5f, 5, 3, 12)
                .texOffs(116, 73).addBox(-2f, -1f, 8f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 11f, 0f, 1.45f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-4.5f, -10f, -4.5f, 9, 10, 9)
                .texOffs(184, 57).addBox(-5f, -11f, -1f, 10, 3, 6),
                PartPose.offsetAndRotation(0f, -24f, -1f, 0f, 0f, 0f));
        PartDefinition ray0 = head.addOrReplaceChild("ray0", CubeListBuilder.create()
                .texOffs(160, 19).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.8320634f, -10f, 3f, 0.25f, 0f, -1.28f));
        PartDefinition ray1 = head.addOrReplaceChild("ray1", CubeListBuilder.create()
                .texOffs(210, 17).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-3.2767663f, -10f, 3f, 0.25f, 0f, -0.96f));
        PartDefinition ray2 = head.addOrReplaceChild("ray2", CubeListBuilder.create()
                .texOffs(206, 17).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-2.3887818f, -10f, 3f, 0.25f, 0f, -0.64f));
        PartDefinition ray3 = head.addOrReplaceChild("ray3", CubeListBuilder.create()
                .texOffs(202, 17).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-1.2582662f, -10f, 3f, 0.25f, 0f, -0.32f));
        PartDefinition ray4 = head.addOrReplaceChild("ray4", CubeListBuilder.create()
                .texOffs(252, 15).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -10f, 3f, 0.25f, 0f, 0f));
        PartDefinition ray5 = head.addOrReplaceChild("ray5", CubeListBuilder.create()
                .texOffs(202, 17).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(1.2582662f, -10f, 3f, 0.25f, 0f, 0.32f));
        PartDefinition ray6 = head.addOrReplaceChild("ray6", CubeListBuilder.create()
                .texOffs(206, 17).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(2.3887818f, -10f, 3f, 0.25f, 0f, 0.64f));
        PartDefinition ray7 = head.addOrReplaceChild("ray7", CubeListBuilder.create()
                .texOffs(210, 17).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(3.2767663f, -10f, 3f, 0.25f, 0f, 0.96f));
        PartDefinition ray8 = head.addOrReplaceChild("ray8", CubeListBuilder.create()
                .texOffs(160, 19).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.8320634f, -10f, 3f, 0.25f, 0f, 1.28f));
        PartDefinition hair0 = head.addOrReplaceChild("hair0", CubeListBuilder.create()
                .texOffs(210, 0).addBox(-0.75f, 0f, -0.5f, 1, 16, 1),
                PartPose.offsetAndRotation(-4f, -8f, 4.5f, 0.15f, 0f, 0f));
        PartDefinition hair1 = head.addOrReplaceChild("hair1", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.75f, 0f, -0.5f, 1, 19, 1),
                PartPose.offsetAndRotation(-2.4f, -8f, 4.5f, 0.15f, 0f, 0f));
        PartDefinition hair2 = head.addOrReplaceChild("hair2", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.75f, 0f, -0.5f, 1, 22, 1),
                PartPose.offsetAndRotation(-0.79999995f, -8f, 4.5f, 0.15f, 0f, 0f));
        PartDefinition hair3 = head.addOrReplaceChild("hair3", CubeListBuilder.create()
                .texOffs(210, 0).addBox(-0.75f, 0f, -0.5f, 1, 16, 1),
                PartPose.offsetAndRotation(0.8000002f, -8f, 4.5f, 0.15f, 0f, 0f));
        PartDefinition hair4 = head.addOrReplaceChild("hair4", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.75f, 0f, -0.5f, 1, 19, 1),
                PartPose.offsetAndRotation(2.4f, -8f, 4.5f, 0.15f, 0f, 0f));
        PartDefinition hair5 = head.addOrReplaceChild("hair5", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.75f, 0f, -0.5f, 1, 22, 1),
                PartPose.offsetAndRotation(4f, -8f, 4.5f, 0.15f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(190, 40).addBox(-2f, 0f, -0.6f, 4, 1, 1),
                PartPose.offsetAndRotation(0f, -1f, -4f, 0f, 0f, 0f));
        PartDefinition halo = head.addOrReplaceChild("halo", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -8f, 7f, 1.5708f, 0f, 0f));
        PartDefinition halo00 = halo.addOrReplaceChild("halo0_0", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition halo01 = halo.addOrReplaceChild("halo0_1", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.3926991f, 0f));
        PartDefinition halo02 = halo.addOrReplaceChild("halo0_2", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition halo05 = halo.addOrReplaceChild("halo0_5", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.9634954f, 0f));
        PartDefinition halo06 = halo.addOrReplaceChild("halo0_6", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.3561945f, 0f));
        PartDefinition halo07 = halo.addOrReplaceChild("halo0_7", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.7488935f, 0f));
        PartDefinition halo08 = halo.addOrReplaceChild("halo0_8", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition halo09 = halo.addOrReplaceChild("halo0_9", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.5342917f, 0f));
        PartDefinition halo010 = halo.addOrReplaceChild("halo0_10", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.9269907f, 0f));
        PartDefinition halo012 = halo.addOrReplaceChild("halo0_12", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition halo013 = halo.addOrReplaceChild("halo0_13", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.105088f, 0f));
        PartDefinition halo014 = halo.addOrReplaceChild("halo0_14", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2)
                .texOffs(190, 32).addBox(-0.5f, -0.5f, 11f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.497787f, 0f));
        PartDefinition halo015 = halo.addOrReplaceChild("halo0_15", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 9f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.8904862f, 0f));
        PartDefinition halo10 = halo.addOrReplaceChild("halo1_0", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition halo11 = halo.addOrReplaceChild("halo1_1", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.5235988f, 0f));
        PartDefinition halo12 = halo.addOrReplaceChild("halo1_2", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.0471976f, 0f));
        PartDefinition halo13 = halo.addOrReplaceChild("halo1_3", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition halo14 = halo.addOrReplaceChild("halo1_4", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.0943952f, 0f));
        PartDefinition halo15 = halo.addOrReplaceChild("halo1_5", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6179938f, 0f));
        PartDefinition halo16 = halo.addOrReplaceChild("halo1_6", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition halo18 = halo.addOrReplaceChild("halo1_8", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.1887903f, 0f));
        PartDefinition halo19 = halo.addOrReplaceChild("halo1_9", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.712389f, 0f));
        PartDefinition halo110 = halo.addOrReplaceChild("halo1_10", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.2359877f, 0f));
        PartDefinition halo111 = halo.addOrReplaceChild("halo1_11", CubeListBuilder.create()
                .texOffs(238, 63).addBox(-2.5f, -0.5f, 6f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.7595863f, 0f));
        PartDefinition rightWing0 = body.addOrReplaceChild("right_wing0", CubeListBuilder.create()
                .texOffs(0, 68).addBox(-18f, -2f, -1f, 18, 3, 2)
                .texOffs(40, 62).addBox(-18f, 1f, -0.5f, 18, 5, 1)
                .texOffs(214, 16).addBox(-18f, 3f, 0.5f, 18, 14, 1)
                .texOffs(190, 36).addBox(-17f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(-11f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(-5f, -2.5f, -1.5f, 1, 1, 3),
                PartPose.offsetAndRotation(-4f, -20f, 4f, 0.2f, -0.45f, 0.5f));
        PartDefinition rightWing0Tip = rightWing0.addOrReplaceChild("right_wing0_tip", CubeListBuilder.create()
                .texOffs(160, 77).addBox(-14f, -1.5f, -0.5f, 14, 2, 1)
                .texOffs(0, 73).addBox(-14f, 0.5f, -0.5f, 14, 4, 1)
                .texOffs(46, 23).addBox(-14f, 2.5f, 0.5f, 14, 14, 1),
                PartPose.offsetAndRotation(-18f, 0f, 0f, 0f, 0f, -0.4f));
        PartDefinition leftWing0 = body.addOrReplaceChild("left_wing0", CubeListBuilder.create()
                .texOffs(160, 72).addBox(0f, -2f, -1f, 18, 3, 2)
                .texOffs(166, 66).addBox(0f, 1f, -0.5f, 18, 5, 1)
                .texOffs(164, 17).addBox(0f, 3f, 0.5f, 18, 14, 1)
                .texOffs(190, 36).addBox(1f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(7f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(13f, -2.5f, -1.5f, 1, 1, 3),
                PartPose.offsetAndRotation(4f, -20f, 4f, 0.2f, 0.45f, -0.5f));
        PartDefinition leftWing0Tip = leftWing0.addOrReplaceChild("left_wing0_tip", CubeListBuilder.create()
                .texOffs(190, 77).addBox(0f, -1.5f, -0.5f, 14, 2, 1)
                .texOffs(30, 73).addBox(0f, 0.5f, -0.5f, 14, 4, 1)
                .texOffs(76, 23).addBox(0f, 2.5f, 0.5f, 14, 14, 1),
                PartPose.offsetAndRotation(18f, 0f, 0f, 0f, 0f, 0.4f));
        PartDefinition rightWing1 = body.addOrReplaceChild("right_wing1", CubeListBuilder.create()
                .texOffs(60, 73).addBox(-12f, -2f, -1f, 12, 3, 2)
                .texOffs(108, 67).addBox(-12f, 1f, -0.5f, 12, 5, 1)
                .texOffs(72, 51).addBox(-12f, 3f, 0.5f, 12, 10, 1)
                .texOffs(190, 36).addBox(-11f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(-7f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(-3f, -2.5f, -1.5f, 1, 1, 3),
                PartPose.offsetAndRotation(-4f, -14f, 4f, 0.35000002f, -0.45f, 0.050000012f));
        PartDefinition rightWing1Tip = rightWing1.addOrReplaceChild("right_wing1_tip", CubeListBuilder.create()
                .texOffs(22, 78).addBox(-6f, -1.5f, -0.5f, 6, 2, 1)
                .texOffs(132, 73).addBox(-6f, 0.5f, -0.5f, 6, 4, 1)
                .texOffs(240, 45).addBox(-6f, 2.5f, 0.5f, 6, 11, 1)
                .texOffs(190, 42).addBox(-8f, -1.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-12f, 0f, 0f, 0f, 0f, 0.9f));
        PartDefinition leftWing1 = body.addOrReplaceChild("left_wing1", CubeListBuilder.create()
                .texOffs(88, 73).addBox(0f, -2f, -1f, 12, 3, 2)
                .texOffs(134, 67).addBox(0f, 1f, -0.5f, 12, 5, 1)
                .texOffs(14, 57).addBox(0f, 3f, 0.5f, 12, 10, 1)
                .texOffs(190, 36).addBox(1f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(5f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(9f, -2.5f, -1.5f, 1, 1, 3),
                PartPose.offsetAndRotation(4f, -14f, 4f, 0.35000002f, 0.45f, -0.050000012f));
        PartDefinition leftWing1Tip = leftWing1.addOrReplaceChild("left_wing1_tip", CubeListBuilder.create()
                .texOffs(36, 78).addBox(0f, -1.5f, -0.5f, 6, 2, 1)
                .texOffs(146, 73).addBox(0f, 0.5f, -0.5f, 6, 4, 1)
                .texOffs(0, 46).addBox(0f, 2.5f, 0.5f, 6, 11, 1)
                .texOffs(190, 42).addBox(6f, -1.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(12f, 0f, 0f, 0f, 0f, -0.9f));
        PartDefinition rightWing2 = body.addOrReplaceChild("right_wing2", CubeListBuilder.create()
                .texOffs(40, 68).addBox(-14f, -2f, -1f, 14, 3, 2)
                .texOffs(204, 66).addBox(-14f, 1f, -0.5f, 14, 5, 1)
                .texOffs(122, 47).addBox(-14f, 3f, 0.5f, 14, 10, 1)
                .texOffs(190, 36).addBox(-13f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(-8.333334f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(-3.666667f, -2.5f, -1.5f, 1, 1, 3),
                PartPose.offsetAndRotation(-4f, -8f, 4f, 0.5f, -0.45f, -0.39999998f));
        PartDefinition rightWing2Tip = rightWing2.addOrReplaceChild("right_wing2_tip", CubeListBuilder.create()
                .texOffs(232, 76).addBox(-10f, -1.5f, -0.5f, 10, 2, 1)
                .texOffs(234, 66).addBox(-10f, 0.5f, -0.5f, 10, 4, 1)
                .texOffs(122, 58).addBox(-10f, 2.5f, 0.5f, 10, 8, 1),
                PartPose.offsetAndRotation(-14f, 0f, 0f, 0f, 0f, -0.4f));
        PartDefinition leftWing2 = body.addOrReplaceChild("left_wing2", CubeListBuilder.create()
                .texOffs(200, 72).addBox(0f, -2f, -1f, 14, 3, 2)
                .texOffs(78, 67).addBox(0f, 1f, -0.5f, 14, 5, 1)
                .texOffs(42, 51).addBox(0f, 3f, 0.5f, 14, 10, 1)
                .texOffs(190, 36).addBox(1f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(5.6666665f, -2.5f, -1.5f, 1, 1, 3)
                .texOffs(190, 36).addBox(10.333333f, -2.5f, -1.5f, 1, 1, 3),
                PartPose.offsetAndRotation(4f, -8f, 4f, 0.5f, 0.45f, 0.39999998f));
        PartDefinition leftWing2Tip = leftWing2.addOrReplaceChild("left_wing2_tip", CubeListBuilder.create()
                .texOffs(0, 78).addBox(0f, -1.5f, -0.5f, 10, 2, 1)
                .texOffs(234, 71).addBox(0f, 0.5f, -0.5f, 10, 4, 1)
                .texOffs(144, 58).addBox(0f, 2.5f, 0.5f, 10, 8, 1),
                PartPose.offsetAndRotation(14f, 0f, 0f, 0f, 0f, 0.4f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(144, 0).addBox(-2.5f, -2f, -2.5f, 5, 14, 5)
                .texOffs(216, 45).addBox(-3f, 3f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(-10f, -21f, 0f, -0.5f, 0f, -0.1f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-2f, 0f, -2f, 4, 11, 4)
                .texOffs(102, 47).addBox(-2.5f, 1f, -2.5f, 5, 7, 5)
                .texOffs(98, 59).addBox(-3f, 7f, -3f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, 13f, 0f, -0.9f, -0.75f, 0f));
        PartDefinition rightHand = rightForearm.addOrReplaceChild("right_hand", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-2f, 0f, -1.5f, 4, 3, 3)
                .texOffs(252, 24).addBox(-2f, 3f, -1f, 1, 3, 1)
                .texOffs(160, 24).addBox(-1f, 3f, -1f, 1, 4, 1)
                .texOffs(160, 24).addBox(0f, 3f, -1f, 1, 4, 1)
                .texOffs(252, 24).addBox(1f, 3f, -1f, 1, 3, 1)
                .texOffs(202, 25).addBox(1.5f, 1f, -1.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0f));
        PartDefinition rightChain = rightForearm.addOrReplaceChild("right_chain", CubeListBuilder.create()
                .texOffs(214, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(-3f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(144, 0).addBox(-2.5f, -2f, -2.5f, 5, 14, 5)
                .texOffs(160, 46).addBox(-3f, 3f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(10f, -21f, 0f, -0.5f, 0f, 0.1f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-2f, 0f, -2f, 4, 11, 4)
                .texOffs(102, 47).addBox(-2.5f, 1f, -2.5f, 5, 7, 5)
                .texOffs(98, 59).addBox(-3f, 7f, -3f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, 13f, 0f, -0.9f, 0.75f, 0f));
        PartDefinition leftHand = leftForearm.addOrReplaceChild("left_hand", CubeListBuilder.create()
                .texOffs(0, 58).addBox(-2f, 0f, -1.5f, 4, 3, 3)
                .texOffs(252, 24).addBox(-2f, 3f, -1f, 1, 3, 1)
                .texOffs(160, 24).addBox(-1f, 3f, -1f, 1, 4, 1)
                .texOffs(160, 24).addBox(0f, 3f, -1f, 1, 4, 1)
                .texOffs(252, 24).addBox(1f, 3f, -1f, 1, 3, 1)
                .texOffs(202, 25).addBox(-2.5f, 1f, -1.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0f));
        PartDefinition leftChain = leftForearm.addOrReplaceChild("left_chain", CubeListBuilder.create()
                .texOffs(214, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(3f, 8f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "tabard" -> root.getChild("body").getChild("tabard");
            case "tabard_back" -> root.getChild("body").getChild("tabard_back");
            case "right_leg" -> root.getChild("body").getChild("right_leg");
            case "right_shin" -> root.getChild("body").getChild("right_leg").getChild("right_shin");
            case "left_leg" -> root.getChild("body").getChild("left_leg");
            case "left_shin" -> root.getChild("body").getChild("left_leg").getChild("left_shin");
            case "head" -> root.getChild("body").getChild("head");
            case "ray0" -> root.getChild("body").getChild("head").getChild("ray0");
            case "ray1" -> root.getChild("body").getChild("head").getChild("ray1");
            case "ray2" -> root.getChild("body").getChild("head").getChild("ray2");
            case "ray3" -> root.getChild("body").getChild("head").getChild("ray3");
            case "ray4" -> root.getChild("body").getChild("head").getChild("ray4");
            case "ray5" -> root.getChild("body").getChild("head").getChild("ray5");
            case "ray6" -> root.getChild("body").getChild("head").getChild("ray6");
            case "ray7" -> root.getChild("body").getChild("head").getChild("ray7");
            case "ray8" -> root.getChild("body").getChild("head").getChild("ray8");
            case "hair0" -> root.getChild("body").getChild("head").getChild("hair0");
            case "hair1" -> root.getChild("body").getChild("head").getChild("hair1");
            case "hair2" -> root.getChild("body").getChild("head").getChild("hair2");
            case "hair3" -> root.getChild("body").getChild("head").getChild("hair3");
            case "hair4" -> root.getChild("body").getChild("head").getChild("hair4");
            case "hair5" -> root.getChild("body").getChild("head").getChild("hair5");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "halo" -> root.getChild("body").getChild("head").getChild("halo");
            case "halo0_0" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_0");
            case "halo0_1" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_1");
            case "halo0_2" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_2");
            case "halo0_5" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_5");
            case "halo0_6" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_6");
            case "halo0_7" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_7");
            case "halo0_8" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_8");
            case "halo0_9" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_9");
            case "halo0_10" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_10");
            case "halo0_12" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_12");
            case "halo0_13" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_13");
            case "halo0_14" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_14");
            case "halo0_15" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo0_15");
            case "halo1_0" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_0");
            case "halo1_1" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_1");
            case "halo1_2" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_2");
            case "halo1_3" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_3");
            case "halo1_4" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_4");
            case "halo1_5" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_5");
            case "halo1_6" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_6");
            case "halo1_8" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_8");
            case "halo1_9" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_9");
            case "halo1_10" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_10");
            case "halo1_11" -> root.getChild("body").getChild("head").getChild("halo").getChild("halo1_11");
            case "right_wing0" -> root.getChild("body").getChild("right_wing0");
            case "right_wing0_tip" -> root.getChild("body").getChild("right_wing0").getChild("right_wing0_tip");
            case "left_wing0" -> root.getChild("body").getChild("left_wing0");
            case "left_wing0_tip" -> root.getChild("body").getChild("left_wing0").getChild("left_wing0_tip");
            case "right_wing1" -> root.getChild("body").getChild("right_wing1");
            case "right_wing1_tip" -> root.getChild("body").getChild("right_wing1").getChild("right_wing1_tip");
            case "left_wing1" -> root.getChild("body").getChild("left_wing1");
            case "left_wing1_tip" -> root.getChild("body").getChild("left_wing1").getChild("left_wing1_tip");
            case "right_wing2" -> root.getChild("body").getChild("right_wing2");
            case "right_wing2_tip" -> root.getChild("body").getChild("right_wing2").getChild("right_wing2_tip");
            case "left_wing2" -> root.getChild("body").getChild("left_wing2");
            case "left_wing2_tip" -> root.getChild("body").getChild("left_wing2").getChild("left_wing2_tip");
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
