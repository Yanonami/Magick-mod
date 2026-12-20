package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_rockbone_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorRockboneUpperMesh
{
    private ArmorRockboneUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1f))
                .texOffs(92, 20).addBox(-4.5f, -6.6f, -5.4f, 9, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1f))
                .texOffs(116, 0).addBox(-0.5f, 0.5f, -3.9f, 1, 9, 1)
                .texOffs(92, 22).addBox(-4f, 1.5f, -3.7f, 8, 1, 1)
                .texOffs(92, 22).addBox(-4f, 3.5f, -3.7f, 8, 1, 1)
                .texOffs(92, 22).addBox(-4f, 5.5f, -3.7f, 8, 1, 1)
                .texOffs(112, 20).addBox(-3f, 7.5f, -3.7f, 6, 1, 1)
                .texOffs(120, 8).addBox(-1f, 4.5f, -4.4f, 2, 1, 1)
                .texOffs(120, 5).addBox(-1f, 0.5f, 3f, 2, 2, 1)
                .texOffs(120, 5).addBox(-1f, 3.5f, 3f, 2, 2, 1)
                .texOffs(120, 5).addBox(-1f, 6.5f, 3f, 2, 2, 1)
                .texOffs(120, 5).addBox(-1f, 9.5f, 3f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(0, 16).addBox(-4.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(88, 0).addBox(-4.8f, 5.5f, -3.3f, 7, 3, 7),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(26, 16).addBox(-1.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(88, 10).addBox(-2.1999998f, 5.5f, -3.3f, 7, 3, 7),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(116, 10).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-4.6f, -7f, 0f, 0f, 0f, -0.9f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -2.5f, 0f, 0.9f, 0f, -0.5f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 1.1f, 0f, 0f));
        PartDefinition hornR4 = hornR3.addOrReplaceChild("horn_r4", CubeListBuilder.create()
                .texOffs(72, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.6f, 0f, 1.1f, 0f, 0.2f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(116, 10).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(4.6f, -7f, 0f, 0f, -0f, 0.9f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-0f, -2.5f, 0f, 0.9f, -0f, 0.5f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-0f, -2.6f, 0f, 1.1f, -0f, -0f));
        PartDefinition hornL4 = hornL3.addOrReplaceChild("horn_l4", CubeListBuilder.create()
                .texOffs(72, 16).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-0f, -2.6f, 0f, 1.1f, -0f, -0.2f));
        PartDefinition skullR = rightArm.addOrReplaceChild("skull_r", CubeListBuilder.create()
                .texOffs(52, 16).addBox(-2.5f, -3f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(-3f, -4.6f, -0.5f, 0f, 0.5f, 0f));
        PartDefinition skullL = leftArm.addOrReplaceChild("skull_l", CubeListBuilder.create()
                .texOffs(72, 20).addBox(-2.5f, -3f, -2.5f, 5, 4, 5),
                PartPose.offsetAndRotation(3f, -4.6f, -0.5f, 0f, -0.5f, -0f));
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
            case "horn_r" -> root.getChild("head").getChild("horn_r");
            case "horn_r2" -> root.getChild("head").getChild("horn_r").getChild("horn_r2");
            case "horn_r3" -> root.getChild("head").getChild("horn_r").getChild("horn_r2").getChild("horn_r3");
            case "horn_r4" -> root.getChild("head").getChild("horn_r").getChild("horn_r2").getChild("horn_r3").getChild("horn_r4");
            case "horn_l" -> root.getChild("head").getChild("horn_l");
            case "horn_l2" -> root.getChild("head").getChild("horn_l").getChild("horn_l2");
            case "horn_l3" -> root.getChild("head").getChild("horn_l").getChild("horn_l2").getChild("horn_l3");
            case "horn_l4" -> root.getChild("head").getChild("horn_l").getChild("horn_l2").getChild("horn_l3").getChild("horn_l4");
            case "skull_r" -> root.getChild("right_arm").getChild("skull_r");
            case "skull_l" -> root.getChild("left_arm").getChild("skull_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
