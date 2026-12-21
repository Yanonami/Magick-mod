package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (lightning_demon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class LightningDemonMesh
{
    private LightningDemonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition hips = root.addOrReplaceChild("hips", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-10f, -7f, -8f, 20, 14, 18),
                PartPose.offsetAndRotation(0f, 17f, 8f, 0f, 0f, 0f));
        PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(194, 25).addBox(-2.5f, -2.5f, 0f, 5, 5, 10),
                PartPose.offsetAndRotation(0f, 2f, 10f, 1.2f, 0f, 0f));
        PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create()
                .texOffs(0, 37).addBox(-2f, -2f, 0f, 4, 4, 10)
                .texOffs(86, 50).addBox(-1f, -4f, 3f, 2, 2, 6),
                PartPose.offsetAndRotation(0f, 0f, 9f, -0.6f, 0f, 0f));
        PartDefinition rightHaunch = hips.addOrReplaceChild("right_haunch", CubeListBuilder.create()
                .texOffs(142, 0).addBox(-3.5f, -5f, -6f, 7, 11, 14),
                PartPose.offsetAndRotation(-9f, -1f, 2f, 0f, 0f, 0f));
        PartDefinition rightHindPaw = rightHaunch.addOrReplaceChild("right_hind_paw", CubeListBuilder.create()
                .texOffs(194, 40).addBox(-3.5f, -1f, -7f, 7, 2, 9),
                PartPose.offsetAndRotation(0f, 6f, -6f, 0f, 0f, 0f));
        PartDefinition leftHaunch = hips.addOrReplaceChild("left_haunch", CubeListBuilder.create()
                .texOffs(184, 0).addBox(-3.5f, -5f, -6f, 7, 11, 14),
                PartPose.offsetAndRotation(9f, -1f, 2f, 0f, 0f, 0f));
        PartDefinition leftHindPaw = leftHaunch.addOrReplaceChild("left_hind_paw", CubeListBuilder.create()
                .texOffs(126, 45).addBox(-3.5f, -1f, -7f, 7, 2, 9),
                PartPose.offsetAndRotation(0f, 6f, -6f, 0f, 0f, 0f));
        PartDefinition chest = hips.addOrReplaceChild("chest", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-9f, -22f, -8f, 18, 22, 15)
                .texOffs(118, 50).addBox(-7f, -24f, -2f, 2, 4, 2)
                .texOffs(110, 50).addBox(-4.8f, -25f, 1f, 2, 5, 2)
                .texOffs(102, 50).addBox(-2.6f, -26f, -2f, 2, 6, 2)
                .texOffs(58, 37).addBox(-0.39999962f, -27f, 1f, 2, 7, 2)
                .texOffs(102, 50).addBox(1.8000002f, -26f, -2f, 2, 6, 2)
                .texOffs(110, 50).addBox(4f, -25f, 1f, 2, 5, 2)
                .texOffs(118, 50).addBox(6.200001f, -24f, -2f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -5f, -4f, 0.12f, 0f, 0f));
        PartDefinition rightFrontLeg = chest.addOrReplaceChild("right_front_leg", CubeListBuilder.create()
                .texOffs(226, 0).addBox(-3f, -2f, -3f, 6, 17, 6),
                PartPose.offsetAndRotation(-6f, -6f, -4f, -0.12f, 0f, 0f));
        PartDefinition rightFrontPaw = rightFrontLeg.addOrReplaceChild("right_front_paw", CubeListBuilder.create()
                .texOffs(158, 45).addBox(-3.5f, 0f, -6f, 7, 3, 8)
                .texOffs(250, 0).addBox(-2.5f, 1f, -7.5f, 1, 2, 2)
                .texOffs(250, 0).addBox(-0.5f, 1f, -7.5f, 1, 2, 2)
                .texOffs(250, 0).addBox(1.5f, 1f, -7.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 15f, 0f, 0f, 0f, 0f));
        PartDefinition leftFrontLeg = chest.addOrReplaceChild("left_front_leg", CubeListBuilder.create()
                .texOffs(226, 23).addBox(-3f, -2f, -3f, 6, 17, 6),
                PartPose.offsetAndRotation(6f, -6f, -4f, -0.12f, 0f, 0f));
        PartDefinition leftFrontPaw = leftFrontLeg.addOrReplaceChild("left_front_paw", CubeListBuilder.create()
                .texOffs(226, 46).addBox(-3.5f, 0f, -6f, 7, 3, 8)
                .texOffs(250, 0).addBox(-2.5f, 1f, -7.5f, 1, 2, 2)
                .texOffs(250, 0).addBox(-0.5f, 1f, -7.5f, 1, 2, 2)
                .texOffs(250, 0).addBox(1.5f, 1f, -7.5f, 1, 2, 2),
                PartPose.offsetAndRotation(0f, 15f, 0f, 0f, 0f, 0f));
        PartDefinition collar = chest.addOrReplaceChild("collar", CubeListBuilder.create()
                .texOffs(66, 32).addBox(-8f, -2f, -7f, 16, 4, 14),
                PartPose.offsetAndRotation(0f, -19f, -1f, 0f, 0f, 0f));
        PartDefinition chain = collar.addOrReplaceChild("chain", CubeListBuilder.create()
                .texOffs(186, 25).addBox(-1f, 0f, -1f, 2, 16, 2),
                PartPose.offsetAndRotation(0f, 2f, -7f, 0f, 0f, 0f));
        PartDefinition head = chest.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(142, 25).addBox(-6f, -9f, -8f, 12, 10, 10)
                .texOffs(28, 37).addBox(-3.5f, -5f, -16f, 7, 5, 8)
                .texOffs(56, 50).addBox(-3.5f, 0f, -16f, 7, 1, 8),
                PartPose.offsetAndRotation(0f, -21f, -4f, -0.12f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(28, 50).addBox(-3f, 0f, -8f, 6, 3, 8),
                PartPose.offsetAndRotation(0f, 0f, -8f, 0f, 0f, 0f));
        PartDefinition rightEar = head.addOrReplaceChild("right_ear", CubeListBuilder.create()
                .texOffs(126, 32).addBox(-1.5f, -7f, -1f, 3, 7, 2),
                PartPose.offsetAndRotation(-4.5f, -9f, -3f, -0.2f, 0f, -0.25f));
        PartDefinition leftEar = head.addOrReplaceChild("left_ear", CubeListBuilder.create()
                .texOffs(126, 32).addBox(-1.5f, -7f, -1f, 3, 7, 2),
                PartPose.offsetAndRotation(4.5f, -9f, -3f, -0.2f, 0f, 0.25f));
        return LayerDefinition.create(mesh, 256, 256);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "hips" -> root.getChild("hips");
            case "tail" -> root.getChild("hips").getChild("tail");
            case "tail2" -> root.getChild("hips").getChild("tail").getChild("tail2");
            case "right_haunch" -> root.getChild("hips").getChild("right_haunch");
            case "right_hind_paw" -> root.getChild("hips").getChild("right_haunch").getChild("right_hind_paw");
            case "left_haunch" -> root.getChild("hips").getChild("left_haunch");
            case "left_hind_paw" -> root.getChild("hips").getChild("left_haunch").getChild("left_hind_paw");
            case "chest" -> root.getChild("hips").getChild("chest");
            case "right_front_leg" -> root.getChild("hips").getChild("chest").getChild("right_front_leg");
            case "right_front_paw" -> root.getChild("hips").getChild("chest").getChild("right_front_leg").getChild("right_front_paw");
            case "left_front_leg" -> root.getChild("hips").getChild("chest").getChild("left_front_leg");
            case "left_front_paw" -> root.getChild("hips").getChild("chest").getChild("left_front_leg").getChild("left_front_paw");
            case "collar" -> root.getChild("hips").getChild("chest").getChild("collar");
            case "chain" -> root.getChild("hips").getChild("chest").getChild("collar").getChild("chain");
            case "head" -> root.getChild("hips").getChild("chest").getChild("head");
            case "jaw" -> root.getChild("hips").getChild("chest").getChild("head").getChild("jaw");
            case "right_ear" -> root.getChild("hips").getChild("chest").getChild("head").getChild("right_ear");
            case "left_ear" -> root.getChild("hips").getChild("chest").getChild("head").getChild("left_ear");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
