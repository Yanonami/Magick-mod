package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_throne): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjThroneMesh
{
    private ConjThroneMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition eye = all.addOrReplaceChild("eye", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -4f, -4f, 8, 8, 8)
                .texOffs(40, 0).addBox(-3f, -3f, -4f, 6, 6, 8, new CubeDeformation(0.6f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition ring0 = all.addOrReplaceChild("ring0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 1.5707964f, 0f, 0f));
        PartDefinition s0 = ring0.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = ring0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(3.444151f, -8.314916f, 0f, 0f, 0f, 0.3926991f));
        PartDefinition s2 = ring0.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(6.363961f, -6.3639607f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s3 = ring0.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(8.314916f, -3.444151f, 0f, 0f, 0f, 1.1780972f));
        PartDefinition s4 = ring0.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(9f, 3.934025E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s5 = ring0.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(8.314916f, 3.4441507f, 0f, 0f, 0f, 1.9634954f));
        PartDefinition s6 = ring0.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(6.363961f, 6.363961f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s7 = ring0.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(3.4441514f, 8.314916f, 0f, 0f, 0f, 2.7488935f));
        PartDefinition s8 = ring0.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(-7.86805E-7f, 9f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s9 = ring0.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-3.444151f, 8.314916f, 0f, 0f, 0f, 3.5342917f));
        PartDefinition s10 = ring0.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(-6.3639607f, 6.3639617f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s11 = ring0.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-8.314916f, 3.444152f, 0f, 0f, 0f, 4.3196898f));
        PartDefinition s12 = ring0.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(-9f, -1.0732393E-7f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s13 = ring0.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-8.314916f, -3.4441524f, 0f, 0f, 0f, 5.105088f));
        PartDefinition s14 = ring0.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2),
                PartPose.offsetAndRotation(-6.363962f, -6.3639603f, 0f, 0f, 0f, 5.497787f));
        PartDefinition s15 = ring0.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-3.4441507f, -8.314916f, 0f, 0f, 0f, 5.8904862f));
        PartDefinition s16 = ring0.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition s17 = ring0.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(9f, 3.934025E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s18 = ring0.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-7.86805E-7f, 9f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s19 = ring0.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-9f, -1.0732393E-7f, 0f, 0f, 0f, 4.712389f));
        PartDefinition ring1 = all.addOrReplaceChild("ring1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.34906584f, 1.0471976f, 0f));
        PartDefinition s20 = ring1.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(0f, -11.6f, 0f, 0f, 0f, 0f));
        PartDefinition s21 = ring1.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(3.5845973f, -11.032255f, 0f, 0f, 0f, 0.31415927f));
        PartDefinition s22 = ring1.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(6.8183093f, -9.384597f, 0f, 0f, 0f, 0.62831855f));
        PartDefinition s23 = ring1.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(9.384598f, -6.818309f, 0f, 0f, 0f, 0.9424778f));
        PartDefinition s24 = ring1.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(11.032256f, -3.5845966f, 0f, 0f, 0f, 1.2566371f));
        PartDefinition s25 = ring1.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(11.6f, 5.070521E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s26 = ring1.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(11.032255f, 3.5845978f, 0f, 0f, 0f, 1.8849556f));
        PartDefinition s27 = ring1.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(9.384598f, 6.8183084f, 0f, 0f, 0f, 2.1991148f));
        PartDefinition s28 = ring1.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(6.8183084f, 9.384598f, 0f, 0f, 0f, 2.5132742f));
        PartDefinition s29 = ring1.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(3.5845976f, 11.032255f, 0f, 0f, 0f, 2.8274333f));
        PartDefinition s30 = ring1.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-1.0141042E-6f, 11.6f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s31 = ring1.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(-3.5845969f, 11.032256f, 0f, 0f, 0f, 3.455752f));
        PartDefinition s32 = ring1.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-6.81831f, 9.384597f, 0f, 0f, 0f, 3.7699113f));
        PartDefinition s33 = ring1.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(-9.384599f, 6.818307f, 0f, 0f, 0f, 4.0840707f));
        PartDefinition s34 = ring1.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-11.032255f, 3.5845983f, 0f, 0f, 0f, 4.3982296f));
        PartDefinition s35 = ring1.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(-11.6f, -1.3832862E-7f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s36 = ring1.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-11.032255f, -3.5845988f, 0f, 0f, 0f, 5.0265484f));
        PartDefinition s37 = ring1.addOrReplaceChild("s37", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(-9.384599f, -6.818307f, 0f, 0f, 0f, 5.3407073f));
        PartDefinition s38 = ring1.addOrReplaceChild("s38", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-6.81831f, -9.384597f, 0f, 0f, 0f, 5.6548667f));
        PartDefinition s39 = ring1.addOrReplaceChild("s39", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.060000002f)),
                PartPose.offsetAndRotation(-3.5845966f, -11.032256f, 0f, 0f, 0f, 5.969026f));
        PartDefinition s40 = ring1.addOrReplaceChild("s40", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(5.8f, -10.045895f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s41 = ring1.addOrReplaceChild("s41", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(10.045895f, 5.8000007f, 0f, 0f, 0f, 2.0943952f));
        PartDefinition s42 = ring1.addOrReplaceChild("s42", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-5.7999997f, 10.045895f, 0f, 0f, 0f, 3.6651914f));
        PartDefinition s43 = ring1.addOrReplaceChild("s43", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-10.045896f, -5.799999f, 0f, 0f, 0f, 5.2359877f));
        PartDefinition ring2 = all.addOrReplaceChild("ring2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0.43633232f, -0.87266463f, 0.34906584f));
        PartDefinition s44 = ring2.addOrReplaceChild("s44", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -14.2f, 0f, 0f, 0f, 0f));
        PartDefinition s45 = ring2.addOrReplaceChild("s45", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(3.6752305f, -13.716146f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition s46 = ring2.addOrReplaceChild("s46", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(7.1000004f, -12.297561f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s47 = ring2.addOrReplaceChild("s47", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(10.040916f, -10.040916f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s48 = ring2.addOrReplaceChild("s48", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(12.297561f, -7.0999994f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s49 = ring2.addOrReplaceChild("s49", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(13.716146f, -3.6752307f, 0f, 0f, 0f, 1.3089969f));
        PartDefinition s50 = ring2.addOrReplaceChild("s50", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(14.2f, 6.207017E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s51 = ring2.addOrReplaceChild("s51", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(13.716146f, 3.6752303f, 0f, 0f, 0f, 1.8325957f));
        PartDefinition s52 = ring2.addOrReplaceChild("s52", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(12.297561f, 7.100001f, 0f, 0f, 0f, 2.0943952f));
        PartDefinition s53 = ring2.addOrReplaceChild("s53", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(10.040916f, 10.040916f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s54 = ring2.addOrReplaceChild("s54", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(7.1000004f, 12.297561f, 0f, 0f, 0f, 2.6179938f));
        PartDefinition s55 = ring2.addOrReplaceChild("s55", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(3.6752317f, 13.716146f, 0f, 0f, 0f, 2.8797932f));
        PartDefinition s56 = ring2.addOrReplaceChild("s56", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-1.2414034E-6f, 14.2f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s57 = ring2.addOrReplaceChild("s57", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(-3.675231f, 13.716146f, 0f, 0f, 0f, 3.403392f));
        PartDefinition s58 = ring2.addOrReplaceChild("s58", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-7.1f, 12.297561f, 0f, 0f, 0f, 3.6651914f));
        PartDefinition s59 = ring2.addOrReplaceChild("s59", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(-10.0409155f, 10.040917f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s60 = ring2.addOrReplaceChild("s60", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-12.297562f, 7.0999985f, 0f, 0f, 0f, 4.1887903f));
        PartDefinition s61 = ring2.addOrReplaceChild("s61", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(-13.716147f, 3.6752295f, 0f, 0f, 0f, 4.4505897f));
        PartDefinition s62 = ring2.addOrReplaceChild("s62", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-14.2f, -1.693333E-7f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s63 = ring2.addOrReplaceChild("s63", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(-13.716146f, -3.6752298f, 0f, 0f, 0f, 4.9741883f));
        PartDefinition s64 = ring2.addOrReplaceChild("s64", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-12.297562f, -7.099999f, 0f, 0f, 0f, 5.2359877f));
        PartDefinition s65 = ring2.addOrReplaceChild("s65", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(-10.040917f, -10.040915f, 0f, 0f, 0f, 5.497787f));
        PartDefinition s66 = ring2.addOrReplaceChild("s66", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-7.1000023f, -12.29756f, 0f, 0f, 0f, 5.7595863f));
        PartDefinition s67 = ring2.addOrReplaceChild("s67", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-2.5f, -0.5f, -1f, 5, 1, 2, new CubeDeformation(0.11f)),
                PartPose.offsetAndRotation(-3.6752274f, -13.716147f, 0f, 0f, 0f, 6.021386f));
        PartDefinition s68 = ring2.addOrReplaceChild("s68", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(12.297561f, -7.0999994f, 0f, 0f, 0f, 1.0471976f));
        PartDefinition s69 = ring2.addOrReplaceChild("s69", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(7.1000004f, 12.297561f, 0f, 0f, 0f, 2.6179938f));
        PartDefinition s70 = ring2.addOrReplaceChild("s70", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-12.297562f, 7.0999985f, 0f, 0f, 0f, 4.1887903f));
        PartDefinition s71 = ring2.addOrReplaceChild("s71", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -1f, -1.5f, 2, 2, 3, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-7.1000023f, -12.29756f, 0f, 0f, 0f, 5.7595863f));
        PartDefinition wing0 = all.addOrReplaceChild("wing0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0f, 0f, 0.7853982f));
        PartDefinition s72 = wing0.addOrReplaceChild("s72", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s73 = wing0.addOrReplaceChild("s73", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.26f)),
                PartPose.offsetAndRotation(0f, -14f, 0.25f, 0f, 0f, -0.2617994f));
        PartDefinition s74 = wing0.addOrReplaceChild("s74", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1, new CubeDeformation(-0.27f)),
                PartPose.offsetAndRotation(0f, -14f, 0.5f, 0f, 0f, 0f));
        PartDefinition s75 = wing0.addOrReplaceChild("s75", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.28f)),
                PartPose.offsetAndRotation(0f, -14f, 0.75f, 0f, 0f, 0.2617994f));
        PartDefinition s76 = wing0.addOrReplaceChild("s76", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, -14f, 1f, 0f, 0f, 0.5235988f));
        PartDefinition wing1 = all.addOrReplaceChild("wing1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0f, 0f, 2.3561945f));
        PartDefinition s77 = wing1.addOrReplaceChild("s77", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s78 = wing1.addOrReplaceChild("s78", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.26f)),
                PartPose.offsetAndRotation(0f, -14f, 0.25f, 0f, 0f, -0.2617994f));
        PartDefinition s79 = wing1.addOrReplaceChild("s79", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1, new CubeDeformation(-0.27f)),
                PartPose.offsetAndRotation(0f, -14f, 0.5f, 0f, 0f, 0f));
        PartDefinition s80 = wing1.addOrReplaceChild("s80", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.28f)),
                PartPose.offsetAndRotation(0f, -14f, 0.75f, 0f, 0f, 0.2617994f));
        PartDefinition s81 = wing1.addOrReplaceChild("s81", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, -14f, 1f, 0f, 0f, 0.5235988f));
        PartDefinition wing2 = all.addOrReplaceChild("wing2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0f, 0f, 3.9269907f));
        PartDefinition s82 = wing2.addOrReplaceChild("s82", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s83 = wing2.addOrReplaceChild("s83", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.26f)),
                PartPose.offsetAndRotation(0f, -14f, 0.25f, 0f, 0f, -0.2617994f));
        PartDefinition s84 = wing2.addOrReplaceChild("s84", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1, new CubeDeformation(-0.27f)),
                PartPose.offsetAndRotation(0f, -14f, 0.5f, 0f, 0f, 0f));
        PartDefinition s85 = wing2.addOrReplaceChild("s85", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.28f)),
                PartPose.offsetAndRotation(0f, -14f, 0.75f, 0f, 0f, 0.2617994f));
        PartDefinition s86 = wing2.addOrReplaceChild("s86", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, -14f, 1f, 0f, 0f, 0.5235988f));
        PartDefinition wing3 = all.addOrReplaceChild("wing3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0f, 0f, 5.497787f));
        PartDefinition s87 = wing3.addOrReplaceChild("s87", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s88 = wing3.addOrReplaceChild("s88", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.26f)),
                PartPose.offsetAndRotation(0f, -14f, 0.25f, 0f, 0f, -0.2617994f));
        PartDefinition s89 = wing3.addOrReplaceChild("s89", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.5f, -14f, -0.5f, 3, 14, 1, new CubeDeformation(-0.27f)),
                PartPose.offsetAndRotation(0f, -14f, 0.5f, 0f, 0f, 0f));
        PartDefinition s90 = wing3.addOrReplaceChild("s90", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1.5f, -11f, -0.5f, 3, 11, 1, new CubeDeformation(-0.28f)),
                PartPose.offsetAndRotation(0f, -14f, 0.75f, 0f, 0f, 0.2617994f));
        PartDefinition s91 = wing3.addOrReplaceChild("s91", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.29f)),
                PartPose.offsetAndRotation(0f, -14f, 1f, 0f, 0f, 0.5235988f));
        PartDefinition flame0 = all.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, -5f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "eye" -> root.getChild("all").getChild("eye");
            case "ring0" -> root.getChild("all").getChild("ring0");
            case "s0" -> root.getChild("all").getChild("ring0").getChild("s0");
            case "s1" -> root.getChild("all").getChild("ring0").getChild("s1");
            case "s2" -> root.getChild("all").getChild("ring0").getChild("s2");
            case "s3" -> root.getChild("all").getChild("ring0").getChild("s3");
            case "s4" -> root.getChild("all").getChild("ring0").getChild("s4");
            case "s5" -> root.getChild("all").getChild("ring0").getChild("s5");
            case "s6" -> root.getChild("all").getChild("ring0").getChild("s6");
            case "s7" -> root.getChild("all").getChild("ring0").getChild("s7");
            case "s8" -> root.getChild("all").getChild("ring0").getChild("s8");
            case "s9" -> root.getChild("all").getChild("ring0").getChild("s9");
            case "s10" -> root.getChild("all").getChild("ring0").getChild("s10");
            case "s11" -> root.getChild("all").getChild("ring0").getChild("s11");
            case "s12" -> root.getChild("all").getChild("ring0").getChild("s12");
            case "s13" -> root.getChild("all").getChild("ring0").getChild("s13");
            case "s14" -> root.getChild("all").getChild("ring0").getChild("s14");
            case "s15" -> root.getChild("all").getChild("ring0").getChild("s15");
            case "s16" -> root.getChild("all").getChild("ring0").getChild("s16");
            case "s17" -> root.getChild("all").getChild("ring0").getChild("s17");
            case "s18" -> root.getChild("all").getChild("ring0").getChild("s18");
            case "s19" -> root.getChild("all").getChild("ring0").getChild("s19");
            case "ring1" -> root.getChild("all").getChild("ring1");
            case "s20" -> root.getChild("all").getChild("ring1").getChild("s20");
            case "s21" -> root.getChild("all").getChild("ring1").getChild("s21");
            case "s22" -> root.getChild("all").getChild("ring1").getChild("s22");
            case "s23" -> root.getChild("all").getChild("ring1").getChild("s23");
            case "s24" -> root.getChild("all").getChild("ring1").getChild("s24");
            case "s25" -> root.getChild("all").getChild("ring1").getChild("s25");
            case "s26" -> root.getChild("all").getChild("ring1").getChild("s26");
            case "s27" -> root.getChild("all").getChild("ring1").getChild("s27");
            case "s28" -> root.getChild("all").getChild("ring1").getChild("s28");
            case "s29" -> root.getChild("all").getChild("ring1").getChild("s29");
            case "s30" -> root.getChild("all").getChild("ring1").getChild("s30");
            case "s31" -> root.getChild("all").getChild("ring1").getChild("s31");
            case "s32" -> root.getChild("all").getChild("ring1").getChild("s32");
            case "s33" -> root.getChild("all").getChild("ring1").getChild("s33");
            case "s34" -> root.getChild("all").getChild("ring1").getChild("s34");
            case "s35" -> root.getChild("all").getChild("ring1").getChild("s35");
            case "s36" -> root.getChild("all").getChild("ring1").getChild("s36");
            case "s37" -> root.getChild("all").getChild("ring1").getChild("s37");
            case "s38" -> root.getChild("all").getChild("ring1").getChild("s38");
            case "s39" -> root.getChild("all").getChild("ring1").getChild("s39");
            case "s40" -> root.getChild("all").getChild("ring1").getChild("s40");
            case "s41" -> root.getChild("all").getChild("ring1").getChild("s41");
            case "s42" -> root.getChild("all").getChild("ring1").getChild("s42");
            case "s43" -> root.getChild("all").getChild("ring1").getChild("s43");
            case "ring2" -> root.getChild("all").getChild("ring2");
            case "s44" -> root.getChild("all").getChild("ring2").getChild("s44");
            case "s45" -> root.getChild("all").getChild("ring2").getChild("s45");
            case "s46" -> root.getChild("all").getChild("ring2").getChild("s46");
            case "s47" -> root.getChild("all").getChild("ring2").getChild("s47");
            case "s48" -> root.getChild("all").getChild("ring2").getChild("s48");
            case "s49" -> root.getChild("all").getChild("ring2").getChild("s49");
            case "s50" -> root.getChild("all").getChild("ring2").getChild("s50");
            case "s51" -> root.getChild("all").getChild("ring2").getChild("s51");
            case "s52" -> root.getChild("all").getChild("ring2").getChild("s52");
            case "s53" -> root.getChild("all").getChild("ring2").getChild("s53");
            case "s54" -> root.getChild("all").getChild("ring2").getChild("s54");
            case "s55" -> root.getChild("all").getChild("ring2").getChild("s55");
            case "s56" -> root.getChild("all").getChild("ring2").getChild("s56");
            case "s57" -> root.getChild("all").getChild("ring2").getChild("s57");
            case "s58" -> root.getChild("all").getChild("ring2").getChild("s58");
            case "s59" -> root.getChild("all").getChild("ring2").getChild("s59");
            case "s60" -> root.getChild("all").getChild("ring2").getChild("s60");
            case "s61" -> root.getChild("all").getChild("ring2").getChild("s61");
            case "s62" -> root.getChild("all").getChild("ring2").getChild("s62");
            case "s63" -> root.getChild("all").getChild("ring2").getChild("s63");
            case "s64" -> root.getChild("all").getChild("ring2").getChild("s64");
            case "s65" -> root.getChild("all").getChild("ring2").getChild("s65");
            case "s66" -> root.getChild("all").getChild("ring2").getChild("s66");
            case "s67" -> root.getChild("all").getChild("ring2").getChild("s67");
            case "s68" -> root.getChild("all").getChild("ring2").getChild("s68");
            case "s69" -> root.getChild("all").getChild("ring2").getChild("s69");
            case "s70" -> root.getChild("all").getChild("ring2").getChild("s70");
            case "s71" -> root.getChild("all").getChild("ring2").getChild("s71");
            case "wing0" -> root.getChild("all").getChild("wing0");
            case "s72" -> root.getChild("all").getChild("wing0").getChild("s72");
            case "s73" -> root.getChild("all").getChild("wing0").getChild("s73");
            case "s74" -> root.getChild("all").getChild("wing0").getChild("s74");
            case "s75" -> root.getChild("all").getChild("wing0").getChild("s75");
            case "s76" -> root.getChild("all").getChild("wing0").getChild("s76");
            case "wing1" -> root.getChild("all").getChild("wing1");
            case "s77" -> root.getChild("all").getChild("wing1").getChild("s77");
            case "s78" -> root.getChild("all").getChild("wing1").getChild("s78");
            case "s79" -> root.getChild("all").getChild("wing1").getChild("s79");
            case "s80" -> root.getChild("all").getChild("wing1").getChild("s80");
            case "s81" -> root.getChild("all").getChild("wing1").getChild("s81");
            case "wing2" -> root.getChild("all").getChild("wing2");
            case "s82" -> root.getChild("all").getChild("wing2").getChild("s82");
            case "s83" -> root.getChild("all").getChild("wing2").getChild("s83");
            case "s84" -> root.getChild("all").getChild("wing2").getChild("s84");
            case "s85" -> root.getChild("all").getChild("wing2").getChild("s85");
            case "s86" -> root.getChild("all").getChild("wing2").getChild("s86");
            case "wing3" -> root.getChild("all").getChild("wing3");
            case "s87" -> root.getChild("all").getChild("wing3").getChild("s87");
            case "s88" -> root.getChild("all").getChild("wing3").getChild("s88");
            case "s89" -> root.getChild("all").getChild("wing3").getChild("s89");
            case "s90" -> root.getChild("all").getChild("wing3").getChild("s90");
            case "s91" -> root.getChild("all").getChild("wing3").getChild("s91");
            case "flame0" -> root.getChild("all").getChild("flame0");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
