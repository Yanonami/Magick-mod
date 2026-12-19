package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (carnivorous_dryad): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class CarnivorousDryadMesh
{
    private CarnivorousDryadMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition skirt = root.addOrReplaceChild("skirt", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-3f, 0f, -3f, 6, 11, 6),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition flapFront = skirt.addOrReplaceChild("flap_front", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-3.5f, 0f, -1f, 7, 10, 1),
                PartPose.offsetAndRotation(0f, 0f, -3f, 0f, 0f, 0f));
        PartDefinition flapBack = skirt.addOrReplaceChild("flap_back", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-3.5f, 0f, 0f, 7, 10, 1),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0f, 0f, 0f));
        PartDefinition flapRight = skirt.addOrReplaceChild("flap_right", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, 0f, -3.5f, 1, 10, 7),
                PartPose.offsetAndRotation(-3f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition flapLeft = skirt.addOrReplaceChild("flap_left", CubeListBuilder.create()
                .texOffs(72, 0).addBox(0f, 0f, -3.5f, 1, 10, 7),
                PartPose.offsetAndRotation(3f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5f, -9f, -1.5f, 5, 9, 3)
                .texOffs(94, 22).addBox(-3.5f, -9.5f, -2f, 7, 2, 4),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(118, 11).addBox(-1f, -4f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 23).addBox(-3f, -4f, -1f, 6, 4, 2),
                PartPose.offsetAndRotation(0f, -4f, 1.5f, 0f, 0f, 0f));
        PartDefinition trapUpper = head.addOrReplaceChild("trap_upper", CubeListBuilder.create()
                .texOffs(88, 12).addBox(-3.5f, -2f, -8f, 7, 2, 8)
                .texOffs(16, 23).addBox(-3.5f, 0f, -8f, 7, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition trapLower = head.addOrReplaceChild("trap_lower", CubeListBuilder.create()
                .texOffs(48, 17).addBox(-3.5f, 0f, -8f, 7, 2, 8)
                .texOffs(16, 23).addBox(-3.5f, -1f, -8f, 7, 1, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, 0f, -1f, 2, 10, 2)
                .texOffs(78, 17).addBox(-2f, 3f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-3.5f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition rightBulb = rightArm.addOrReplaceChild("right_bulb", CubeListBuilder.create()
                .texOffs(78, 22).addBox(-2f, 0f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, 0f, -1f, 2, 10, 2)
                .texOffs(78, 17).addBox(1f, 3f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(3.5f, -8f, 0f, 0f, 0f, 0f));
        PartDefinition leftBulb = leftArm.addOrReplaceChild("left_bulb", CubeListBuilder.create()
                .texOffs(78, 22).addBox(-2f, 0f, -2f, 4, 4, 4),
                PartPose.offsetAndRotation(0f, 10f, 0f, 0f, 0f, 0f));
        PartDefinition bush = root.addOrReplaceChild("bush", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -11f, -6f, 12, 11, 12),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "skirt" -> root.getChild("skirt");
            case "flap_front" -> root.getChild("skirt").getChild("flap_front");
            case "flap_back" -> root.getChild("skirt").getChild("flap_back");
            case "flap_right" -> root.getChild("skirt").getChild("flap_right");
            case "flap_left" -> root.getChild("skirt").getChild("flap_left");
            case "body" -> root.getChild("body");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "trap_upper" -> root.getChild("body").getChild("neck").getChild("head").getChild("trap_upper");
            case "trap_lower" -> root.getChild("body").getChild("neck").getChild("head").getChild("trap_lower");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "right_bulb" -> root.getChild("body").getChild("right_arm").getChild("right_bulb");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            case "left_bulb" -> root.getChild("body").getChild("left_arm").getChild("left_bulb");
            case "bush" -> root.getChild("bush");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
