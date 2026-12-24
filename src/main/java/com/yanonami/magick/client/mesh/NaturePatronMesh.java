package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (nature_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class NaturePatronMesh
{
    private NaturePatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(4, 0).addBox(-4f, -6f, -3f, 8, 8, 6)
                .texOffs(90, 13).addBox(-3.5f, 2f, -2.5f, 7, 4, 5)
                .texOffs(58, 13).addBox(-4.5f, -6.5f, -3.5f, 9, 3, 7)
                .texOffs(0, 20).addBox(-4.5f, -0.5f, -3.5f, 9, 1, 7)
                .texOffs(16, 14).addBox(2.5f, 0f, -4.5f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(32, 13).addBox(-2.5f, -2f, 0f, 5, 5, 8),
                PartPose.offsetAndRotation(0f, 1f, 3f, 0.6f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-4f, -6f, -3.5f, 8, 6, 7)
                .texOffs(106, 22).addBox(-1.5f, -2.5f, -5f, 3, 2, 2)
                .texOffs(122, 0).addBox(-4.5f, -8f, -1f, 2, 2, 1)
                .texOffs(122, 0).addBox(2.5f, -8f, -1f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 6f, 0f, 0f, 0f, 0f));
        PartDefinition leaf = head.addOrReplaceChild("leaf", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-6f, -1f, -6f, 12, 1, 12)
                .texOffs(122, 3).addBox(-0.5f, -3f, -0.5f, 1, 2, 1)
                .texOffs(24, 14).addBox(3f, -2f, -3f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, -6f, 0f, -0.15f, 0f, 0.1f));
        PartDefinition armR = root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -0.5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(-4.5f, 7.5f, 0f, 0f, 0f, 0.1f));
        PartDefinition forearmR = armR.addOrReplaceChild("forearm_r", CubeListBuilder.create()
                .texOffs(114, 15).addBox(-1.5f, 0f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, -0.4f, 0f, 0f));
        PartDefinition staff = forearmR.addOrReplaceChild("staff", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -11f, -0.5f, 1, 19, 1)
                .texOffs(90, 22).addBox(-2f, -14f, -2f, 4, 3, 4)
                .texOffs(24, 17).addBox(-1f, -15f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 3f, -0.5f, 0.4f, 0f, 0f));
        PartDefinition armL = root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -0.5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(4.5f, 7.5f, 0f, 0f, 0f, -0.1f));
        PartDefinition forearmL = armL.addOrReplaceChild("forearm_l", CubeListBuilder.create()
                .texOffs(114, 15).addBox(-1.5f, 0f, -1.5f, 3, 4, 3),
                PartPose.offsetAndRotation(0f, 4.5f, 0f, -0.4f, 0f, 0f));
        PartDefinition legR = root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(4, 14).addBox(-1.5f, 0f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(-2f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition shinR = legR.addOrReplaceChild("shin_r", CubeListBuilder.create()
                .texOffs(114, 8).addBox(-1.5f, 0f, -2f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 3f, 0f, 0f, 0f, 0f));
        PartDefinition legL = root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(4, 14).addBox(-1.5f, 0f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(2f, 18f, 0f, 0f, 0f, 0f));
        PartDefinition shinL = legL.addOrReplaceChild("shin_l", CubeListBuilder.create()
                .texOffs(114, 8).addBox(-1.5f, 0f, -2f, 3, 3, 4),
                PartPose.offsetAndRotation(0f, 3f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "tail" -> root.getChild("body").getChild("tail");
            case "head" -> root.getChild("head");
            case "leaf" -> root.getChild("head").getChild("leaf");
            case "arm_r" -> root.getChild("arm_r");
            case "forearm_r" -> root.getChild("arm_r").getChild("forearm_r");
            case "staff" -> root.getChild("arm_r").getChild("forearm_r").getChild("staff");
            case "arm_l" -> root.getChild("arm_l");
            case "forearm_l" -> root.getChild("arm_l").getChild("forearm_l");
            case "leg_r" -> root.getChild("leg_r");
            case "shin_r" -> root.getChild("leg_r").getChild("shin_r");
            case "leg_l" -> root.getChild("leg_l");
            case "shin_l" -> root.getChild("leg_l").getChild("shin_l");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
