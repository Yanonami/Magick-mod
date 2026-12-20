package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_storm_wanderer_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorStormWandererUpperMesh
{
    private ArmorStormWandererUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1f))
                .texOffs(0, 0).addBox(-8f, -9.6f, -8f, 16, 1, 16)
                .texOffs(0, 17).addBox(-6f, -10.6f, -6f, 12, 1, 12)
                .texOffs(18, 30).addBox(-4f, -11.6f, -4f, 8, 1, 8)
                .texOffs(48, 17).addBox(-2f, -12.6f, -2f, 4, 1, 4)
                .texOffs(114, 24).addBox(-0.5f, -14.4f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1.05f))
                .texOffs(90, 37).addBox(-5f, 9f, -3f, 10, 2, 6, new CubeDeformation(0.2f))
                .texOffs(114, 16).addBox(3.5f, 10f, -3.6f, 2, 3, 1)
                .texOffs(96, 27).addBox(-3.5f, 1f, 3.2f, 7, 7, 3)
                .texOffs(124, 0).addBox(2f, -9f, 4.5f, 1, 11, 1)
                .texOffs(48, 22).addBox(1.5f, -6f, 4f, 2, 1, 2)
                .texOffs(56, 22).addBox(1.5f, -3f, 4f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(64, 16).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(50, 32).addBox(-3.5f, 6f, -2.5f, 5, 4, 5, new CubeDeformation(0.8f))
                .texOffs(18, 39).addBox(-4.5f, -3.4f, -3f, 5, 2, 6),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(80, 16).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(70, 32).addBox(-1.5f, 6f, -2.5f, 5, 4, 5, new CubeDeformation(0.8f))
                .texOffs(18, 39).addBox(-0.5f, -3.4f, -3f, 5, 2, 6),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition plume = head.addOrReplaceChild("plume", CubeListBuilder.create()
                .texOffs(120, 15).addBox(-0.5f, 0f, -0.5f, 1, 4, 1)
                .texOffs(122, 20).addBox(-1f, 4f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -9f, 7.5f, 0f, 0f, 0f));
        PartDefinition tassetFront = body.addOrReplaceChild("tasset_front", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-4f, 0f, -0.5f, 8, 9, 1),
                PartPose.offsetAndRotation(0f, 11.5f, -3.2f, 0f, 0f, 0f));
        PartDefinition tassetBack = body.addOrReplaceChild("tasset_back", CubeListBuilder.create()
                .texOffs(96, 16).addBox(-4f, 0f, -0.5f, 8, 10, 1),
                PartPose.offsetAndRotation(0f, 11.5f, 3.2f, 0f, 0f, 0f));
        PartDefinition flame0 = body.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(114, 20).addBox(-1f, -2f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(2.5f, -9f, 5f, 0f, 0f, 0f));
        PartDefinition sword = body.addOrReplaceChild("sword", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -10f, -0.5f, 1, 14, 1)
                .texOffs(124, 12).addBox(-0.5f, 4f, -0.5f, 1, 5, 1)
                .texOffs(118, 24).addBox(-1.5f, 3.5f, -0.5f, 3, 1, 1),
                PartPose.offsetAndRotation(0f, 4.5f, 6.6f, 0f, 0f, 0.95f));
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
            case "plume" -> root.getChild("head").getChild("plume");
            case "tasset_front" -> root.getChild("body").getChild("tasset_front");
            case "tasset_back" -> root.getChild("body").getChild("tasset_back");
            case "flame0" -> root.getChild("body").getChild("flame0");
            case "sword" -> root.getChild("body").getChild("sword");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
