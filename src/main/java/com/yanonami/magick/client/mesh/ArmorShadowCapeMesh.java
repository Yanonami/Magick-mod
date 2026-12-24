package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_shadow_cape): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorShadowCapeMesh
{
    private ArmorShadowCapeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-4.5f, -1.75f, -2.5f, 9, 3, 5)
                .texOffs(94, 0).addBox(-1f, 0.5f, -3.15f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, 0f, 0f, 10, 13, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 3.2f, 0f, 0f, 0f));
        PartDefinition cape2 = cape.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-5.5f, 0f, 0f, 11, 6, 1),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition flame0 = cape2.addOrReplaceChild("flame0", CubeListBuilder.create()
                .texOffs(82, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-4f, 5.5f, 0.5f, 3.1415927f, 0f, -0.27925268f));
        PartDefinition flame1 = cape2.addOrReplaceChild("flame1", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(-2f, 5.5f, 0.5f, 3.1415927f, 0f, -0.13962634f));
        PartDefinition flame2 = cape2.addOrReplaceChild("flame2", CubeListBuilder.create()
                .texOffs(86, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 5.5f, 0.5f, 3.1415927f, 0f, 0f));
        PartDefinition flame3 = cape2.addOrReplaceChild("flame3", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(2f, 5.5f, 0.5f, 3.1415927f, 0f, 0.13962634f));
        PartDefinition flame4 = cape2.addOrReplaceChild("flame4", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(4f, 5.5f, 0.5f, 3.1415927f, 0f, 0.27925268f));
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
            case "cape" -> root.getChild("body").getChild("cape");
            case "cape2" -> root.getChild("body").getChild("cape").getChild("cape2");
            case "flame0" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("flame0");
            case "flame1" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("flame1");
            case "flame2" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("flame2");
            case "flame3" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("flame3");
            case "flame4" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("flame4");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
