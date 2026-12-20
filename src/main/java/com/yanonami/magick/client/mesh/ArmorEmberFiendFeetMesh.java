package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_ember_fiend_feet): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorEmberFiendFeetMesh
{
    private ArmorEmberFiendFeetMesh() {}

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
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2f, 6f, -2f, 4, 6, 4, new CubeDeformation(1f))
                .texOffs(36, 0).addBox(-2f, 10.5f, -4.4f, 4, 2, 1, new CubeDeformation(0.25f))
                .texOffs(56, 0).addBox(-0.5f, 11f, 3f, 1, 1, 2),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-2f, 6f, -2f, 4, 6, 4, new CubeDeformation(1f))
                .texOffs(46, 0).addBox(-2f, 10.5f, -4.4f, 4, 2, 1, new CubeDeformation(0.25f))
                .texOffs(56, 0).addBox(-0.5f, 11f, 3f, 1, 1, 2),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition flame0 = rightLeg.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.6f, 6.5f, 0f, 0f, 0f, -0.3f));
        PartDefinition flame1 = leftLeg.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.6f, 6.5f, 0f, 0f, -0f, 0.3f));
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
            case "flame0" -> root.getChild("right_leg").getChild("flame0");
            case "flame1" -> root.getChild("left_leg").getChild("flame1");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
