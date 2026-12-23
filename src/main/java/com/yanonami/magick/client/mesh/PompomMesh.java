package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (pompom): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class PompomMesh
{
    private PompomMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = all.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition top = body.addOrReplaceChild("top", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 13f, 0f, 0f, 0f));
        PartDefinition s0 = top.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-17f, -16f, -15f, 34, 16, 30)
                .texOffs(128, 43).addBox(-15f, -19f, -13f, 30, 3, 26)
                .texOffs(112, 72).addBox(-12f, -21f, -10f, 24, 2, 20)
                .texOffs(240, 70).addBox(-14f, -6f, -15.2f, 6, 3, 1)
                .texOffs(240, 70).addBox(8f, -6f, -15.2f, 6, 3, 1)
                .texOffs(240, 78).addBox(-3f, -4f, -15.25f, 6, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, -13f, 0f, 0f, 0f));
        PartDefinition nose = s0.addOrReplaceChild("nose", CubeListBuilder.create()
                .texOffs(240, 74).addBox(-2f, -1f, -1f, 4, 3, 1),
                PartPose.offsetAndRotation(0f, -7f, -15f, 0f, 0f, 0f));
        PartDefinition eyeR = s0.addOrReplaceChild("eye_r", CubeListBuilder.create()
                .texOffs(112, 53).addBox(-3f, -3f, -1f, 6, 6, 1),
                PartPose.offsetAndRotation(-8f, -10f, -15f, 0f, 0f, 0f));
        PartDefinition madR = s0.addOrReplaceChild("mad_r", CubeListBuilder.create()
                .texOffs(66, 97).addBox(-4f, -4f, -1.5f, 8, 8, 2),
                PartPose.offsetAndRotation(-8f, -10f, -15.2f, 0f, 0f, 0f));
        PartDefinition s1 = madR.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(250, 74).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, -1.6f, 0f, 0f, 0f));
        PartDefinition s2 = madR.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(86, 105).addBox(-4.5f, -1f, -1f, 9, 2, 2),
                PartPose.offsetAndRotation(0f, -4.2f, -1.2f, 0f, 0f, -0.2443461f));
        PartDefinition eyeL = s0.addOrReplaceChild("eye_l", CubeListBuilder.create()
                .texOffs(112, 53).addBox(-3f, -3f, -1f, 6, 6, 1),
                PartPose.offsetAndRotation(8f, -10f, -15f, 0f, 0f, 0f));
        PartDefinition madL = s0.addOrReplaceChild("mad_l", CubeListBuilder.create()
                .texOffs(66, 97).addBox(-4f, -4f, -1.5f, 8, 8, 2),
                PartPose.offsetAndRotation(8f, -10f, -15.2f, 0f, 0f, 0f));
        PartDefinition s3 = madL.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(250, 74).addBox(-1f, -1f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, -1.6f, 0f, 0f, 0f));
        PartDefinition s4 = madL.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(170, 105).addBox(-4.5f, -1f, -1f, 9, 2, 2),
                PartPose.offsetAndRotation(0f, -4.2f, -1.2f, 0f, 0f, 0.2443461f));
        PartDefinition s5 = s0.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-15f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s6 = s0.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(240, 43).addBox(-1f, 0f, -1f, 2, 9, 2),
                PartPose.offsetAndRotation(-12f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s7 = s0.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-9f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s8 = s0.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-6f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s9 = s0.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-3f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s10 = s0.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s11 = s0.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(3f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s12 = s0.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(6f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s13 = s0.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(9f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s14 = s0.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(240, 43).addBox(-1f, 0f, -1f, 2, 9, 2),
                PartPose.offsetAndRotation(12f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s15 = s0.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(248, 53).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(15f, 0f, -13.5f, 0f, 0f, 0f));
        PartDefinition s16 = s0.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, -9f, 0f, 0f, 0f));
        PartDefinition s17 = s0.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, -4.5f, 0f, 0f, 0f));
        PartDefinition s18 = s0.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = s0.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, 4.5f, 0f, 0f, 0f));
        PartDefinition s20 = s0.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, 9f, 0f, 0f, 0f));
        PartDefinition s21 = s0.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(15.5f, 0f, -9f, 0f, 0f, 0f));
        PartDefinition s22 = s0.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(15.5f, 0f, -4.5f, 0f, 0f, 0f));
        PartDefinition s23 = s0.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(15.5f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s24 = s0.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(15.5f, 0f, 4.5f, 0f, 0f, 0f));
        PartDefinition s25 = s0.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(240, 54).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(15.5f, 0f, 9f, 0f, 0f, 0f));
        PartDefinition earR = s0.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(200, 72).addBox(-3.5f, -14f, -1.5f, 7, 14, 3),
                PartPose.offsetAndRotation(-7f, -20f, 2f, 0f, 0f, -0.20943952f));
        PartDefinition ear2R = earR.addOrReplaceChild("ear2_r", CubeListBuilder.create()
                .texOffs(224, 89).addBox(-3.5f, -12f, -1.5f, 7, 12, 3, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -13.4f, 0f, -0.17453292f, 0f, -0.13962634f));
        PartDefinition s26 = ear2R.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(240, 60).addBox(-2.5f, -2f, -1.5f, 5, 2, 3),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition earL = s0.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(220, 72).addBox(-3.5f, -14f, -1.5f, 7, 14, 3),
                PartPose.offsetAndRotation(7f, -20f, 2f, 0f, 0f, 0.20943952f));
        PartDefinition ear2L = earL.addOrReplaceChild("ear2_l", CubeListBuilder.create()
                .texOffs(88, 90).addBox(-3.5f, -12f, -1.5f, 7, 12, 3, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -13.4f, 0f, -0.17453292f, 0f, 0.13962634f));
        PartDefinition s27 = ear2L.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(240, 65).addBox(-2.5f, -2f, -1.5f, 5, 2, 3),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition s28 = earL.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(228, 104).addBox(-4f, -2f, -2f, 8, 3, 4, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s29 = earL.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(112, 46).addBox(-3f, -3f, -1f, 6, 5, 2),
                PartPose.offsetAndRotation(-5f, -3f, -1f, 0f, 0f, 0.43633232f));
        PartDefinition s30 = earL.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(112, 46).addBox(-3f, -3f, -1f, 6, 5, 2),
                PartPose.offsetAndRotation(5f, -3f, -1f, 0f, 0f, -0.43633232f));
        PartDefinition hookTop = s0.addOrReplaceChild("hook_top", CubeListBuilder.create()
                .texOffs(120, 60).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -21f, 0f, 0f, 0f, 0f));
        PartDefinition jaw = body.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(128, 0).addBox(-17f, 0f, -28f, 34, 13, 30)
                .texOffs(0, 46).addBox(-15f, 13f, -26f, 30, 3, 26)
                .texOffs(0, 75).addBox(-12f, 16f, -23f, 24, 2, 20),
                PartPose.offsetAndRotation(0f, 0f, 13f, 0f, 0f, 0f));
        PartDefinition s31 = jaw.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(248, 43).addBox(-1f, -8f, -1f, 2, 8, 2),
                PartPose.offsetAndRotation(-13.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s32 = jaw.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-10.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s33 = jaw.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-7.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s34 = jaw.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-4.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s35 = jaw.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-1.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s36 = jaw.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(1.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s37 = jaw.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(4.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s38 = jaw.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(7.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s39 = jaw.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(112, 60).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(10.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s40 = jaw.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(248, 43).addBox(-1f, -8f, -1f, 2, 8, 2),
                PartPose.offsetAndRotation(13.5f, 0f, -26.5f, 0f, 0f, 0f));
        PartDefinition s41 = jaw.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, -22f, 0f, 0f, 0f));
        PartDefinition s42 = jaw.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, -17.5f, 0f, 0f, 0f));
        PartDefinition s43 = jaw.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, -13f, 0f, 0f, 0f));
        PartDefinition s44 = jaw.addOrReplaceChild("s44", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-15.5f, 0f, -8.5f, 0f, 0f, 0f));
        PartDefinition s45 = jaw.addOrReplaceChild("s45", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(15.5f, 0f, -22f, 0f, 0f, 0f));
        PartDefinition s46 = jaw.addOrReplaceChild("s46", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(15.5f, 0f, -17.5f, 0f, 0f, 0f));
        PartDefinition s47 = jaw.addOrReplaceChild("s47", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(15.5f, 0f, -13f, 0f, 0f, 0f));
        PartDefinition s48 = jaw.addOrReplaceChild("s48", CubeListBuilder.create()
                .texOffs(120, 65).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(15.5f, 0f, -8.5f, 0f, 0f, 0f));
        PartDefinition tongue0 = jaw.addOrReplaceChild("tongue0", CubeListBuilder.create()
                .texOffs(34, 97).addBox(-4f, -1.5f, -8f, 8, 3, 8),
                PartPose.offsetAndRotation(0f, -1f, -6f, 0f, 0f, 0f));
        PartDefinition tongue1 = tongue0.addOrReplaceChild("tongue1", CubeListBuilder.create()
                .texOffs(34, 97).addBox(-4f, -1.5f, -8f, 8, 3, 8, new CubeDeformation(-0.01f)),
                PartPose.offsetAndRotation(0f, 0f, -7.6f, 0f, 0f, 0f));
        PartDefinition tongue2 = tongue1.addOrReplaceChild("tongue2", CubeListBuilder.create()
                .texOffs(170, 94).addBox(-3.5f, -1.5f, -8f, 7, 3, 8, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(0f, 0f, -7.6f, 0f, 0f, 0f));
        PartDefinition tongue3 = tongue2.addOrReplaceChild("tongue3", CubeListBuilder.create()
                .texOffs(170, 94).addBox(-3.5f, -1.5f, -8f, 7, 3, 8, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(0f, 0f, -7.6f, 0f, 0f, 0f));
        PartDefinition tongue4 = tongue3.addOrReplaceChild("tongue4", CubeListBuilder.create()
                .texOffs(200, 104).addBox(-3f, -1.5f, -8f, 6, 3, 8, new CubeDeformation(-0.04f)),
                PartPose.offsetAndRotation(0f, 0f, -7.6f, 0f, 0f, 0f));
        PartDefinition tongue5 = tongue4.addOrReplaceChild("tongue5", CubeListBuilder.create()
                .texOffs(170, 94).addBox(-3.5f, -1.5f, -8f, 7, 3, 8, new CubeDeformation(-0.049999997f)),
                PartPose.offsetAndRotation(0f, 0f, -7.6f, 0f, 0f, 0f));
        PartDefinition armR = body.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(88, 75).addBox(-3f, 0f, -3f, 6, 9, 6)
                .texOffs(112, 70).addBox(-2f, 8f, -3.2f, 4, 1, 1),
                PartPose.offsetAndRotation(-16f, -2f, -4f, 0f, 0f, 0.43633232f));
        PartDefinition hookR = armR.addOrReplaceChild("hook_r", CubeListBuilder.create()
                .texOffs(112, 66).addBox(-1f, 0f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition legR = body.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(136, 94).addBox(-4f, 0f, -6f, 8, 4, 9),
                PartPose.offsetAndRotation(-9f, 16f, -2f, 0f, 0f, 0f));
        PartDefinition armL = body.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(200, 89).addBox(-3f, 0f, -3f, 6, 9, 6)
                .texOffs(112, 70).addBox(-2f, 8f, -3.2f, 4, 1, 1),
                PartPose.offsetAndRotation(16f, -2f, -4f, 0f, 0f, -0.43633232f));
        PartDefinition hookL = armL.addOrReplaceChild("hook_l", CubeListBuilder.create()
                .texOffs(112, 66).addBox(-1f, 0f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition legL = body.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(0, 97).addBox(-4f, 0f, -6f, 8, 4, 9),
                PartPose.offsetAndRotation(9f, 16f, -2f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(108, 94).addBox(-4f, -4f, -1f, 8, 8, 6, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 4f, 15f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "body" -> root.getChild("all").getChild("body");
            case "top" -> root.getChild("all").getChild("body").getChild("top");
            case "s0" -> root.getChild("all").getChild("body").getChild("top").getChild("s0");
            case "nose" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("nose");
            case "eye_r" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("eye_r");
            case "mad_r" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("mad_r");
            case "s1" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("mad_r").getChild("s1");
            case "s2" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("mad_r").getChild("s2");
            case "eye_l" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("eye_l");
            case "mad_l" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("mad_l");
            case "s3" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("mad_l").getChild("s3");
            case "s4" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("mad_l").getChild("s4");
            case "s5" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s5");
            case "s6" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s6");
            case "s7" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s7");
            case "s8" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s8");
            case "s9" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s9");
            case "s10" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s10");
            case "s11" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s11");
            case "s12" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s12");
            case "s13" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s13");
            case "s14" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s14");
            case "s15" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s15");
            case "s16" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s16");
            case "s17" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s17");
            case "s18" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s18");
            case "s19" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s19");
            case "s20" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s20");
            case "s21" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s21");
            case "s22" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s22");
            case "s23" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s23");
            case "s24" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s24");
            case "s25" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("s25");
            case "ear_r" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_r");
            case "ear2_r" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_r").getChild("ear2_r");
            case "s26" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_r").getChild("ear2_r").getChild("s26");
            case "ear_l" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_l");
            case "ear2_l" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_l").getChild("ear2_l");
            case "s27" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_l").getChild("ear2_l").getChild("s27");
            case "s28" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_l").getChild("s28");
            case "s29" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_l").getChild("s29");
            case "s30" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("ear_l").getChild("s30");
            case "hook_top" -> root.getChild("all").getChild("body").getChild("top").getChild("s0").getChild("hook_top");
            case "jaw" -> root.getChild("all").getChild("body").getChild("jaw");
            case "s31" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s31");
            case "s32" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s32");
            case "s33" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s33");
            case "s34" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s34");
            case "s35" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s35");
            case "s36" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s36");
            case "s37" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s37");
            case "s38" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s38");
            case "s39" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s39");
            case "s40" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s40");
            case "s41" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s41");
            case "s42" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s42");
            case "s43" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s43");
            case "s44" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s44");
            case "s45" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s45");
            case "s46" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s46");
            case "s47" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s47");
            case "s48" -> root.getChild("all").getChild("body").getChild("jaw").getChild("s48");
            case "tongue0" -> root.getChild("all").getChild("body").getChild("jaw").getChild("tongue0");
            case "tongue1" -> root.getChild("all").getChild("body").getChild("jaw").getChild("tongue0").getChild("tongue1");
            case "tongue2" -> root.getChild("all").getChild("body").getChild("jaw").getChild("tongue0").getChild("tongue1").getChild("tongue2");
            case "tongue3" -> root.getChild("all").getChild("body").getChild("jaw").getChild("tongue0").getChild("tongue1").getChild("tongue2").getChild("tongue3");
            case "tongue4" -> root.getChild("all").getChild("body").getChild("jaw").getChild("tongue0").getChild("tongue1").getChild("tongue2").getChild("tongue3").getChild("tongue4");
            case "tongue5" -> root.getChild("all").getChild("body").getChild("jaw").getChild("tongue0").getChild("tongue1").getChild("tongue2").getChild("tongue3").getChild("tongue4").getChild("tongue5");
            case "arm_r" -> root.getChild("all").getChild("body").getChild("arm_r");
            case "hook_r" -> root.getChild("all").getChild("body").getChild("arm_r").getChild("hook_r");
            case "leg_r" -> root.getChild("all").getChild("body").getChild("leg_r");
            case "arm_l" -> root.getChild("all").getChild("body").getChild("arm_l");
            case "hook_l" -> root.getChild("all").getChild("body").getChild("arm_l").getChild("hook_l");
            case "leg_l" -> root.getChild("all").getChild("body").getChild("leg_l");
            case "tail" -> root.getChild("all").getChild("body").getChild("tail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
