package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (grove_knight): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GroveKnightMesh
{
    private GroveKnightMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-7f, -7f, -11f, 14, 13, 21),
                PartPose.offsetAndRotation(0f, 9f, 2f, 0f, 0f, 0f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 34).addBox(-8f, -1f, -6f, 16, 6, 15),
                PartPose.offsetAndRotation(0f, -7f, -2f, 0f, 0f, 0f));
        PartDefinition fern0 = cape.addOrReplaceChild("fern0", CubeListBuilder.create()
                .texOffs(118, 20).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(-2f, -1f, -4f, -0.3f, 0f, -0.4f));
        PartDefinition fern1 = cape.addOrReplaceChild("fern1", CubeListBuilder.create()
                .texOffs(118, 20).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(3f, -1f, -0.5f, -0.3f, 0f, 0.4f));
        PartDefinition fern2 = cape.addOrReplaceChild("fern2", CubeListBuilder.create()
                .texOffs(118, 20).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(-4f, -1f, 3f, -0.3f, 0f, -0.4f));
        PartDefinition fern3 = cape.addOrReplaceChild("fern3", CubeListBuilder.create()
                .texOffs(118, 20).addBox(-1f, -5f, -0.5f, 2, 5, 1),
                PartPose.offsetAndRotation(5f, -1f, 6.5f, -0.3f, 0f, 0.4f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(0, 55).addBox(-4.5f, -4.5f, -5f, 9, 9, 6),
                PartPose.offsetAndRotation(0f, -1f, -11f, 0f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-6f, -7f, -11f, 12, 12, 11),
                PartPose.offsetAndRotation(0f, 1f, -4f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(30, 55).addBox(-5f, 0f, -9f, 10, 3, 9)
                .texOffs(96, 55).addBox(-4.5f, 3f, -8.5f, 9, 4, 5),
                PartPose.offsetAndRotation(0f, 5f, -2f, 0f, 0f, 0f));
        PartDefinition antlerRight = head.addOrReplaceChild("antler_right", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1f, -12f, -1f, 2, 12, 2)
                .texOffs(110, 48).addBox(-5f, -6f, -1f, 4, 2, 2)
                .texOffs(116, 14).addBox(-5f, -10f, -1f, 2, 4, 2)
                .texOffs(118, 26).addBox(1f, -10f, -1f, 3, 2, 2)
                .texOffs(124, 0).addBox(-0.5f, -15f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-5f, -6f, -4f, -0.2f, 0f, -0.55f));
        PartDefinition antlerLeft = head.addOrReplaceChild("antler_left", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1f, -12f, -1f, 2, 12, 2)
                .texOffs(110, 48).addBox(1f, -6f, -1f, 4, 2, 2)
                .texOffs(116, 14).addBox(3f, -10f, -1f, 2, 4, 2)
                .texOffs(118, 26).addBox(-4f, -10f, -1f, 3, 2, 2)
                .texOffs(124, 0).addBox(-0.5f, -15f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(5f, -6f, -4f, -0.2f, 0f, 0.55f));
        PartDefinition frontRightLeg = root.addOrReplaceChild("front_right_leg", CubeListBuilder.create()
                .texOffs(70, 23).addBox(-3f, 0f, -3f, 6, 10, 6)
                .texOffs(68, 55).addBox(-3.5f, 9f, -3.5f, 7, 3, 7),
                PartPose.offsetAndRotation(-5f, 12f, -7f, 0f, 0f, 0f));
        PartDefinition frontLeftLeg = root.addOrReplaceChild("front_left_leg", CubeListBuilder.create()
                .texOffs(94, 23).addBox(-3f, 0f, -3f, 6, 10, 6)
                .texOffs(68, 55).addBox(-3.5f, 9f, -3.5f, 7, 3, 7),
                PartPose.offsetAndRotation(5f, 12f, -7f, 0f, 0f, 0f));
        PartDefinition backRightLeg = root.addOrReplaceChild("back_right_leg", CubeListBuilder.create()
                .texOffs(62, 39).addBox(-3f, 0f, -3f, 6, 10, 6)
                .texOffs(68, 55).addBox(-3.5f, 9f, -3.5f, 7, 3, 7),
                PartPose.offsetAndRotation(-5f, 12f, 8f, 0f, 0f, 0f));
        PartDefinition backLeftLeg = root.addOrReplaceChild("back_left_leg", CubeListBuilder.create()
                .texOffs(86, 39).addBox(-3f, 0f, -3f, 6, 10, 6)
                .texOffs(68, 55).addBox(-3.5f, 9f, -3.5f, 7, 3, 7),
                PartPose.offsetAndRotation(5f, 12f, 8f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(110, 39).addBox(-2f, -2f, 0f, 4, 4, 5),
                PartPose.offsetAndRotation(0f, -4f, 10f, 0.4f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "cape" -> root.getChild("body").getChild("cape");
            case "fern0" -> root.getChild("body").getChild("cape").getChild("fern0");
            case "fern1" -> root.getChild("body").getChild("cape").getChild("fern1");
            case "fern2" -> root.getChild("body").getChild("cape").getChild("fern2");
            case "fern3" -> root.getChild("body").getChild("cape").getChild("fern3");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "jaw" -> root.getChild("body").getChild("neck").getChild("head").getChild("jaw");
            case "antler_right" -> root.getChild("body").getChild("neck").getChild("head").getChild("antler_right");
            case "antler_left" -> root.getChild("body").getChild("neck").getChild("head").getChild("antler_left");
            case "front_right_leg" -> root.getChild("front_right_leg");
            case "front_left_leg" -> root.getChild("front_left_leg");
            case "back_right_leg" -> root.getChild("back_right_leg");
            case "back_left_leg" -> root.getChild("back_left_leg");
            case "tail" -> root.getChild("body").getChild("tail");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
