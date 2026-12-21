package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (death_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class DeathDemonMesh
{
    private DeathDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(160, 0).addBox(-8f, 0f, -6f, 16, 12, 12)
                .texOffs(0, 25).addBox(-8.5f, 2f, -6.5f, 17, 2, 13)
                .texOffs(46, 48).addBox(-2f, 1f, -7.5f, 4, 4, 2),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, 0f));
        PartDefinition robe = body.addOrReplaceChild("robe", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-10f, 0f, -8f, 20, 9, 16),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition robe2 = robe.addOrReplaceChild("robe2", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-12f, 0f, -10f, 24, 5, 20),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition tatter0 = robe2.addOrReplaceChild("tatter0", CubeListBuilder.create()
                .texOffs(132, 47).addBox(-2f, 0f, -0.5f, 4, 6, 1),
                PartPose.offsetAndRotation(0f, 5f, 8.5f, 0f, 0f, 0f));
        PartDefinition tatter1 = robe2.addOrReplaceChild("tatter1", CubeListBuilder.create()
                .texOffs(0, 40).addBox(-2f, 0f, -0.5f, 4, 8, 1),
                PartPose.offsetAndRotation(6.1717453f, 5f, 6.8766446f, 0f, 0.62831855f, 0f));
        PartDefinition tatter2 = robe2.addOrReplaceChild("tatter2", CubeListBuilder.create()
                .texOffs(136, 25).addBox(-2f, 0f, -0.5f, 4, 10, 1),
                PartPose.offsetAndRotation(9.9860935f, 5f, 2.6266446f, 0f, 1.2566371f, 0f));
        PartDefinition tatter3 = robe2.addOrReplaceChild("tatter3", CubeListBuilder.create()
                .texOffs(142, 47).addBox(-2f, 0f, -0.5f, 4, 6, 1),
                PartPose.offsetAndRotation(9.9860935f, 5f, -2.6266446f, 0f, 1.8849556f, 0f));
        PartDefinition tatter4 = robe2.addOrReplaceChild("tatter4", CubeListBuilder.create()
                .texOffs(10, 40).addBox(-2f, 0f, -0.5f, 4, 8, 1),
                PartPose.offsetAndRotation(6.1717453f, 5f, -6.8766446f, 0f, 2.5132742f, 0f));
        PartDefinition tatter5 = robe2.addOrReplaceChild("tatter5", CubeListBuilder.create()
                .texOffs(146, 25).addBox(-2f, 0f, -0.5f, 4, 10, 1),
                PartPose.offsetAndRotation(1.2858792E-15f, 5f, -8.5f, 0f, 3.1415927f, 0f));
        PartDefinition tatter6 = robe2.addOrReplaceChild("tatter6", CubeListBuilder.create()
                .texOffs(204, 47).addBox(-2f, 0f, -0.5f, 4, 6, 1),
                PartPose.offsetAndRotation(-6.1717453f, 5f, -6.8766446f, 0f, 3.7699113f, 0f));
        PartDefinition tatter7 = robe2.addOrReplaceChild("tatter7", CubeListBuilder.create()
                .texOffs(20, 40).addBox(-2f, 0f, -0.5f, 4, 8, 1),
                PartPose.offsetAndRotation(-9.9860935f, 5f, -2.6266446f, 0f, 4.3982296f, 0f));
        PartDefinition tatter8 = robe2.addOrReplaceChild("tatter8", CubeListBuilder.create()
                .texOffs(136, 36).addBox(-2f, 0f, -0.5f, 4, 10, 1),
                PartPose.offsetAndRotation(-9.9860935f, 5f, 2.6266446f, 0f, 5.0265484f, 0f));
        PartDefinition tatter9 = robe2.addOrReplaceChild("tatter9", CubeListBuilder.create()
                .texOffs(214, 47).addBox(-2f, 0f, -0.5f, 4, 6, 1),
                PartPose.offsetAndRotation(-6.1717453f, 5f, 6.8766446f, 0f, 5.6548667f, 0f));
        PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(160, 24).addBox(-7f, -16f, -4f, 14, 16, 8)
                .texOffs(216, 22).addBox(-1f, -17f, 3f, 2, 18, 2)
                .texOffs(124, 37).addBox(-1.5f, -16f, 4.5f, 3, 1, 1)
                .texOffs(124, 37).addBox(-1.5f, -13f, 4.5f, 3, 1, 1)
                .texOffs(124, 37).addBox(-1.5f, -10f, 4.5f, 3, 1, 1)
                .texOffs(124, 37).addBox(-1.5f, -7f, 4.5f, 3, 1, 1)
                .texOffs(124, 37).addBox(-1.5f, -4f, 4.5f, 3, 1, 1)
                .texOffs(124, 37).addBox(-1.5f, -1f, 4.5f, 3, 1, 1)
                .texOffs(154, 36).addBox(-1f, -15f, -5f, 2, 10, 1)
                .texOffs(242, 48).addBox(-7.5f, -14f, -4.5f, 6, 1, 1)
                .texOffs(242, 48).addBox(1.5f, -14f, -4.5f, 6, 1, 1)
                .texOffs(54, 40).addBox(-7.5f, -13.5f, -4f, 1, 1, 7)
                .texOffs(54, 40).addBox(6.5f, -13.5f, -4f, 1, 1, 7)
                .texOffs(0, 51).addBox(-6.5f, -11.6f, -4.5f, 5, 1, 1)
                .texOffs(0, 51).addBox(1.5f, -11.6f, -4.5f, 5, 1, 1)
                .texOffs(54, 40).addBox(-6.5f, -11.1f, -4f, 1, 1, 7)
                .texOffs(54, 40).addBox(5.5f, -11.1f, -4f, 1, 1, 7)
                .texOffs(0, 51).addBox(-6.5f, -9.2f, -4.5f, 5, 1, 1)
                .texOffs(0, 51).addBox(1.5f, -9.2f, -4.5f, 5, 1, 1)
                .texOffs(54, 40).addBox(-6.5f, -8.7f, -4f, 1, 1, 7)
                .texOffs(54, 40).addBox(5.5f, -8.7f, -4f, 1, 1, 7)
                .texOffs(20, 49).addBox(-5.5f, -6.7999997f, -4.5f, 4, 1, 1)
                .texOffs(20, 49).addBox(1.5f, -6.7999997f, -4.5f, 4, 1, 1)
                .texOffs(54, 40).addBox(-5.5f, -6.2999997f, -4f, 1, 1, 7)
                .texOffs(54, 40).addBox(4.5f, -6.2999997f, -4f, 1, 1, 7)
                .texOffs(20, 49).addBox(-5.5f, -4.3999996f, -4.5f, 4, 1, 1)
                .texOffs(20, 49).addBox(1.5f, -4.3999996f, -4.5f, 4, 1, 1)
                .texOffs(54, 40).addBox(-5.5f, -3.8999996f, -4f, 1, 1, 7)
                .texOffs(54, 40).addBox(4.5f, -3.8999996f, -4f, 1, 1, 7)
                .texOffs(76, 39).addBox(-9f, -17f, -5f, 18, 3, 10)
                .texOffs(224, 41).addBox(-12f, -19f, -3f, 4, 4, 4)
                .texOffs(188, 48).addBox(-11.5f, -21f, -1.5f, 1, 3, 1)
                .texOffs(224, 41).addBox(8f, -19f, -3f, 4, 4, 4)
                .texOffs(188, 48).addBox(9.5f, -21f, -1.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition heart = chest.addOrReplaceChild("heart", CubeListBuilder.create()
                .texOffs(240, 41).addBox(-2f, -2f, -1.5f, 4, 4, 3)
                .texOffs(224, 49).addBox(-4f, -3f, -0.5f, 8, 1, 1)
                .texOffs(204, 42).addBox(-0.5f, -6f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -9f, -1f, 0f, 0f, 0f));
        PartDefinition collar = chest.addOrReplaceChild("collar", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -16f, 3f, 0f, 0f, 0f));
        PartDefinition collar0 = collar.addOrReplaceChild("collar0", CubeListBuilder.create()
                .texOffs(70, 48).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-4.790079f, 0f, 0f, 0.25f, 0f, -1.28f));
        PartDefinition collar1 = collar.addOrReplaceChild("collar1", CubeListBuilder.create()
                .texOffs(70, 40).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-4.0959578f, 0f, 0f, 0.25f, 0f, -0.96f));
        PartDefinition collar2 = collar.addOrReplaceChild("collar2", CubeListBuilder.create()
                .texOffs(132, 37).addBox(-0.5f, -9f, -0.5f, 1, 9, 1),
                PartPose.offsetAndRotation(-2.9859772f, 0f, 0f, 0.25f, 0f, -0.64f));
        PartDefinition collar3 = collar.addOrReplaceChild("collar3", CubeListBuilder.create()
                .texOffs(132, 25).addBox(-0.5f, -11f, -0.5f, 1, 11, 1),
                PartPose.offsetAndRotation(-1.5728328f, 0f, 0f, 0.25f, 0f, -0.32f));
        PartDefinition collar4 = collar.addOrReplaceChild("collar4", CubeListBuilder.create()
                .texOffs(212, 24).addBox(-0.5f, -13f, -0.5f, 1, 13, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.25f, 0f, 0f));
        PartDefinition collar5 = collar.addOrReplaceChild("collar5", CubeListBuilder.create()
                .texOffs(132, 25).addBox(-0.5f, -11f, -0.5f, 1, 11, 1),
                PartPose.offsetAndRotation(1.5728328f, 0f, 0f, 0.25f, 0f, 0.32f));
        PartDefinition collar6 = collar.addOrReplaceChild("collar6", CubeListBuilder.create()
                .texOffs(132, 37).addBox(-0.5f, -9f, -0.5f, 1, 9, 1),
                PartPose.offsetAndRotation(2.9859772f, 0f, 0f, 0.25f, 0f, 0.64f));
        PartDefinition collar7 = collar.addOrReplaceChild("collar7", CubeListBuilder.create()
                .texOffs(70, 40).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(4.0959578f, 0f, 0f, 0.25f, 0f, 0.96f));
        PartDefinition collar8 = collar.addOrReplaceChild("collar8", CubeListBuilder.create()
                .texOffs(70, 48).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(4.790079f, 0f, 0f, 0.25f, 0f, 1.28f));
        PartDefinition head = chest.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(224, 22).addBox(-4f, -11f, -4.5f, 8, 11, 8)
                .texOffs(156, 48).addBox(-5f, -6f, -4f, 1, 2, 4)
                .texOffs(156, 48).addBox(4f, -6f, -4f, 1, 2, 4)
                .texOffs(216, 0).addBox(-5.5f, -12.5f, -2f, 11, 14, 8)
                .texOffs(76, 25).addBox(-6f, -1f, 0f, 12, 8, 6)
                .texOffs(208, 42).addBox(-4.5f, -15f, -3.5f, 1, 4, 1)
                .texOffs(152, 47).addBox(-3f, -17f, -3.5f, 1, 6, 1)
                .texOffs(208, 42).addBox(-1.5f, -15f, -3.5f, 1, 4, 1)
                .texOffs(132, 37).addBox(0f, -20f, -3.5f, 1, 9, 1)
                .texOffs(208, 42).addBox(1.5f, -15f, -3.5f, 1, 4, 1)
                .texOffs(152, 47).addBox(3f, -17f, -3.5f, 1, 6, 1)
                .texOffs(208, 42).addBox(4.5f, -15f, -3.5f, 1, 4, 1)
                .texOffs(0, 49).addBox(-4.5f, -12f, -4f, 9, 1, 1),
                PartPose.offsetAndRotation(0f, -17f, -1f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(30, 40).addBox(-3.5f, 0f, -2.5f, 7, 3, 5),
                PartPose.offsetAndRotation(0f, 0f, -2f, 0f, 0f, 0f));
        PartDefinition halo = head.addOrReplaceChild("halo", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -7f, 5f, 1.5708f, 0f, 0f));
        PartDefinition halo0 = halo.addOrReplaceChild("halo0", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition halo1 = halo.addOrReplaceChild("halo1", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.44879895f, 0f));
        PartDefinition halo2 = halo.addOrReplaceChild("halo2", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0.8975979f, 0f));
        PartDefinition halo3 = halo.addOrReplaceChild("halo3", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.3463968f, 0f));
        PartDefinition halo4 = halo.addOrReplaceChild("halo4", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.7951958f, 0f));
        PartDefinition halo5 = halo.addOrReplaceChild("halo5", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.2439947f, 0f));
        PartDefinition halo6 = halo.addOrReplaceChild("halo6", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 2.6927936f, 0f));
        PartDefinition halo7 = halo.addOrReplaceChild("halo7", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.1415927f, 0f));
        PartDefinition halo8 = halo.addOrReplaceChild("halo8", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 3.5903916f, 0f));
        PartDefinition halo9 = halo.addOrReplaceChild("halo9", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.039191f, 0f));
        PartDefinition halo10 = halo.addOrReplaceChild("halo10", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.4879894f, 0f));
        PartDefinition halo11 = halo.addOrReplaceChild("halo11", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 4.9367886f, 0f));
        PartDefinition halo12 = halo.addOrReplaceChild("halo12", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1)
                .texOffs(216, 42).addBox(-0.5f, -1f, 10.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.385587f, 0f));
        PartDefinition halo13 = halo.addOrReplaceChild("halo13", CubeListBuilder.create()
                .texOffs(242, 50).addBox(-3f, -0.5f, 9.5f, 6, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 5.8343863f, 0f));
        PartDefinition rightArm0 = chest.addOrReplaceChild("right_arm0", CubeListBuilder.create()
                .texOffs(60, 25).addBox(-1f, -1f, -1f, 2, 13, 2)
                .texOffs(166, 48).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(-9f, -15f, 0f, -0.2f, 0f, 0.35f));
        PartDefinition rightArm0Fore = rightArm0.addOrReplaceChild("right_arm0_fore", CubeListBuilder.create()
                .texOffs(166, 48).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(120, 25).addBox(-1.2f, 0f, -0.5f, 1, 12, 1)
                .texOffs(120, 25).addBox(0.2f, 0f, -0.5f, 1, 12, 1)
                .texOffs(30, 48).addBox(-2f, 8f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 13f, 0f, -0.5f, 0f, 0f));
        PartDefinition rightArm0Hand = rightArm0Fore.addOrReplaceChild("right_arm0_hand", CubeListBuilder.create()
                .texOffs(178, 48).addBox(-1.5f, 0f, -1f, 3, 2, 2)
                .texOffs(188, 48).addBox(-2f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-2f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(-0.9f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-0.9f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(0.20000005f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(0.20000005f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(1.3000002f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(1.3000002f, 5f, -1.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm0Chain = rightArm0Fore.addOrReplaceChild("right_arm0_chain", CubeListBuilder.create()
                .texOffs(124, 25).addBox(-1f, 0f, -1f, 2, 10, 2)
                .texOffs(58, 48).addBox(-1.5f, 10f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm0 = chest.addOrReplaceChild("left_arm0", CubeListBuilder.create()
                .texOffs(60, 25).addBox(-1f, -1f, -1f, 2, 13, 2)
                .texOffs(166, 48).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(9f, -15f, 0f, -0.2f, 0f, -0.35f));
        PartDefinition leftArm0Fore = leftArm0.addOrReplaceChild("left_arm0_fore", CubeListBuilder.create()
                .texOffs(166, 48).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(120, 25).addBox(-1.2f, 0f, -0.5f, 1, 12, 1)
                .texOffs(120, 25).addBox(0.2f, 0f, -0.5f, 1, 12, 1)
                .texOffs(30, 48).addBox(-2f, 8f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 13f, 0f, -0.5f, 0f, 0f));
        PartDefinition leftArm0Hand = leftArm0Fore.addOrReplaceChild("left_arm0_hand", CubeListBuilder.create()
                .texOffs(178, 48).addBox(-1.5f, 0f, -1f, 3, 2, 2)
                .texOffs(188, 48).addBox(-2f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-2f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(-0.9f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-0.9f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(0.20000005f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(0.20000005f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(1.3000002f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(1.3000002f, 5f, -1.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm0Chain = leftArm0Fore.addOrReplaceChild("left_arm0_chain", CubeListBuilder.create()
                .texOffs(124, 25).addBox(-1f, 0f, -1f, 2, 10, 2)
                .texOffs(58, 48).addBox(-1.5f, 10f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm1 = chest.addOrReplaceChild("right_arm1", CubeListBuilder.create()
                .texOffs(112, 25).addBox(-1f, -1f, -1f, 2, 11, 2)
                .texOffs(166, 48).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(-9f, -10f, 0f, -0.35000002f, 0f, 0.7f));
        PartDefinition rightArm1Fore = rightArm1.addOrReplaceChild("right_arm1_fore", CubeListBuilder.create()
                .texOffs(166, 48).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(156, 25).addBox(-1.2f, 0f, -0.5f, 1, 10, 1)
                .texOffs(156, 25).addBox(0.2f, 0f, -0.5f, 1, 10, 1)
                .texOffs(30, 48).addBox(-2f, 6f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 11f, 0f, -0.5f, 0f, 0f));
        PartDefinition rightArm1Hand = rightArm1Fore.addOrReplaceChild("right_arm1_hand", CubeListBuilder.create()
                .texOffs(178, 48).addBox(-1.5f, 0f, -1f, 3, 2, 2)
                .texOffs(188, 48).addBox(-2f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-2f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(-0.9f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-0.9f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(0.20000005f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(0.20000005f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(1.3000002f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(1.3000002f, 5f, -1.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm1Chain = rightArm1Fore.addOrReplaceChild("right_arm1_chain", CubeListBuilder.create()
                .texOffs(68, 25).addBox(-1f, 0f, -1f, 2, 13, 2)
                .texOffs(58, 48).addBox(-1.5f, 13f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm1 = chest.addOrReplaceChild("left_arm1", CubeListBuilder.create()
                .texOffs(112, 25).addBox(-1f, -1f, -1f, 2, 11, 2)
                .texOffs(166, 48).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(9f, -10f, 0f, -0.35000002f, 0f, -0.7f));
        PartDefinition leftArm1Fore = leftArm1.addOrReplaceChild("left_arm1_fore", CubeListBuilder.create()
                .texOffs(166, 48).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(156, 25).addBox(-1.2f, 0f, -0.5f, 1, 10, 1)
                .texOffs(156, 25).addBox(0.2f, 0f, -0.5f, 1, 10, 1)
                .texOffs(30, 48).addBox(-2f, 6f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 11f, 0f, -0.5f, 0f, 0f));
        PartDefinition leftArm1Hand = leftArm1Fore.addOrReplaceChild("left_arm1_hand", CubeListBuilder.create()
                .texOffs(178, 48).addBox(-1.5f, 0f, -1f, 3, 2, 2)
                .texOffs(188, 48).addBox(-2f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-2f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(-0.9f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-0.9f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(0.20000005f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(0.20000005f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(1.3000002f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(1.3000002f, 5f, -1.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm1Chain = leftArm1Fore.addOrReplaceChild("left_arm1_chain", CubeListBuilder.create()
                .texOffs(68, 25).addBox(-1f, 0f, -1f, 2, 13, 2)
                .texOffs(58, 48).addBox(-1.5f, 13f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm2 = chest.addOrReplaceChild("right_arm2", CubeListBuilder.create()
                .texOffs(146, 36).addBox(-1f, -1f, -1f, 2, 9, 2)
                .texOffs(166, 48).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(-9f, -5f, 0f, -0.5f, 0f, 1.05f));
        PartDefinition rightArm2Fore = rightArm2.addOrReplaceChild("right_arm2_fore", CubeListBuilder.create()
                .texOffs(166, 48).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(212, 38).addBox(-1.2f, 0f, -0.5f, 1, 8, 1)
                .texOffs(212, 38).addBox(0.2f, 0f, -0.5f, 1, 8, 1)
                .texOffs(30, 48).addBox(-2f, 4f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 9f, 0f, -0.5f, 0f, 0f));
        PartDefinition rightArm2Hand = rightArm2Fore.addOrReplaceChild("right_arm2_hand", CubeListBuilder.create()
                .texOffs(178, 48).addBox(-1.5f, 0f, -1f, 3, 2, 2)
                .texOffs(188, 48).addBox(-2f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-2f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(-0.9f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-0.9f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(0.20000005f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(0.20000005f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(1.3000002f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(1.3000002f, 5f, -1.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm2Chain = rightArm2Fore.addOrReplaceChild("right_arm2_chain", CubeListBuilder.create()
                .texOffs(204, 24).addBox(-1f, 0f, -1f, 2, 16, 2)
                .texOffs(58, 48).addBox(-1.5f, 16f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm2 = chest.addOrReplaceChild("left_arm2", CubeListBuilder.create()
                .texOffs(146, 36).addBox(-1f, -1f, -1f, 2, 9, 2)
                .texOffs(166, 48).addBox(-1.5f, -2f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(9f, -5f, 0f, -0.5f, 0f, -1.05f));
        PartDefinition leftArm2Fore = leftArm2.addOrReplaceChild("left_arm2_fore", CubeListBuilder.create()
                .texOffs(166, 48).addBox(-1.5f, -1f, -1.5f, 3, 2, 3)
                .texOffs(212, 38).addBox(-1.2f, 0f, -0.5f, 1, 8, 1)
                .texOffs(212, 38).addBox(0.2f, 0f, -0.5f, 1, 8, 1)
                .texOffs(30, 48).addBox(-2f, 4f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 9f, 0f, -0.5f, 0f, 0f));
        PartDefinition leftArm2Hand = leftArm2Fore.addOrReplaceChild("left_arm2_hand", CubeListBuilder.create()
                .texOffs(178, 48).addBox(-1.5f, 0f, -1f, 3, 2, 2)
                .texOffs(188, 48).addBox(-2f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-2f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(-0.9f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(-0.9f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(0.20000005f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(0.20000005f, 5f, -1.2f, 1, 2, 1)
                .texOffs(188, 48).addBox(1.3000002f, 2f, -0.5f, 1, 3, 1)
                .texOffs(192, 48).addBox(1.3000002f, 5f, -1.2f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm2Chain = leftArm2Fore.addOrReplaceChild("left_arm2_chain", CubeListBuilder.create()
                .texOffs(204, 24).addBox(-1f, 0f, -1f, 2, 16, 2)
                .texOffs(58, 48).addBox(-1.5f, 16f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "robe" -> root.getChild("body").getChild("robe");
            case "robe2" -> root.getChild("body").getChild("robe").getChild("robe2");
            case "tatter0" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter0");
            case "tatter1" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter1");
            case "tatter2" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter2");
            case "tatter3" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter3");
            case "tatter4" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter4");
            case "tatter5" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter5");
            case "tatter6" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter6");
            case "tatter7" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter7");
            case "tatter8" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter8");
            case "tatter9" -> root.getChild("body").getChild("robe").getChild("robe2").getChild("tatter9");
            case "chest" -> root.getChild("body").getChild("chest");
            case "heart" -> root.getChild("body").getChild("chest").getChild("heart");
            case "collar" -> root.getChild("body").getChild("chest").getChild("collar");
            case "collar0" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar0");
            case "collar1" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar1");
            case "collar2" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar2");
            case "collar3" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar3");
            case "collar4" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar4");
            case "collar5" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar5");
            case "collar6" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar6");
            case "collar7" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar7");
            case "collar8" -> root.getChild("body").getChild("chest").getChild("collar").getChild("collar8");
            case "head" -> root.getChild("body").getChild("chest").getChild("head");
            case "jaw" -> root.getChild("body").getChild("chest").getChild("head").getChild("jaw");
            case "halo" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo");
            case "halo0" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo0");
            case "halo1" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo1");
            case "halo2" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo2");
            case "halo3" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo3");
            case "halo4" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo4");
            case "halo5" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo5");
            case "halo6" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo6");
            case "halo7" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo7");
            case "halo8" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo8");
            case "halo9" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo9");
            case "halo10" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo10");
            case "halo11" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo11");
            case "halo12" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo12");
            case "halo13" -> root.getChild("body").getChild("chest").getChild("head").getChild("halo").getChild("halo13");
            case "right_arm0" -> root.getChild("body").getChild("chest").getChild("right_arm0");
            case "right_arm0_fore" -> root.getChild("body").getChild("chest").getChild("right_arm0").getChild("right_arm0_fore");
            case "right_arm0_hand" -> root.getChild("body").getChild("chest").getChild("right_arm0").getChild("right_arm0_fore").getChild("right_arm0_hand");
            case "right_arm0_chain" -> root.getChild("body").getChild("chest").getChild("right_arm0").getChild("right_arm0_fore").getChild("right_arm0_chain");
            case "left_arm0" -> root.getChild("body").getChild("chest").getChild("left_arm0");
            case "left_arm0_fore" -> root.getChild("body").getChild("chest").getChild("left_arm0").getChild("left_arm0_fore");
            case "left_arm0_hand" -> root.getChild("body").getChild("chest").getChild("left_arm0").getChild("left_arm0_fore").getChild("left_arm0_hand");
            case "left_arm0_chain" -> root.getChild("body").getChild("chest").getChild("left_arm0").getChild("left_arm0_fore").getChild("left_arm0_chain");
            case "right_arm1" -> root.getChild("body").getChild("chest").getChild("right_arm1");
            case "right_arm1_fore" -> root.getChild("body").getChild("chest").getChild("right_arm1").getChild("right_arm1_fore");
            case "right_arm1_hand" -> root.getChild("body").getChild("chest").getChild("right_arm1").getChild("right_arm1_fore").getChild("right_arm1_hand");
            case "right_arm1_chain" -> root.getChild("body").getChild("chest").getChild("right_arm1").getChild("right_arm1_fore").getChild("right_arm1_chain");
            case "left_arm1" -> root.getChild("body").getChild("chest").getChild("left_arm1");
            case "left_arm1_fore" -> root.getChild("body").getChild("chest").getChild("left_arm1").getChild("left_arm1_fore");
            case "left_arm1_hand" -> root.getChild("body").getChild("chest").getChild("left_arm1").getChild("left_arm1_fore").getChild("left_arm1_hand");
            case "left_arm1_chain" -> root.getChild("body").getChild("chest").getChild("left_arm1").getChild("left_arm1_fore").getChild("left_arm1_chain");
            case "right_arm2" -> root.getChild("body").getChild("chest").getChild("right_arm2");
            case "right_arm2_fore" -> root.getChild("body").getChild("chest").getChild("right_arm2").getChild("right_arm2_fore");
            case "right_arm2_hand" -> root.getChild("body").getChild("chest").getChild("right_arm2").getChild("right_arm2_fore").getChild("right_arm2_hand");
            case "right_arm2_chain" -> root.getChild("body").getChild("chest").getChild("right_arm2").getChild("right_arm2_fore").getChild("right_arm2_chain");
            case "left_arm2" -> root.getChild("body").getChild("chest").getChild("left_arm2");
            case "left_arm2_fore" -> root.getChild("body").getChild("chest").getChild("left_arm2").getChild("left_arm2_fore");
            case "left_arm2_hand" -> root.getChild("body").getChild("chest").getChild("left_arm2").getChild("left_arm2_fore").getChild("left_arm2_hand");
            case "left_arm2_chain" -> root.getChild("body").getChild("chest").getChild("left_arm2").getChild("left_arm2_fore").getChild("left_arm2_chain");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
