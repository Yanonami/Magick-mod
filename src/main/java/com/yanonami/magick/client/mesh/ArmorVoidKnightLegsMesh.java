package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_void_knight_legs): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorVoidKnightLegsMesh
{
    private ArmorVoidKnightLegsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-5f, 10f, -3f, 10, 2, 6, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2f, 0f, -2f, 4, 7, 4, new CubeDeformation(0.55f))
                .texOffs(0, 11).addBox(-2.5f, 5.3f, -3.3f, 5, 3, 1)
                .texOffs(24, 11).addBox(-0.5f, 6f, -4.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-2f, 0f, -2f, 4, 7, 4, new CubeDeformation(0.55f))
                .texOffs(12, 11).addBox(-2.5f, 5.3f, -3.3f, 5, 3, 1)
                .texOffs(24, 11).addBox(-0.5f, 6f, -4.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition tassetFront = body.addOrReplaceChild("tasset_front", CubeListBuilder.create()
                .texOffs(32, 8).addBox(-3.5f, 0f, -0.5f, 7, 5, 1),
                PartPose.offsetAndRotation(0f, 12f, -3.3f, 0f, 0f, 0f));
        PartDefinition tassetBack = body.addOrReplaceChild("tasset_back", CubeListBuilder.create()
                .texOffs(48, 8).addBox(-3.5f, 0f, -0.5f, 7, 5, 1),
                PartPose.offsetAndRotation(0f, 12f, 3.3f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 64);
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
            case "tasset_front" -> root.getChild("body").getChild("tasset_front");
            case "tasset_back" -> root.getChild("body").getChild("tasset_back");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
