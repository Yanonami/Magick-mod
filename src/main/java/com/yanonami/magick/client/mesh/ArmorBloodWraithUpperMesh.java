package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_blood_wraith_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorBloodWraithUpperMesh
{
    private ArmorBloodWraithUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(84, 16).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1.05f))
                .texOffs(38, 28).addBox(-5.5f, -0.6f, -3.3f, 11, 3, 7),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(108, 16).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(74, 32).addBox(-3.5f, 6.5f, -2.5f, 5, 4, 5, new CubeDeformation(0.75f))
                .texOffs(76, 41).addBox(-3f, 2f, -2f, 4, 1, 4, new CubeDeformation(1.2f)),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(0, 28).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(94, 32).addBox(-1.5f, 6.5f, -2.5f, 5, 4, 5, new CubeDeformation(0.75f))
                .texOffs(76, 41).addBox(-1f, 2f, -2f, 4, 1, 4, new CubeDeformation(1.2f)),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition hoodTip = head.addOrReplaceChild("hood_tip", CubeListBuilder.create()
                .texOffs(60, 41).addBox(-2f, -1f, 0f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, -9f, 2.5f, 0.7f, 0f, 0f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(16, 28).addBox(-5f, 0f, 0f, 10, 14, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 3.4f, 0f, 0f, 0f));
        PartDefinition cape2 = cape.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(38, 38).addBox(-5f, 0f, 0f, 10, 6, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition wingLeft = body.addOrReplaceChild("wing_left", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0f, -15f, 0f, 20, 27, 1),
                PartPose.offsetAndRotation(1.5f, 2f, 4.6f, 0f, -0.4f, -0.2f));
        PartDefinition wingRight = body.addOrReplaceChild("wing_right", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-20f, -15f, 0f, 20, 27, 1),
                PartPose.offsetAndRotation(-1.5f, 2f, 4.6f, 0f, 0.4f, 0.2f));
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
            case "hood_tip" -> root.getChild("head").getChild("hood_tip");
            case "cape" -> root.getChild("body").getChild("cape");
            case "cape2" -> root.getChild("body").getChild("cape").getChild("cape2");
            case "wing_left" -> root.getChild("body").getChild("wing_left");
            case "wing_right" -> root.getChild("body").getChild("wing_right");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
