package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_frostfur_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorFrostfurUpperMesh
{
    private ArmorFrostfurUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1f))
                .texOffs(0, 16).addBox(-4.5f, -9.6f, -4.5f, 9, 1, 9)
                .texOffs(110, 8).addBox(-0.5f, -13.5f, -4.5f, 1, 4, 1)
                .texOffs(114, 8).addBox(-2.5f, -12.5f, -4.5f, 1, 3, 1)
                .texOffs(114, 8).addBox(1.5f, -12.5f, -4.5f, 1, 3, 1)
                .texOffs(118, 8).addBox(-4.5f, -11.5f, -1.5f, 1, 2, 1)
                .texOffs(118, 8).addBox(3.5f, -11.5f, -1.5f, 1, 2, 1)
                .texOffs(114, 8).addBox(-4.5f, -12.5f, 2f, 1, 3, 1)
                .texOffs(114, 8).addBox(3.5f, -12.5f, 2f, 1, 3, 1)
                .texOffs(114, 8).addBox(-0.5f, -12.5f, 3.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1f))
                .texOffs(88, 15).addBox(-6f, -1.5f, -4f, 12, 4, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(36, 16).addBox(-4.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(110, 0).addBox(-5f, -0.8f, -3f, 3, 2, 6)
                .texOffs(114, 8).addBox(-4f, -6.4f, -1f, 1, 3, 1)
                .texOffs(118, 8).addBox(-2.5f, -5.6f, 1.2f, 1, 2, 1)
                .texOffs(118, 8).addBox(-3f, -5.6f, -2.6f, 1, 2, 1)
                .texOffs(18, 26).addBox(-3.5f, 6f, -2.5f, 5, 2, 5, new CubeDeformation(0.8f)),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1f))
                .texOffs(62, 16).addBox(-1.5f, -3.6f, -3.5f, 6, 3, 7)
                .texOffs(0, 26).addBox(2f, -0.8f, -3f, 3, 2, 6)
                .texOffs(114, 8).addBox(3f, -6.4f, -1f, 1, 3, 1)
                .texOffs(118, 8).addBox(1.5f, -5.6f, 1.2f, 1, 2, 1)
                .texOffs(118, 8).addBox(2f, -5.6f, -2.6f, 1, 2, 1)
                .texOffs(38, 26).addBox(-1.5f, 6f, -2.5f, 5, 2, 5, new CubeDeformation(0.8f)),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-5f, 0f, 0f, 10, 14, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 4f, 0f, 0f, 0f));
        PartDefinition cape2 = cape.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(58, 26).addBox(-5f, 0f, 0f, 10, 5, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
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
            default -> throw new IllegalArgumentException(name);
        };
    }
}
