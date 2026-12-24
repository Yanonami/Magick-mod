package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_titan_gauntlets): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorTitanGauntletsMesh
{
    private ArmorTitanGauntletsMesh() {}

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
                .texOffs(0, 0).addBox(-3f, 3f, -2f, 4, 7, 4, new CubeDeformation(0.7f))
                .texOffs(16, 0).addBox(-3.5f, 7.75f, -2.5f, 5, 4, 5)
                .texOffs(70, 0).addBox(-3.05f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(70, 0).addBox(-1.95f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(70, 0).addBox(-0.84999996f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(70, 0).addBox(0.25000018f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(56, 0).addBox(-4f, 4f, -0.5f, 1, 3, 1)
                .texOffs(60, 0).addBox(-2f, 6f, -3.15f, 2, 2, 1)
                .texOffs(36, 0).addBox(-3.5f, -2.5f, -2.5f, 5, 2, 5)
                .texOffs(66, 0).addBox(-1.5f, -4.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, 3f, -2f, 4, 7, 4, new CubeDeformation(0.7f))
                .texOffs(16, 0).addBox(-1.5f, 7.75f, -2.5f, 5, 4, 5)
                .texOffs(70, 0).addBox(-1.05f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(70, 0).addBox(0.050000012f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(70, 0).addBox(1.1500001f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(70, 0).addBox(2.2500002f, 10.5f, -3.25f, 1, 1, 1)
                .texOffs(56, 0).addBox(-2f, 4f, -0.5f, 1, 3, 1)
                .texOffs(60, 0).addBox(0f, 6f, -3.15f, 2, 2, 1)
                .texOffs(36, 0).addBox(-1.5f, -2.5f, -2.5f, 5, 2, 5)
                .texOffs(66, 0).addBox(0.5f, -4.25f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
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
            default -> throw new IllegalArgumentException(name);
        };
    }
}
