package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_velmorath_mask): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorVelmorathMaskMesh
{
    private ArmorVelmorathMaskMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(0.6f))
                .texOffs(32, 0).addBox(-5f, -10f, -5f, 10, 3, 10, new CubeDeformation(0.1f)),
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
        PartDefinition horn00 = head.addOrReplaceChild("horn0_0", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(-3f, -9.5f, 0f, 0f, 0f, -0.87266463f));
        PartDefinition horn01 = horn00.addOrReplaceChild("horn0_1", CubeListBuilder.create()
                .texOffs(72, 8).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition horn02 = horn01.addOrReplaceChild("horn0_2", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition bell0 = horn02.addOrReplaceChild("bell0", CubeListBuilder.create()
                .texOffs(108, 8).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 0f));
        PartDefinition horn10 = head.addOrReplaceChild("horn1_0", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(3f, -9.5f, 0f, 0f, 0f, 0.87266463f));
        PartDefinition horn11 = horn10.addOrReplaceChild("horn1_1", CubeListBuilder.create()
                .texOffs(84, 8).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition horn12 = horn11.addOrReplaceChild("horn1_2", CubeListBuilder.create()
                .texOffs(120, 6).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition bell1 = horn12.addOrReplaceChild("bell1", CubeListBuilder.create()
                .texOffs(108, 8).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 0f));
        PartDefinition horn20 = head.addOrReplaceChild("horn2_0", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-2f, -4f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(0f, -9.5f, 3f, -0.87266463f, 0f, 0f));
        PartDefinition horn21 = horn20.addOrReplaceChild("horn2_1", CubeListBuilder.create()
                .texOffs(96, 8).addBox(-1.5f, -4f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, -0.5235988f, 0f, 0f));
        PartDefinition horn22 = horn21.addOrReplaceChild("horn2_2", CubeListBuilder.create()
                .texOffs(120, 12).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, -0.61086524f, 0f, 0f));
        PartDefinition bell2 = horn22.addOrReplaceChild("bell2", CubeListBuilder.create()
                .texOffs(108, 8).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 0f));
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
            case "horn0_0" -> root.getChild("head").getChild("horn0_0");
            case "horn0_1" -> root.getChild("head").getChild("horn0_0").getChild("horn0_1");
            case "horn0_2" -> root.getChild("head").getChild("horn0_0").getChild("horn0_1").getChild("horn0_2");
            case "bell0" -> root.getChild("head").getChild("horn0_0").getChild("horn0_1").getChild("horn0_2").getChild("bell0");
            case "horn1_0" -> root.getChild("head").getChild("horn1_0");
            case "horn1_1" -> root.getChild("head").getChild("horn1_0").getChild("horn1_1");
            case "horn1_2" -> root.getChild("head").getChild("horn1_0").getChild("horn1_1").getChild("horn1_2");
            case "bell1" -> root.getChild("head").getChild("horn1_0").getChild("horn1_1").getChild("horn1_2").getChild("bell1");
            case "horn2_0" -> root.getChild("head").getChild("horn2_0");
            case "horn2_1" -> root.getChild("head").getChild("horn2_0").getChild("horn2_1");
            case "horn2_2" -> root.getChild("head").getChild("horn2_0").getChild("horn2_1").getChild("horn2_2");
            case "bell2" -> root.getChild("head").getChild("horn2_0").getChild("horn2_1").getChild("horn2_2").getChild("bell2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
