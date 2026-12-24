package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_gale_cape): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorGaleCapeMesh
{
    private ArmorGaleCapeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-4.5f, -0.5f, -2.5f, 9, 2, 5, new CubeDeformation(0.25f))
                .texOffs(96, 0).addBox(-1f, -0.25f, -3.25f, 2, 2, 1),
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
                .texOffs(0, 0).addBox(-5f, 0f, 0f, 10, 10, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 3.2f, 0f, 0f, 0f));
        PartDefinition cape2 = cape.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-5f, 0f, 0f, 10, 6, 1),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition cape3 = cape2.addOrReplaceChild("cape3", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-5.25f, 0f, 0f, 2, 3, 1)
                .texOffs(84, 0).addBox(-3.55f, 0f, 0f, 2, 4, 1)
                .texOffs(90, 0).addBox(-1.8499999f, 0f, 0f, 2, 3, 1)
                .texOffs(84, 0).addBox(-0.14999962f, 0f, 0f, 2, 4, 1)
                .texOffs(90, 0).addBox(1.5500002f, 0f, 0f, 2, 3, 1)
                .texOffs(84, 0).addBox(3.25f, 0f, 0f, 2, 4, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition plume = body.addOrReplaceChild("plume", CubeListBuilder.create()
                .texOffs(22, 0).addBox(-1f, 0f, -0.25f, 2, 7, 1),
                PartPose.offsetAndRotation(2f, 1f, 2.6f, 0.5235988f, 0.34906584f, 0f));
        PartDefinition plume2 = body.addOrReplaceChild("plume2", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-1f, 0f, -0.25f, 2, 5, 1),
                PartPose.offsetAndRotation(0.5f, 1f, 2.7f, 0.6981317f, 0.08726646f, 0f));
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
            case "cape3" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("cape3");
            case "plume" -> root.getChild("body").getChild("plume");
            case "plume2" -> root.getChild("body").getChild("plume2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
