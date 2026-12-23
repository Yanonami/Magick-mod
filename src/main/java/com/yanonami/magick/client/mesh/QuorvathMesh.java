package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (quorvath): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class QuorvathMesh
{
    private QuorvathMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = all.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -5f, -12f, 12, 10, 24)
                .texOffs(72, 0).addBox(-5f, -6f, -10f, 10, 1, 19)
                .texOffs(72, 20).addBox(-6.5f, -6f, -12f, 13, 6, 8, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = body.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-6.2f, -1f, -6f, 0f, 0f, 0.10471976f));
        PartDefinition s1 = body.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-6.2f, -1f, -2.8f, 0f, 0f, 0.10471976f));
        PartDefinition s2 = body.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-6.2f, -1f, 0.4f, 0f, 0f, 0.10471976f));
        PartDefinition s3 = body.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-6.2f, -1f, 3.6f, 0f, 0f, 0.10471976f));
        PartDefinition s4 = body.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(6.2f, -1f, -6f, 0f, 0f, -0.10471976f));
        PartDefinition s5 = body.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(6.2f, -1f, -2.8f, 0f, 0f, -0.10471976f));
        PartDefinition s6 = body.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(6.2f, -1f, 0.4f, 0f, 0f, -0.10471976f));
        PartDefinition s7 = body.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(252, 0).addBox(-0.5f, -2f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(6.2f, -1f, 3.6f, 0f, 0f, -0.10471976f));
        PartDefinition s8 = body.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(246, 0).addBox(-0.5f, -6f, -1f, 1, 6, 2),
                PartPose.offsetAndRotation(-0.4f, -6.5f, -10f, -0.6981317f, 0f, 0.13962634f));
        PartDefinition s9 = body.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(246, 8).addBox(-0.5f, -5f, -1f, 1, 5, 2),
                PartPose.offsetAndRotation(0.4f, -6.5f, -7.6f, -0.6632251f, 0f, -0.13962634f));
        PartDefinition s10 = body.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(248, 15).addBox(-0.5f, -4f, -1f, 1, 4, 2),
                PartPose.offsetAndRotation(-0.4f, -6.5f, -5.2f, -0.62831855f, 0f, 0.13962634f));
        PartDefinition s11 = body.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(248, 15).addBox(-0.5f, -4f, -1f, 1, 4, 2),
                PartPose.offsetAndRotation(0.4f, -6.5f, -2.8f, -0.5934119f, 0f, -0.13962634f));
        PartDefinition s12 = body.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(248, 52).addBox(-0.5f, -3f, -1f, 1, 3, 2),
                PartPose.offsetAndRotation(-0.4f, -6.5f, -0.4f, -0.55850536f, 0f, 0.13962634f));
        PartDefinition s13 = body.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(248, 15).addBox(-0.5f, -4f, -1f, 1, 4, 2),
                PartPose.offsetAndRotation(0.4f, -6.5f, 2f, -0.5235988f, 0f, -0.13962634f));
        PartDefinition s14 = body.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(248, 52).addBox(-0.5f, -3f, -1f, 1, 3, 2),
                PartPose.offsetAndRotation(-0.4f, -6.5f, 4.4f, -0.4886922f, 0f, 0.13962634f));
        PartDefinition s15 = body.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(248, 15).addBox(-0.5f, -4f, -1f, 1, 4, 2),
                PartPose.offsetAndRotation(0.4f, -6.5f, 6.8f, -0.4537856f, 0f, -0.13962634f));
        PartDefinition s16 = body.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(248, 52).addBox(-0.5f, -3f, -1f, 1, 3, 2),
                PartPose.offsetAndRotation(-0.4f, -6.5f, 9.2f, -0.41887903f, 0f, 0.13962634f));
        PartDefinition s17 = body.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(248, 33).addBox(-0.5f, 0f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-4f, 5f, -8f, 0f, 0f, 0f));
        PartDefinition s18 = body.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(252, 12).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1f, 5f, -4.6f, 0f, 0f, 0f));
        PartDefinition s19 = body.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(120, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-3f, 5f, -1.2f, 0f, 0f, 0f));
        PartDefinition s20 = body.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(248, 33).addBox(-0.5f, 0f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(2f, 5f, 2.2f, 0f, 0f, 0f));
        PartDefinition s21 = body.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(252, 12).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, 5f, 5.6f, 0f, 0f, 0f));
        PartDefinition s22 = body.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(120, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(3f, 5f, 9f, 0f, 0f, 0f));
        PartDefinition s23 = body.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(138, 48).addBox(-3.5f, -1f, -1f, 7, 3, 2)
                .texOffs(138, 53).addBox(-3f, 1.2f, -1.2f, 6, 3, 2, new CubeDeformation(0.01f))
                .texOffs(112, 54).addBox(-2.5f, 3.4f, -1.4f, 5, 3, 2, new CubeDeformation(0.02f)),
                PartPose.offsetAndRotation(0f, -2f, -12.2f, 0f, 0f, 0f));
        PartDefinition s24 = s23.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(252, 44).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0f, -0.5f, -2.6f, 0f, 0f, 0f));
        PartDefinition s25 = s23.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(134, 54).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(1.5666538f, 0.7f, -2.6f, 0f, 0f, 0f));
        PartDefinition s26 = s23.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(78, 55).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(1.9476953f, 1.9f, -2.6f, 0f, 0f, 0f));
        PartDefinition s27 = s23.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(82, 55).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(0.85475975f, 3.1f, -2.6f, 0f, 0f, 0f));
        PartDefinition s28 = s23.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(86, 55).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(-0.8850409f, 4.3f, -2.6f, 0f, 0f, 0f));
        PartDefinition s29 = s23.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(90, 55).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.15f)),
                PartPose.offsetAndRotation(-1.9550602f, 5.5f, -2.6f, 0f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(214, 18).addBox(-4.5f, -9f, -4f, 9, 9, 8),
                PartPose.offsetAndRotation(0f, -3f, -11f, 0.55850536f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(190, 47).addBox(-3f, -3f, 0f, 6, 6, 2),
                PartPose.offsetAndRotation(0f, -9f, -1f, -0.55850536f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition sidehead0 = head.addOrReplaceChild("sidehead0", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-3.5f, -3f, -7f, 7, 6, 8)
                .texOffs(16, 55).addBox(-2f, -0.5f, -9.5f, 4, 2, 3),
                PartPose.offsetAndRotation(-4.5f, -4.5f, -1f, -0.13962634f, -0.31415927f, 0.10471976f));
        PartDefinition sidejaw0 = sidehead0.addOrReplaceChild("sidejaw0", CubeListBuilder.create()
                .texOffs(16, 48).addBox(-2f, 0f, -7.5f, 4, 1, 6),
                PartPose.offsetAndRotation(0f, 1.5f, -2f, 0f, 0f, 0f));
        PartDefinition s30 = sidehead0.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(248, 21).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(-2.2f, -3f, -2f, -0.20943952f, 0f, -0.4886922f));
        PartDefinition s31 = sidehead0.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(248, 27).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(2.2f, -3f, -2f, -0.20943952f, 0f, 0f));
        PartDefinition s32 = sidehead0.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(126, 54).addBox(0f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s33 = sidehead0.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2f, 3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s34 = sidehead0.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(126, 54).addBox(0f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(3.5f, 0f, -6.5f, 0f, 0f, 0f));
        PartDefinition s35 = sidehead0.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s36 = sidehead0.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(126, 54).addBox(0f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(3.5f, 2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s37 = sidehead0.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2f, 3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s38 = sidehead0.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s39 = sidehead0.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, 3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s40 = sidehead0.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 0f, -4.3f, 0f, 0f, 0f));
        PartDefinition s41 = sidehead0.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s42 = sidehead0.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s43 = sidehead0.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, 3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s44 = sidehead0.addOrReplaceChild("s44", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s45 = sidehead0.addOrReplaceChild("s45", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, 3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s46 = sidehead0.addOrReplaceChild("s46", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 0f, -2.1f, 0f, 0f, 0f));
        PartDefinition s47 = sidehead0.addOrReplaceChild("s47", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s48 = sidehead0.addOrReplaceChild("s48", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s49 = sidehead0.addOrReplaceChild("s49", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, 3f, -2.1f, 0f, 0f, 0f));
        PartDefinition sidehead1 = head.addOrReplaceChild("sidehead1", CubeListBuilder.create()
                .texOffs(30, 34).addBox(-3.5f, -3f, -7f, 7, 6, 8)
                .texOffs(30, 55).addBox(-2f, -0.5f, -9.5f, 4, 2, 3),
                PartPose.offsetAndRotation(4.5f, -4.5f, -1f, -0.13962634f, 0.31415927f, -0.10471976f));
        PartDefinition sidejaw1 = sidehead1.addOrReplaceChild("sidejaw1", CubeListBuilder.create()
                .texOffs(36, 48).addBox(-2f, 0f, -7.5f, 4, 1, 6),
                PartPose.offsetAndRotation(0f, 1.5f, -2f, 0f, 0f, 0f));
        PartDefinition s50 = sidehead1.addOrReplaceChild("s50", CubeListBuilder.create()
                .texOffs(248, 46).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(-2.2f, -3f, -2f, -0.20943952f, 0f, 0f));
        PartDefinition s51 = sidehead1.addOrReplaceChild("s51", CubeListBuilder.create()
                .texOffs(108, 48).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(2.2f, -3f, -2f, -0.20943952f, 0f, 0.4886922f));
        PartDefinition s52 = sidehead1.addOrReplaceChild("s52", CubeListBuilder.create()
                .texOffs(126, 54).addBox(-3f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s53 = sidehead1.addOrReplaceChild("s53", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2f, 3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s54 = sidehead1.addOrReplaceChild("s54", CubeListBuilder.create()
                .texOffs(126, 54).addBox(-3f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 0f, -6.5f, 0f, 0f, 0f));
        PartDefinition s55 = sidehead1.addOrReplaceChild("s55", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s56 = sidehead1.addOrReplaceChild("s56", CubeListBuilder.create()
                .texOffs(126, 54).addBox(-3f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s57 = sidehead1.addOrReplaceChild("s57", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2f, 3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s58 = sidehead1.addOrReplaceChild("s58", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s59 = sidehead1.addOrReplaceChild("s59", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, 3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s60 = sidehead1.addOrReplaceChild("s60", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 0f, -4.3f, 0f, 0f, 0f));
        PartDefinition s61 = sidehead1.addOrReplaceChild("s61", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s62 = sidehead1.addOrReplaceChild("s62", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s63 = sidehead1.addOrReplaceChild("s63", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, 3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s64 = sidehead1.addOrReplaceChild("s64", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s65 = sidehead1.addOrReplaceChild("s65", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, 3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s66 = sidehead1.addOrReplaceChild("s66", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 0f, -2.1f, 0f, 0f, 0f));
        PartDefinition s67 = sidehead1.addOrReplaceChild("s67", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s68 = sidehead1.addOrReplaceChild("s68", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s69 = sidehead1.addOrReplaceChild("s69", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, 0f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, 3f, -2.1f, 0f, 0f, 0f));
        PartDefinition sidehead2 = head.addOrReplaceChild("sidehead2", CubeListBuilder.create()
                .texOffs(60, 34).addBox(-3.5f, -3f, -7f, 7, 6, 8)
                .texOffs(44, 55).addBox(-2f, -0.5f, -9.5f, 4, 2, 3),
                PartPose.offsetAndRotation(-4.5f, 4.5f, -1f, 0.13962634f, -0.31415927f, -0.10471976f));
        PartDefinition sidejaw2 = sidehead2.addOrReplaceChild("sidejaw2", CubeListBuilder.create()
                .texOffs(56, 48).addBox(-2f, 0f, -7.5f, 4, 1, 6),
                PartPose.offsetAndRotation(0f, 1.5f, -2f, 0f, 0f, 0f));
        PartDefinition s70 = sidehead2.addOrReplaceChild("s70", CubeListBuilder.create()
                .texOffs(114, 48).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(-2.2f, -3f, -2f, -0.20943952f, 0f, -0.4886922f));
        PartDefinition s71 = sidehead2.addOrReplaceChild("s71", CubeListBuilder.create()
                .texOffs(120, 48).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(2.2f, -3f, -2f, -0.20943952f, 0f, 0f));
        PartDefinition s72 = sidehead2.addOrReplaceChild("s72", CubeListBuilder.create()
                .texOffs(126, 54).addBox(0f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s73 = sidehead2.addOrReplaceChild("s73", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2f, -3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s74 = sidehead2.addOrReplaceChild("s74", CubeListBuilder.create()
                .texOffs(126, 54).addBox(0f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(3.5f, 0f, -6.5f, 0f, 0f, 0f));
        PartDefinition s75 = sidehead2.addOrReplaceChild("s75", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s76 = sidehead2.addOrReplaceChild("s76", CubeListBuilder.create()
                .texOffs(126, 54).addBox(0f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(3.5f, 2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s77 = sidehead2.addOrReplaceChild("s77", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2f, -3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s78 = sidehead2.addOrReplaceChild("s78", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s79 = sidehead2.addOrReplaceChild("s79", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, -3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s80 = sidehead2.addOrReplaceChild("s80", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 0f, -4.3f, 0f, 0f, 0f));
        PartDefinition s81 = sidehead2.addOrReplaceChild("s81", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s82 = sidehead2.addOrReplaceChild("s82", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s83 = sidehead2.addOrReplaceChild("s83", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, -3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s84 = sidehead2.addOrReplaceChild("s84", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, -2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s85 = sidehead2.addOrReplaceChild("s85", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, -3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s86 = sidehead2.addOrReplaceChild("s86", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 0f, -2.1f, 0f, 0f, 0f));
        PartDefinition s87 = sidehead2.addOrReplaceChild("s87", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s88 = sidehead2.addOrReplaceChild("s88", CubeListBuilder.create()
                .texOffs(72, 55).addBox(0f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(3.5f, 2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s89 = sidehead2.addOrReplaceChild("s89", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, -3f, -2.1f, 0f, 0f, 0f));
        PartDefinition sidehead3 = head.addOrReplaceChild("sidehead3", CubeListBuilder.create()
                .texOffs(90, 34).addBox(-3.5f, -3f, -7f, 7, 6, 8)
                .texOffs(58, 55).addBox(-2f, -0.5f, -9.5f, 4, 2, 3),
                PartPose.offsetAndRotation(4.5f, 4.5f, -1f, 0.13962634f, 0.31415927f, 0.10471976f));
        PartDefinition sidejaw3 = sidehead3.addOrReplaceChild("sidejaw3", CubeListBuilder.create()
                .texOffs(76, 48).addBox(-2f, 0f, -7.5f, 4, 1, 6),
                PartPose.offsetAndRotation(0f, 1.5f, -2f, 0f, 0f, 0f));
        PartDefinition s90 = sidehead3.addOrReplaceChild("s90", CubeListBuilder.create()
                .texOffs(126, 48).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(-2.2f, -3f, -2f, -0.20943952f, 0f, 0f));
        PartDefinition s91 = sidehead3.addOrReplaceChild("s91", CubeListBuilder.create()
                .texOffs(132, 48).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(2.2f, -3f, -2f, -0.20943952f, 0f, 0.4886922f));
        PartDefinition s92 = sidehead3.addOrReplaceChild("s92", CubeListBuilder.create()
                .texOffs(126, 54).addBox(-3f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s93 = sidehead3.addOrReplaceChild("s93", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2f, -3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s94 = sidehead3.addOrReplaceChild("s94", CubeListBuilder.create()
                .texOffs(126, 54).addBox(-3f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 0f, -6.5f, 0f, 0f, 0f));
        PartDefinition s95 = sidehead3.addOrReplaceChild("s95", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s96 = sidehead3.addOrReplaceChild("s96", CubeListBuilder.create()
                .texOffs(126, 54).addBox(-3f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 2f, -6.5f, 0f, 0f, 0f));
        PartDefinition s97 = sidehead3.addOrReplaceChild("s97", CubeListBuilder.create()
                .texOffs(124, 31).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2f, -3f, -6.5f, 0f, 0f, 0f));
        PartDefinition s98 = sidehead3.addOrReplaceChild("s98", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s99 = sidehead3.addOrReplaceChild("s99", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, -3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s100 = sidehead3.addOrReplaceChild("s100", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 0f, -4.3f, 0f, 0f, 0f));
        PartDefinition s101 = sidehead3.addOrReplaceChild("s101", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s102 = sidehead3.addOrReplaceChild("s102", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 2f, -4.3f, 0f, 0f, 0f));
        PartDefinition s103 = sidehead3.addOrReplaceChild("s103", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, -3f, -4.3f, 0f, 0f, 0f));
        PartDefinition s104 = sidehead3.addOrReplaceChild("s104", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s105 = sidehead3.addOrReplaceChild("s105", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, -3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s106 = sidehead3.addOrReplaceChild("s106", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 0f, -2.1f, 0f, 0f, 0f));
        PartDefinition s107 = sidehead3.addOrReplaceChild("s107", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, -2.1f, 0f, 0f, 0f));
        PartDefinition s108 = sidehead3.addOrReplaceChild("s108", CubeListBuilder.create()
                .texOffs(72, 55).addBox(-2f, -0.5f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-3.5f, 2f, -2.1f, 0f, 0f, 0f));
        PartDefinition s109 = sidehead3.addOrReplaceChild("s109", CubeListBuilder.create()
                .texOffs(114, 31).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, -3f, -2.1f, 0f, 0f, 0f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(130, 0).addBox(-28f, -16f, -0.5f, 28, 17, 1),
                PartPose.offsetAndRotation(-5.5f, -6f, -5f, 0f, -0.43633232f, 0.4886922f));
        PartDefinition wing2R = body.addOrReplaceChild("wing2_r", CubeListBuilder.create()
                .texOffs(130, 18).addBox(-20f, -1f, -0.5f, 20, 16, 1),
                PartPose.offsetAndRotation(-5.5f, -5f, -1f, 0f, -0.61086524f, -0.34906584f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(188, 0).addBox(0f, -16f, -0.5f, 28, 17, 1),
                PartPose.offsetAndRotation(5.5f, -6f, -5f, 0f, 0.43633232f, -0.4886922f));
        PartDefinition wing2L = body.addOrReplaceChild("wing2_l", CubeListBuilder.create()
                .texOffs(172, 18).addBox(0f, -1f, -0.5f, 20, 16, 1),
                PartPose.offsetAndRotation(5.5f, -5f, -1f, 0f, 0.61086524f, 0.34906584f));
        PartDefinition legFr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(114, 20).addBox(-2f, -1f, -2f, 4, 7, 4),
                PartPose.offsetAndRotation(-4.5f, 3f, -8f, -0.17453292f, 0f, 0f));
        PartDefinition shinFr = legFr.addOrReplaceChild("shin_fr", CubeListBuilder.create()
                .texOffs(160, 47).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(96, 54).addBox(-2f, 6f, -3f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 5.6f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s110 = shinFr.addOrReplaceChild("s110", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-1.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition s111 = shinFr.addOrReplaceChild("s111", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-0.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition s112 = shinFr.addOrReplaceChild("s112", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition s113 = shinFr.addOrReplaceChild("s113", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(1.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition legFl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(114, 20).addBox(-2f, -1f, -2f, 4, 7, 4),
                PartPose.offsetAndRotation(4.5f, 3f, -8f, -0.17453292f, 0f, 0f));
        PartDefinition shinFl = legFl.addOrReplaceChild("shin_fl", CubeListBuilder.create()
                .texOffs(160, 47).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(96, 54).addBox(-2f, 6f, -3f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 5.6f, 0f, 0.17453292f, 0f, 0f));
        PartDefinition s114 = shinFl.addOrReplaceChild("s114", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-1.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition s115 = shinFl.addOrReplaceChild("s115", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-0.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition s116 = shinFl.addOrReplaceChild("s116", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition s117 = shinFl.addOrReplaceChild("s117", CubeListBuilder.create()
                .texOffs(252, 6).addBox(-0.5f, -0.5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(1.5f, 6.5f, -2.5f, -1.2217305f, 0f, 0f));
        PartDefinition legBr = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(120, 35).addBox(-2f, -1f, -3f, 4, 7, 6),
                PartPose.offsetAndRotation(-4.5f, 3f, 8f, 0.31415927f, 0f, 0f));
        PartDefinition shinBr = legBr.addOrReplaceChild("shin_br", CubeListBuilder.create()
                .texOffs(160, 47).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(96, 54).addBox(-2f, 6f, -3f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 5.6f, 0f, -0.31415927f, 0f, 0f));
        PartDefinition s118 = shinBr.addOrReplaceChild("s118", CubeListBuilder.create()
                .texOffs(156, 48).addBox(-0.5f, -0.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.5f, 6.5f, -2.5f, -1.3962634f, 0f, 0f));
        PartDefinition s119 = shinBr.addOrReplaceChild("s119", CubeListBuilder.create()
                .texOffs(156, 48).addBox(-0.5f, -0.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 6.5f, -2.5f, -1.3962634f, 0f, 0f));
        PartDefinition s120 = shinBr.addOrReplaceChild("s120", CubeListBuilder.create()
                .texOffs(156, 48).addBox(-0.5f, -0.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.5f, 6.5f, -2.5f, -1.3962634f, 0f, 0f));
        PartDefinition legBl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(140, 35).addBox(-2f, -1f, -3f, 4, 7, 6),
                PartPose.offsetAndRotation(4.5f, 3f, 8f, 0.31415927f, 0f, 0f));
        PartDefinition shinBl = legBl.addOrReplaceChild("shin_bl", CubeListBuilder.create()
                .texOffs(160, 47).addBox(-1.5f, 0f, -1.5f, 3, 7, 3)
                .texOffs(96, 54).addBox(-2f, 6f, -3f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 5.6f, 0f, -0.31415927f, 0f, 0f));
        PartDefinition s121 = shinBl.addOrReplaceChild("s121", CubeListBuilder.create()
                .texOffs(156, 48).addBox(-0.5f, -0.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.5f, 6.5f, -2.5f, -1.3962634f, 0f, 0f));
        PartDefinition s122 = shinBl.addOrReplaceChild("s122", CubeListBuilder.create()
                .texOffs(156, 48).addBox(-0.5f, -0.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 6.5f, -2.5f, -1.3962634f, 0f, 0f));
        PartDefinition s123 = shinBl.addOrReplaceChild("s123", CubeListBuilder.create()
                .texOffs(156, 48).addBox(-0.5f, -0.5f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.5f, 6.5f, -2.5f, -1.3962634f, 0f, 0f));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(160, 35).addBox(-3f, -3f, 0f, 6, 6, 6),
                PartPose.offsetAndRotation(0f, -2f, 11.5f, 0.20943952f, 0f, 0f));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(184, 35).addBox(-3f, -3f, 0f, 6, 6, 6, new CubeDeformation(-0.005f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(208, 35).addBox(-2.5f, -2.5f, 0f, 5, 5, 6, new CubeDeformation(-0.01f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition s124 = tail2.addOrReplaceChild("s124", CubeListBuilder.create()
                .texOffs(156, 52).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.5f, -2.5f, 1.5f, -0.61086524f, 0f, -0.20943952f));
        PartDefinition s125 = tail2.addOrReplaceChild("s125", CubeListBuilder.create()
                .texOffs(156, 52).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.5f, -2.5f, 4f, -0.61086524f, 0f, 0.20943952f));
        PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
                .texOffs(230, 35).addBox(-2.5f, -2.5f, 0f, 5, 5, 6, new CubeDeformation(-0.015f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition s126 = tail3.addOrReplaceChild("s126", CubeListBuilder.create()
                .texOffs(156, 52).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.5f, -2.5f, 1.5f, -0.61086524f, 0f, -0.20943952f));
        PartDefinition s127 = tail3.addOrReplaceChild("s127", CubeListBuilder.create()
                .texOffs(156, 52).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.5f, -2.5f, 4f, -0.61086524f, 0f, 0.20943952f));
        PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
                .texOffs(208, 46).addBox(-2f, -2f, 0f, 4, 4, 6, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition s128 = tail4.addOrReplaceChild("s128", CubeListBuilder.create()
                .texOffs(252, 39).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-0.5f, -2f, 1.5f, -0.61086524f, 0f, -0.20943952f));
        PartDefinition s129 = tail4.addOrReplaceChild("s129", CubeListBuilder.create()
                .texOffs(252, 39).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0.5f, -2f, 4f, -0.61086524f, 0f, 0.20943952f));
        PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create()
                .texOffs(228, 46).addBox(-2f, -2f, 0f, 4, 4, 6, new CubeDeformation(-0.024999999f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition s130 = tail5.addOrReplaceChild("s130", CubeListBuilder.create()
                .texOffs(252, 39).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-0.5f, -2f, 1.5f, -0.61086524f, 0f, -0.20943952f));
        PartDefinition s131 = tail5.addOrReplaceChild("s131", CubeListBuilder.create()
                .texOffs(252, 39).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0.5f, -2f, 4f, -0.61086524f, 0f, 0.20943952f));
        PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create()
                .texOffs(172, 47).addBox(-1.5f, -1.5f, 0f, 3, 3, 6, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition s132 = tail6.addOrReplaceChild("s132", CubeListBuilder.create()
                .texOffs(252, 33).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-0.5f, -1.5f, 1.5f, -0.61086524f, 0f, -0.20943952f));
        PartDefinition s133 = tail6.addOrReplaceChild("s133", CubeListBuilder.create()
                .texOffs(252, 33).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0.5f, -1.5f, 4f, -0.61086524f, 0f, 0.20943952f));
        PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create()
                .texOffs(0, 48).addBox(-1f, -1f, 0f, 2, 2, 6, new CubeDeformation(-0.035f)),
                PartPose.offsetAndRotation(0f, 0f, 5.6f, 0.2443461f, 0f, 0f));
        PartDefinition s134 = tail7.addOrReplaceChild("s134", CubeListBuilder.create()
                .texOffs(252, 33).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-0.5f, -1f, 1.5f, -0.61086524f, 0f, -0.20943952f));
        PartDefinition s135 = tail7.addOrReplaceChild("s135", CubeListBuilder.create()
                .texOffs(252, 33).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0.5f, -1f, 4f, -0.61086524f, 0f, 0.20943952f));
        PartDefinition s136 = tail7.addOrReplaceChild("s136", CubeListBuilder.create()
                .texOffs(96, 48).addBox(-1.5f, -1.5f, 0f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 0f, 5.5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "body" -> root.getChild("all").getChild("body");
            case "s0" -> root.getChild("all").getChild("body").getChild("s0");
            case "s1" -> root.getChild("all").getChild("body").getChild("s1");
            case "s2" -> root.getChild("all").getChild("body").getChild("s2");
            case "s3" -> root.getChild("all").getChild("body").getChild("s3");
            case "s4" -> root.getChild("all").getChild("body").getChild("s4");
            case "s5" -> root.getChild("all").getChild("body").getChild("s5");
            case "s6" -> root.getChild("all").getChild("body").getChild("s6");
            case "s7" -> root.getChild("all").getChild("body").getChild("s7");
            case "s8" -> root.getChild("all").getChild("body").getChild("s8");
            case "s9" -> root.getChild("all").getChild("body").getChild("s9");
            case "s10" -> root.getChild("all").getChild("body").getChild("s10");
            case "s11" -> root.getChild("all").getChild("body").getChild("s11");
            case "s12" -> root.getChild("all").getChild("body").getChild("s12");
            case "s13" -> root.getChild("all").getChild("body").getChild("s13");
            case "s14" -> root.getChild("all").getChild("body").getChild("s14");
            case "s15" -> root.getChild("all").getChild("body").getChild("s15");
            case "s16" -> root.getChild("all").getChild("body").getChild("s16");
            case "s17" -> root.getChild("all").getChild("body").getChild("s17");
            case "s18" -> root.getChild("all").getChild("body").getChild("s18");
            case "s19" -> root.getChild("all").getChild("body").getChild("s19");
            case "s20" -> root.getChild("all").getChild("body").getChild("s20");
            case "s21" -> root.getChild("all").getChild("body").getChild("s21");
            case "s22" -> root.getChild("all").getChild("body").getChild("s22");
            case "s23" -> root.getChild("all").getChild("body").getChild("s23");
            case "s24" -> root.getChild("all").getChild("body").getChild("s23").getChild("s24");
            case "s25" -> root.getChild("all").getChild("body").getChild("s23").getChild("s25");
            case "s26" -> root.getChild("all").getChild("body").getChild("s23").getChild("s26");
            case "s27" -> root.getChild("all").getChild("body").getChild("s23").getChild("s27");
            case "s28" -> root.getChild("all").getChild("body").getChild("s23").getChild("s28");
            case "s29" -> root.getChild("all").getChild("body").getChild("s23").getChild("s29");
            case "neck" -> root.getChild("all").getChild("body").getChild("neck");
            case "head" -> root.getChild("all").getChild("body").getChild("neck").getChild("head");
            case "jaw" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("jaw");
            case "sidehead0" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0");
            case "sidejaw0" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("sidejaw0");
            case "s30" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s30");
            case "s31" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s31");
            case "s32" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s32");
            case "s33" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s33");
            case "s34" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s34");
            case "s35" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s35");
            case "s36" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s36");
            case "s37" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s37");
            case "s38" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s38");
            case "s39" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s39");
            case "s40" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s40");
            case "s41" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s41");
            case "s42" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s42");
            case "s43" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s43");
            case "s44" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s44");
            case "s45" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s45");
            case "s46" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s46");
            case "s47" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s47");
            case "s48" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s48");
            case "s49" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead0").getChild("s49");
            case "sidehead1" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1");
            case "sidejaw1" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("sidejaw1");
            case "s50" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s50");
            case "s51" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s51");
            case "s52" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s52");
            case "s53" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s53");
            case "s54" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s54");
            case "s55" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s55");
            case "s56" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s56");
            case "s57" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s57");
            case "s58" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s58");
            case "s59" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s59");
            case "s60" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s60");
            case "s61" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s61");
            case "s62" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s62");
            case "s63" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s63");
            case "s64" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s64");
            case "s65" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s65");
            case "s66" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s66");
            case "s67" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s67");
            case "s68" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s68");
            case "s69" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead1").getChild("s69");
            case "sidehead2" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2");
            case "sidejaw2" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("sidejaw2");
            case "s70" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s70");
            case "s71" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s71");
            case "s72" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s72");
            case "s73" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s73");
            case "s74" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s74");
            case "s75" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s75");
            case "s76" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s76");
            case "s77" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s77");
            case "s78" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s78");
            case "s79" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s79");
            case "s80" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s80");
            case "s81" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s81");
            case "s82" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s82");
            case "s83" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s83");
            case "s84" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s84");
            case "s85" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s85");
            case "s86" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s86");
            case "s87" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s87");
            case "s88" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s88");
            case "s89" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead2").getChild("s89");
            case "sidehead3" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3");
            case "sidejaw3" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("sidejaw3");
            case "s90" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s90");
            case "s91" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s91");
            case "s92" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s92");
            case "s93" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s93");
            case "s94" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s94");
            case "s95" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s95");
            case "s96" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s96");
            case "s97" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s97");
            case "s98" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s98");
            case "s99" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s99");
            case "s100" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s100");
            case "s101" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s101");
            case "s102" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s102");
            case "s103" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s103");
            case "s104" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s104");
            case "s105" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s105");
            case "s106" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s106");
            case "s107" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s107");
            case "s108" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s108");
            case "s109" -> root.getChild("all").getChild("body").getChild("neck").getChild("head").getChild("sidehead3").getChild("s109");
            case "wing_r" -> root.getChild("all").getChild("body").getChild("wing_r");
            case "wing2_r" -> root.getChild("all").getChild("body").getChild("wing2_r");
            case "wing_l" -> root.getChild("all").getChild("body").getChild("wing_l");
            case "wing2_l" -> root.getChild("all").getChild("body").getChild("wing2_l");
            case "leg_fr" -> root.getChild("all").getChild("body").getChild("leg_fr");
            case "shin_fr" -> root.getChild("all").getChild("body").getChild("leg_fr").getChild("shin_fr");
            case "s110" -> root.getChild("all").getChild("body").getChild("leg_fr").getChild("shin_fr").getChild("s110");
            case "s111" -> root.getChild("all").getChild("body").getChild("leg_fr").getChild("shin_fr").getChild("s111");
            case "s112" -> root.getChild("all").getChild("body").getChild("leg_fr").getChild("shin_fr").getChild("s112");
            case "s113" -> root.getChild("all").getChild("body").getChild("leg_fr").getChild("shin_fr").getChild("s113");
            case "leg_fl" -> root.getChild("all").getChild("body").getChild("leg_fl");
            case "shin_fl" -> root.getChild("all").getChild("body").getChild("leg_fl").getChild("shin_fl");
            case "s114" -> root.getChild("all").getChild("body").getChild("leg_fl").getChild("shin_fl").getChild("s114");
            case "s115" -> root.getChild("all").getChild("body").getChild("leg_fl").getChild("shin_fl").getChild("s115");
            case "s116" -> root.getChild("all").getChild("body").getChild("leg_fl").getChild("shin_fl").getChild("s116");
            case "s117" -> root.getChild("all").getChild("body").getChild("leg_fl").getChild("shin_fl").getChild("s117");
            case "leg_br" -> root.getChild("all").getChild("body").getChild("leg_br");
            case "shin_br" -> root.getChild("all").getChild("body").getChild("leg_br").getChild("shin_br");
            case "s118" -> root.getChild("all").getChild("body").getChild("leg_br").getChild("shin_br").getChild("s118");
            case "s119" -> root.getChild("all").getChild("body").getChild("leg_br").getChild("shin_br").getChild("s119");
            case "s120" -> root.getChild("all").getChild("body").getChild("leg_br").getChild("shin_br").getChild("s120");
            case "leg_bl" -> root.getChild("all").getChild("body").getChild("leg_bl");
            case "shin_bl" -> root.getChild("all").getChild("body").getChild("leg_bl").getChild("shin_bl");
            case "s121" -> root.getChild("all").getChild("body").getChild("leg_bl").getChild("shin_bl").getChild("s121");
            case "s122" -> root.getChild("all").getChild("body").getChild("leg_bl").getChild("shin_bl").getChild("s122");
            case "s123" -> root.getChild("all").getChild("body").getChild("leg_bl").getChild("shin_bl").getChild("s123");
            case "tail0" -> root.getChild("all").getChild("body").getChild("tail0");
            case "tail1" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1");
            case "tail2" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2");
            case "s124" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("s124");
            case "s125" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("s125");
            case "tail3" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3");
            case "s126" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("s126");
            case "s127" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("s127");
            case "tail4" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4");
            case "s128" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("s128");
            case "s129" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("s129");
            case "tail5" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5");
            case "s130" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("s130");
            case "s131" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("s131");
            case "tail6" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6");
            case "s132" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("s132");
            case "s133" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("s133");
            case "tail7" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("tail7");
            case "s134" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("tail7").getChild("s134");
            case "s135" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("tail7").getChild("s135");
            case "s136" -> root.getChild("all").getChild("body").getChild("tail0").getChild("tail1").getChild("tail2").getChild("tail3").getChild("tail4").getChild("tail5").getChild("tail6").getChild("tail7").getChild("s136");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
