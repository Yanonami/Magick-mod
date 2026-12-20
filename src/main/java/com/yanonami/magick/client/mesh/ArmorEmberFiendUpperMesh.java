package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_ember_fiend_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorEmberFiendUpperMesh
{
    private ArmorEmberFiendUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1f))
                .texOffs(40, 16).addBox(-4.5f, -6.4f, -5.4f, 9, 1, 1)
                .texOffs(122, 12).addBox(-0.5f, -10.6f, -2.5f, 1, 2, 1)
                .texOffs(122, 12).addBox(-0.5f, -10.200001f, -0.099999905f, 1, 2, 1)
                .texOffs(122, 12).addBox(-0.5f, -9.8f, 2.3000002f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1f))
                .texOffs(32, 16).addBox(-1f, 1.5f, 3f, 2, 2, 2)
                .texOffs(122, 0).addBox(-0.5f, 4.7f, 3f, 1, 2, 2)
                .texOffs(122, 0).addBox(-0.5f, 7.9f, 3f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(88, 0).addBox(-4.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(0, 16).addBox(-5f, -1f, -3f, 2, 3, 6)
                .texOffs(60, 16).addBox(-6f, 4.5f, -0.5f, 2, 1, 1)
                .texOffs(60, 16).addBox(-6f, 7f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(88, 10).addBox(-1.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(16, 16).addBox(3f, -1f, -3f, 2, 3, 6)
                .texOffs(60, 16).addBox(4f, 4.5f, -0.5f, 2, 1, 1)
                .texOffs(60, 16).addBox(4f, 7f, -0.5f, 2, 1, 1),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition hornR = head.addOrReplaceChild("horn_r", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-4.4f, -6.5f, -1.5f, -0.45f, 0f, -0.55f));
        PartDefinition hornR2 = hornR.addOrReplaceChild("horn_r2", CubeListBuilder.create()
                .texOffs(114, 12).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, -0.55f, 0f, 0.25f));
        PartDefinition hornR3 = hornR2.addOrReplaceChild("horn_r3", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, -0.6f, 0f, 0.25f));
        PartDefinition hornL = head.addOrReplaceChild("horn_l", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(4.4f, -6.5f, -1.5f, -0.45f, -0f, 0.55f));
        PartDefinition hornL2 = hornL.addOrReplaceChild("horn_l2", CubeListBuilder.create()
                .texOffs(114, 12).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(-0f, -3.6f, 0f, -0.55f, -0f, -0.25f));
        PartDefinition hornL3 = hornL2.addOrReplaceChild("horn_l3", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0f, -2.8f, 0f, -0.6f, -0f, -0.25f));
        PartDefinition flame0 = rightArm.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(114, 6).addBox(-1f, -4f, -1f, 2, 4, 2)
                .texOffs(122, 15).addBox(-0.5f, -6f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-2f, -3.6f, 0f, 0f, 0f, -0.2f));
        PartDefinition flame1 = rightArm.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-3.5f, -3.6f, -2.2f, -0.2f, 0f, -0.35f));
        PartDefinition flame2 = rightArm.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-3.5f, -3.6f, 2.2f, 0.2f, 0f, -0.35f));
        PartDefinition flame3 = leftArm.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(114, 6).addBox(-1f, -4f, -1f, 2, 4, 2)
                .texOffs(122, 15).addBox(-0.5f, -6f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(2f, -3.6f, 0f, 0f, -0f, 0.2f));
        PartDefinition flame4 = leftArm.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(3.5f, -3.6f, -2.2f, -0.2f, -0f, 0.35f));
        PartDefinition flame5 = leftArm.addOrReplaceChild("flame5", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(3.5f, -3.6f, 2.2f, 0.2f, -0f, 0.35f));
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
            case "horn_l" -> root.getChild("head").getChild("horn_l");
            case "horn_l2" -> root.getChild("head").getChild("horn_l").getChild("horn_l2");
            case "horn_l3" -> root.getChild("head").getChild("horn_l").getChild("horn_l2").getChild("horn_l3");
            case "flame0" -> root.getChild("right_arm").getChild("flame0");
            case "flame1" -> root.getChild("right_arm").getChild("flame1");
            case "flame2" -> root.getChild("right_arm").getChild("flame2");
            case "flame3" -> root.getChild("left_arm").getChild("flame3");
            case "flame4" -> root.getChild("left_arm").getChild("flame4");
            case "flame5" -> root.getChild("left_arm").getChild("flame5");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
