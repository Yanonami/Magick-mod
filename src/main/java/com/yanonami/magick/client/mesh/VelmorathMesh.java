package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (velmorath): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class VelmorathMesh
{
    private VelmorathMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hips = all.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(322, 37).addBox(-7f, 0f, -4f, 14, 5, 8)
                .texOffs(170, 39).addBox(-7f, -1f, -4f, 14, 2, 8, new CubeDeformation(0.4f))
                .texOffs(220, 34).addBox(-2f, -1.5f, -4.8f, 4, 3, 1)
                .texOffs(282, 49).addBox(-3f, 5f, -3f, 6, 3, 6),
                PartPose.offsetAndRotation(0f, -22f, 0f, 0f, 0f, 0f));
        PartDefinition thighR = hips.addOrReplaceChild("thigh_r", CubeListBuilder.create()
                .texOffs(344, 0).addBox(-3.5f, 0f, -3.5f, 7, 12, 7, new CubeDeformation(0.2f))
                .texOffs(172, 22).addBox(-3f, 11f, -3f, 6, 11, 6),
                PartPose.offsetAndRotation(-5f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition shinR = thighR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(144, 59).addBox(-2.5f, -2f, -4f, 5, 5, 2)
                .texOffs(400, 0).addBox(-3f, 0f, -3f, 6, 13, 6)
                .texOffs(220, 38).addBox(-2.5f, 12f, -2.5f, 5, 8, 5)
                .texOffs(468, 57).addBox(-3f, 12.5f, -3f, 6, 1, 6),
                PartPose.offsetAndRotation(0f, 22f, 0f, 0f, 0f, 0f));
        PartDefinition footR = shinR.addOrReplaceChild("foot_r", CubeListBuilder.create()
                .texOffs(112, 41).addBox(-2.5f, 0f, -4f, 5, 3, 7)
                .texOffs(318, 65).addBox(-1.5f, 1f, -8f, 3, 2, 4),
                PartPose.offsetAndRotation(0f, 20f, 0f, 0f, 0f, 0f));
        PartDefinition thighL = hips.addOrReplaceChild("thigh_l", CubeListBuilder.create()
                .texOffs(372, 0).addBox(-3.5f, 0f, -3.5f, 7, 12, 7, new CubeDeformation(0.2f))
                .texOffs(196, 22).addBox(-3f, 11f, -3f, 6, 11, 6),
                PartPose.offsetAndRotation(5f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition shinL = thighL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(144, 59).addBox(-2.5f, -2f, -4f, 5, 5, 2)
                .texOffs(424, 0).addBox(-3f, 0f, -3f, 6, 13, 6)
                .texOffs(240, 38).addBox(-2.5f, 12f, -2.5f, 5, 8, 5)
                .texOffs(468, 57).addBox(-3f, 12.5f, -3f, 6, 1, 6),
                PartPose.offsetAndRotation(0f, 22f, 0f, 0f, 0f, 0f));
        PartDefinition footL = shinL.addOrReplaceChild("foot_l", CubeListBuilder.create()
                .texOffs(136, 41).addBox(-2.5f, 0f, -4f, 5, 3, 7)
                .texOffs(318, 65).addBox(-1.5f, 1f, -8f, 3, 2, 4),
                PartPose.offsetAndRotation(0f, 20f, 0f, 0f, 0f, 0f));
        PartDefinition torso = hips.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(52, 25).addBox(-5f, -9f, -3.5f, 10, 9, 7)
                .texOffs(322, 19).addBox(-6.5f, -18f, -4.5f, 13, 9, 9)
                .texOffs(292, 0).addBox(-8f, -26f, -5f, 16, 9, 10)
                .texOffs(450, 36).addBox(-2.5f, -35f, -2.5f, 5, 10, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition mantle = torso.addOrReplaceChild("mantle", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -26f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = mantle.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(36, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2),
                PartPose.offsetAndRotation(-0f, 0f, -5.6f, 0.17453292f, 0f, -0.034906585f));
        PartDefinition s1 = mantle.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(160, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2),
                PartPose.offsetAndRotation(-0f, 2.4f, -7f, 0.27925268f, 0f, 0.05235988f));
        PartDefinition s2 = mantle.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(428, 59).addBox(-4f, 0f, -1f, 8, 4, 2),
                PartPose.offsetAndRotation(-0f, 4f, -7.8f, -0.2443461f, 0f, 0f));
        PartDefinition s3 = mantle.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(54, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.959798f, 0f, -3.9597979f, 0.17453292f, 0.7853982f, 0.05235988f));
        PartDefinition s4 = mantle.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(180, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-5.23259f, 2.4f, -4.9497476f, 0.27925268f, 0.7853982f, -0.05235988f));
        PartDefinition s5 = mantle.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(448, 59).addBox(-4f, 0f, -1f, 8, 4, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-5.798276f, 4f, -5.515433f, -0.2443461f, 0.7853982f, 0f));
        PartDefinition s6 = mantle.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(72, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2),
                PartPose.offsetAndRotation(-5.6f, 0f, 2.447838E-7f, 0.17453292f, 1.5707964f, -0.034906585f));
        PartDefinition s7 = mantle.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(258, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2),
                PartPose.offsetAndRotation(-7.4f, 2.4f, 3.0597974E-7f, 0.27925268f, 1.5707964f, 0.05235988f));
        PartDefinition s8 = mantle.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(468, 64).addBox(-4f, 0f, -1f, 8, 4, 2),
                PartPose.offsetAndRotation(-8.2f, 4f, 3.4094884E-7f, -0.2443461f, 1.5707964f, 0f));
        PartDefinition s9 = mantle.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(90, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.9597979f, 0f, 3.959798f, 0.17453292f, 2.3561945f, 0.05235988f));
        PartDefinition s10 = mantle.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(278, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-5.23259f, 2.4f, 4.9497476f, 0.27925268f, 2.3561945f, -0.05235988f));
        PartDefinition s11 = mantle.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(488, 64).addBox(-4f, 0f, -1f, 8, 4, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-5.7982755f, 4f, 5.515433f, -0.2443461f, 2.3561945f, 0f));
        PartDefinition s12 = mantle.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(108, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2),
                PartPose.offsetAndRotation(4.895676E-7f, 0f, 5.6f, 0.17453292f, 3.1415927f, -0.034906585f));
        PartDefinition s13 = mantle.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(298, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2),
                PartPose.offsetAndRotation(6.469286E-7f, 2.4f, 7f, 0.27925268f, 3.1415927f, 0.05235988f));
        PartDefinition s14 = mantle.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(158, 65).addBox(-4f, 0f, -1f, 8, 4, 2),
                PartPose.offsetAndRotation(7.168668E-7f, 4f, 7.8f, -0.2443461f, 3.1415927f, 0f));
        PartDefinition s15 = mantle.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(126, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(3.9597976f, 0f, 3.9597983f, 0.17453292f, 3.9269907f, 0.05235988f));
        PartDefinition s16 = mantle.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(318, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(5.2325897f, 2.4f, 4.949748f, 0.27925268f, 3.9269907f, -0.05235988f));
        PartDefinition s17 = mantle.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(178, 65).addBox(-4f, 0f, -1f, 8, 4, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(5.798275f, 4f, 5.5154333f, -0.2443461f, 3.9269907f, 0f));
        PartDefinition s18 = mantle.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(200, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2),
                PartPose.offsetAndRotation(5.6f, 0f, -6.677933E-8f, 0.17453292f, 4.712389f, -0.034906585f));
        PartDefinition s19 = mantle.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(338, 58).addBox(-4f, -2f, -1.2f, 8, 5, 2),
                PartPose.offsetAndRotation(7.4f, 2.4f, -8.347416E-8f, 0.27925268f, 4.712389f, 0.05235988f));
        PartDefinition s20 = mantle.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(258, 65).addBox(-4f, 0f, -1f, 8, 4, 2),
                PartPose.offsetAndRotation(8.2f, 4f, -9.3014066E-8f, -0.2443461f, 4.712389f, 0f));
        PartDefinition s21 = mantle.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(218, 59).addBox(-3.5f, -3f, -1f, 7, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(3.9597986f, 0f, -3.9597974f, 0.17453292f, 5.497787f, 0.05235988f));
        PartDefinition s22 = mantle.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(16, 59).addBox(-4f, -2f, -1.2f, 8, 5, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(5.232591f, 2.4f, -4.9497466f, 0.27925268f, 5.497787f, -0.05235988f));
        PartDefinition s23 = mantle.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(278, 65).addBox(-4f, 0f, -1f, 8, 4, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(5.7982764f, 4f, -5.515432f, -0.2443461f, 5.497787f, 0f));
        PartDefinition drape0 = mantle.addOrReplaceChild("drape0", CubeListBuilder.create()
                .texOffs(312, 19).addBox(-2.2f, 0f, -0.5f, 4, 18, 1)
                .texOffs(400, 65).addBox(-2.2f, 17f, -0.9f, 4, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-6.4f, 4f, -6.4f, -0.08726646f, 0.2443461f, 0f));
        PartDefinition drape1 = mantle.addOrReplaceChild("drape1", CubeListBuilder.create()
                .texOffs(280, 20).addBox(-2.2f, 0f, -0.5f, 4, 15, 1, new CubeDeformation(0.1f))
                .texOffs(410, 65).addBox(-2.2f, 14f, -0.9f, 4, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.2f, 4f, -6.9f, -0.08726646f, 0.12217305f, 0f));
        PartDefinition drape2 = mantle.addOrReplaceChild("drape2", CubeListBuilder.create()
                .texOffs(130, 25).addBox(-2.2f, 0f, -0.5f, 4, 11, 1)
                .texOffs(420, 65).addBox(-2.2f, 10f, -0.9f, 4, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 4f, -7.4f, -0.08726646f, 0f, 0f));
        PartDefinition drape3 = mantle.addOrReplaceChild("drape3", CubeListBuilder.create()
                .texOffs(306, 49).addBox(-2.2f, 0f, -0.5f, 4, 8, 1, new CubeDeformation(0.1f))
                .texOffs(430, 65).addBox(-2.2f, 7f, -0.9f, 4, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(3.2f, 4f, -6.9f, -0.08726646f, -0.12217305f, 0f));
        PartDefinition drape4 = mantle.addOrReplaceChild("drape4", CubeListBuilder.create()
                .texOffs(344, 65).addBox(-2.2f, 0f, -0.5f, 4, 5, 1)
                .texOffs(440, 65).addBox(-2.2f, 4f, -0.9f, 4, 4, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(6.4f, 4f, -6.4f, -0.08726646f, -0.2443461f, 0f));
        PartDefinition s24 = torso.addOrReplaceChild("s24", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-11.5f, -25.5f, 4f, 0f, 0.41887903f, -0.17453292f));
        PartDefinition jawUpR = s24.addOrReplaceChild("jaw_up_r", CubeListBuilder.create()
                .texOffs(466, 19).addBox(-5f, -5f, -11f, 10, 5, 12)
                .texOffs(470, 49).addBox(-4f, -4f, -14f, 8, 4, 4)
                .texOffs(52, 41).addBox(-3.5f, -6.5f, -8f, 7, 2, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition s25 = jawUpR.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, -6f, 0.5235988f, 0f, 0f));
        PartDefinition s26 = jawUpR.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, -3f, 0.5235988f, 0f, 0f));
        PartDefinition s27 = jawUpR.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0.5235988f, 0f, 0f));
        PartDefinition jawLowR = s24.addOrReplaceChild("jaw_low_r", CubeListBuilder.create()
                .texOffs(366, 36).addBox(-4.5f, 0f, -11f, 9, 3, 12)
                .texOffs(384, 59).addBox(-3.5f, 0f, -14.5f, 7, 2, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s28 = jawUpR.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-3.2f, -0.5f, -13.3f, -0.13962634f, 0f, -0.11170107f));
        PartDefinition s29 = jawLowR.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-2.88f, 0.5f, -13.8f, 0.17453292f, 0f, 0.11170107f));
        PartDefinition s30 = jawUpR.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-1.6f, -0.5f, -13.3f, -0.13962634f, 0f, -0.055850536f));
        PartDefinition s31 = jawLowR.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-1.44f, 0.5f, -13.8f, 0.17453292f, 0f, 0.055850536f));
        PartDefinition s32 = jawUpR.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -0.5f, -13.3f, -0.13962634f, 0f, 0f));
        PartDefinition s33 = jawLowR.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0.5f, -13.8f, 0.17453292f, 0f, -0f));
        PartDefinition s34 = jawUpR.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(1.6f, -0.5f, -13.3f, -0.13962634f, 0f, 0.055850536f));
        PartDefinition s35 = jawLowR.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(1.44f, 0.5f, -13.8f, 0.17453292f, 0f, -0.055850536f));
        PartDefinition s36 = jawUpR.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(3.2f, -0.5f, -13.3f, -0.13962634f, 0f, 0.11170107f));
        PartDefinition s37 = jawLowR.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(2.88f, 0.5f, -13.8f, 0.17453292f, 0f, -0.11170107f));
        PartDefinition s38 = jawUpR.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-4.5f, -0.5f, -10f, 0f, 0f, 0.13962634f));
        PartDefinition s39 = jawLowR.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-4f, 0.5f, -8.5f, 0f, 0f, -0.17453292f));
        PartDefinition s40 = jawUpR.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-4.5f, -0.5f, -7f, 0f, 0f, 0.13962634f));
        PartDefinition s41 = jawLowR.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-4f, 0.5f, -5.5f, 0f, 0f, -0.17453292f));
        PartDefinition s42 = jawUpR.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-4.5f, -0.5f, -4f, 0f, 0f, 0.13962634f));
        PartDefinition s43 = jawLowR.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-4f, 0.5f, -2.5f, 0f, 0f, -0.17453292f));
        PartDefinition s44 = jawUpR.addOrReplaceChild("s44", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(4.5f, -0.5f, -10f, 0f, 0f, -0.13962634f));
        PartDefinition s45 = jawLowR.addOrReplaceChild("s45", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(4f, 0.5f, -8.5f, 0f, 0f, 0.17453292f));
        PartDefinition s46 = jawUpR.addOrReplaceChild("s46", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(4.5f, -0.5f, -7f, 0f, 0f, -0.13962634f));
        PartDefinition s47 = jawLowR.addOrReplaceChild("s47", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(4f, 0.5f, -5.5f, 0f, 0f, 0.17453292f));
        PartDefinition s48 = jawUpR.addOrReplaceChild("s48", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4.5f, -0.5f, -4f, 0f, 0f, -0.13962634f));
        PartDefinition s49 = jawLowR.addOrReplaceChild("s49", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4f, 0.5f, -2.5f, 0f, 0f, 0.17453292f));
        PartDefinition s50 = torso.addOrReplaceChild("s50", CubeListBuilder.create(),
                PartPose.offsetAndRotation(11.5f, -25.5f, 4f, 0f, -0.41887903f, 0.17453292f));
        PartDefinition jawUpL = s50.addOrReplaceChild("jaw_up_l", CubeListBuilder.create()
                .texOffs(236, 21).addBox(-5f, -5f, -11f, 10, 5, 12)
                .texOffs(16, 51).addBox(-4f, -4f, -14f, 8, 4, 4)
                .texOffs(82, 41).addBox(-3.5f, -6.5f, -8f, 7, 2, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.13962634f, 0f, 0f));
        PartDefinition s51 = jawUpL.addOrReplaceChild("s51", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, -6f, 0.5235988f, 0f, 0f));
        PartDefinition s52 = jawUpL.addOrReplaceChild("s52", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, -3f, 0.5235988f, 0f, 0f));
        PartDefinition s53 = jawUpL.addOrReplaceChild("s53", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0.5235988f, 0f, 0f));
        PartDefinition jawLowL = s50.addOrReplaceChild("jaw_low_l", CubeListBuilder.create()
                .texOffs(408, 36).addBox(-4.5f, 0f, -11f, 9, 3, 12)
                .texOffs(406, 59).addBox(-3.5f, 0f, -14.5f, 7, 2, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.20943952f, 0f, 0f));
        PartDefinition s54 = jawUpL.addOrReplaceChild("s54", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-3.2f, -0.5f, -13.3f, -0.13962634f, 0f, -0.11170107f));
        PartDefinition s55 = jawLowL.addOrReplaceChild("s55", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-2.88f, 0.5f, -13.8f, 0.17453292f, 0f, 0.11170107f));
        PartDefinition s56 = jawUpL.addOrReplaceChild("s56", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-1.6f, -0.5f, -13.3f, -0.13962634f, 0f, -0.055850536f));
        PartDefinition s57 = jawLowL.addOrReplaceChild("s57", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-1.44f, 0.5f, -13.8f, 0.17453292f, 0f, 0.055850536f));
        PartDefinition s58 = jawUpL.addOrReplaceChild("s58", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -0.5f, -13.3f, -0.13962634f, 0f, 0f));
        PartDefinition s59 = jawLowL.addOrReplaceChild("s59", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 0.5f, -13.8f, 0.17453292f, 0f, -0f));
        PartDefinition s60 = jawUpL.addOrReplaceChild("s60", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(1.6f, -0.5f, -13.3f, -0.13962634f, 0f, 0.055850536f));
        PartDefinition s61 = jawLowL.addOrReplaceChild("s61", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(1.44f, 0.5f, -13.8f, 0.17453292f, 0f, -0.055850536f));
        PartDefinition s62 = jawUpL.addOrReplaceChild("s62", CubeListBuilder.create()
                .texOffs(16, 43).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(3.2f, -0.5f, -13.3f, -0.13962634f, 0f, 0.11170107f));
        PartDefinition s63 = jawLowL.addOrReplaceChild("s63", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(2.88f, 0.5f, -13.8f, 0.17453292f, 0f, -0.11170107f));
        PartDefinition s64 = jawUpL.addOrReplaceChild("s64", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-4.5f, -0.5f, -10f, 0f, 0f, 0.13962634f));
        PartDefinition s65 = jawLowL.addOrReplaceChild("s65", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-4f, 0.5f, -8.5f, 0f, 0f, -0.17453292f));
        PartDefinition s66 = jawUpL.addOrReplaceChild("s66", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-4.5f, -0.5f, -7f, 0f, 0f, 0.13962634f));
        PartDefinition s67 = jawLowL.addOrReplaceChild("s67", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-4f, 0.5f, -5.5f, 0f, 0f, -0.17453292f));
        PartDefinition s68 = jawUpL.addOrReplaceChild("s68", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-4.5f, -0.5f, -4f, 0f, 0f, 0.13962634f));
        PartDefinition s69 = jawLowL.addOrReplaceChild("s69", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-4f, 0.5f, -2.5f, 0f, 0f, -0.17453292f));
        PartDefinition s70 = jawUpL.addOrReplaceChild("s70", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(4.5f, -0.5f, -10f, 0f, 0f, -0.13962634f));
        PartDefinition s71 = jawLowL.addOrReplaceChild("s71", CubeListBuilder.create()
                .texOffs(508, 63).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(4f, 0.5f, -8.5f, 0f, 0f, 0.17453292f));
        PartDefinition s72 = jawUpL.addOrReplaceChild("s72", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(4.5f, -0.5f, -7f, 0f, 0f, -0.13962634f));
        PartDefinition s73 = jawLowL.addOrReplaceChild("s73", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(4f, 0.5f, -5.5f, 0f, 0f, 0.17453292f));
        PartDefinition s74 = jawUpL.addOrReplaceChild("s74", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4.5f, -0.5f, -4f, 0f, 0f, -0.13962634f));
        PartDefinition s75 = jawLowL.addOrReplaceChild("s75", CubeListBuilder.create()
                .texOffs(20, 38).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4f, 0.5f, -2.5f, 0f, 0f, 0.17453292f));
        PartDefinition lure0 = torso.addOrReplaceChild("lure0", CubeListBuilder.create()
                .texOffs(220, 22).addBox(-1.5f, -9f, -1.5f, 3, 9, 3),
                PartPose.offsetAndRotation(0f, -20f, 5f, 0f, 0f, 0f));
        PartDefinition lure1 = lure0.addOrReplaceChild("lure1", CubeListBuilder.create()
                .texOffs(220, 22).addBox(-1.5f, -9f, -1.5f, 3, 9, 3, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.0837758f, 0f, 0f));
        PartDefinition s76 = lure1.addOrReplaceChild("s76", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -5f, 0.6f, -1.0471976f, 0f, 0f));
        PartDefinition lure2 = lure1.addOrReplaceChild("lure2", CubeListBuilder.create()
                .texOffs(220, 22).addBox(-1.5f, -9f, -1.5f, 3, 9, 3, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, -0.034906585f, 0f, 0f));
        PartDefinition lure3 = lure2.addOrReplaceChild("lure3", CubeListBuilder.create()
                .texOffs(496, 36).addBox(-1f, -9f, -1f, 2, 9, 2, new CubeDeformation(-0.089999996f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.2443461f, 0f, 0f));
        PartDefinition s77 = lure3.addOrReplaceChild("s77", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -5f, 0.6f, -1.0471976f, 0f, 0f));
        PartDefinition lure4 = lure3.addOrReplaceChild("lure4", CubeListBuilder.create()
                .texOffs(496, 36).addBox(-1f, -9f, -1f, 2, 9, 2, new CubeDeformation(-0.12f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.41887903f, 0f, 0f));
        PartDefinition lure5 = lure4.addOrReplaceChild("lure5", CubeListBuilder.create()
                .texOffs(496, 36).addBox(-1f, -9f, -1f, 2, 9, 2, new CubeDeformation(-0.14999999f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.5235988f, 0f, 0f));
        PartDefinition s78 = lure5.addOrReplaceChild("s78", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -5f, 0.6f, -1.0471976f, 0f, 0f));
        PartDefinition lure6 = lure5.addOrReplaceChild("lure6", CubeListBuilder.create()
                .texOffs(496, 36).addBox(-1f, -9f, -1f, 2, 9, 2, new CubeDeformation(-0.17999999f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.55850536f, 0f, 0f));
        PartDefinition lure7 = lure6.addOrReplaceChild("lure7", CubeListBuilder.create()
                .texOffs(496, 36).addBox(-1f, -9f, -1f, 2, 9, 2, new CubeDeformation(-0.21f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.5235988f, 0f, 0f));
        PartDefinition s79 = lure7.addOrReplaceChild("s79", CubeListBuilder.create()
                .texOffs(450, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -5f, 0.6f, -1.0471976f, 0f, 0f));
        PartDefinition lure8 = lure7.addOrReplaceChild("lure8", CubeListBuilder.create()
                .texOffs(496, 36).addBox(-1f, -9f, -1f, 2, 9, 2, new CubeDeformation(-0.24f)),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0.41887903f, 0f, 0f));
        PartDefinition lantern = lure8.addOrReplaceChild("lantern", CubeListBuilder.create()
                .texOffs(24, 38).addBox(-0.5f, 0f, -0.5f, 1, 3, 1)
                .texOffs(298, 65).addBox(-2.5f, 3f, -2.5f, 5, 1, 5)
                .texOffs(20, 42).addBox(-3.5f, 4f, -3.5f, 7, 2, 7)
                .texOffs(508, 0).addBox(-3.5f, 6f, -3.5f, 1, 10, 1)
                .texOffs(508, 0).addBox(-3.5f, 6f, 2.5f, 1, 10, 1)
                .texOffs(508, 0).addBox(2.5f, 6f, -3.5f, 1, 10, 1)
                .texOffs(508, 0).addBox(2.5f, 6f, 2.5f, 1, 10, 1)
                .texOffs(86, 25).addBox(-3f, 6f, -3f, 6, 10, 6)
                .texOffs(316, 50).addBox(-3.5f, 16f, -3.5f, 7, 1, 7)
                .texOffs(388, 65).addBox(-1.5f, 17f, -1.5f, 3, 2, 3)
                .texOffs(494, 56).addBox(-1f, 10f, -1f, 2, 6, 2)
                .texOffs(130, 37).addBox(-1f, 7.6f, -1f, 2, 2, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -8.6f, 0f, 0f, 0f, 0f));
        PartDefinition head = torso.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-6f, -12f, -2f, 12, 12, 8)
                .texOffs(172, 0).addBox(-5f, -13f, -1f, 10, 14, 8, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, -34f, -1f, 0f, 0f, 0f));
        PartDefinition sun = head.addOrReplaceChild("sun", CubeListBuilder.create()
                .texOffs(452, 51).addBox(-3f, -3f, -1f, 6, 6, 2),
                PartPose.offsetAndRotation(0f, -6.5f, -3f, 0f, 0f, 0f));
        PartDefinition s80 = sun.addOrReplaceChild("s80", CubeListBuilder.create()
                .texOffs(0, 52).addBox(-3f, -3f, -1f, 6, 6, 2),
                PartPose.offsetAndRotation(0f, 0f, 0.1f, 0f, 0f, 0.7853982f));
        PartDefinition flame0 = sun.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(504, 36).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(0f, -3f, 0.4f, 0f, 0f, 0f));
        PartDefinition flame1 = sun.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(250, 59).addBox(-1.5f, -6f, -0.5f, 3, 6, 1),
                PartPose.offsetAndRotation(1.5f, -2.598076f, 0.4f, 0f, 0f, 0.5235988f));
        PartDefinition flame2 = sun.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(504, 36).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(2.5980763f, -1.4999999f, 0.4f, 0f, 0f, 1.0471976f));
        PartDefinition flame3 = sun.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(250, 59).addBox(-1.5f, -6f, -0.5f, 3, 6, 1),
                PartPose.offsetAndRotation(3f, 1.3113417E-7f, 0.4f, 0f, 0f, 1.5707964f));
        PartDefinition flame4 = sun.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(504, 36).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(2.598076f, 1.5000001f, 0.4f, 0f, 0f, 2.0943952f));
        PartDefinition flame5 = sun.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(250, 59).addBox(-1.5f, -6f, -0.5f, 3, 6, 1),
                PartPose.offsetAndRotation(1.5000001f, 2.598076f, 0.4f, 0f, 0f, 2.6179938f));
        PartDefinition flame6 = sun.addOrReplaceChild("flame6", CubeListBuilder.create()
                .texOffs(504, 36).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(-2.6226834E-7f, 3f, 0.4f, 0f, 0f, 3.1415927f));
        PartDefinition flame7 = sun.addOrReplaceChild("flame7", CubeListBuilder.create()
                .texOffs(250, 59).addBox(-1.5f, -6f, -0.5f, 3, 6, 1),
                PartPose.offsetAndRotation(-1.5f, 2.5980763f, 0.4f, 0f, 0f, 3.6651914f));
        PartDefinition flame8 = sun.addOrReplaceChild("flame8", CubeListBuilder.create()
                .texOffs(504, 36).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(-2.5980763f, 1.4999996f, 0.4f, 0f, 0f, 4.1887903f));
        PartDefinition flame9 = sun.addOrReplaceChild("flame9", CubeListBuilder.create()
                .texOffs(250, 59).addBox(-1.5f, -6f, -0.5f, 3, 6, 1),
                PartPose.offsetAndRotation(-3f, -3.577464E-8f, 0.4f, 0f, 0f, 4.712389f));
        PartDefinition flame10 = sun.addOrReplaceChild("flame10", CubeListBuilder.create()
                .texOffs(504, 36).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(-2.5980763f, -1.4999998f, 0.4f, 0f, 0f, 5.2359877f));
        PartDefinition flame11 = sun.addOrReplaceChild("flame11", CubeListBuilder.create()
                .texOffs(250, 59).addBox(-1.5f, -6f, -0.5f, 3, 6, 1),
                PartPose.offsetAndRotation(-1.5000005f, -2.5980759f, 0.4f, 0f, 0f, 5.7595863f));
        PartDefinition maskR = head.addOrReplaceChild("mask_r", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-8.6f, -5f, -3.6f, 0f, 0f, 0f));
        PartDefinition s81 = maskR.addOrReplaceChild("s81", CubeListBuilder.create()
                .texOffs(448, 0).addBox(-0.4f, -9.5f, -2f, 9, 18, 1)
                .texOffs(468, 0).addBox(-0.4f, -9.5f, -1.2f, 9, 18, 1, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(0f, 0.6f, 0f, 0f, 0f, -0.08726646f));
        PartDefinition maskL = head.addOrReplaceChild("mask_l", CubeListBuilder.create(),
                PartPose.offsetAndRotation(8.6f, -5f, -3.6f, 0f, 0f, 0f));
        PartDefinition s82 = maskL.addOrReplaceChild("s82", CubeListBuilder.create()
                .texOffs(488, 0).addBox(-8.6f, -9.5f, -2.4f, 9, 18, 1)
                .texOffs(292, 19).addBox(-8.6f, -9.5f, -1.6f, 9, 18, 1, new CubeDeformation(0.12f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.08726646f));
        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(418, 19).addBox(-6.5f, -5f, -5.5f, 13, 6, 11)
                .texOffs(366, 19).addBox(-7f, -3f, -6f, 14, 5, 12, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -15.5f, 1.4f, 0f, 0f, 0f));
        PartDefinition horn00 = hat.addOrReplaceChild("horn0_0", CubeListBuilder.create()
                .texOffs(470, 36).addBox(-3.5f, -7f, -3f, 7, 7, 6),
                PartPose.offsetAndRotation(-3.6f, -3.4f, -2.2f, 0.13962634f, 0f, -0.4537856f));
        PartDefinition horn01 = horn00.addOrReplaceChild("horn0_1", CubeListBuilder.create()
                .texOffs(260, 38).addBox(-3f, -7f, -2.5f, 6, 7, 5),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, -0.57595867f));
        PartDefinition horn02 = horn01.addOrReplaceChild("horn0_2", CubeListBuilder.create()
                .texOffs(496, 47).addBox(-2f, -6f, -1.5f, 4, 6, 3),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, -0.57595867f));
        PartDefinition horn03 = horn02.addOrReplaceChild("horn0_3", CubeListBuilder.create()
                .texOffs(502, 56).addBox(-1.5f, -5f, -1f, 3, 5, 2),
                PartPose.offsetAndRotation(0f, -5.2f, 0f, 0f, 0f, -0.57595867f));
        PartDefinition bell0 = horn03.addOrReplaceChild("bell0", CubeListBuilder.create()
                .texOffs(332, 65).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0f, 0f, 0f));
        PartDefinition horn10 = hat.addOrReplaceChild("horn1_0", CubeListBuilder.create()
                .texOffs(470, 36).addBox(-3.5f, -7f, -3f, 7, 7, 6),
                PartPose.offsetAndRotation(3.6f, -3.4f, -2.2f, 0.13962634f, 0f, 0.4537856f));
        PartDefinition horn11 = horn10.addOrReplaceChild("horn1_1", CubeListBuilder.create()
                .texOffs(260, 38).addBox(-3f, -7f, -2.5f, 6, 7, 5),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, 0.57595867f));
        PartDefinition horn12 = horn11.addOrReplaceChild("horn1_2", CubeListBuilder.create()
                .texOffs(496, 47).addBox(-2f, -6f, -1.5f, 4, 6, 3),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, 0.57595867f));
        PartDefinition horn13 = horn12.addOrReplaceChild("horn1_3", CubeListBuilder.create()
                .texOffs(502, 56).addBox(-1.5f, -5f, -1f, 3, 5, 2),
                PartPose.offsetAndRotation(0f, -5.2f, 0f, 0f, 0f, 0.57595867f));
        PartDefinition bell1 = horn13.addOrReplaceChild("bell1", CubeListBuilder.create()
                .texOffs(332, 65).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0f, 0f, 0f));
        PartDefinition horn20 = hat.addOrReplaceChild("horn2_0", CubeListBuilder.create()
                .texOffs(470, 36).addBox(-3.5f, -7f, -3f, 7, 7, 6),
                PartPose.offsetAndRotation(-2.4f, -3.4f, 2.6f, -0.27925268f, 0f, -0.13962634f));
        PartDefinition horn21 = horn20.addOrReplaceChild("horn2_1", CubeListBuilder.create()
                .texOffs(260, 38).addBox(-3f, -7f, -2.5f, 6, 7, 5),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, -0.4537856f));
        PartDefinition horn22 = horn21.addOrReplaceChild("horn2_2", CubeListBuilder.create()
                .texOffs(496, 47).addBox(-2f, -6f, -1.5f, 4, 6, 3),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, -0.4537856f));
        PartDefinition horn23 = horn22.addOrReplaceChild("horn2_3", CubeListBuilder.create()
                .texOffs(502, 56).addBox(-1.5f, -5f, -1f, 3, 5, 2),
                PartPose.offsetAndRotation(0f, -5.2f, 0f, 0f, 0f, -0.4537856f));
        PartDefinition bell2 = horn23.addOrReplaceChild("bell2", CubeListBuilder.create()
                .texOffs(332, 65).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0f, 0f, 0f));
        PartDefinition horn30 = hat.addOrReplaceChild("horn3_0", CubeListBuilder.create()
                .texOffs(470, 36).addBox(-3.5f, -7f, -3f, 7, 7, 6),
                PartPose.offsetAndRotation(2.4f, -3.4f, 2.6f, -0.27925268f, 0f, 0.13962634f));
        PartDefinition horn31 = horn30.addOrReplaceChild("horn3_1", CubeListBuilder.create()
                .texOffs(260, 38).addBox(-3f, -7f, -2.5f, 6, 7, 5),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, 0.4537856f));
        PartDefinition horn32 = horn31.addOrReplaceChild("horn3_2", CubeListBuilder.create()
                .texOffs(496, 47).addBox(-2f, -6f, -1.5f, 4, 6, 3),
                PartPose.offsetAndRotation(0f, -6.2f, 0f, 0f, 0f, 0.4537856f));
        PartDefinition horn33 = horn32.addOrReplaceChild("horn3_3", CubeListBuilder.create()
                .texOffs(502, 56).addBox(-1.5f, -5f, -1f, 3, 5, 2),
                PartPose.offsetAndRotation(0f, -5.2f, 0f, 0f, 0f, 0.4537856f));
        PartDefinition bell3 = horn33.addOrReplaceChild("bell3", CubeListBuilder.create()
                .texOffs(332, 65).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0f, 0f, 0f));
        PartDefinition halo = head.addOrReplaceChild("halo", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -9f, 9f, 0f, 0f, 0f));
        PartDefinition s83 = halo.addOrReplaceChild("s83", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(0f, -19f, 0f, 0f, 0f, 0f));
        PartDefinition s84 = halo.addOrReplaceChild("s84", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(3.7067163f, -18.63492f, 0f, 0f, 0f, 0.19634955f));
        PartDefinition s85 = halo.addOrReplaceChild("s85", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(7.2709856f, -17.55371f, 0f, 0f, 0f, 0.3926991f));
        PartDefinition s86 = halo.addOrReplaceChild("s86", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(10.555835f, -15.797923f, 0f, 0f, 0f, 0.5890486f));
        PartDefinition s87 = halo.addOrReplaceChild("s87", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(13.435029f, -13.435028f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s88 = halo.addOrReplaceChild("s88", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(15.797922f, -10.555835f, 0f, 0f, 0f, 0.9817477f));
        PartDefinition s89 = halo.addOrReplaceChild("s89", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(17.55371f, -7.270985f, 0f, 0f, 0f, 1.1780972f));
        PartDefinition s90 = halo.addOrReplaceChild("s90", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(18.63492f, -3.7067168f, 0f, 0f, 0f, 1.3744467f));
        PartDefinition s91 = halo.addOrReplaceChild("s91", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(19f, 8.305164E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s92 = halo.addOrReplaceChild("s92", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(18.63492f, 3.7067163f, 0f, 0f, 0f, 1.7671459f));
        PartDefinition s93 = halo.addOrReplaceChild("s93", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(17.55371f, 7.2709846f, 0f, 0f, 0f, 1.9634954f));
        PartDefinition s94 = halo.addOrReplaceChild("s94", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(15.797923f, 10.555833f, 0f, 0f, 0f, 2.1598449f));
        PartDefinition s95 = halo.addOrReplaceChild("s95", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(13.435029f, 13.435029f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s96 = halo.addOrReplaceChild("s96", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(10.555833f, 15.797923f, 0f, 0f, 0f, 2.552544f));
        PartDefinition s97 = halo.addOrReplaceChild("s97", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(7.2709866f, 17.55371f, 0f, 0f, 0f, 2.7488935f));
        PartDefinition s98 = halo.addOrReplaceChild("s98", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(3.706716f, 18.63492f, 0f, 0f, 0f, 2.9452431f));
        PartDefinition s99 = halo.addOrReplaceChild("s99", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-1.6610328E-6f, 19f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s100 = halo.addOrReplaceChild("s100", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-3.7067149f, 18.63492f, 0f, 0f, 0f, 3.3379421f));
        PartDefinition s101 = halo.addOrReplaceChild("s101", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-7.2709856f, 17.55371f, 0f, 0f, 0f, 3.5342917f));
        PartDefinition s102 = halo.addOrReplaceChild("s102", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-10.555836f, 15.797922f, 0f, 0f, 0f, 3.7306414f));
        PartDefinition s103 = halo.addOrReplaceChild("s103", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-13.435028f, 13.43503f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s104 = halo.addOrReplaceChild("s104", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-15.79792f, 10.555838f, 0f, 0f, 0f, 4.12334f));
        PartDefinition s105 = halo.addOrReplaceChild("s105", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-17.55371f, 7.270988f, 0f, 0f, 0f, 4.3196898f));
        PartDefinition s106 = halo.addOrReplaceChild("s106", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-18.63492f, 3.7067175f, 0f, 0f, 0f, 4.5160394f));
        PartDefinition s107 = halo.addOrReplaceChild("s107", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-19f, -2.2657272E-7f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s108 = halo.addOrReplaceChild("s108", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-18.63492f, -3.7067177f, 0f, 0f, 0f, 4.9087386f));
        PartDefinition s109 = halo.addOrReplaceChild("s109", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-17.553709f, -7.2709885f, 0f, 0f, 0f, 5.105088f));
        PartDefinition s110 = halo.addOrReplaceChild("s110", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-15.797925f, -10.555831f, 0f, 0f, 0f, 5.3014374f));
        PartDefinition s111 = halo.addOrReplaceChild("s111", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-13.435031f, -13.435027f, 0f, 0f, 0f, 5.497787f));
        PartDefinition s112 = halo.addOrReplaceChild("s112", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-10.555836f, -15.797922f, 0f, 0f, 0f, 5.6941366f));
        PartDefinition s113 = halo.addOrReplaceChild("s113", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1),
                PartPose.offsetAndRotation(-7.270985f, -17.55371f, 0f, 0f, 0f, 5.8904862f));
        PartDefinition s114 = halo.addOrReplaceChild("s114", CubeListBuilder.create()
                .texOffs(40, 66).addBox(-2f, -1f, -0.5f, 4, 2, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-3.7067144f, -18.63492f, 0f, 0f, 0f, 6.086836f));
        PartDefinition s115 = halo.addOrReplaceChild("s115", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -15.5f, 0f, 0f, 0f, 0f));
        PartDefinition s116 = halo.addOrReplaceChild("s116", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(3.7093928f, -15.049598f, 0f, 0f, 0f, 0.24166097f));
        PartDefinition s117 = halo.addOrReplaceChild("s117", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(7.203209f, -13.724568f, 0f, 0f, 0f, 0.48332193f));
        PartDefinition s118 = halo.addOrReplaceChild("s118", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(10.278401f, -11.601916f, 0f, 0f, 0f, 0.7249829f));
        PartDefinition s119 = halo.addOrReplaceChild("s119", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(12.756249f, -8.805004f, 0f, 0f, 0f, 0.96664387f));
        PartDefinition s120 = halo.addOrReplaceChild("s120", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(14.492752f, -5.4963756f, 0f, 0f, 0f, 1.2083049f));
        PartDefinition s121 = halo.addOrReplaceChild("s121", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(15.386988f, -1.8683187f, 0f, 0f, 0f, 1.4499658f));
        PartDefinition s122 = halo.addOrReplaceChild("s122", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(15.386988f, 1.8683181f, 0f, 0f, 0f, 1.6916268f));
        PartDefinition s123 = halo.addOrReplaceChild("s123", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(14.492752f, 5.496375f, 0f, 0f, 0f, 1.9332877f));
        PartDefinition s124 = halo.addOrReplaceChild("s124", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(12.75625f, 8.805003f, 0f, 0f, 0f, 2.1749487f));
        PartDefinition s125 = halo.addOrReplaceChild("s125", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(10.2784f, 11.601917f, 0f, 0f, 0f, 2.4166098f));
        PartDefinition s126 = halo.addOrReplaceChild("s126", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(7.203211f, 13.724567f, 0f, 0f, 0f, 2.6582706f));
        PartDefinition s127 = halo.addOrReplaceChild("s127", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(3.709393f, 15.049598f, 0f, 0f, 0f, 2.8999317f));
        PartDefinition s128 = halo.addOrReplaceChild("s128", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-1.3550531E-6f, 15.5f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s129 = halo.addOrReplaceChild("s129", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-3.709392f, 15.049599f, 0f, 0f, 0f, 3.3832536f));
        PartDefinition s130 = halo.addOrReplaceChild("s130", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-7.20321f, 13.724568f, 0f, 0f, 0f, 3.6249146f));
        PartDefinition s131 = halo.addOrReplaceChild("s131", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-10.2784f, 11.601917f, 0f, 0f, 0f, 3.8665755f));
        PartDefinition s132 = halo.addOrReplaceChild("s132", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-12.7562475f, 8.805007f, 0f, 0f, 0f, 4.1082363f));
        PartDefinition s133 = halo.addOrReplaceChild("s133", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-14.492751f, 5.496378f, 0f, 0f, 0f, 4.3498974f));
        PartDefinition s134 = halo.addOrReplaceChild("s134", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-15.386988f, 1.8683192f, 0f, 0f, 0f, 4.5915585f));
        PartDefinition s135 = halo.addOrReplaceChild("s135", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-15.386988f, -1.8683195f, 0f, 0f, 0f, 4.8332195f));
        PartDefinition s136 = halo.addOrReplaceChild("s136", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-14.492751f, -5.496378f, 0f, 0f, 0f, 5.0748806f));
        PartDefinition s137 = halo.addOrReplaceChild("s137", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-12.756252f, -8.805001f, 0f, 0f, 0f, 5.316541f));
        PartDefinition s138 = halo.addOrReplaceChild("s138", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-10.278402f, -11.601915f, 0f, 0f, 0f, 5.5582023f));
        PartDefinition s139 = halo.addOrReplaceChild("s139", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-7.2032094f, -13.724568f, 0f, 0f, 0f, 5.7998633f));
        PartDefinition s140 = halo.addOrReplaceChild("s140", CubeListBuilder.create()
                .texOffs(280, 36).addBox(-2f, -0.5f, -0.5f, 4, 1, 1, new CubeDeformation(-0.09f)),
                PartPose.offsetAndRotation(-3.7093916f, -15.049599f, 0f, 0f, 0f, 6.0415244f));
        PartDefinition s141 = halo.addOrReplaceChild("s141", CubeListBuilder.create()
                .texOffs(164, 23).addBox(-1f, -11f, -0.5f, 2, 11, 1),
                PartPose.offsetAndRotation(0f, -19.5f, 0f, 0f, 0f, 0f));
        PartDefinition s142 = halo.addOrReplaceChild("s142", CubeListBuilder.create()
                .texOffs(454, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(5.0469713f, -18.835554f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition s143 = halo.addOrReplaceChild("s143", CubeListBuilder.create()
                .texOffs(508, 11).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(9.75f, -16.887495f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s144 = halo.addOrReplaceChild("s144", CubeListBuilder.create()
                .texOffs(458, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(13.788583f, -13.788582f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s145 = halo.addOrReplaceChild("s145", CubeListBuilder.create()
                .texOffs(232, 22).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(16.887495f, -9.749999f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s146 = halo.addOrReplaceChild("s146", CubeListBuilder.create()
                .texOffs(462, 65).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(18.835554f, -5.046972f, 0f, 0f, 0f, 1.3089969f));
        PartDefinition s147 = halo.addOrReplaceChild("s147", CubeListBuilder.create()
                .texOffs(20, 26).addBox(-1f, -11f, -0.5f, 2, 11, 1),
                PartPose.offsetAndRotation(19.5f, 8.523721E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s148 = halo.addOrReplaceChild("s148", CubeListBuilder.create()
                .texOffs(0, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(18.835554f, 5.0469713f, 0f, 0f, 0f, 1.8325957f));
        PartDefinition s149 = halo.addOrReplaceChild("s149", CubeListBuilder.create()
                .texOffs(140, 25).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(16.887495f, 9.750001f, 0f, 0f, 0f, 2.0943952f));
        PartDefinition s150 = halo.addOrReplaceChild("s150", CubeListBuilder.create()
                .texOffs(4, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(13.788582f, 13.788582f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s151 = halo.addOrReplaceChild("s151", CubeListBuilder.create()
                .texOffs(232, 30).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(9.750001f, 16.887495f, 0f, 0f, 0f, 2.6179938f));
        PartDefinition s152 = halo.addOrReplaceChild("s152", CubeListBuilder.create()
                .texOffs(8, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(5.046973f, 18.835552f, 0f, 0f, 0f, 2.8797932f));
        PartDefinition s153 = halo.addOrReplaceChild("s153", CubeListBuilder.create()
                .texOffs(26, 26).addBox(-1f, -11f, -0.5f, 2, 11, 1),
                PartPose.offsetAndRotation(-1.7047442E-6f, 19.5f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s154 = halo.addOrReplaceChild("s154", CubeListBuilder.create()
                .texOffs(12, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-5.0469723f, 18.835554f, 0f, 0f, 0f, 3.403392f));
        PartDefinition s155 = halo.addOrReplaceChild("s155", CubeListBuilder.create()
                .texOffs(140, 33).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-9.75f, 16.887495f, 0f, 0f, 0f, 3.6651914f));
        PartDefinition s156 = halo.addOrReplaceChild("s156", CubeListBuilder.create()
                .texOffs(16, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-13.788581f, 13.788583f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s157 = halo.addOrReplaceChild("s157", CubeListBuilder.create()
                .texOffs(214, 39).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-16.887497f, 9.749998f, 0f, 0f, 0f, 4.1887903f));
        PartDefinition s158 = halo.addOrReplaceChild("s158", CubeListBuilder.create()
                .texOffs(20, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-18.835554f, 5.0469704f, 0f, 0f, 0f, 4.4505897f));
        PartDefinition s159 = halo.addOrReplaceChild("s159", CubeListBuilder.create()
                .texOffs(164, 35).addBox(-1f, -11f, -0.5f, 2, 11, 1),
                PartPose.offsetAndRotation(-19.5f, -2.3253517E-7f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s160 = halo.addOrReplaceChild("s160", CubeListBuilder.create()
                .texOffs(24, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-18.835554f, -5.046971f, 0f, 0f, 0f, 4.9741883f));
        PartDefinition s161 = halo.addOrReplaceChild("s161", CubeListBuilder.create()
                .texOffs(160, 41).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-16.887497f, -9.749998f, 0f, 0f, 0f, 5.2359877f));
        PartDefinition s162 = halo.addOrReplaceChild("s162", CubeListBuilder.create()
                .texOffs(28, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-13.788585f, -13.78858f, 0f, 0f, 0f, 5.497787f));
        PartDefinition s163 = halo.addOrReplaceChild("s163", CubeListBuilder.create()
                .texOffs(48, 42).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-9.750003f, -16.887493f, 0f, 0f, 0f, 5.7595863f));
        PartDefinition s164 = halo.addOrReplaceChild("s164", CubeListBuilder.create()
                .texOffs(32, 66).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-5.046967f, -18.835554f, 0f, 0f, 0f, 6.021386f));
        PartDefinition rag0 = torso.addOrReplaceChild("rag0", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1),
                PartPose.offsetAndRotation(-7.5f, -25f, 4.75f, 0.19198622f, 0.30543262f, 0.1308997f));
        PartDefinition tail0 = rag0.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(236, 0).addBox(-3.5f, 0f, -0.5f, 7, 20, 1),
                PartPose.offsetAndRotation(0f, 23.6f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition rag1 = torso.addOrReplaceChild("rag1", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-4.5f, -25f, 5.25f, 0.19198622f, 0.18325958f, 0.07853982f));
        PartDefinition tail1 = rag1.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-3.5f, 0f, -0.5f, 7, 25, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 23.6f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition rag2 = torso.addOrReplaceChild("rag2", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1),
                PartPose.offsetAndRotation(-1.5f, -25f, 5.75f, 0.19198622f, 0.061086524f, 0.02617994f));
        PartDefinition tail2 = rag2.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(144, 0).addBox(-3.5f, 0f, -0.5f, 7, 23, 1),
                PartPose.offsetAndRotation(0f, 23.6f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition rag3 = torso.addOrReplaceChild("rag3", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1.5f, -25f, 5.75f, 0.19198622f, -0.061086524f, -0.02617994f));
        PartDefinition tail3 = rag3.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(208, 0).addBox(-3.5f, 0f, -0.5f, 7, 21, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 23.6f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition rag4 = torso.addOrReplaceChild("rag4", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1),
                PartPose.offsetAndRotation(4.5f, -25f, 5.25f, 0.19198622f, -0.18325958f, -0.07853982f));
        PartDefinition tail4 = rag4.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5f, 0f, -0.5f, 7, 26, 1),
                PartPose.offsetAndRotation(0f, 23.6f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition rag5 = torso.addOrReplaceChild("rag5", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(7.5f, -25f, 4.75f, 0.19198622f, -0.30543262f, -0.1308997f));
        PartDefinition tail5 = rag5.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-3.5f, 0f, -0.5f, 7, 24, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 23.6f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition armR = torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(282, 38).addBox(-2.5f, -2.5f, -2.5f, 5, 6, 5)
                .texOffs(468, 57).addBox(-3f, 3f, -3f, 6, 1, 6)
                .texOffs(110, 25).addBox(-2.5f, 4f, -2.5f, 5, 11, 5)
                .texOffs(40, 51).addBox(-3f, 9f, -3f, 6, 2, 6, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-9.6f, -23f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition foreR = armR.addOrReplaceChild("fore_r", CubeListBuilder.create()
                .texOffs(144, 24).addBox(-2.5f, 0f, -2.5f, 5, 12, 5, new CubeDeformation(-0.1f))
                .texOffs(64, 51).addBox(-3f, 3f, -3f, 6, 2, 6)
                .texOffs(160, 49).addBox(-3.5f, 6f, -3.5f, 7, 2, 7)
                .texOffs(88, 51).addBox(-3f, 9f, -3f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, 14.5f, 0f, -0.20943952f, 0f, 0f));
        PartDefinition s165 = foreR.addOrReplaceChild("s165", CubeListBuilder.create()
                .texOffs(372, 59).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 1f, 2.5f, -2.0943952f, 0f, 0f));
        PartDefinition handR = foreR.addOrReplaceChild("hand_r", CubeListBuilder.create()
                .texOffs(236, 59).addBox(-2.5f, 0f, -1f, 5, 5, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition fingerR0 = handR.addOrReplaceChild("finger_r0", CubeListBuilder.create()
                .texOffs(36, 66).addBox(-0.5f, 0f, -0.5f, 1, 4, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(-1.95f, 4.7f, 0f, -0.08726646f, 0f, 0.10471976f));
        PartDefinition tipR0 = fingerR0.addOrReplaceChild("tip_r0", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition fingerR1 = handR.addOrReplaceChild("finger_r1", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(-0.65f, 4.7f, 0f, -0.08726646f, 0f, 0.034906585f));
        PartDefinition tipR1 = fingerR1.addOrReplaceChild("tip_r1", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition fingerR2 = handR.addOrReplaceChild("finger_r2", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(0.65f, 4.7f, 0f, -0.08726646f, 0f, -0.034906585f));
        PartDefinition tipR2 = fingerR2.addOrReplaceChild("tip_r2", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition fingerR3 = handR.addOrReplaceChild("finger_r3", CubeListBuilder.create()
                .texOffs(36, 66).addBox(-0.5f, 0f, -0.5f, 1, 4, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(1.95f, 4.7f, 0f, -0.08726646f, 0f, -0.10471976f));
        PartDefinition tipR3 = fingerR3.addOrReplaceChild("tip_r3", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition thumbR = handR.addOrReplaceChild("thumb_r", CubeListBuilder.create()
                .texOffs(278, 50).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(2.4f, 1.2f, 0f, -0.17453292f, 0f, -0.6632251f));
        PartDefinition armL = torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(302, 38).addBox(-2.5f, -2.5f, -2.5f, 5, 6, 5)
                .texOffs(468, 57).addBox(-3f, 3f, -3f, 6, 1, 6)
                .texOffs(0, 27).addBox(-2.5f, 4f, -2.5f, 5, 11, 5)
                .texOffs(112, 51).addBox(-3f, 9f, -3f, 6, 2, 6, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(9.6f, -23f, 0f, 0f, 0f, -0.15707964f));
        PartDefinition foreL = armL.addOrReplaceChild("fore_l", CubeListBuilder.create()
                .texOffs(32, 25).addBox(-2.5f, 0f, -2.5f, 5, 12, 5, new CubeDeformation(-0.1f))
                .texOffs(136, 51).addBox(-3f, 3f, -3f, 6, 2, 6)
                .texOffs(188, 49).addBox(-3.5f, 6f, -3.5f, 7, 2, 7)
                .texOffs(216, 51).addBox(-3f, 9f, -3f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, 14.5f, 0f, -0.20943952f, 0f, 0f));
        PartDefinition s166 = foreL.addOrReplaceChild("s166", CubeListBuilder.create()
                .texOffs(372, 59).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 1f, 2.5f, -2.0943952f, 0f, 0f));
        PartDefinition handL = foreL.addOrReplaceChild("hand_l", CubeListBuilder.create()
                .texOffs(236, 59).addBox(-2.5f, 0f, -1f, 5, 5, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition fingerL0 = handL.addOrReplaceChild("finger_l0", CubeListBuilder.create()
                .texOffs(36, 66).addBox(-0.5f, 0f, -0.5f, 1, 4, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(-1.95f, 4.7f, 0f, -0.08726646f, 0f, 0.10471976f));
        PartDefinition tipL0 = fingerL0.addOrReplaceChild("tip_l0", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition fingerL1 = handL.addOrReplaceChild("finger_l1", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(-0.65f, 4.7f, 0f, -0.08726646f, 0f, 0.034906585f));
        PartDefinition tipL1 = fingerL1.addOrReplaceChild("tip_l1", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition fingerL2 = handL.addOrReplaceChild("finger_l2", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(0.65f, 4.7f, 0f, -0.08726646f, 0f, -0.034906585f));
        PartDefinition tipL2 = fingerL2.addOrReplaceChild("tip_l2", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition fingerL3 = handL.addOrReplaceChild("finger_l3", CubeListBuilder.create()
                .texOffs(36, 66).addBox(-0.5f, 0f, -0.5f, 1, 4, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(1.95f, 4.7f, 0f, -0.08726646f, 0f, -0.10471976f));
        PartDefinition tipL3 = fingerL3.addOrReplaceChild("tip_l3", CubeListBuilder.create()
                .texOffs(354, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.12217305f, 0f, 0f));
        PartDefinition thumbL = handL.addOrReplaceChild("thumb_l", CubeListBuilder.create()
                .texOffs(278, 50).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-2.4f, 1.2f, 0f, -0.17453292f, 0f, 0.6632251f));
        PartDefinition xarm0 = torso.addOrReplaceChild("xarm0", CubeListBuilder.create()
                .texOffs(160, 0).addBox(-1.5f, 0f, -1.5f, 3, 20, 3),
                PartPose.offsetAndRotation(-6f, -20f, 4f, 0f, 0f, 2.0594885f));
        PartDefinition s167 = xarm0.addOrReplaceChild("s167", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-2f, -2f, -2f, 4, 5, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition xfore0 = xarm0.addOrReplaceChild("xfore0", CubeListBuilder.create()
                .texOffs(224, 0).addBox(-1.5f, 0f, -1.5f, 3, 19, 3, new CubeDeformation(-0.2f))
                .texOffs(0, 60).addBox(-2f, 15f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 19.5f, 0f, -0.5235988f, 0f, 0.34906584f));
        PartDefinition xhand0 = xfore0.addOrReplaceChild("xhand0", CubeListBuilder.create()
                .texOffs(358, 59).addBox(-2.5f, 0f, -1f, 5, 5, 2),
                PartPose.offsetAndRotation(0f, 18.5f, 0f, -0.34906584f, 0f, 0f));
        PartDefinition s168 = xhand0.addOrReplaceChild("s168", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-2f, 4.6f, 0f, -0.2443461f, 0f, 0.23561946f));
        PartDefinition s169 = s168.addOrReplaceChild("s169", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s170 = xhand0.addOrReplaceChild("s170", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-0.67f, 4.6f, 0f, -0.29670596f, 0f, 0.07853982f));
        PartDefinition s171 = s170.addOrReplaceChild("s171", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s172 = xhand0.addOrReplaceChild("s172", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0.66f, 4.6f, 0f, -0.34906584f, 0f, -0.07853982f));
        PartDefinition s173 = s172.addOrReplaceChild("s173", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s174 = xhand0.addOrReplaceChild("s174", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(1.99f, 4.6f, 0f, -0.40142572f, 0f, -0.23561946f));
        PartDefinition s175 = s174.addOrReplaceChild("s175", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s176 = xhand0.addOrReplaceChild("s176", CubeListBuilder.create()
                .texOffs(380, 59).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(2.4f, 1.5f, 0f, -0.17453292f, 0f, -0.83775806f));
        PartDefinition xarm1 = torso.addOrReplaceChild("xarm1", CubeListBuilder.create()
                .texOffs(160, 0).addBox(-1.5f, 0f, -1.5f, 3, 20, 3),
                PartPose.offsetAndRotation(6f, -20f, 4f, 0f, 0f, -2.0594885f));
        PartDefinition s177 = xarm1.addOrReplaceChild("s177", CubeListBuilder.create()
                .texOffs(0, 43).addBox(-2f, -2f, -2f, 4, 5, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition xfore1 = xarm1.addOrReplaceChild("xfore1", CubeListBuilder.create()
                .texOffs(224, 0).addBox(-1.5f, 0f, -1.5f, 3, 19, 3, new CubeDeformation(-0.2f))
                .texOffs(0, 60).addBox(-2f, 15f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 19.5f, 0f, -0.5235988f, 0f, -0.34906584f));
        PartDefinition xhand1 = xfore1.addOrReplaceChild("xhand1", CubeListBuilder.create()
                .texOffs(358, 59).addBox(-2.5f, 0f, -1f, 5, 5, 2),
                PartPose.offsetAndRotation(0f, 18.5f, 0f, -0.34906584f, 0f, 0f));
        PartDefinition s178 = xhand1.addOrReplaceChild("s178", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-2f, 4.6f, 0f, -0.2443461f, 0f, 0.23561946f));
        PartDefinition s179 = s178.addOrReplaceChild("s179", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s180 = xhand1.addOrReplaceChild("s180", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-0.67f, 4.6f, 0f, -0.29670596f, 0f, 0.07853982f));
        PartDefinition s181 = s180.addOrReplaceChild("s181", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s182 = xhand1.addOrReplaceChild("s182", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0.66f, 4.6f, 0f, -0.34906584f, 0f, -0.07853982f));
        PartDefinition s183 = s182.addOrReplaceChild("s183", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s184 = xhand1.addOrReplaceChild("s184", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(1.99f, 4.6f, 0f, -0.40142572f, 0f, -0.23561946f));
        PartDefinition s185 = s184.addOrReplaceChild("s185", CubeListBuilder.create()
                .texOffs(384, 65).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 4.7f, 0f, -0.38397244f, 0f, 0f));
        PartDefinition s186 = xhand1.addOrReplaceChild("s186", CubeListBuilder.create()
                .texOffs(380, 59).addBox(-0.5f, 0f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-2.4f, 1.5f, 0f, -0.17453292f, 0f, 0.83775806f));
        PartDefinition runes0 = all.addOrReplaceChild("runes0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0.12217305f, 0f, -0.08726646f));
        PartDefinition s187 = runes0.addOrReplaceChild("s187", CubeListBuilder.create()
                .texOffs(260, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-0f, 0f, -22f, 0f, 0f, 0f));
        PartDefinition s188 = runes0.addOrReplaceChild("s188", CubeListBuilder.create()
                .texOffs(344, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-7.524443f, 0f, -20.673237f, 0f, 0.34906584f, 0f));
        PartDefinition s189 = runes0.addOrReplaceChild("s189", CubeListBuilder.create()
                .texOffs(240, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-14.141327f, 0f, -16.852978f, 0f, 0.6981317f, 0f));
        PartDefinition s190 = runes0.addOrReplaceChild("s190", CubeListBuilder.create()
                .texOffs(362, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-19.052559f, 0f, -10.999999f, 0f, 1.0471976f, 0f));
        PartDefinition s191 = runes0.addOrReplaceChild("s191", CubeListBuilder.create()
                .texOffs(380, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-21.66577f, 0f, -3.8202608f, 0f, 1.3962634f, 0f));
        PartDefinition s192 = runes0.addOrReplaceChild("s192", CubeListBuilder.create()
                .texOffs(398, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-21.665771f, 0f, 3.82026f, 0f, 1.7453293f, 0f));
        PartDefinition s193 = runes0.addOrReplaceChild("s193", CubeListBuilder.create()
                .texOffs(416, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-19.052559f, 0f, 11.000001f, 0f, 2.0943952f, 0f));
        PartDefinition s194 = runes0.addOrReplaceChild("s194", CubeListBuilder.create()
                .texOffs(434, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-14.141328f, 0f, 16.852978f, 0f, 2.443461f, 0f));
        PartDefinition s195 = runes0.addOrReplaceChild("s195", CubeListBuilder.create()
                .texOffs(260, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-7.524445f, 0f, 20.673237f, 0f, 2.7925267f, 0f));
        PartDefinition s196 = runes0.addOrReplaceChild("s196", CubeListBuilder.create()
                .texOffs(344, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(1.9233012E-6f, 0f, 22f, 0f, 3.1415927f, 0f));
        PartDefinition s197 = runes0.addOrReplaceChild("s197", CubeListBuilder.create()
                .texOffs(240, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(7.5244436f, 0f, 20.673237f, 0f, 3.4906585f, 0f));
        PartDefinition s198 = runes0.addOrReplaceChild("s198", CubeListBuilder.create()
                .texOffs(362, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(14.141327f, 0f, 16.852978f, 0f, 3.8397243f, 0f));
        PartDefinition s199 = runes0.addOrReplaceChild("s199", CubeListBuilder.create()
                .texOffs(380, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(19.05256f, 0f, 10.999998f, 0f, 4.1887903f, 0f));
        PartDefinition s200 = runes0.addOrReplaceChild("s200", CubeListBuilder.create()
                .texOffs(398, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(21.665771f, 0f, 3.8202589f, 0f, 4.537856f, 0f));
        PartDefinition s201 = runes0.addOrReplaceChild("s201", CubeListBuilder.create()
                .texOffs(416, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(21.665771f, 0f, -3.8202593f, 0f, 4.886922f, 0f));
        PartDefinition s202 = runes0.addOrReplaceChild("s202", CubeListBuilder.create()
                .texOffs(434, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(19.05256f, 0f, -10.999998f, 0f, 5.2359877f, 0f));
        PartDefinition s203 = runes0.addOrReplaceChild("s203", CubeListBuilder.create()
                .texOffs(260, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(14.14133f, 0f, -16.852976f, 0f, 5.5850534f, 0f));
        PartDefinition s204 = runes0.addOrReplaceChild("s204", CubeListBuilder.create()
                .texOffs(344, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(7.524448f, 0f, -20.673237f, 0f, 5.934119f, 0f));
        PartDefinition runes1 = all.addOrReplaceChild("runes1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 17f, 0f, -0.08726646f, 0f, 0.06981317f));
        PartDefinition s205 = runes1.addOrReplaceChild("s205", CubeListBuilder.create()
                .texOffs(260, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-0f, 0f, -31f, 0f, 0f, 0f));
        PartDefinition s206 = runes1.addOrReplaceChild("s206", CubeListBuilder.create()
                .texOffs(344, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-7.709387f, 0f, -30.026077f, 0f, 0.25132743f, 0f));
        PartDefinition s207 = runes1.addOrReplaceChild("s207", CubeListBuilder.create()
                .texOffs(240, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-14.934364f, 0f, -27.165506f, 0f, 0.50265485f, 0f));
        PartDefinition s208 = runes1.addOrReplaceChild("s208", CubeListBuilder.create()
                .texOffs(362, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-21.22096f, 0f, -22.598028f, 0f, 0.75398225f, 0f));
        PartDefinition s209 = runes1.addOrReplaceChild("s209", CubeListBuilder.create()
                .texOffs(380, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-26.174166f, 0f, -16.61063f, 0f, 1.0053097f, 0f));
        PartDefinition s210 = runes1.addOrReplaceChild("s210", CubeListBuilder.create()
                .texOffs(398, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-29.482752f, 0f, -9.579526f, 0f, 1.2566371f, 0f));
        PartDefinition s211 = runes1.addOrReplaceChild("s211", CubeListBuilder.create()
                .texOffs(416, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-30.93883f, 0f, -1.9465055f, 0f, 1.5079645f, 0f));
        PartDefinition s212 = runes1.addOrReplaceChild("s212", CubeListBuilder.create()
                .texOffs(434, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-30.450905f, 0f, 5.8088207f, 0f, 1.7592919f, 0f));
        PartDefinition s213 = runes1.addOrReplaceChild("s213", CubeListBuilder.create()
                .texOffs(260, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-28.049637f, 0f, 13.199161f, 0f, 2.0106194f, 0f));
        PartDefinition s214 = runes1.addOrReplaceChild("s214", CubeListBuilder.create()
                .texOffs(344, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-23.885912f, 0f, 19.760143f, 0f, 2.2619467f, 0f));
        PartDefinition s215 = runes1.addOrReplaceChild("s215", CubeListBuilder.create()
                .texOffs(240, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-18.22134f, 0f, 25.079529f, 0f, 2.5132742f, 0f));
        PartDefinition s216 = runes1.addOrReplaceChild("s216", CubeListBuilder.create()
                .texOffs(362, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-11.411863f, 0f, 28.82307f, 0f, 2.7646015f, 0f));
        PartDefinition s217 = runes1.addOrReplaceChild("s217", CubeListBuilder.create()
                .texOffs(380, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(-3.885329f, 0f, 30.755556f, 0f, 3.015929f, 0f));
        PartDefinition s218 = runes1.addOrReplaceChild("s218", CubeListBuilder.create()
                .texOffs(398, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(3.885327f, 0f, 30.755556f, 0f, 3.2672563f, 0f));
        PartDefinition s219 = runes1.addOrReplaceChild("s219", CubeListBuilder.create()
                .texOffs(416, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(11.411861f, 0f, 28.82307f, 0f, 3.5185838f, 0f));
        PartDefinition s220 = runes1.addOrReplaceChild("s220", CubeListBuilder.create()
                .texOffs(434, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(18.221346f, 0f, 25.079525f, 0f, 3.7699113f, 0f));
        PartDefinition s221 = runes1.addOrReplaceChild("s221", CubeListBuilder.create()
                .texOffs(260, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(23.885914f, 0f, 19.76014f, 0f, 4.021239f, 0f));
        PartDefinition s222 = runes1.addOrReplaceChild("s222", CubeListBuilder.create()
                .texOffs(344, 50).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(28.049637f, 0f, 13.1991625f, 0f, 4.272566f, 0f));
        PartDefinition s223 = runes1.addOrReplaceChild("s223", CubeListBuilder.create()
                .texOffs(240, 51).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(30.450905f, 0f, 5.8088226f, 0f, 4.5238934f, 0f));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "hips" -> root.getChild("all").getChild("hips");
            case "thigh_r" -> root.getChild("all").getChild("hips").getChild("thigh_r");
            case "shin_r" -> root.getChild("all").getChild("hips").getChild("thigh_r").getChild("shin_r");
            case "foot_r" -> root.getChild("all").getChild("hips").getChild("thigh_r").getChild("shin_r").getChild("foot_r");
            case "thigh_l" -> root.getChild("all").getChild("hips").getChild("thigh_l");
            case "shin_l" -> root.getChild("all").getChild("hips").getChild("thigh_l").getChild("shin_l");
            case "foot_l" -> root.getChild("all").getChild("hips").getChild("thigh_l").getChild("shin_l").getChild("foot_l");
            case "torso" -> root.getChild("all").getChild("hips").getChild("torso");
            case "mantle" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle");
            case "s0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s0");
            case "s1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s1");
            case "s2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s2");
            case "s3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s3");
            case "s4" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s4");
            case "s5" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s5");
            case "s6" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s6");
            case "s7" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s7");
            case "s8" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s8");
            case "s9" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s9");
            case "s10" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s10");
            case "s11" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s11");
            case "s12" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s12");
            case "s13" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s13");
            case "s14" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s14");
            case "s15" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s15");
            case "s16" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s16");
            case "s17" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s17");
            case "s18" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s18");
            case "s19" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s19");
            case "s20" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s20");
            case "s21" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s21");
            case "s22" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s22");
            case "s23" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("s23");
            case "drape0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("drape0");
            case "drape1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("drape1");
            case "drape2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("drape2");
            case "drape3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("drape3");
            case "drape4" -> root.getChild("all").getChild("hips").getChild("torso").getChild("mantle").getChild("drape4");
            case "s24" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24");
            case "jaw_up_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r");
            case "s25" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s25");
            case "s26" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s26");
            case "s27" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s27");
            case "jaw_low_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r");
            case "s28" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s28");
            case "s29" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s29");
            case "s30" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s30");
            case "s31" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s31");
            case "s32" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s32");
            case "s33" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s33");
            case "s34" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s34");
            case "s35" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s35");
            case "s36" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s36");
            case "s37" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s37");
            case "s38" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s38");
            case "s39" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s39");
            case "s40" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s40");
            case "s41" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s41");
            case "s42" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s42");
            case "s43" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s43");
            case "s44" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s44");
            case "s45" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s45");
            case "s46" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s46");
            case "s47" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s47");
            case "s48" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_up_r").getChild("s48");
            case "s49" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s24").getChild("jaw_low_r").getChild("s49");
            case "s50" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50");
            case "jaw_up_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l");
            case "s51" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s51");
            case "s52" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s52");
            case "s53" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s53");
            case "jaw_low_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l");
            case "s54" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s54");
            case "s55" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s55");
            case "s56" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s56");
            case "s57" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s57");
            case "s58" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s58");
            case "s59" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s59");
            case "s60" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s60");
            case "s61" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s61");
            case "s62" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s62");
            case "s63" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s63");
            case "s64" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s64");
            case "s65" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s65");
            case "s66" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s66");
            case "s67" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s67");
            case "s68" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s68");
            case "s69" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s69");
            case "s70" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s70");
            case "s71" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s71");
            case "s72" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s72");
            case "s73" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s73");
            case "s74" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_up_l").getChild("s74");
            case "s75" -> root.getChild("all").getChild("hips").getChild("torso").getChild("s50").getChild("jaw_low_l").getChild("s75");
            case "lure0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0");
            case "lure1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1");
            case "s76" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("s76");
            case "lure2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2");
            case "lure3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3");
            case "s77" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("s77");
            case "lure4" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4");
            case "lure5" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5");
            case "s78" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5").getChild("s78");
            case "lure6" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5").getChild("lure6");
            case "lure7" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5").getChild("lure6").getChild("lure7");
            case "s79" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5").getChild("lure6").getChild("lure7").getChild("s79");
            case "lure8" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5").getChild("lure6").getChild("lure7").getChild("lure8");
            case "lantern" -> root.getChild("all").getChild("hips").getChild("torso").getChild("lure0").getChild("lure1").getChild("lure2").getChild("lure3").getChild("lure4").getChild("lure5").getChild("lure6").getChild("lure7").getChild("lure8").getChild("lantern");
            case "head" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head");
            case "sun" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun");
            case "s80" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("s80");
            case "flame0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame0");
            case "flame1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame1");
            case "flame2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame2");
            case "flame3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame3");
            case "flame4" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame4");
            case "flame5" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame5");
            case "flame6" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame6");
            case "flame7" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame7");
            case "flame8" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame8");
            case "flame9" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame9");
            case "flame10" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame10");
            case "flame11" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("sun").getChild("flame11");
            case "mask_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("mask_r");
            case "s81" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("mask_r").getChild("s81");
            case "mask_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("mask_l");
            case "s82" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("mask_l").getChild("s82");
            case "hat" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat");
            case "horn0_0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn0_0");
            case "horn0_1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn0_0").getChild("horn0_1");
            case "horn0_2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn0_0").getChild("horn0_1").getChild("horn0_2");
            case "horn0_3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn0_0").getChild("horn0_1").getChild("horn0_2").getChild("horn0_3");
            case "bell0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn0_0").getChild("horn0_1").getChild("horn0_2").getChild("horn0_3").getChild("bell0");
            case "horn1_0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn1_0");
            case "horn1_1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn1_0").getChild("horn1_1");
            case "horn1_2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn1_0").getChild("horn1_1").getChild("horn1_2");
            case "horn1_3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn1_0").getChild("horn1_1").getChild("horn1_2").getChild("horn1_3");
            case "bell1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn1_0").getChild("horn1_1").getChild("horn1_2").getChild("horn1_3").getChild("bell1");
            case "horn2_0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn2_0");
            case "horn2_1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn2_0").getChild("horn2_1");
            case "horn2_2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn2_0").getChild("horn2_1").getChild("horn2_2");
            case "horn2_3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn2_0").getChild("horn2_1").getChild("horn2_2").getChild("horn2_3");
            case "bell2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn2_0").getChild("horn2_1").getChild("horn2_2").getChild("horn2_3").getChild("bell2");
            case "horn3_0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn3_0");
            case "horn3_1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn3_0").getChild("horn3_1");
            case "horn3_2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn3_0").getChild("horn3_1").getChild("horn3_2");
            case "horn3_3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn3_0").getChild("horn3_1").getChild("horn3_2").getChild("horn3_3");
            case "bell3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("hat").getChild("horn3_0").getChild("horn3_1").getChild("horn3_2").getChild("horn3_3").getChild("bell3");
            case "halo" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo");
            case "s83" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s83");
            case "s84" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s84");
            case "s85" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s85");
            case "s86" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s86");
            case "s87" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s87");
            case "s88" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s88");
            case "s89" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s89");
            case "s90" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s90");
            case "s91" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s91");
            case "s92" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s92");
            case "s93" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s93");
            case "s94" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s94");
            case "s95" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s95");
            case "s96" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s96");
            case "s97" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s97");
            case "s98" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s98");
            case "s99" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s99");
            case "s100" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s100");
            case "s101" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s101");
            case "s102" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s102");
            case "s103" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s103");
            case "s104" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s104");
            case "s105" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s105");
            case "s106" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s106");
            case "s107" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s107");
            case "s108" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s108");
            case "s109" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s109");
            case "s110" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s110");
            case "s111" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s111");
            case "s112" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s112");
            case "s113" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s113");
            case "s114" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s114");
            case "s115" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s115");
            case "s116" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s116");
            case "s117" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s117");
            case "s118" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s118");
            case "s119" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s119");
            case "s120" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s120");
            case "s121" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s121");
            case "s122" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s122");
            case "s123" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s123");
            case "s124" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s124");
            case "s125" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s125");
            case "s126" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s126");
            case "s127" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s127");
            case "s128" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s128");
            case "s129" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s129");
            case "s130" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s130");
            case "s131" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s131");
            case "s132" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s132");
            case "s133" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s133");
            case "s134" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s134");
            case "s135" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s135");
            case "s136" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s136");
            case "s137" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s137");
            case "s138" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s138");
            case "s139" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s139");
            case "s140" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s140");
            case "s141" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s141");
            case "s142" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s142");
            case "s143" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s143");
            case "s144" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s144");
            case "s145" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s145");
            case "s146" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s146");
            case "s147" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s147");
            case "s148" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s148");
            case "s149" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s149");
            case "s150" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s150");
            case "s151" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s151");
            case "s152" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s152");
            case "s153" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s153");
            case "s154" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s154");
            case "s155" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s155");
            case "s156" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s156");
            case "s157" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s157");
            case "s158" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s158");
            case "s159" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s159");
            case "s160" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s160");
            case "s161" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s161");
            case "s162" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s162");
            case "s163" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s163");
            case "s164" -> root.getChild("all").getChild("hips").getChild("torso").getChild("head").getChild("halo").getChild("s164");
            case "rag0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag0");
            case "tail0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag0").getChild("tail0");
            case "rag1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag1");
            case "tail1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag1").getChild("tail1");
            case "rag2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag2");
            case "tail2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag2").getChild("tail2");
            case "rag3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag3");
            case "tail3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag3").getChild("tail3");
            case "rag4" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag4");
            case "tail4" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag4").getChild("tail4");
            case "rag5" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag5");
            case "tail5" -> root.getChild("all").getChild("hips").getChild("torso").getChild("rag5").getChild("tail5");
            case "arm_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r");
            case "fore_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r");
            case "s165" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("s165");
            case "hand_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r");
            case "finger_r0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r0");
            case "tip_r0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r0").getChild("tip_r0");
            case "finger_r1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r1");
            case "tip_r1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r1").getChild("tip_r1");
            case "finger_r2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r2");
            case "tip_r2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r2").getChild("tip_r2");
            case "finger_r3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r3");
            case "tip_r3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r3").getChild("tip_r3");
            case "thumb_r" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("thumb_r");
            case "arm_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l");
            case "fore_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l");
            case "s166" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("s166");
            case "hand_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l");
            case "finger_l0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l0");
            case "tip_l0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l0").getChild("tip_l0");
            case "finger_l1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l1");
            case "tip_l1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l1").getChild("tip_l1");
            case "finger_l2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l2");
            case "tip_l2" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l2").getChild("tip_l2");
            case "finger_l3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l3");
            case "tip_l3" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l3").getChild("tip_l3");
            case "thumb_l" -> root.getChild("all").getChild("hips").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("thumb_l");
            case "xarm0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0");
            case "s167" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("s167");
            case "xfore0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0");
            case "xhand0" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0");
            case "s168" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s168");
            case "s169" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s168").getChild("s169");
            case "s170" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s170");
            case "s171" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s170").getChild("s171");
            case "s172" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s172");
            case "s173" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s172").getChild("s173");
            case "s174" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s174");
            case "s175" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s174").getChild("s175");
            case "s176" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm0").getChild("xfore0").getChild("xhand0").getChild("s176");
            case "xarm1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1");
            case "s177" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("s177");
            case "xfore1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1");
            case "xhand1" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1");
            case "s178" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s178");
            case "s179" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s178").getChild("s179");
            case "s180" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s180");
            case "s181" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s180").getChild("s181");
            case "s182" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s182");
            case "s183" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s182").getChild("s183");
            case "s184" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s184");
            case "s185" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s184").getChild("s185");
            case "s186" -> root.getChild("all").getChild("hips").getChild("torso").getChild("xarm1").getChild("xfore1").getChild("xhand1").getChild("s186");
            case "runes0" -> root.getChild("all").getChild("runes0");
            case "s187" -> root.getChild("all").getChild("runes0").getChild("s187");
            case "s188" -> root.getChild("all").getChild("runes0").getChild("s188");
            case "s189" -> root.getChild("all").getChild("runes0").getChild("s189");
            case "s190" -> root.getChild("all").getChild("runes0").getChild("s190");
            case "s191" -> root.getChild("all").getChild("runes0").getChild("s191");
            case "s192" -> root.getChild("all").getChild("runes0").getChild("s192");
            case "s193" -> root.getChild("all").getChild("runes0").getChild("s193");
            case "s194" -> root.getChild("all").getChild("runes0").getChild("s194");
            case "s195" -> root.getChild("all").getChild("runes0").getChild("s195");
            case "s196" -> root.getChild("all").getChild("runes0").getChild("s196");
            case "s197" -> root.getChild("all").getChild("runes0").getChild("s197");
            case "s198" -> root.getChild("all").getChild("runes0").getChild("s198");
            case "s199" -> root.getChild("all").getChild("runes0").getChild("s199");
            case "s200" -> root.getChild("all").getChild("runes0").getChild("s200");
            case "s201" -> root.getChild("all").getChild("runes0").getChild("s201");
            case "s202" -> root.getChild("all").getChild("runes0").getChild("s202");
            case "s203" -> root.getChild("all").getChild("runes0").getChild("s203");
            case "s204" -> root.getChild("all").getChild("runes0").getChild("s204");
            case "runes1" -> root.getChild("all").getChild("runes1");
            case "s205" -> root.getChild("all").getChild("runes1").getChild("s205");
            case "s206" -> root.getChild("all").getChild("runes1").getChild("s206");
            case "s207" -> root.getChild("all").getChild("runes1").getChild("s207");
            case "s208" -> root.getChild("all").getChild("runes1").getChild("s208");
            case "s209" -> root.getChild("all").getChild("runes1").getChild("s209");
            case "s210" -> root.getChild("all").getChild("runes1").getChild("s210");
            case "s211" -> root.getChild("all").getChild("runes1").getChild("s211");
            case "s212" -> root.getChild("all").getChild("runes1").getChild("s212");
            case "s213" -> root.getChild("all").getChild("runes1").getChild("s213");
            case "s214" -> root.getChild("all").getChild("runes1").getChild("s214");
            case "s215" -> root.getChild("all").getChild("runes1").getChild("s215");
            case "s216" -> root.getChild("all").getChild("runes1").getChild("s216");
            case "s217" -> root.getChild("all").getChild("runes1").getChild("s217");
            case "s218" -> root.getChild("all").getChild("runes1").getChild("s218");
            case "s219" -> root.getChild("all").getChild("runes1").getChild("s219");
            case "s220" -> root.getChild("all").getChild("runes1").getChild("s220");
            case "s221" -> root.getChild("all").getChild("runes1").getChild("s221");
            case "s222" -> root.getChild("all").getChild("runes1").getChild("s222");
            case "s223" -> root.getChild("all").getChild("runes1").getChild("s223");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
