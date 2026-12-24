package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (air_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class AirPatronMesh
{
    private AirPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2.5f, -6f, -2f, 5, 7, 4)
                .texOffs(108, 0).addBox(-2.5f, 1f, -2f, 5, 3, 4)
                .texOffs(86, 0).addBox(-3f, -6.5f, -2.5f, 6, 2, 5),
                PartPose.offsetAndRotation(0f, 13f, 0f, 0f, 0f, 0f));
        PartDefinition scarf = body.addOrReplaceChild("scarf", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-1.5f, 0f, 0f, 3, 1, 7),
                PartPose.offsetAndRotation(1f, -6f, 2f, 0.3f, 0.2f, 0f));
        PartDefinition scarfTip = scarf.addOrReplaceChild("scarf_tip", CubeListBuilder.create()
                .texOffs(86, 7).addBox(-1.5f, 0f, 0f, 3, 1, 6),
                PartPose.offsetAndRotation(0f, 0f, 7f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5f, -1.5f, 0f, 3, 3, 9),
                PartPose.offsetAndRotation(0f, 1f, 2f, 0.9f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-3f, -5f, -3f, 6, 5, 6)
                .texOffs(0, 12).addBox(-1f, -2f, -4.5f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 7f, 0f, 0f, 0f, 0f));
        PartDefinition earR = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(118, 7).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(-2f, -5f, 0f, -0.2f, 0f, -0.25f));
        PartDefinition earL = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(78, 8).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(2f, -5f, 0f, -0.2f, 0f, 0.25f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(44, 11).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(-3.2f, 7.5f, 0f, 0f, 0f, 0.1f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(52, 11).addBox(-1f, 0f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.5f, 0f, 0f));
        PartDefinition bladeR = forearmR.addOrReplaceChild("blade_r", CubeListBuilder.create()
                .texOffs(104, 7).addBox(-0.5f, -0.5f, -5f, 1, 1, 6)
                .texOffs(124, 7).addBox(-0.5f, -2f, -5.5f, 1, 2, 1)
                .texOffs(124, 10).addBox(-0.5f, -3f, -4.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 2.5f, 0f, 0f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(44, 11).addBox(-1f, 0f, -1f, 2, 4, 2),
                PartPose.offsetAndRotation(3.2f, 7.5f, 0f, 0f, 0f, -0.1f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(52, 11).addBox(-1f, 0f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 4f, 0f, -0.5f, 0f, 0f));
        PartDefinition bladeL = forearmL.addOrReplaceChild("blade_l", CubeListBuilder.create()
                .texOffs(104, 7).addBox(-0.5f, -0.5f, -5f, 1, 1, 6)
                .texOffs(124, 7).addBox(-0.5f, -2f, -5.5f, 1, 2, 1)
                .texOffs(124, 10).addBox(-0.5f, -3f, -4.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 2.5f, 0f, 0f, 0f, 0f));
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(66, 8).addBox(-1.5f, 0f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(-1.5f, 17f, 0.5f, 0f, 0f, 0f));
        PartDefinition shinR = legR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(24, 11).addBox(-1f, 0f, -1.5f, 2, 3, 3),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(66, 8).addBox(-1.5f, 0f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(1.5f, 17f, 0.5f, 0f, 0f, 0f));
        PartDefinition shinL = legL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(34, 11).addBox(-1f, 0f, -1.5f, 2, 3, 3),
                PartPose.offsetAndRotation(0f, 4f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "scarf" -> root.getChild("body").getChild("scarf");
            case "scarf_tip" -> root.getChild("body").getChild("scarf").getChild("scarf_tip");
            case "tail" -> root.getChild("body").getChild("tail");
            case "head" -> root.getChild("head");
            case "ear_r" -> root.getChild("head").getChild("ear_r");
            case "ear_l" -> root.getChild("head").getChild("ear_l");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "blade_r" -> root.getChild("arm_r").getChild("forearm_r").getChild("blade_r");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "blade_l" -> root.getChild("arm_l").getChild("forearm_l").getChild("blade_l");
            case "leg_r" -> root.getChild("leg_r");
            case "shin_r" -> root.getChild("leg_r").getChild("shin_r");
            case "leg_l" -> root.getChild("leg_l");
            case "shin_l" -> root.getChild("leg_l").getChild("shin_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
