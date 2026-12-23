package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (tessaloth): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class TessalothMesh
{
    private TessalothMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition waist = all.addOrReplaceChild("waist", CubeListBuilder.create()
                .texOffs(406, 0).addBox(-9f, -6f, -5f, 18, 12, 10),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        PartDefinition torso = waist.addOrReplaceChild("torso", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10f, -24f, -6f, 20, 24, 12)
                .texOffs(380, 0).addBox(-6f, -22f, -6.6f, 12, 22, 1)
                .texOffs(336, 0).addBox(-10.5f, -24f, 5.6f, 21, 22, 1)
                .texOffs(336, 23).addBox(-14f, -29f, -7f, 28, 6, 14),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = torso.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-5f, -12f, -7f, 0f, 0f, 0f));
        PartDefinition s1 = torso.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-3.6f, -10.5f, -7f, 0f, 0f, 0f));
        PartDefinition s2 = torso.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-2.2f, -9.401924f, -7f, 0f, 0f, 0f));
        PartDefinition s3 = torso.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-0.8f, -9f, -7f, 0f, 0f, 0f));
        PartDefinition s4 = torso.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0.6f, -9.401924f, -7f, 0f, 0f, 0f));
        PartDefinition s5 = torso.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(2f, -10.5f, -7f, 0f, 0f, 0f));
        PartDefinition s6 = torso.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(160, 36).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(3.4f, -12f, -7f, 0f, 0f, 0f));
        PartDefinition s7 = torso.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(502, 37).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(4f, -10f, -7.2f, 0f, 0f, 0f));
        PartDefinition s8 = torso.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(264, 0).addBox(-2.5f, 0f, -0.5f, 5, 24, 1),
                PartPose.offsetAndRotation(-8.5f, -24f, -6.4f, 0f, 0.13962634f, 0f));
        PartDefinition s9 = torso.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, 0f, -6f, 1, 22, 12),
                PartPose.offsetAndRotation(-10.2f, -24f, 0f, 0f, 0f, 0f));
        PartDefinition coatTailR = torso.addOrReplaceChild("coat_tail_r", CubeListBuilder.create()
                .texOffs(462, 0).addBox(-4.5f, 0f, -0.5f, 9, 20, 1),
                PartPose.offsetAndRotation(-4.5f, -2f, 6.4f, 0.13962634f, 0f, -0.06981317f));
        PartDefinition coatTail2R = coatTailR.addOrReplaceChild("coat_tail2_r", CubeListBuilder.create()
                .texOffs(420, 22).addBox(-4f, 0f, -0.5f, 8, 16, 1),
                PartPose.offsetAndRotation(0f, 19.5f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition s10 = torso.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(276, 0).addBox(-2.5f, 0f, -0.5f, 5, 24, 1),
                PartPose.offsetAndRotation(8.5f, -24f, -6.4f, 0f, -0.13962634f, 0f));
        PartDefinition s11 = torso.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-0.5f, 0f, -6f, 1, 22, 12),
                PartPose.offsetAndRotation(10.2f, -24f, 0f, 0f, 0f, 0f));
        PartDefinition coatTailL = torso.addOrReplaceChild("coat_tail_l", CubeListBuilder.create()
                .texOffs(482, 0).addBox(-4.5f, 0f, -0.5f, 9, 20, 1),
                PartPose.offsetAndRotation(4.5f, -2f, 6.4f, 0.13962634f, 0f, 0.06981317f));
        PartDefinition coatTail2L = coatTailL.addOrReplaceChild("coat_tail2_l", CubeListBuilder.create()
                .texOffs(438, 22).addBox(-4f, 0f, -0.5f, 8, 16, 1),
                PartPose.offsetAndRotation(0f, 19.5f, 0f, 0.10471976f, 0f, 0f));
        PartDefinition s12 = torso.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(-10.6f, -19f, -2f, 0f, 0f, 0.13962634f));
        PartDefinition s13 = torso.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(-10.6f, -15f, -2f, 0f, 0f, 0.13962634f));
        PartDefinition s14 = torso.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(-10.6f, -11f, -2f, 0f, 0f, 0.13962634f));
        PartDefinition s15 = torso.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(-10.6f, -7f, -2f, 0f, 0f, 0.13962634f));
        PartDefinition s16 = torso.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(10.6f, -19f, -2f, 0f, 0f, -0.13962634f));
        PartDefinition s17 = torso.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(10.6f, -15f, -2f, 0f, 0f, -0.13962634f));
        PartDefinition s18 = torso.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(10.6f, -11f, -2f, 0f, 0f, -0.13962634f));
        PartDefinition s19 = torso.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(116, 41).addBox(-0.5f, -0.5f, -3f, 1, 1, 6),
                PartPose.offsetAndRotation(10.6f, -7f, -2f, 0f, 0f, -0.13962634f));
        PartDefinition s20 = torso.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(130, 41).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, -27f, 6.6f, -0.9599311f, 0f, 0f));
        PartDefinition s21 = torso.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(130, 41).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, -22.8f, 6.6f, -0.9599311f, 0f, 0f));
        PartDefinition s22 = torso.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(130, 41).addBox(-1f, -5f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, -18.6f, 6.6f, -0.9599311f, 0f, 0f));
        PartDefinition s23 = torso.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(54, 43).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -14.4f, 6.6f, -0.9599311f, 0f, 0f));
        PartDefinition s24 = torso.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(54, 43).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -10.2f, 6.6f, -0.9599311f, 0f, 0f));
        PartDefinition s25 = torso.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(54, 43).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -6f, 6.6f, -0.9599311f, 0f, 0f));
        PartDefinition s26 = torso.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-4f, -1f, -5f, 8, 2, 10),
                PartPose.offsetAndRotation(-13f, -29.5f, 0f, 0f, 0f, -0.17453292f));
        PartDefinition s27 = s26.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.6f, 1f, -4f, 0f, 0f, 0f));
        PartDefinition s28 = s26.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.6f, 1f, -2.4f, 0f, 0f, 0f));
        PartDefinition s29 = s26.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.6f, 1f, -0.8f, 0f, 0f, 0f));
        PartDefinition s30 = s26.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.6f, 1f, 0.8f, 0f, 0f, 0f));
        PartDefinition s31 = s26.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.6f, 1f, 2.4f, 0f, 0f, 0f));
        PartDefinition s32 = s26.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-3.6f, 1f, 4f, 0f, 0f, 0f));
        PartDefinition s33 = torso.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(0, 36).addBox(-4f, -1f, -5f, 8, 2, 10),
                PartPose.offsetAndRotation(13f, -29.5f, 0f, 0f, 0f, 0.17453292f));
        PartDefinition s34 = s33.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.6f, 1f, -4f, 0f, 0f, 0f));
        PartDefinition s35 = s33.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.6f, 1f, -2.4f, 0f, 0f, 0f));
        PartDefinition s36 = s33.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.6f, 1f, -0.8f, 0f, 0f, 0f));
        PartDefinition s37 = s33.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.6f, 1f, 0.8f, 0f, 0f, 0f));
        PartDefinition s38 = s33.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.6f, 1f, 2.4f, 0f, 0f, 0f));
        PartDefinition s39 = s33.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(160, 28).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3.6f, 1f, 4f, 0f, 0f, 0f));
        PartDefinition ruff = torso.addOrReplaceChild("ruff", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -29f, 0f, 0f, 0f, 0f));
        PartDefinition s40 = ruff.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(288, 41).addBox(-2.5f, -3f, -1f, 5, 5, 2),
                PartPose.offsetAndRotation(0f, 0f, 7.5f, 0.43633232f, 0f, 0f));
        PartDefinition s41 = ruff.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(164, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.002f)),
                PartPose.offsetAndRotation(2.676459f, 0f, 7.1961975f, 0.43633232f, 0.28559932f, 0f));
        PartDefinition s42 = ruff.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(178, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.004f)),
                PartPose.offsetAndRotation(5.1360874f, 0f, 6.3094015f, 0.43633232f, 0.57119864f, 0f));
        PartDefinition s43 = ruff.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(192, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.006f)),
                PartPose.offsetAndRotation(7.1796207f, 0f, 4.9114556f, 0.43633232f, 0.856798f, 0f));
        PartDefinition s44 = ruff.addOrReplaceChild("s44", CubeListBuilder.create()
                .texOffs(456, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.008f)),
                PartPose.offsetAndRotation(8.641503f, 0f, 3.115613f, 0.43633232f, 1.1423973f, 0f));
        PartDefinition s45 = ruff.addOrReplaceChild("s45", CubeListBuilder.create()
                .texOffs(470, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.010000001f)),
                PartPose.offsetAndRotation(9.403304f, 0f, 1.0673615f, 0.43633232f, 1.4279966f, 0f));
        PartDefinition s46 = ruff.addOrReplaceChild("s46", CubeListBuilder.create()
                .texOffs(484, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.012f)),
                PartPose.offsetAndRotation(9.403304f, 0f, -1.0673612f, 0.43633232f, 1.713596f, 0f));
        PartDefinition s47 = ruff.addOrReplaceChild("s47", CubeListBuilder.create()
                .texOffs(498, 42).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.014f)),
                PartPose.offsetAndRotation(8.641504f, 0f, -3.1156127f, 0.43633232f, 1.9991953f, 0f));
        PartDefinition s48 = ruff.addOrReplaceChild("s48", CubeListBuilder.create()
                .texOffs(334, 43).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.016f)),
                PartPose.offsetAndRotation(7.1796217f, 0f, -4.911455f, 0.43633232f, 2.2847946f, 0f));
        PartDefinition s49 = ruff.addOrReplaceChild("s49", CubeListBuilder.create()
                .texOffs(348, 43).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.018000001f)),
                PartPose.offsetAndRotation(5.1360874f, 0f, -6.3094015f, 0.43633232f, 2.570394f, 0f));
        PartDefinition s50 = ruff.addOrReplaceChild("s50", CubeListBuilder.create()
                .texOffs(362, 43).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.020000001f)),
                PartPose.offsetAndRotation(2.6764598f, 0f, -7.196197f, 0.43633232f, 2.8559933f, 0f));
        PartDefinition s51 = ruff.addOrReplaceChild("s51", CubeListBuilder.create()
                .texOffs(376, 43).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.022000002f)),
                PartPose.offsetAndRotation(-8.305164E-7f, 0f, -7.5f, 0.43633232f, 3.1415927f, 0f));
        PartDefinition s52 = ruff.addOrReplaceChild("s52", CubeListBuilder.create()
                .texOffs(390, 43).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.024f)),
                PartPose.offsetAndRotation(-2.676459f, 0f, -7.1961975f, 0.43633232f, 3.427192f, 0f));
        PartDefinition s53 = ruff.addOrReplaceChild("s53", CubeListBuilder.create()
                .texOffs(404, 43).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.026f)),
                PartPose.offsetAndRotation(-5.136087f, 0f, -6.309402f, 0.43633232f, 3.7127912f, 0f));
        PartDefinition s54 = ruff.addOrReplaceChild("s54", CubeListBuilder.create()
                .texOffs(206, 44).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.028f)),
                PartPose.offsetAndRotation(-7.179621f, 0f, -4.911455f, 0.43633232f, 3.9983907f, 0f));
        PartDefinition s55 = ruff.addOrReplaceChild("s55", CubeListBuilder.create()
                .texOffs(220, 44).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.030000001f)),
                PartPose.offsetAndRotation(-8.641503f, 0f, -3.1156132f, 0.43633232f, 4.28399f, 0f));
        PartDefinition s56 = ruff.addOrReplaceChild("s56", CubeListBuilder.create()
                .texOffs(234, 44).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.032f)),
                PartPose.offsetAndRotation(-9.403303f, 0f, -1.0673625f, 0.43633232f, 4.569589f, 0f));
        PartDefinition s57 = ruff.addOrReplaceChild("s57", CubeListBuilder.create()
                .texOffs(248, 44).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.034f)),
                PartPose.offsetAndRotation(-9.403303f, 0f, 1.0673628f, 0.43633232f, 4.855189f, 0f));
        PartDefinition s58 = ruff.addOrReplaceChild("s58", CubeListBuilder.create()
                .texOffs(262, 44).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.036000002f)),
                PartPose.offsetAndRotation(-8.641503f, 0f, 3.1156132f, 0.43633232f, 5.140788f, 0f));
        PartDefinition s59 = ruff.addOrReplaceChild("s59", CubeListBuilder.create()
                .texOffs(320, 46).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.038000003f)),
                PartPose.offsetAndRotation(-7.1796207f, 0f, 4.9114556f, 0.43633232f, 5.4263873f, 0f));
        PartDefinition s60 = ruff.addOrReplaceChild("s60", CubeListBuilder.create()
                .texOffs(440, 46).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.040000003f)),
                PartPose.offsetAndRotation(-5.1360884f, 0f, 6.309401f, 0.43633232f, 5.7119865f, 0f));
        PartDefinition s61 = ruff.addOrReplaceChild("s61", CubeListBuilder.create()
                .texOffs(36, 47).addBox(-2.5f, -3f, -1f, 5, 5, 2, new CubeDeformation(0.042000003f)),
                PartPose.offsetAndRotation(-2.6764612f, 0f, 7.196197f, 0.43633232f, 5.997586f, 0f));
        PartDefinition s62 = ruff.addOrReplaceChild("s62", CubeListBuilder.create()
                .texOffs(302, 47).addBox(-2f, -1.5f, -1f, 4, 3, 2),
                PartPose.offsetAndRotation(-2.6f, 2f, -8f, 0f, 0f, -0.20943952f));
        PartDefinition s63 = ruff.addOrReplaceChild("s63", CubeListBuilder.create()
                .texOffs(302, 47).addBox(-2f, -1.5f, -1f, 4, 3, 2),
                PartPose.offsetAndRotation(2.6f, 2f, -8f, 0f, 0f, 0.20943952f));
        PartDefinition s64 = ruff.addOrReplaceChild("s64", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 2f, -8.4f, 0f, 0f, 0f));
        PartDefinition neck = torso.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(116, 28).addBox(-3f, -7f, -3f, 6, 7, 6),
                PartPose.offsetAndRotation(0f, -30f, 0f, 0f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(212, 0).addBox(-7f, -17f, -6f, 14, 13, 12),
                PartPose.offsetAndRotation(0f, -6.5f, -1f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(164, 27).addBox(-6f, 0f, -8f, 12, 5, 10),
                PartPose.offsetAndRotation(0f, -4f, 2f, 0f, 0f, 0f));
        PartDefinition s65 = head.addOrReplaceChild("s65", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-5.3f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s66 = jaw.addOrReplaceChild("s66", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-5.3f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s67 = head.addOrReplaceChild("s67", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.97f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s68 = jaw.addOrReplaceChild("s68", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.97f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s69 = head.addOrReplaceChild("s69", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2.64f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s70 = jaw.addOrReplaceChild("s70", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2.64f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s71 = head.addOrReplaceChild("s71", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.31f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s72 = jaw.addOrReplaceChild("s72", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.31f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s73 = head.addOrReplaceChild("s73", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0.02f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s74 = jaw.addOrReplaceChild("s74", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0.02f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s75 = head.addOrReplaceChild("s75", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.35f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s76 = jaw.addOrReplaceChild("s76", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.35f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s77 = head.addOrReplaceChild("s77", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2.68f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s78 = jaw.addOrReplaceChild("s78", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2.68f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s79 = head.addOrReplaceChild("s79", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(4.01f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s80 = jaw.addOrReplaceChild("s80", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(4.01f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s81 = head.addOrReplaceChild("s81", CubeListBuilder.create()
                .texOffs(160, 33).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(5.34f, -4f, -6.1f, 0f, 0f, 0f));
        PartDefinition s82 = jaw.addOrReplaceChild("s82", CubeListBuilder.create()
                .texOffs(208, 33).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(5.34f, 0f, -8.1f, 0f, 0f, 0f));
        PartDefinition s83 = head.addOrReplaceChild("s83", CubeListBuilder.create()
                .texOffs(456, 34).addBox(-0.5f, -0.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-4.8f, -4.5f, -6.3f, 0f, 0f, 0f));
        PartDefinition s84 = head.addOrReplaceChild("s84", CubeListBuilder.create()
                .texOffs(456, 34).addBox(-0.5f, -0.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2.4f, -4.5f, -6.3f, 0f, 0f, 0f));
        PartDefinition s85 = head.addOrReplaceChild("s85", CubeListBuilder.create()
                .texOffs(456, 34).addBox(-0.5f, -0.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.5f, -6.3f, 0f, 0f, 0f));
        PartDefinition s86 = head.addOrReplaceChild("s86", CubeListBuilder.create()
                .texOffs(456, 34).addBox(-0.5f, -0.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2.4f, -4.5f, -6.3f, 0f, 0f, 0f));
        PartDefinition s87 = head.addOrReplaceChild("s87", CubeListBuilder.create()
                .texOffs(456, 34).addBox(-0.5f, -0.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(4.8f, -4.5f, -6.3f, 0f, 0f, 0f));
        PartDefinition hair0 = head.addOrReplaceChild("hair0", CubeListBuilder.create()
                .texOffs(312, 24).addBox(-1f, 0f, -1f, 2, 12, 2),
                PartPose.offsetAndRotation(-6.5778484f, -16f, 2.881111f, 0f, 0f, 0f));
        PartDefinition hair1 = head.addOrReplaceChild("hair1", CubeListBuilder.create()
                .texOffs(502, 0).addBox(-1f, 0f, -1f, 2, 17, 2),
                PartPose.offsetAndRotation(-5.119476f, -16f, 4.750991f, 0f, 0f, 0f));
        PartDefinition hair2 = head.addOrReplaceChild("hair2", CubeListBuilder.create()
                .texOffs(502, 19).addBox(-1f, 0f, -1f, 2, 16, 2),
                PartPose.offsetAndRotation(-2.8471565f, -16f, 6.0245f, 0f, 0f, 0f));
        PartDefinition hair3 = head.addOrReplaceChild("hair3", CubeListBuilder.create()
                .texOffs(288, 24).addBox(-1f, 0f, -1f, 2, 15, 2),
                PartPose.offsetAndRotation(-0.12216684f, -16f, 6.499162f, 0f, 0f, 0f));
        PartDefinition hair4 = head.addOrReplaceChild("hair4", CubeListBuilder.create()
                .texOffs(296, 24).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(2.6222463f, -16f, 6.099511f, 0f, 0f, 0f));
        PartDefinition hair5 = head.addOrReplaceChild("hair5", CubeListBuilder.create()
                .texOffs(304, 24).addBox(-1f, 0f, -1f, 2, 13, 2),
                PartPose.offsetAndRotation(4.9497476f, -16f, 4.889087f, 0f, 0f, 0f));
        PartDefinition hair6 = head.addOrReplaceChild("hair6", CubeListBuilder.create()
                .texOffs(312, 24).addBox(-1f, 0f, -1f, 2, 12, 2),
                PartPose.offsetAndRotation(6.490287f, -16f, 3.0603366f, 0f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-6.5f, -14f, 2f, 0f, 0f, -0.61086524f));
        PartDefinition s88 = hornR.addOrReplaceChild("s88", CubeListBuilder.create()
                .texOffs(140, 28).addBox(-2.5f, -6f, -2.5f, 5, 6, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s89 = s88.addOrReplaceChild("s89", CubeListBuilder.create()
                .texOffs(140, 28).addBox(-2.5f, -6f, -2.5f, 5, 6, 5, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s90 = s89.addOrReplaceChild("s90", CubeListBuilder.create()
                .texOffs(36, 36).addBox(-2f, -6f, -2.5f, 4, 6, 5, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s91 = s90.addOrReplaceChild("s91", CubeListBuilder.create()
                .texOffs(36, 36).addBox(-2f, -6f, -2.5f, 4, 6, 5, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s92 = s91.addOrReplaceChild("s92", CubeListBuilder.create()
                .texOffs(320, 24).addBox(-1.5f, -6f, -2.5f, 3, 6, 5, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s93 = s92.addOrReplaceChild("s93", CubeListBuilder.create()
                .texOffs(320, 24).addBox(-1.5f, -6f, -2.5f, 3, 6, 5, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s94 = s93.addOrReplaceChild("s94", CubeListBuilder.create()
                .texOffs(320, 35).addBox(-1f, -6f, -2.5f, 2, 6, 5, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create(),
                PartPose.offsetAndRotation(6.5f, -14f, 2f, 0f, 0f, 0.61086524f));
        PartDefinition s95 = hornL.addOrReplaceChild("s95", CubeListBuilder.create()
                .texOffs(140, 28).addBox(-2.5f, -6f, -2.5f, 5, 6, 5),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s96 = s95.addOrReplaceChild("s96", CubeListBuilder.create()
                .texOffs(140, 28).addBox(-2.5f, -6f, -2.5f, 5, 6, 5, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s97 = s96.addOrReplaceChild("s97", CubeListBuilder.create()
                .texOffs(36, 36).addBox(-2f, -6f, -2.5f, 4, 6, 5, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s98 = s97.addOrReplaceChild("s98", CubeListBuilder.create()
                .texOffs(36, 36).addBox(-2f, -6f, -2.5f, 4, 6, 5, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s99 = s98.addOrReplaceChild("s99", CubeListBuilder.create()
                .texOffs(320, 24).addBox(-1.5f, -6f, -2.5f, 3, 6, 5, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s100 = s99.addOrReplaceChild("s100", CubeListBuilder.create()
                .texOffs(320, 24).addBox(-1.5f, -6f, -2.5f, 3, 6, 5, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s101 = s100.addOrReplaceChild("s101", CubeListBuilder.create()
                .texOffs(320, 35).addBox(-1f, -6f, -2.5f, 2, 6, 5, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(212, 25).addBox(-10f, -1f, -9f, 20, 1, 18)
                .texOffs(164, 0).addBox(-6f, -16f, -6f, 12, 15, 12)
                .texOffs(64, 34).addBox(-6.5f, -17f, -6.5f, 13, 1, 13),
                PartPose.offsetAndRotation(1f, -17f, 0f, 0f, 0f, 0.17453292f));
        PartDefinition s102 = hat.addOrReplaceChild("s102", CubeListBuilder.create()
                .texOffs(8, 48).addBox(-1.5f, -1.5f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0f, -2.5f, -6.3f, 0f, 0f, 0f));
        PartDefinition s103 = hat.addOrReplaceChild("s103", CubeListBuilder.create()
                .texOffs(54, 36).addBox(-2f, -3f, -0.5f, 4, 6, 1),
                PartPose.offsetAndRotation(3.5f, -6f, -6.4f, 0f, 0f, -0.20943952f));
        PartDefinition armR = torso.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-3f, 0f, -3f, 6, 22, 6),
                PartPose.offsetAndRotation(-14f, -26f, 0f, 0f, 0f, 0f));
        PartDefinition foreR = armR.addOrReplaceChild("fore_r", CubeListBuilder.create()
                .texOffs(462, 21).addBox(-2.5f, 0f, -2.5f, 5, 16, 5)
                .texOffs(140, 39).addBox(-3f, 14f, -3f, 6, 4, 6)
                .texOffs(440, 39).addBox(-2f, 17f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(0f, 21.5f, 0f, 0f, 0f, 0f));
        PartDefinition handR = foreR.addOrReplaceChild("hand_r", CubeListBuilder.create()
                .texOffs(420, 39).addBox(-3.5f, 0f, -1.5f, 7, 6, 3),
                PartPose.offsetAndRotation(0f, 19.5f, 0f, 0f, 0f, 0f));
        PartDefinition fingerR0 = handR.addOrReplaceChild("finger_r0", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(-2.7f, 5.5f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s104 = fingerR0.addOrReplaceChild("s104", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s105 = s104.addOrReplaceChild("s105", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition fingerR1 = handR.addOrReplaceChild("finger_r1", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f))
                .texOffs(208, 36).addBox(-0.5f, 2f, -0.5f, 1, 1, 1, new CubeDeformation(0.45f)),
                PartPose.offsetAndRotation(-0.9f, 5.5f, 0f, 0f, 0f, 0.05235988f));
        PartDefinition s106 = fingerR1.addOrReplaceChild("s106", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s107 = s106.addOrReplaceChild("s107", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition fingerR2 = handR.addOrReplaceChild("finger_r2", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0.9f, 5.5f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s108 = fingerR2.addOrReplaceChild("s108", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s109 = s108.addOrReplaceChild("s109", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition fingerR3 = handR.addOrReplaceChild("finger_r3", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f))
                .texOffs(456, 37).addBox(-0.5f, 2f, -0.5f, 1, 1, 1, new CubeDeformation(0.45f)),
                PartPose.offsetAndRotation(2.7f, 5.5f, 0f, 0f, 0f, -0.15707964f));
        PartDefinition s110 = fingerR3.addOrReplaceChild("s110", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s111 = s110.addOrReplaceChild("s111", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition s112 = handR.addOrReplaceChild("s112", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(-3.8f, 1.5f, 0f, 0f, 0f, -0.6981317f));
        PartDefinition control = handR.addOrReplaceChild("control", CubeListBuilder.create()
                .texOffs(62, 48).addBox(-13f, -1f, -1f, 26, 2, 2)
                .texOffs(288, 0).addBox(-1f, -1f, -11f, 2, 2, 22, new CubeDeformation(0.05f))
                .texOffs(304, 39).addBox(-2f, -2f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition s113 = control.addOrReplaceChild("s113", CubeListBuilder.create()
                .texOffs(276, 44).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-13f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ctrl0 = control.addOrReplaceChild("ctrl0", CubeListBuilder.create()
                .texOffs(208, 38).addBox(-0.5f, 0f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-13f, 1.5f, 0f, 0f, 0f, 0f));
        PartDefinition s114 = control.addOrReplaceChild("s114", CubeListBuilder.create()
                .texOffs(276, 44).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(13f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ctrl1 = control.addOrReplaceChild("ctrl1", CubeListBuilder.create()
                .texOffs(208, 38).addBox(-0.5f, 0f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(13f, 1.5f, 0f, 0f, 0f, 0f));
        PartDefinition s115 = control.addOrReplaceChild("s115", CubeListBuilder.create()
                .texOffs(276, 44).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 0f, -11f, 0f, 0f, 0f));
        PartDefinition ctrl2 = control.addOrReplaceChild("ctrl2", CubeListBuilder.create()
                .texOffs(208, 38).addBox(-0.5f, 0f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 1.5f, -11f, 0f, 0f, 0f));
        PartDefinition s116 = control.addOrReplaceChild("s116", CubeListBuilder.create()
                .texOffs(276, 44).addBox(-1.5f, -1.5f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 0f, 11f, 0f, 0f, 0f));
        PartDefinition ctrl3 = control.addOrReplaceChild("ctrl3", CubeListBuilder.create()
                .texOffs(208, 38).addBox(-0.5f, 0f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 1.5f, 11f, 0f, 0f, 0f));
        PartDefinition armL = torso.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(140, 0).addBox(-3f, 0f, -3f, 6, 22, 6),
                PartPose.offsetAndRotation(14f, -26f, 0f, 0f, 0f, 0f));
        PartDefinition foreL = armL.addOrReplaceChild("fore_l", CubeListBuilder.create()
                .texOffs(482, 21).addBox(-2.5f, 0f, -2.5f, 5, 16, 5)
                .texOffs(140, 39).addBox(-3f, 14f, -3f, 6, 4, 6)
                .texOffs(440, 39).addBox(-2f, 17f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(0f, 21.5f, 0f, 0f, 0f, 0f));
        PartDefinition handL = foreL.addOrReplaceChild("hand_l", CubeListBuilder.create()
                .texOffs(420, 39).addBox(-3.5f, 0f, -1.5f, 7, 6, 3),
                PartPose.offsetAndRotation(0f, 19.5f, 0f, 0f, 0f, 0f));
        PartDefinition fingerL0 = handL.addOrReplaceChild("finger_l0", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(-2.7f, 5.5f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s117 = fingerL0.addOrReplaceChild("s117", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s118 = s117.addOrReplaceChild("s118", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition fingerL1 = handL.addOrReplaceChild("finger_l1", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f))
                .texOffs(208, 36).addBox(-0.5f, 2f, -0.5f, 1, 1, 1, new CubeDeformation(0.45f)),
                PartPose.offsetAndRotation(-0.9f, 5.5f, 0f, 0f, 0f, 0.05235988f));
        PartDefinition s119 = fingerL1.addOrReplaceChild("s119", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s120 = s119.addOrReplaceChild("s120", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition fingerL2 = handL.addOrReplaceChild("finger_l2", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0.9f, 5.5f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s121 = fingerL2.addOrReplaceChild("s121", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s122 = s121.addOrReplaceChild("s122", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition fingerL3 = handL.addOrReplaceChild("finger_l3", CubeListBuilder.create()
                .texOffs(456, 22).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(0.2f))
                .texOffs(456, 37).addBox(-0.5f, 2f, -0.5f, 1, 1, 1, new CubeDeformation(0.45f)),
                PartPose.offsetAndRotation(2.7f, 5.5f, 0f, 0f, 0f, -0.15707964f));
        PartDefinition s123 = fingerL3.addOrReplaceChild("s123", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 5.8f, 0f, 0.31415927f, 0f, 0f));
        PartDefinition s124 = s123.addOrReplaceChild("s124", CubeListBuilder.create()
                .texOffs(456, 29).addBox(-0.5f, 0f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 4.8f, 0f, 0.38397244f, 0f, 0f));
        PartDefinition s125 = handL.addOrReplaceChild("s125", CubeListBuilder.create()
                .texOffs(208, 27).addBox(-0.5f, 0f, -0.5f, 1, 5, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(3.8f, 1.5f, 0f, 0f, 0f, 0.6981317f));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "waist" -> root.getChild("all").getChild("waist");
            case "torso" -> root.getChild("all").getChild("waist").getChild("torso");
            case "s0" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s0");
            case "s1" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s1");
            case "s2" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s2");
            case "s3" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s3");
            case "s4" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s4");
            case "s5" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s5");
            case "s6" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s6");
            case "s7" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s7");
            case "s8" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s8");
            case "s9" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s9");
            case "coat_tail_r" -> root.getChild("all").getChild("waist").getChild("torso").getChild("coat_tail_r");
            case "coat_tail2_r" -> root.getChild("all").getChild("waist").getChild("torso").getChild("coat_tail_r").getChild("coat_tail2_r");
            case "s10" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s10");
            case "s11" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s11");
            case "coat_tail_l" -> root.getChild("all").getChild("waist").getChild("torso").getChild("coat_tail_l");
            case "coat_tail2_l" -> root.getChild("all").getChild("waist").getChild("torso").getChild("coat_tail_l").getChild("coat_tail2_l");
            case "s12" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s12");
            case "s13" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s13");
            case "s14" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s14");
            case "s15" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s15");
            case "s16" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s16");
            case "s17" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s17");
            case "s18" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s18");
            case "s19" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s19");
            case "s20" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s20");
            case "s21" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s21");
            case "s22" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s22");
            case "s23" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s23");
            case "s24" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s24");
            case "s25" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s25");
            case "s26" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26");
            case "s27" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26").getChild("s27");
            case "s28" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26").getChild("s28");
            case "s29" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26").getChild("s29");
            case "s30" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26").getChild("s30");
            case "s31" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26").getChild("s31");
            case "s32" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s26").getChild("s32");
            case "s33" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33");
            case "s34" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33").getChild("s34");
            case "s35" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33").getChild("s35");
            case "s36" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33").getChild("s36");
            case "s37" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33").getChild("s37");
            case "s38" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33").getChild("s38");
            case "s39" -> root.getChild("all").getChild("waist").getChild("torso").getChild("s33").getChild("s39");
            case "ruff" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff");
            case "s40" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s40");
            case "s41" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s41");
            case "s42" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s42");
            case "s43" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s43");
            case "s44" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s44");
            case "s45" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s45");
            case "s46" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s46");
            case "s47" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s47");
            case "s48" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s48");
            case "s49" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s49");
            case "s50" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s50");
            case "s51" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s51");
            case "s52" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s52");
            case "s53" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s53");
            case "s54" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s54");
            case "s55" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s55");
            case "s56" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s56");
            case "s57" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s57");
            case "s58" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s58");
            case "s59" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s59");
            case "s60" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s60");
            case "s61" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s61");
            case "s62" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s62");
            case "s63" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s63");
            case "s64" -> root.getChild("all").getChild("waist").getChild("torso").getChild("ruff").getChild("s64");
            case "neck" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck");
            case "head" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head");
            case "jaw" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw");
            case "s65" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s65");
            case "s66" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s66");
            case "s67" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s67");
            case "s68" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s68");
            case "s69" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s69");
            case "s70" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s70");
            case "s71" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s71");
            case "s72" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s72");
            case "s73" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s73");
            case "s74" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s74");
            case "s75" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s75");
            case "s76" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s76");
            case "s77" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s77");
            case "s78" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s78");
            case "s79" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s79");
            case "s80" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s80");
            case "s81" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s81");
            case "s82" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("jaw").getChild("s82");
            case "s83" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s83");
            case "s84" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s84");
            case "s85" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s85");
            case "s86" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s86");
            case "s87" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("s87");
            case "hair0" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair0");
            case "hair1" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair1");
            case "hair2" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair2");
            case "hair3" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair3");
            case "hair4" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair4");
            case "hair5" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair5");
            case "hair6" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hair6");
            case "horn_r" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r");
            case "s88" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88");
            case "s89" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88").getChild("s89");
            case "s90" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88").getChild("s89").getChild("s90");
            case "s91" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88").getChild("s89").getChild("s90").getChild("s91");
            case "s92" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88").getChild("s89").getChild("s90").getChild("s91").getChild("s92");
            case "s93" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88").getChild("s89").getChild("s90").getChild("s91").getChild("s92").getChild("s93");
            case "s94" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_r").getChild("s88").getChild("s89").getChild("s90").getChild("s91").getChild("s92").getChild("s93").getChild("s94");
            case "horn_l" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l");
            case "s95" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95");
            case "s96" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95").getChild("s96");
            case "s97" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95").getChild("s96").getChild("s97");
            case "s98" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95").getChild("s96").getChild("s97").getChild("s98");
            case "s99" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95").getChild("s96").getChild("s97").getChild("s98").getChild("s99");
            case "s100" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95").getChild("s96").getChild("s97").getChild("s98").getChild("s99").getChild("s100");
            case "s101" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("horn_l").getChild("s95").getChild("s96").getChild("s97").getChild("s98").getChild("s99").getChild("s100").getChild("s101");
            case "hat" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hat");
            case "s102" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hat").getChild("s102");
            case "s103" -> root.getChild("all").getChild("waist").getChild("torso").getChild("neck").getChild("head").getChild("hat").getChild("s103");
            case "arm_r" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r");
            case "fore_r" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r");
            case "hand_r" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r");
            case "finger_r0" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r0");
            case "s104" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r0").getChild("s104");
            case "s105" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r0").getChild("s104").getChild("s105");
            case "finger_r1" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r1");
            case "s106" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r1").getChild("s106");
            case "s107" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r1").getChild("s106").getChild("s107");
            case "finger_r2" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r2");
            case "s108" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r2").getChild("s108");
            case "s109" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r2").getChild("s108").getChild("s109");
            case "finger_r3" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r3");
            case "s110" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r3").getChild("s110");
            case "s111" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("finger_r3").getChild("s110").getChild("s111");
            case "s112" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("s112");
            case "control" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control");
            case "s113" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("s113");
            case "ctrl0" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("ctrl0");
            case "s114" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("s114");
            case "ctrl1" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("ctrl1");
            case "s115" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("s115");
            case "ctrl2" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("ctrl2");
            case "s116" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("s116");
            case "ctrl3" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_r").getChild("fore_r").getChild("hand_r").getChild("control").getChild("ctrl3");
            case "arm_l" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l");
            case "fore_l" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l");
            case "hand_l" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l");
            case "finger_l0" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l0");
            case "s117" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l0").getChild("s117");
            case "s118" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l0").getChild("s117").getChild("s118");
            case "finger_l1" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l1");
            case "s119" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l1").getChild("s119");
            case "s120" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l1").getChild("s119").getChild("s120");
            case "finger_l2" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l2");
            case "s121" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l2").getChild("s121");
            case "s122" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l2").getChild("s121").getChild("s122");
            case "finger_l3" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l3");
            case "s123" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l3").getChild("s123");
            case "s124" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("finger_l3").getChild("s123").getChild("s124");
            case "s125" -> root.getChild("all").getChild("waist").getChild("torso").getChild("arm_l").getChild("fore_l").getChild("hand_l").getChild("s125");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
