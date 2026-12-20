package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (lightning_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class LightningPatronMesh
{
    private LightningPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(32, 16).addBox(-2.5f, -1f, -3f, 5, 6, 6),
                PartPose.offsetAndRotation(-3f, 13.6f, 2f, 0f, 0f, 0f));
        PartDefinition shinR = legR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(116, 15).addBox(-1.5f, 0f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 4.5f, 1.5f, 0.7f, 0f, 0f));
        PartDefinition footR = shinR.addOrReplaceChild("foot_r", CubeListBuilder.create()
                .texOffs(104, 29).addBox(-2f, 0f, -6f, 4, 2, 7)
                .texOffs(64, 47).addBox(-1.8f, 1f, -7f, 1, 1, 1)
                .texOffs(64, 47).addBox(-0.39999998f, 1f, -7f, 1, 1, 1)
                .texOffs(64, 47).addBox(1f, 1f, -7f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.7f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(32, 16).addBox(-2.5f, -1f, -3f, 5, 6, 6),
                PartPose.offsetAndRotation(3f, 13.6f, 2f, 0f, 0f, 0f));
        PartDefinition shinL = legL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(116, 15).addBox(-1.5f, 0f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 4.5f, 1.5f, 0.7f, 0f, 0f));
        PartDefinition footL = shinL.addOrReplaceChild("foot_l", CubeListBuilder.create()
                .texOffs(104, 29).addBox(-2f, 0f, -6f, 4, 2, 7)
                .texOffs(64, 47).addBox(-1.8f, 1f, -7f, 1, 1, 1)
                .texOffs(64, 47).addBox(-0.39999998f, 1f, -7f, 1, 1, 1)
                .texOffs(64, 47).addBox(1f, 1f, -7f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, -0.7f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-4f, -10f, -3f, 8, 10, 6)
                .texOffs(104, 38).addBox(-3f, -9f, -3.5f, 6, 8, 1)
                .texOffs(4, 0).addBox(-4.5f, -10.5f, -3.5f, 9, 9, 7, new CubeDeformation(0.1f))
                .texOffs(40, 29).addBox(-4.5f, -1.5f, -3.5f, 9, 3, 7, new CubeDeformation(0.1f))
                .texOffs(40, 39).addBox(-4.5f, -3f, -3.5f, 9, 1, 7, new CubeDeformation(0.2f))
                .texOffs(72, 39).addBox(-5f, -11.5f, -3f, 10, 2, 6),
                PartPose.offsetAndRotation(0f, 13f, 2f, 0.3f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(116, 23).addBox(-1.5f, -1.5f, 0f, 3, 3, 3)
                .texOffs(68, 47).addBox(-0.5f, -0.5f, 2.6f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -1f, 3f, 0.4f, 0f, 0f));
        PartDefinition drums = body.addOrReplaceChild("drums", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -6f, 6f, 0f, 0f, 0f));
        PartDefinition drum0 = drums.addOrReplaceChild("drum0", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(-7.244444f, 1.9411428f, 0f, 0f, 0f, -1.8325957f));
        PartDefinition drum1 = drums.addOrReplaceChild("drum1", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(-7.0476947f, -2.565151f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition drum2 = drums.addOrReplaceChild("drum2", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(-4.301823f, -6.1436405f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition drum3 = drums.addOrReplaceChild("drum3", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(0f, -7.5f, 0f, 0f, 0f, 0f));
        PartDefinition drum4 = drums.addOrReplaceChild("drum4", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(4.301823f, -6.1436405f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition drum5 = drums.addOrReplaceChild("drum5", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(7.0476947f, -2.565151f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition drum6 = drums.addOrReplaceChild("drum6", CubeListBuilder.create()
                .texOffs(54, 24).addBox(-1.5f, -1.5f, -1f, 3, 3, 2),
                PartPose.offsetAndRotation(7.244444f, 1.9411428f, 0f, 0f, 0f, 1.8325957f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(72, 29).addBox(-2.5f, -1.5f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(-5.5f, 3.5f, -1.5f, 0f, 0f, 0.1f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(120, 8).addBox(-1f, 0f, -1f, 2, 5, 2)
                .texOffs(0, 47).addBox(-1.5f, 4.5f, -1.5f, 3, 2, 3)
                .texOffs(64, 47).addBox(-1.4f, 6.2f, -1.8f, 1, 1, 1)
                .texOffs(64, 47).addBox(-0.29999995f, 6.2f, -1.8f, 1, 1, 1)
                .texOffs(64, 47).addBox(0.8000001f, 6.2f, -1.8f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, -0.35f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(88, 29).addBox(-2.5f, -1.5f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(5.5f, 3.5f, -1.5f, 0f, 0f, -0.1f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(120, 8).addBox(-1f, 0f, -1f, 2, 5, 2)
                .texOffs(0, 47).addBox(-1.5f, 4.5f, -1.5f, 3, 2, 3)
                .texOffs(64, 47).addBox(-1.4f, 6.2f, -1.8f, 1, 1, 1)
                .texOffs(64, 47).addBox(-0.29999995f, 6.2f, -1.8f, 1, 1, 1)
                .texOffs(64, 47).addBox(0.8000001f, 6.2f, -1.8f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, -0.35f, 0f, 0f));
        PartDefinition staff = forearmR.addOrReplaceChild("staff", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -15f, -0.5f, 1, 22, 1)
                .texOffs(36, 47).addBox(-1f, -16f, -1f, 2, 1, 2)
                .texOffs(118, 38).addBox(-1f, -20f, -1f, 2, 4, 2, new CubeDeformation(0.3f))
                .texOffs(72, 47).addBox(-0.5f, -21f, -0.5f, 1, 1, 1)
                .texOffs(52, 47).addBox(-2f, -18f, -0.5f, 1, 2, 1)
                .texOffs(56, 47).addBox(1f, -18f, -0.5f, 1, 2, 1)
                .texOffs(0, 23).addBox(1f, -14f, -0.5f, 1, 4, 1)
                .texOffs(32, 46).addBox(-2f, -13f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 5.5f, 0f, 0.35f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(4, 16).addBox(-3.5f, -6f, -3.5f, 7, 6, 7)
                .texOffs(12, 47).addBox(-2f, -3f, -5.5f, 4, 3, 2)
                .texOffs(24, 40).addBox(-4.5f, -3f, -2.5f, 1, 3, 3)
                .texOffs(32, 40).addBox(3.5f, -3f, -2.5f, 1, 3, 3)
                .texOffs(60, 47).addBox(-0.5f, -8f, -3f, 1, 2, 1)
                .texOffs(76, 47).addBox(-0.5f, -9f, -2.6f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 2.5f, -4f, 0f, 0f, 0f));
        PartDefinition earR = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1.5f, -7f, -0.5f, 3, 7, 1),
                PartPose.offsetAndRotation(-2f, -6f, 0.5f, -0.15f, 0f, -0.2f));
        PartDefinition earR2 = earR.addOrReplaceChild("ear_r2", CubeListBuilder.create()
                .texOffs(118, 44).addBox(-1.5f, -5f, -0.5f, 3, 5, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.6f, 0f, 0f));
        PartDefinition earL = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(54, 16).addBox(-1.5f, -7f, -0.5f, 3, 7, 1),
                PartPose.offsetAndRotation(2f, -6f, 0.5f, -0.15f, 0f, 0.2f));
        PartDefinition earL2 = earL.addOrReplaceChild("ear_l2", CubeListBuilder.create()
                .texOffs(24, 46).addBox(-1.5f, -5f, -0.5f, 3, 5, 1),
                PartPose.offsetAndRotation(0f, -7f, 0f, -0.6f, 0f, 0f));
        PartDefinition hat = head.addOrReplaceChild("hat", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-7f, -1f, -7f, 14, 1, 14)
                .texOffs(0, 29).addBox(-5f, -2f, -5f, 10, 1, 10)
                .texOffs(0, 40).addBox(-3f, -3f, -3f, 6, 1, 6)
                .texOffs(44, 47).addBox(-1f, -4f, -1f, 2, 1, 2)
                .texOffs(64, 15).addBox(-6.5f, -1.5f, -6.5f, 13, 1, 13, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0.12f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "leg_r" -> root.getChild("leg_r");
            case "shin_r" -> root.getChild("leg_r").getChild("shin_r");
            case "foot_r" -> root.getChild("leg_r").getChild("shin_r").getChild("foot_r");
            case "leg_l" -> root.getChild("leg_l");
            case "shin_l" -> root.getChild("leg_l").getChild("shin_l");
            case "foot_l" -> root.getChild("leg_l").getChild("shin_l").getChild("foot_l");
            case "body" -> root.getChild("body");
            case "tail" -> root.getChild("body").getChild("tail");
            case "drums" -> root.getChild("body").getChild("drums");
            case "drum0" -> root.getChild("body").getChild("drums").getChild("drum0");
            case "drum1" -> root.getChild("body").getChild("drums").getChild("drum1");
            case "drum2" -> root.getChild("body").getChild("drums").getChild("drum2");
            case "drum3" -> root.getChild("body").getChild("drums").getChild("drum3");
            case "drum4" -> root.getChild("body").getChild("drums").getChild("drum4");
            case "drum5" -> root.getChild("body").getChild("drums").getChild("drum5");
            case "drum6" -> root.getChild("body").getChild("drums").getChild("drum6");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "staff" -> root.getChild("arm_r").getChild("forearm_r").getChild("staff");
            case "head" -> root.getChild("head");
            case "ear_r" -> root.getChild("head").getChild("ear_r");
            case "ear_r2" -> root.getChild("head").getChild("ear_r").getChild("ear_r2");
            case "ear_l" -> root.getChild("head").getChild("ear_l");
            case "ear_l2" -> root.getChild("head").getChild("ear_l").getChild("ear_l2");
            case "hat" -> root.getChild("head").getChild("hat");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
