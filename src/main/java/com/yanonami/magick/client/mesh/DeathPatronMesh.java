package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (death_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class DeathPatronMesh
{
    private DeathPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(96, 12).addBox(-2f, -1f, -2.5f, 4, 6, 5),
                PartPose.offsetAndRotation(-2.3f, 14f, 1f, 0f, 0f, 0f));
        PartDefinition shinR = legR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(104, 23).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, 4.5f, 1f, 0.5f, 0f, 0f));
        PartDefinition footR = shinR.addOrReplaceChild("foot_r", CubeListBuilder.create()
                .texOffs(46, 32).addBox(-1.5f, 0f, -4f, 3, 1, 5)
                .texOffs(92, 27).addBox(-1.2f, 0f, -5f, 1, 1, 1)
                .texOffs(92, 27).addBox(0.39999998f, 0f, -5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, -0.5f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(96, 12).addBox(-2f, -1f, -2.5f, 4, 6, 5),
                PartPose.offsetAndRotation(2.3f, 14f, 1f, 0f, 0f, 0f));
        PartDefinition shinL = legL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(104, 23).addBox(-1f, 0f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, 4.5f, 1f, 0.5f, 0f, 0f));
        PartDefinition footL = shinL.addOrReplaceChild("foot_l", CubeListBuilder.create()
                .texOffs(46, 32).addBox(-1.5f, 0f, -4f, 3, 1, 5)
                .texOffs(92, 27).addBox(-1.2f, 0f, -5f, 1, 1, 1)
                .texOffs(92, 27).addBox(0.39999998f, 0f, -5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, -0.5f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-3f, -9f, -2f, 6, 9, 4)
                .texOffs(68, 24).addBox(-3.5f, -2f, -2.5f, 7, 3, 5)
                .texOffs(104, 31).addBox(-3.5f, -4.5f, -2.5f, 7, 2, 5, new CubeDeformation(0.1f))
                .texOffs(20, 23).addBox(-4.5f, -10f, -3f, 9, 3, 6)
                .texOffs(122, 7).addBox(-1f, -8f, -2.6f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, 14f, 1f, 0.1f, 0f, 0f));
        PartDefinition tailR0 = body.addOrReplaceChild("tail_r0", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-1.5f, -1.5f, 0f, 3, 3, 4),
                PartPose.offsetAndRotation(-1f, -1f, 2f, 1f, -0.4f, 0f));
        PartDefinition tailR1 = tailR0.addOrReplaceChild("tail_r1", CubeListBuilder.create()
                .texOffs(50, 23).addBox(-2f, -2f, 0f, 4, 4, 5),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.7f, 0f, 0f));
        PartDefinition tailR2 = tailR1.addOrReplaceChild("tail_r2", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-1.5f, -1.5f, 0f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 0f, 5f, -0.6f, 0f, 0f));
        PartDefinition tailL0 = body.addOrReplaceChild("tail_l0", CubeListBuilder.create()
                .texOffs(0, 24).addBox(-1.5f, -1.5f, 0f, 3, 3, 4),
                PartPose.offsetAndRotation(1f, -1f, 2f, 1f, 0.4f, 0f));
        PartDefinition tailL1 = tailL0.addOrReplaceChild("tail_l1", CubeListBuilder.create()
                .texOffs(50, 23).addBox(-2f, -2f, 0f, 4, 4, 5),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.7f, 0f, 0f));
        PartDefinition tailL2 = tailL1.addOrReplaceChild("tail_l2", CubeListBuilder.create()
                .texOffs(0, 31).addBox(-1.5f, -1.5f, 0f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 0f, 5f, -0.6f, 0f, 0f));
        PartDefinition katana = body.addOrReplaceChild("katana", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-0.5f, -0.5f, 0f, 1, 1, 11)
                .texOffs(122, 26).addBox(-1f, -1f, -1f, 2, 2, 1)
                .texOffs(26, 38).addBox(-0.5f, -0.5f, -4f, 1, 1, 3),
                PartPose.offsetAndRotation(3.5f, -3.5f, -1f, -1.3f, -0.2f, 0f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(14, 32).addBox(-1.5f, -1f, -1.5f, 3, 4, 3)
                .texOffs(114, 12).addBox(-2f, 2f, -1.5f, 3, 6, 4),
                PartPose.offsetAndRotation(-4f, 6f, 0f, 0f, 0f, 0.1f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(74, 32).addBox(-1f, 0f, -1f, 2, 4, 2)
                .texOffs(0, 38).addBox(-1f, 4f, -1.5f, 2, 2, 3)
                .texOffs(122, 29).addBox(-1f, 5.6f, -2.2f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 3f, 0f, -0.5f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(14, 32).addBox(-1.5f, -1f, -1.5f, 3, 4, 3)
                .texOffs(56, 13).addBox(-2f, 2f, -1.5f, 3, 6, 4),
                PartPose.offsetAndRotation(4f, 6f, 0f, 0f, 0f, -0.1f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(74, 32).addBox(-1f, 0f, -1f, 2, 4, 2)
                .texOffs(0, 38).addBox(-1f, 4f, -1.5f, 2, 2, 3)
                .texOffs(122, 29).addBox(-1f, 5.6f, -2.2f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 3f, 0f, -1f, 0f, 0f));
        PartDefinition umbrella = forearmR.addOrReplaceChild("umbrella", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -13f, -0.5f, 1, 16, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0.1f, 0f, -0.3f));
        PartDefinition canopy = umbrella.addOrReplaceChild("canopy", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-6f, 0f, -6f, 12, 1, 12)
                .texOffs(20, 13).addBox(-4.5f, -1f, -4.5f, 9, 1, 9)
                .texOffs(26, 32).addBox(-2.5f, -2f, -2.5f, 5, 1, 5)
                .texOffs(58, 38).addBox(-1f, -3f, -1f, 2, 1, 2)
                .texOffs(92, 29).addBox(-6.5f, 0.5f, -6.5f, 1, 1, 1)
                .texOffs(10, 38).addBox(-6.5f, 0.5f, 5.5f, 1, 1, 1)
                .texOffs(66, 38).addBox(5.5f, 0.5f, -6.5f, 1, 1, 1)
                .texOffs(70, 38).addBox(5.5f, 0.5f, 5.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -13f, 0f, 0f, 0f, 0f));
        PartDefinition lily = forearmL.addOrReplaceChild("lily", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1)
                .texOffs(98, 35).addBox(-2.5f, -7f, -0.5f, 2, 1, 1)
                .texOffs(98, 35).addBox(0.5f, -7f, -0.5f, 2, 1, 1)
                .texOffs(14, 28).addBox(-0.5f, -7f, -2.5f, 1, 1, 2)
                .texOffs(14, 28).addBox(-0.5f, -7f, 0.5f, 1, 1, 2)
                .texOffs(74, 38).addBox(-3.5f, -8f, -0.5f, 1, 1, 1)
                .texOffs(74, 38).addBox(2.5f, -8f, -0.5f, 1, 1, 1)
                .texOffs(74, 38).addBox(-0.5f, -8f, -3.5f, 1, 1, 1)
                .texOffs(74, 38).addBox(-0.5f, -8f, 2.5f, 1, 1, 1)
                .texOffs(0, 17).addBox(-1.5f, -10f, -1.5f, 1, 3, 1)
                .texOffs(122, 22).addBox(0.5f, -10f, 0.5f, 1, 3, 1)
                .texOffs(14, 24).addBox(0.5f, -10.5f, -1.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 5f, -1.5f, 0f, 0f, 0f));
        PartDefinition blade = forearmL.addOrReplaceChild("blade", CubeListBuilder.create()
                .texOffs(34, 38).addBox(-0.5f, -0.5f, -1f, 1, 1, 3)
                .texOffs(98, 32).addBox(-1f, -1f, -1.5f, 2, 2, 1)
                .texOffs(72, 12).addBox(-0.5f, -0.5f, -13f, 1, 1, 11),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-3.5f, -6f, -3f, 7, 6, 6)
                .texOffs(62, 32).addBox(-1.5f, -3f, -6f, 3, 3, 3)
                .texOffs(82, 32).addBox(-4.5f, -3f, -2f, 1, 3, 3)
                .texOffs(90, 32).addBox(3.5f, -3f, -2f, 1, 3, 3),
                PartPose.offsetAndRotation(0f, 5f, -1f, 0f, 0f, 0f));
        PartDefinition earR = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(114, 22).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(-2.2f, -6f, 0.5f, -0.1f, 0f, -0.3f));
        PartDefinition earL = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(96, 23).addBox(-1.5f, -8f, -0.5f, 3, 8, 1),
                PartPose.offsetAndRotation(2.2f, -6f, 0.5f, -0.1f, 0f, 0.3f));
        PartDefinition hair = head.addOrReplaceChild("hair", CubeListBuilder.create()
                .texOffs(4, 13).addBox(-3f, 0f, -0.5f, 6, 9, 2)
                .texOffs(98, 37).addBox(-1f, 1f, 1.2f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, -5f, 3f, 0.2f, 0f, 0f));
        PartDefinition wisp0 = root.addOrReplaceChild("wisp0", CubeListBuilder.create()
                .texOffs(42, 38).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(0, 21).addBox(-0.5f, -3f, -0.5f, 1, 2, 1)
                .texOffs(78, 38).addBox(-0.5f, 1f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-7f, 6f, 2f, 0f, 0f, 0f));
        PartDefinition wisp1 = root.addOrReplaceChild("wisp1", CubeListBuilder.create()
                .texOffs(50, 38).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(92, 24).addBox(-0.5f, -3f, -0.5f, 1, 2, 1)
                .texOffs(82, 38).addBox(-0.5f, 1f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(7f, 6f, 2f, 0f, 0f, 0f));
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
            case "tail_r0" -> root.getChild("body").getChild("tail_r0");
            case "tail_r1" -> root.getChild("body").getChild("tail_r0").getChild("tail_r1");
            case "tail_r2" -> root.getChild("body").getChild("tail_r0").getChild("tail_r1").getChild("tail_r2");
            case "tail_l0" -> root.getChild("body").getChild("tail_l0");
            case "tail_l1" -> root.getChild("body").getChild("tail_l0").getChild("tail_l1");
            case "tail_l2" -> root.getChild("body").getChild("tail_l0").getChild("tail_l1").getChild("tail_l2");
            case "katana" -> root.getChild("body").getChild("katana");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "umbrella" -> root.getChild("arm_r").getChild("forearm_r").getChild("umbrella");
            case "canopy" -> root.getChild("arm_r").getChild("forearm_r").getChild("umbrella").getChild("canopy");
            case "lily" -> root.getChild("arm_l").getChild("forearm_l").getChild("lily");
            case "blade" -> root.getChild("arm_l").getChild("forearm_l").getChild("blade");
            case "head" -> root.getChild("head");
            case "ear_r" -> root.getChild("head").getChild("ear_r");
            case "ear_l" -> root.getChild("head").getChild("ear_l");
            case "hair" -> root.getChild("head").getChild("hair");
            case "wisp0" -> root.getChild("wisp0");
            case "wisp1" -> root.getChild("wisp1");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
