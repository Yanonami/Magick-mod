package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_void_mask): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorVoidMaskMesh
{
    private ArmorVoidMaskMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(0.8f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition flame0 = head.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-3f, -8f, 1f, -0.34906584f, 0f, -0.2617994f));
        PartDefinition flame1 = head.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(46, 0).addBox(-1.5f, -7f, -0.5f, 3, 7, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -8.6f, 0f, -0.5235988f, 0f, 0f));
        PartDefinition flame2 = head.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-1f, -5f, -0.5f, 2, 5, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(3f, -8f, 1f, -0.34906584f, 0f, 0.2617994f));
        PartDefinition flame3 = head.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.5f, -6f, -0.5f, 3, 6, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-4.6f, -5f, 2f, -1.0471976f, 0f, -0.43633232f));
        PartDefinition flame4 = head.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(4.6f, -5f, 2f, -1.0471976f, 0f, 0.43633232f));
        PartDefinition flame5 = head.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-3f, -6f, 4.6f, -1.3089969f, 0f, -0.17453292f));
        PartDefinition flame6 = head.addOrReplaceChild("flame6", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1f, -9f, -0.5f, 2, 9, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, -7f, 4.6f, -1.1868238f, 0f, 0f));
        PartDefinition flame7 = head.addOrReplaceChild("flame7", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1.5f, -8f, -0.5f, 3, 8, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(3f, -6f, 4.6f, -1.3089969f, 0f, 0.17453292f));
        PartDefinition flame8 = head.addOrReplaceChild("flame8", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(-2f, -2f, 4.6f, -1.7453293f, 0f, -0.20943952f));
        PartDefinition flame9 = head.addOrReplaceChild("flame9", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.5f, -6f, -0.5f, 3, 6, 1, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(2f, -2f, 4.6f, -1.7453293f, 0f, 0.20943952f));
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
            case "flame0" -> root.getChild("head").getChild("flame0");
            case "flame1" -> root.getChild("head").getChild("flame1");
            case "flame2" -> root.getChild("head").getChild("flame2");
            case "flame3" -> root.getChild("head").getChild("flame3");
            case "flame4" -> root.getChild("head").getChild("flame4");
            case "flame5" -> root.getChild("head").getChild("flame5");
            case "flame6" -> root.getChild("head").getChild("flame6");
            case "flame7" -> root.getChild("head").getChild("flame7");
            case "flame8" -> root.getChild("head").getChild("flame8");
            case "flame9" -> root.getChild("head").getChild("flame9");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
