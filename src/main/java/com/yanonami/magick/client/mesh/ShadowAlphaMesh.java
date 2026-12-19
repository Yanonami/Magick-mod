package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (shadow_alpha): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ShadowAlphaMesh
{
    private ShadowAlphaMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -6f, -10f, 12, 12, 19)
                .texOffs(62, 0).addBox(-6.5f, 4f, -9f, 13, 3, 17),
                PartPose.offsetAndRotation(0f, 7f, 0f, -0.22f, 0f, 0f));
        PartDefinition hump = body.addOrReplaceChild("hump", CubeListBuilder.create()
                .texOffs(62, 20).addBox(-7f, -5f, -5f, 14, 9, 10),
                PartPose.offsetAndRotation(0f, -5f, -6f, 0f, 0f, 0f));
        PartDefinition tendril00 = hump.addOrReplaceChild("tendril0_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-4f, -4.5f, -3f, -0.4f, 0f, -0.32f));
        PartDefinition tendril01 = tendril00.addOrReplaceChild("tendril0_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril10 = hump.addOrReplaceChild("tendril1_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(0f, -4.5f, -5f, -0.4f, 0f, 0f));
        PartDefinition tendril11 = tendril10.addOrReplaceChild("tendril1_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril20 = hump.addOrReplaceChild("tendril2_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(4f, -4.5f, -3f, -0.4f, 0f, 0.32f));
        PartDefinition tendril21 = tendril20.addOrReplaceChild("tendril2_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril30 = hump.addOrReplaceChild("tendril3_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-3f, -4.5f, 2f, -0.4f, 0f, -0.24f));
        PartDefinition tendril31 = tendril30.addOrReplaceChild("tendril3_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril40 = hump.addOrReplaceChild("tendril4_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(3f, -4.5f, 2f, -0.4f, 0f, 0.24f));
        PartDefinition tendril41 = tendril40.addOrReplaceChild("tendril4_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril50 = body.addOrReplaceChild("tendril5_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(-5f, -5.5f, 2f, -0.4f, 0f, -0.39999998f));
        PartDefinition tendril51 = tendril50.addOrReplaceChild("tendril5_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril60 = body.addOrReplaceChild("tendril6_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(1f, -5.5f, 3f, -0.4f, 0f, 0.08f));
        PartDefinition tendril61 = tendril60.addOrReplaceChild("tendril6_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition tendril70 = body.addOrReplaceChild("tendril7_0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -7f, -0.5f, 1, 7, 1),
                PartPose.offsetAndRotation(5f, -5.5f, 5f, -0.4f, 0f, 0.39999998f));
        PartDefinition tendril71 = tendril70.addOrReplaceChild("tendril7_1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.5f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-4f, -4f, -8f, 8, 8, 8)
                .texOffs(88, 39).addBox(-2.5f, -2.5f, -15f, 5, 4, 7),
                PartPose.offsetAndRotation(0f, -1f, -10f, 0.55f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 47).addBox(-2f, 0f, -7f, 4, 2, 7),
                PartPose.offsetAndRotation(0f, 1.5f, -8f, 0f, 0f, 0f));
        PartDefinition frontRightLeg = root.addOrReplaceChild("front_right_leg", CubeListBuilder.create()
                .texOffs(110, 20).addBox(-2f, 0f, -2f, 4, 9, 4),
                PartPose.offsetAndRotation(-4.5f, 9f, -7f, 0f, 0f, 0f));
        PartDefinition frontRightShin = frontRightLeg.addOrReplaceChild("front_right_shin", CubeListBuilder.create()
                .texOffs(112, 33).addBox(-1.5f, 0f, -1.5f, 3, 6, 3)
                .texOffs(112, 42).addBox(-2f, 4f, -3f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition backRightLeg = root.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
                .texOffs(48, 39).addBox(-2.5f, 0f, -2.5f, 5, 7, 5),
                PartPose.offsetAndRotation(-4.5f, 12f, 7f, 0f, 0f, 0f));
        PartDefinition backRightShin = backRightLeg.addOrReplaceChild("back_right_shin", CubeListBuilder.create()
                .texOffs(48, 31).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)
                .texOffs(112, 48).addBox(-2f, 3f, -3f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 7f, 1f, 0f, 0f, 0f));
        PartDefinition frontLeftLeg = root.addOrReplaceChild("front_left_leg", CubeListBuilder.create()
                .texOffs(32, 31).addBox(-2f, 0f, -2f, 4, 9, 4),
                PartPose.offsetAndRotation(4.5f, 9f, -7f, 0f, 0f, 0f));
        PartDefinition frontLeftShin = frontLeftLeg.addOrReplaceChild("front_left_shin", CubeListBuilder.create()
                .texOffs(112, 33).addBox(-1.5f, 0f, -1.5f, 3, 6, 3)
                .texOffs(112, 42).addBox(-2f, 4f, -3f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 0f));
        PartDefinition backLeftLeg = root.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
                .texOffs(68, 39).addBox(-2.5f, 0f, -2.5f, 5, 7, 5),
                PartPose.offsetAndRotation(4.5f, 12f, 7f, 0f, 0f, 0f));
        PartDefinition backLeftShin = backLeftLeg.addOrReplaceChild("back_left_shin", CubeListBuilder.create()
                .texOffs(48, 31).addBox(-1.5f, 0f, -1.5f, 3, 5, 3)
                .texOffs(112, 48).addBox(-2f, 3f, -3f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, 7f, 1f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(22, 47).addBox(-1f, -1f, 0f, 2, 2, 7),
                PartPose.offsetAndRotation(0f, -3f, 9f, -0.7f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(88, 50).addBox(-1.5f, -1.5f, 0f, 3, 3, 6),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0.4f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "hump" -> root.getChild("body").getChild("hump");
            case "tendril0_0" -> root.getChild("body").getChild("hump").getChild("tendril0_0");
            case "tendril0_1" -> root.getChild("body").getChild("hump").getChild("tendril0_0").getChild("tendril0_1");
            case "tendril1_0" -> root.getChild("body").getChild("hump").getChild("tendril1_0");
            case "tendril1_1" -> root.getChild("body").getChild("hump").getChild("tendril1_0").getChild("tendril1_1");
            case "tendril2_0" -> root.getChild("body").getChild("hump").getChild("tendril2_0");
            case "tendril2_1" -> root.getChild("body").getChild("hump").getChild("tendril2_0").getChild("tendril2_1");
            case "tendril3_0" -> root.getChild("body").getChild("hump").getChild("tendril3_0");
            case "tendril3_1" -> root.getChild("body").getChild("hump").getChild("tendril3_0").getChild("tendril3_1");
            case "tendril4_0" -> root.getChild("body").getChild("hump").getChild("tendril4_0");
            case "tendril4_1" -> root.getChild("body").getChild("hump").getChild("tendril4_0").getChild("tendril4_1");
            case "tendril5_0" -> root.getChild("body").getChild("tendril5_0");
            case "tendril5_1" -> root.getChild("body").getChild("tendril5_0").getChild("tendril5_1");
            case "tendril6_0" -> root.getChild("body").getChild("tendril6_0");
            case "tendril6_1" -> root.getChild("body").getChild("tendril6_0").getChild("tendril6_1");
            case "tendril7_0" -> root.getChild("body").getChild("tendril7_0");
            case "tendril7_1" -> root.getChild("body").getChild("tendril7_0").getChild("tendril7_1");
            case "head" -> root.getChild("body").getChild("head");
            case "jaw" -> root.getChild("body").getChild("head").getChild("jaw");
            case "front_right_leg" -> root.getChild("front_right_leg");
            case "front_right_shin" -> root.getChild("front_right_leg").getChild("front_right_shin");
            case "back_right_leg" -> root.getChild("back_right_leg");
            case "back_right_shin" -> root.getChild("back_right_leg").getChild("back_right_shin");
            case "front_left_leg" -> root.getChild("front_left_leg");
            case "front_left_shin" -> root.getChild("front_left_leg").getChild("front_left_shin");
            case "back_left_leg" -> root.getChild("back_left_leg");
            case "back_left_shin" -> root.getChild("back_left_leg").getChild("back_left_shin");
            case "tail" -> root.getChild("body").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("tail").getChild("tail_tip");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
