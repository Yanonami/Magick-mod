package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_crimson_vestige): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorCrimsonVestigeMesh
{
    private ArmorCrimsonVestigeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(0.6f))
                .texOffs(108, 0).addBox(-0.5f, 2f, -3.1f, 1, 8, 1)
                .texOffs(76, 0).addBox(-5f, -1.2f, -3.2f, 10, 3, 6, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-3f, -2f, -2f, 4, 8, 4, new CubeDeformation(0.6f))
                .texOffs(44, 12).addBox(-3.5f, 5f, -2.5f, 5, 1, 5),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1f, -2f, -2f, 4, 8, 4, new CubeDeformation(0.6f))
                .texOffs(44, 12).addBox(-1.5f, 5f, -2.5f, 5, 1, 5),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = body.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-2.4f, 2.6f, -2.8f, 0f, 0f, 0.20943952f));
        PartDefinition s1 = body.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(2.4f, 2.6f, -2.8f, 0f, 0f, -0.20943952f));
        PartDefinition s2 = body.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-2.4f, 4.5f, -2.8f, 0f, 0f, 0.31415927f));
        PartDefinition s3 = body.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(2.4f, 4.5f, -2.8f, 0f, 0f, -0.31415927f));
        PartDefinition s4 = body.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-2.4f, 6.4f, -2.8f, 0f, 0f, 0.41887903f));
        PartDefinition s5 = body.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(2.4f, 6.4f, -2.8f, 0f, 0f, -0.41887903f));
        PartDefinition s6 = body.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(-2.4f, 8.3f, -2.8f, 0f, 0f, 0.5235988f));
        PartDefinition s7 = body.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(22, 16).addBox(-1.5f, -0.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(2.4f, 8.3f, -2.8f, 0f, 0f, -0.5235988f));
        PartDefinition heart = body.addOrReplaceChild("heart", CubeListBuilder.create()
                .texOffs(0, 16).addBox(-1.5f, -1.5f, -0.8f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, 4f, -3.4f, 0f, 0f, 0f));
        PartDefinition s8 = heart.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(14, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.6f, -1.2f, 0f, 0f, 0f, -0.6981317f));
        PartDefinition s9 = heart.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(124, 12).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1.2f, 1.6f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition s10 = heart.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(14, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.6f, -1.2f, 0f, 0f, 0f, 0.6981317f));
        PartDefinition s11 = heart.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(124, 12).addBox(-0.5f, 0f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1.2f, 1.6f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition s12 = body.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(76, 9).addBox(-2.5f, -1.5f, -3f, 5, 3, 6, new CubeDeformation(0.1f))
                .texOffs(106, 15).addBox(-2f, -2.3f, -2.5f, 4, 1, 5),
                PartPose.offsetAndRotation(-5.2f, 0.6f, 0f, 0f, 0f, 0.31415927f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-0.8f, -2f, -2f, -0.17453292f, 0f, -0.61086524f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.43633232f));
        PartDefinition s15 = s12.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-0.8f, -2f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.43633232f));
        PartDefinition s17 = s12.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-0.8f, -2f, 2f, 0.17453292f, 0f, -0.61086524f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.43633232f));
        PartDefinition s19 = body.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(76, 9).addBox(-2.5f, -1.5f, -3f, 5, 3, 6, new CubeDeformation(0.1f))
                .texOffs(106, 15).addBox(-2f, -2.3f, -2.5f, 4, 1, 5),
                PartPose.offsetAndRotation(5.2f, 0.6f, 0f, 0f, 0f, -0.31415927f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0.8f, -2f, -2f, -0.17453292f, 0f, 0.61086524f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.43633232f));
        PartDefinition s22 = s19.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0.8f, -2f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition s23 = s22.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.43633232f));
        PartDefinition s24 = s19.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0.8f, -2f, 2f, 0.17453292f, 0f, 0.61086524f));
        PartDefinition s25 = s24.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.43633232f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-4.5f, 0f, 0f, 9, 15, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 2.8f, 0.06981317f, 0f, 0f));
        PartDefinition tendril0 = body.addOrReplaceChild("tendril0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3f, 2f, 3.4f, 0f, 0f, 0f));
        PartDefinition s26 = tendril0.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -1.0471976f, 0f, -0.7853982f));
        PartDefinition tendril6 = s26.addOrReplaceChild("tendril6", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, -0.31415927f));
        PartDefinition tendril12 = tendril6.addOrReplaceChild("tendril12", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, 0.4886922f));
        PartDefinition tendril18 = tendril12.addOrReplaceChild("tendril18", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, 0.5235988f));
        PartDefinition s27 = tendril18.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.6981317f, 0f, -0.34906584f));
        PartDefinition tendril1 = body.addOrReplaceChild("tendril1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3f, 2f, 3.4f, 0f, 0f, 0f));
        PartDefinition s28 = tendril1.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -1.0471976f, 0f, 0.7853982f));
        PartDefinition tendril7 = s28.addOrReplaceChild("tendril7", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, 0.31415927f));
        PartDefinition tendril13 = tendril7.addOrReplaceChild("tendril13", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, -0.4886922f));
        PartDefinition tendril19 = tendril13.addOrReplaceChild("tendril19", CubeListBuilder.create()
                .texOffs(124, 6).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, -0.5235988f));
        PartDefinition s29 = tendril19.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.6981317f, 0f, 0.34906584f));
        PartDefinition tendril2 = body.addOrReplaceChild("tendril2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3f, 5f, 3.4f, 0f, 0f, 0f));
        PartDefinition s30 = tendril2.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.6981317f, 0f, -1.2217305f));
        PartDefinition tendril8 = s30.addOrReplaceChild("tendril8", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, -0.31415927f));
        PartDefinition tendril14 = tendril8.addOrReplaceChild("tendril14", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, 0.4886922f));
        PartDefinition tendril20 = tendril14.addOrReplaceChild("tendril20", CubeListBuilder.create()
                .texOffs(106, 9).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, 0.5235988f));
        PartDefinition s31 = tendril20.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.6981317f, 0f, -0.34906584f));
        PartDefinition tendril3 = body.addOrReplaceChild("tendril3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3f, 5f, 3.4f, 0f, 0f, 0f));
        PartDefinition s32 = tendril3.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.6981317f, 0f, 1.2217305f));
        PartDefinition tendril9 = s32.addOrReplaceChild("tendril9", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, 0.31415927f));
        PartDefinition tendril15 = tendril9.addOrReplaceChild("tendril15", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, -0.4886922f));
        PartDefinition tendril21 = tendril15.addOrReplaceChild("tendril21", CubeListBuilder.create()
                .texOffs(64, 12).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, -0.5235988f));
        PartDefinition s33 = tendril21.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.6981317f, 0f, 0.34906584f));
        PartDefinition tendril4 = body.addOrReplaceChild("tendril4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.5f, 9f, 3.4f, 0f, 0f, 0f));
        PartDefinition s34 = tendril4.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.2617994f, 0f, -0.61086524f));
        PartDefinition tendril10 = s34.addOrReplaceChild("tendril10", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, -0.31415927f));
        PartDefinition tendril16 = tendril10.addOrReplaceChild("tendril16", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, 0.4886922f));
        PartDefinition tendril22 = tendril16.addOrReplaceChild("tendril22", CubeListBuilder.create()
                .texOffs(68, 12).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, 0.5235988f));
        PartDefinition s35 = tendril22.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.6981317f, 0f, -0.34906584f));
        PartDefinition tendril5 = body.addOrReplaceChild("tendril5", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.5f, 9f, 3.4f, 0f, 0f, 0f));
        PartDefinition s36 = tendril5.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.2617994f, 0f, 0.61086524f));
        PartDefinition tendril11 = s36.addOrReplaceChild("tendril11", CubeListBuilder.create()
                .texOffs(112, 8).addBox(-1.5f, -5f, -1f, 3, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, 0.31415927f));
        PartDefinition tendril17 = tendril11.addOrReplaceChild("tendril17", CubeListBuilder.create()
                .texOffs(98, 9).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, -0.4886922f));
        PartDefinition tendril23 = tendril17.addOrReplaceChild("tendril23", CubeListBuilder.create()
                .texOffs(72, 12).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, -0.5235988f));
        PartDefinition s37 = tendril23.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.6981317f, 0f, 0.34906584f));
        PartDefinition s38 = rightArm.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.6f, 0.5f, 0f, 0f, 0f, -1.0471976f));
        PartDefinition s39 = rightArm.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.6f, 2.5f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s40 = rightArm.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2.6f, 4.5f, 0f, 0f, 0f, -1.3962634f));
        PartDefinition s41 = leftArm.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.6f, 0.5f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s42 = leftArm.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(10, 16).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.6f, 2.5f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s43 = leftArm.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(18, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2.6f, 4.5f, 0f, 0f, 0f, 1.3962634f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "hat" -> root.getChild("hat");
            case "body" -> root.getChild("body");
            case "right_arm" -> root.getChild("right_arm");
            case "left_arm" -> root.getChild("left_arm");
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "s0" -> root.getChild("body").getChild("s0");
            case "s1" -> root.getChild("body").getChild("s1");
            case "s2" -> root.getChild("body").getChild("s2");
            case "s3" -> root.getChild("body").getChild("s3");
            case "s4" -> root.getChild("body").getChild("s4");
            case "s5" -> root.getChild("body").getChild("s5");
            case "s6" -> root.getChild("body").getChild("s6");
            case "s7" -> root.getChild("body").getChild("s7");
            case "heart" -> root.getChild("body").getChild("heart");
            case "s8" -> root.getChild("body").getChild("heart").getChild("s8");
            case "s9" -> root.getChild("body").getChild("heart").getChild("s9");
            case "s10" -> root.getChild("body").getChild("heart").getChild("s10");
            case "s11" -> root.getChild("body").getChild("heart").getChild("s11");
            case "s12" -> root.getChild("body").getChild("s12");
            case "s13" -> root.getChild("body").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("body").getChild("s12").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("body").getChild("s12").getChild("s15");
            case "s16" -> root.getChild("body").getChild("s12").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("body").getChild("s12").getChild("s17");
            case "s18" -> root.getChild("body").getChild("s12").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("body").getChild("s19");
            case "s20" -> root.getChild("body").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("body").getChild("s19").getChild("s20").getChild("s21");
            case "s22" -> root.getChild("body").getChild("s19").getChild("s22");
            case "s23" -> root.getChild("body").getChild("s19").getChild("s22").getChild("s23");
            case "s24" -> root.getChild("body").getChild("s19").getChild("s24");
            case "s25" -> root.getChild("body").getChild("s19").getChild("s24").getChild("s25");
            case "cape" -> root.getChild("body").getChild("cape");
            case "tendril0" -> root.getChild("body").getChild("tendril0");
            case "s26" -> root.getChild("body").getChild("tendril0").getChild("s26");
            case "tendril6" -> root.getChild("body").getChild("tendril0").getChild("s26").getChild("tendril6");
            case "tendril12" -> root.getChild("body").getChild("tendril0").getChild("s26").getChild("tendril6").getChild("tendril12");
            case "tendril18" -> root.getChild("body").getChild("tendril0").getChild("s26").getChild("tendril6").getChild("tendril12").getChild("tendril18");
            case "s27" -> root.getChild("body").getChild("tendril0").getChild("s26").getChild("tendril6").getChild("tendril12").getChild("tendril18").getChild("s27");
            case "tendril1" -> root.getChild("body").getChild("tendril1");
            case "s28" -> root.getChild("body").getChild("tendril1").getChild("s28");
            case "tendril7" -> root.getChild("body").getChild("tendril1").getChild("s28").getChild("tendril7");
            case "tendril13" -> root.getChild("body").getChild("tendril1").getChild("s28").getChild("tendril7").getChild("tendril13");
            case "tendril19" -> root.getChild("body").getChild("tendril1").getChild("s28").getChild("tendril7").getChild("tendril13").getChild("tendril19");
            case "s29" -> root.getChild("body").getChild("tendril1").getChild("s28").getChild("tendril7").getChild("tendril13").getChild("tendril19").getChild("s29");
            case "tendril2" -> root.getChild("body").getChild("tendril2");
            case "s30" -> root.getChild("body").getChild("tendril2").getChild("s30");
            case "tendril8" -> root.getChild("body").getChild("tendril2").getChild("s30").getChild("tendril8");
            case "tendril14" -> root.getChild("body").getChild("tendril2").getChild("s30").getChild("tendril8").getChild("tendril14");
            case "tendril20" -> root.getChild("body").getChild("tendril2").getChild("s30").getChild("tendril8").getChild("tendril14").getChild("tendril20");
            case "s31" -> root.getChild("body").getChild("tendril2").getChild("s30").getChild("tendril8").getChild("tendril14").getChild("tendril20").getChild("s31");
            case "tendril3" -> root.getChild("body").getChild("tendril3");
            case "s32" -> root.getChild("body").getChild("tendril3").getChild("s32");
            case "tendril9" -> root.getChild("body").getChild("tendril3").getChild("s32").getChild("tendril9");
            case "tendril15" -> root.getChild("body").getChild("tendril3").getChild("s32").getChild("tendril9").getChild("tendril15");
            case "tendril21" -> root.getChild("body").getChild("tendril3").getChild("s32").getChild("tendril9").getChild("tendril15").getChild("tendril21");
            case "s33" -> root.getChild("body").getChild("tendril3").getChild("s32").getChild("tendril9").getChild("tendril15").getChild("tendril21").getChild("s33");
            case "tendril4" -> root.getChild("body").getChild("tendril4");
            case "s34" -> root.getChild("body").getChild("tendril4").getChild("s34");
            case "tendril10" -> root.getChild("body").getChild("tendril4").getChild("s34").getChild("tendril10");
            case "tendril16" -> root.getChild("body").getChild("tendril4").getChild("s34").getChild("tendril10").getChild("tendril16");
            case "tendril22" -> root.getChild("body").getChild("tendril4").getChild("s34").getChild("tendril10").getChild("tendril16").getChild("tendril22");
            case "s35" -> root.getChild("body").getChild("tendril4").getChild("s34").getChild("tendril10").getChild("tendril16").getChild("tendril22").getChild("s35");
            case "tendril5" -> root.getChild("body").getChild("tendril5");
            case "s36" -> root.getChild("body").getChild("tendril5").getChild("s36");
            case "tendril11" -> root.getChild("body").getChild("tendril5").getChild("s36").getChild("tendril11");
            case "tendril17" -> root.getChild("body").getChild("tendril5").getChild("s36").getChild("tendril11").getChild("tendril17");
            case "tendril23" -> root.getChild("body").getChild("tendril5").getChild("s36").getChild("tendril11").getChild("tendril17").getChild("tendril23");
            case "s37" -> root.getChild("body").getChild("tendril5").getChild("s36").getChild("tendril11").getChild("tendril17").getChild("tendril23").getChild("s37");
            case "s38" -> root.getChild("right_arm").getChild("s38");
            case "s39" -> root.getChild("right_arm").getChild("s39");
            case "s40" -> root.getChild("right_arm").getChild("s40");
            case "s41" -> root.getChild("left_arm").getChild("s41");
            case "s42" -> root.getChild("left_arm").getChild("s42");
            case "s43" -> root.getChild("left_arm").getChild("s43");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
