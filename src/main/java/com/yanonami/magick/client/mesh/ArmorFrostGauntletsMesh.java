package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_frost_gauntlets): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorFrostGauntletsMesh
{
    private ArmorFrostGauntletsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, 3.25f, -2f, 4, 7, 4)
                .texOffs(16, 0).addBox(-3f, 9.5f, -2f, 4, 2, 4, new CubeDeformation(0.5f))
                .texOffs(48, 0).addBox(-2.9f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(48, 0).addBox(-1.8f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(48, 0).addBox(-0.6999999f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(48, 0).addBox(0.40000018f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(36, 0).addBox(-2f, 6f, -3.05f, 2, 2, 1),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, 3.25f, -2f, 4, 7, 4)
                .texOffs(16, 0).addBox(-1f, 9.5f, -2f, 4, 2, 4, new CubeDeformation(0.5f))
                .texOffs(48, 0).addBox(-0.9f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(48, 0).addBox(0.20000002f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(48, 0).addBox(1.3000001f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(48, 0).addBox(2.4f, 11.25f, -2.9f, 1, 2, 1)
                .texOffs(42, 0).addBox(0f, 6f, -3.05f, 2, 2, 1),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = rightArm.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.4f, 4.5f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s1 = rightArm.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-3.4f, 6.5f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s2 = rightArm.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.4f, 8.5f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s3 = rightArm.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-1f, 4f, 2.4f, -1.0471976f, 0f, 0f));
        PartDefinition s4 = leftArm.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(3.4f, 4.5f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s5 = leftArm.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(3.4f, 6.5f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s6 = leftArm.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(3.4f, 8.5f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s7 = leftArm.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(1f, 4f, 2.4f, -1.0471976f, 0f, 0f));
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
            case "s0" -> root.getChild("right_arm").getChild("s0");
            case "s1" -> root.getChild("right_arm").getChild("s1");
            case "s2" -> root.getChild("right_arm").getChild("s2");
            case "s3" -> root.getChild("right_arm").getChild("s3");
            case "s4" -> root.getChild("left_arm").getChild("s4");
            case "s5" -> root.getChild("left_arm").getChild("s5");
            case "s6" -> root.getChild("left_arm").getChild("s6");
            case "s7" -> root.getChild("left_arm").getChild("s7");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
