package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_raven_mantle_upper): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorRavenMantleUpperMesh
{
    private ArmorRavenMantleUpperMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 8, 8, new CubeDeformation(1.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(1.05f))
                .texOffs(72, 15).addBox(-6f, -1f, -4f, 12, 4, 8),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-3f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(96, 0).addBox(-4.8f, -3.4f, -3.6f, 6, 4, 7)
                .texOffs(26, 16).addBox(-5.2f, 0f, -3.2f, 3, 3, 6)
                .texOffs(112, 11).addBox(-3f, 5f, -2f, 4, 1, 4, new CubeDeformation(1.25f)),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1f, -2f, -2f, 4, 12, 4, new CubeDeformation(1.05f))
                .texOffs(0, 16).addBox(-1.1999998f, -3.4f, -3.6f, 6, 4, 7)
                .texOffs(44, 16).addBox(2.1999998f, 0f, -3.2f, 3, 3, 6)
                .texOffs(112, 11).addBox(-1f, 5f, -2f, 4, 1, 4, new CubeDeformation(1.25f)),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition beak = head.addOrReplaceChild("beak", CubeListBuilder.create()
                .texOffs(112, 16).addBox(-1.5f, -1f, -3f, 3, 2, 3)
                .texOffs(96, 11).addBox(-1f, -0.5f, -5f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, -3.5f, -5.2f, 0.25f, 0f, 0f));
        PartDefinition plume = head.addOrReplaceChild("plume", CubeListBuilder.create()
                .texOffs(50, 25).addBox(-1.5f, -0.5f, 0f, 3, 1, 6),
                PartPose.offsetAndRotation(0f, -8.6f, 2.5f, 0.5f, 0f, 0f));
        PartDefinition plume2 = head.addOrReplaceChild("plume2", CubeListBuilder.create()
                .texOffs(112, 21).addBox(-1f, -0.5f, 0f, 2, 1, 4),
                PartPose.offsetAndRotation(0f, -7.2f, 4f, 0.2f, 0f, 0f));
        PartDefinition cape = body.addOrReplaceChild("cape", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-5.5f, 0f, 0f, 11, 14, 1),
                PartPose.offsetAndRotation(0f, 0.5f, 4.2f, 0f, 0f, 0f));
        PartDefinition cape2 = cape.addOrReplaceChild("cape2", CubeListBuilder.create()
                .texOffs(26, 25).addBox(-5.5f, 0f, 0f, 11, 7, 1),
                PartPose.offsetAndRotation(0f, 14f, 0f, 0f, 0f, 0f));
        PartDefinition cape3 = cape2.addOrReplaceChild("cape3", CubeListBuilder.create()
                .texOffs(0, 27).addBox(-5f, 0f, 0f, 10, 4, 1),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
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
            case "beak" -> root.getChild("head").getChild("beak");
            case "plume" -> root.getChild("head").getChild("plume");
            case "plume2" -> root.getChild("head").getChild("plume2");
            case "cape" -> root.getChild("body").getChild("cape");
            case "cape2" -> root.getChild("body").getChild("cape").getChild("cape2");
            case "cape3" -> root.getChild("body").getChild("cape").getChild("cape2").getChild("cape3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
