package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (moss_colossus): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class MossColossusMesh
{
    private MossColossusMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(228, 0).addBox(-3.5f, 0f, -3.5f, 7, 6, 7)
                .texOffs(86, 34).addBox(-4f, 6f, -4f, 8, 5, 8)
                .texOffs(180, 34).addBox(-4f, 10f, -5f, 8, 1, 2),
                PartPose.offsetAndRotation(-5f, 13f, 5f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(118, 34).addBox(-3.5f, 0f, -3.5f, 7, 6, 7)
                .texOffs(86, 34).addBox(-4f, 6f, -4f, 8, 5, 8)
                .texOffs(180, 34).addBox(-4f, 10f, -5f, 8, 1, 2),
                PartPose.offsetAndRotation(5f, 13f, 5f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, -16f, -7f, 9, 16, 14)
                .texOffs(46, 0).addBox(0f, -16f, -7f, 9, 16, 14)
                .texOffs(40, 30).addBox(-7f, 0f, -4f, 14, 4, 9)
                .texOffs(156, 19).addBox(-9.5f, -17.5f, -6f, 10, 3, 12),
                PartPose.offsetAndRotation(0f, 10f, 3f, 0.35f, 0f, 0f));
        PartDefinition eye = body.addOrReplaceChild("eye", CubeListBuilder.create()
                .texOffs(132, 20).addBox(-3.5f, -3.5f, -1.5f, 7, 7, 2)
                .texOffs(158, 34).addBox(-4.5f, -4.5f, -1f, 9, 1, 2)
                .texOffs(158, 34).addBox(-4.5f, 3.5f, -1f, 9, 1, 2)
                .texOffs(150, 20).addBox(-4.5f, -3.5f, -1f, 1, 7, 2)
                .texOffs(150, 20).addBox(3.5f, -3.5f, -1f, 1, 7, 2),
                PartPose.offsetAndRotation(-4.5f, -10f, -7f, 0f, 0f, 0f));
        PartDefinition rock0 = body.addOrReplaceChild("rock0", CubeListBuilder.create()
                .texOffs(236, 13).addBox(-2.5f, -3f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(-7f, -17f, 2f, 0.3f, 0.4f, -0.2f));
        PartDefinition rock1 = body.addOrReplaceChild("rock1", CubeListBuilder.create()
                .texOffs(240, 30).addBox(-2f, -2f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(-3f, -16f, 5f, -0.2f, 0.8f, 0.1f));
        PartDefinition rock2 = body.addOrReplaceChild("rock2", CubeListBuilder.create()
                .texOffs(240, 22).addBox(-2f, -2f, -2f, 3, 4, 4),
                PartPose.offsetAndRotation(-9f, -8f, 4f, 0.1f, 0.3f, 0.4f));
        PartDefinition leaf0a = body.addOrReplaceChild("leaf0a", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-8f, -17.5f, -3f, 0f, 0.78f, 0f));
        PartDefinition leaf0b = body.addOrReplaceChild("leaf0b", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-8f, -17.5f, -3f, 0f, -0.78f, 0f));
        PartDefinition leaf1a = body.addOrReplaceChild("leaf1a", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-5.4f, -17.5f, 0f, 0f, 0.78f, 0f));
        PartDefinition leaf1b = body.addOrReplaceChild("leaf1b", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-5.4f, -17.5f, 0f, 0f, -0.78f, 0f));
        PartDefinition leaf2a = body.addOrReplaceChild("leaf2a", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-2.8000002f, -17.5f, 3f, 0f, 0.78f, 0f));
        PartDefinition leaf2b = body.addOrReplaceChild("leaf2b", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-2.8000002f, -17.5f, 3f, 0f, -0.78f, 0f));
        PartDefinition leaf3a = body.addOrReplaceChild("leaf3a", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-0.20000029f, -17.5f, -3f, 0f, 0.78f, 0f));
        PartDefinition leaf3b = body.addOrReplaceChild("leaf3b", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(-0.20000029f, -17.5f, -3f, 0f, -0.78f, 0f));
        PartDefinition leaf4a = body.addOrReplaceChild("leaf4a", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(2.3999996f, -17.5f, 0f, 0f, 0.78f, 0f));
        PartDefinition leaf4b = body.addOrReplaceChild("leaf4b", CubeListBuilder.create()
                .texOffs(132, 29).addBox(-2.5f, -4f, 0f, 5, 4, 0),
                PartPose.offsetAndRotation(2.3999996f, -17.5f, 0f, 0f, -0.78f, 0f));
        PartDefinition vine0 = body.addOrReplaceChild("vine0", CubeListBuilder.create()
                .texOffs(232, 24).addBox(-1f, 0f, 0f, 2, 7, 0),
                PartPose.offsetAndRotation(-8f, -2f, -7.2f, 0f, 0f, 0f));
        PartDefinition vine1 = body.addOrReplaceChild("vine1", CubeListBuilder.create()
                .texOffs(236, 22).addBox(-1f, 0f, 0f, 2, 9, 0),
                PartPose.offsetAndRotation(-5f, -1f, -7.2f, 0f, 0f, 0f));
        PartDefinition vine2 = body.addOrReplaceChild("vine2", CubeListBuilder.create()
                .texOffs(232, 13).addBox(-1f, 0f, 0f, 2, 11, 0),
                PartPose.offsetAndRotation(-2f, 0f, -7.2f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-4f, -2f, -4f, 8, 12, 8),
                PartPose.offsetAndRotation(-11.5f, 0f, -3f, 0f, 0f, 0f));
        PartDefinition rightForearm = rightArm.addOrReplaceChild("right_forearm", CubeListBuilder.create()
                .texOffs(156, 0).addBox(-4.5f, 0f, -4.5f, 9, 10, 9)
                .texOffs(92, 20).addBox(-5f, 10f, -5.5f, 10, 4, 10),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition rightMoss = rightForearm.addOrReplaceChild("right_moss", CubeListBuilder.create()
                .texOffs(146, 34).addBox(-3f, 0f, 0f, 6, 7, 0),
                PartPose.offsetAndRotation(-4.6f, 2f, 0f, 0f, 1.57f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-4f, -2f, -4f, 8, 12, 8),
                PartPose.offsetAndRotation(11.5f, 0f, -3f, 0f, 0f, 0f));
        PartDefinition leftForearm = leftArm.addOrReplaceChild("left_forearm", CubeListBuilder.create()
                .texOffs(192, 0).addBox(-4.5f, 0f, -4.5f, 9, 10, 9)
                .texOffs(0, 30).addBox(-5f, 10f, -5.5f, 10, 4, 10),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition heldRock = leftForearm.addOrReplaceChild("held_rock", CubeListBuilder.create()
                .texOffs(200, 19).addBox(-4f, -1f, -4f, 8, 7, 8),
                PartPose.offsetAndRotation(0f, 7f, -9f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "body" -> root.getChild("body");
            case "eye" -> root.getChild("body").getChild("eye");
            case "rock0" -> root.getChild("body").getChild("rock0");
            case "rock1" -> root.getChild("body").getChild("rock1");
            case "rock2" -> root.getChild("body").getChild("rock2");
            case "leaf0a" -> root.getChild("body").getChild("leaf0a");
            case "leaf0b" -> root.getChild("body").getChild("leaf0b");
            case "leaf1a" -> root.getChild("body").getChild("leaf1a");
            case "leaf1b" -> root.getChild("body").getChild("leaf1b");
            case "leaf2a" -> root.getChild("body").getChild("leaf2a");
            case "leaf2b" -> root.getChild("body").getChild("leaf2b");
            case "leaf3a" -> root.getChild("body").getChild("leaf3a");
            case "leaf3b" -> root.getChild("body").getChild("leaf3b");
            case "leaf4a" -> root.getChild("body").getChild("leaf4a");
            case "leaf4b" -> root.getChild("body").getChild("leaf4b");
            case "vine0" -> root.getChild("body").getChild("vine0");
            case "vine1" -> root.getChild("body").getChild("vine1");
            case "vine2" -> root.getChild("body").getChild("vine2");
            case "right_arm" -> root.getChild("right_arm");
            case "right_forearm" -> root.getChild("right_arm").getChild("right_forearm");
            case "right_moss" -> root.getChild("right_arm").getChild("right_forearm").getChild("right_moss");
            case "left_arm" -> root.getChild("left_arm");
            case "left_forearm" -> root.getChild("left_arm").getChild("left_forearm");
            case "held_rock" -> root.getChild("left_arm").getChild("left_forearm").getChild("held_rock");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
