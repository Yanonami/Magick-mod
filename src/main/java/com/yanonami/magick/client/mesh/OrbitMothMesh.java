package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (orbit_moth): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class OrbitMothMesh
{
    private OrbitMothMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2f, -2f, -3f, 4, 4, 5)
                .texOffs(98, 0).addBox(-2.5f, -2.75f, -3.5f, 5, 3, 3)
                .texOffs(84, 7).addBox(-1.5f, -2.75f, -1f, 3, 1, 3)
                .texOffs(26, 9).addBox(-2.75f, 1.5f, -2.25f, 1, 2, 1)
                .texOffs(30, 9).addBox(-2.75f, 1.5f, -0.75f, 1, 2, 1)
                .texOffs(34, 9).addBox(-2.75f, 1.5f, 0.75f, 1, 2, 1)
                .texOffs(38, 9).addBox(1.75f, 1.5f, -2.25f, 1, 2, 1)
                .texOffs(42, 9).addBox(1.75f, 1.5f, -0.75f, 1, 2, 1)
                .texOffs(46, 9).addBox(1.75f, 1.5f, 0.75f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition abdomen = body.addOrReplaceChild("abdomen", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1.5f, -1.5f, 0f, 3, 3, 6)
                .texOffs(10, 9).addBox(-1f, -1f, 5.75f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, 0f, 2f, 0.3f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1.5f, -1.5f, -3f, 3, 3, 3)
                .texOffs(122, 6).addBox(-1.875f, -1.375f, -3.375f, 1, 2, 2)
                .texOffs(122, 6).addBox(0.875f, -1.375f, -3.375f, 1, 2, 2)
                .texOffs(66, 9).addBox(-0.5f, 1f, -3.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -1f, -3f, 0f, 0f, 0f));
        PartDefinition antennaR = head.addOrReplaceChild("antenna_r", CubeListBuilder.create()
                .texOffs(98, 6).addBox(-0.5f, -5f, -0.5f, 1, 5, 1)
                .texOffs(50, 9).addBox(-1.5f, -4.75f, -0.375f, 3, 1, 1)
                .texOffs(58, 9).addBox(-1.5f, -3.65f, -0.375f, 3, 1, 1)
                .texOffs(50, 11).addBox(-1.5f, -2.55f, -0.375f, 3, 1, 1)
                .texOffs(58, 11).addBox(-1.5f, -1.4499998f, -0.375f, 3, 1, 1)
                .texOffs(122, 10).addBox(-0.5f, -5.75f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1f, -1.5f, -2f, -0.4f, 0f, -0.3f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-10f, -0.5f, -5f, 10, 1, 8)
                .texOffs(0, 9).addBox(-12f, -0.75f, -6f, 2, 1, 3),
                PartPose.offsetAndRotation(-2f, -1.5f, -1f, 0f, 0f, 0f));
        PartDefinition hwingR = body.addOrReplaceChild("hwing_r", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-7f, -0.5f, 0f, 7, 1, 6)
                .texOffs(72, 7).addBox(-4f, -0.5f, 6f, 2, 1, 4),
                PartPose.offsetAndRotation(-2f, -1f, 2f, 0f, 0f, 0f));
        PartDefinition antennaL = head.addOrReplaceChild("antenna_l", CubeListBuilder.create()
                .texOffs(102, 6).addBox(-0.5f, -5f, -0.5f, 1, 5, 1)
                .texOffs(84, 11).addBox(-1.5f, -4.75f, -0.375f, 3, 1, 1)
                .texOffs(106, 11).addBox(-1.5f, -3.65f, -0.375f, 3, 1, 1)
                .texOffs(114, 11).addBox(-1.5f, -2.55f, -0.375f, 3, 1, 1)
                .texOffs(26, 12).addBox(-1.5f, -1.4499998f, -0.375f, 3, 1, 1)
                .texOffs(66, 11).addBox(-0.5f, -5.75f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1f, -1.5f, -2f, -0.4f, 0f, 0.3f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0f, -0.5f, -5f, 10, 1, 8)
                .texOffs(0, 9).addBox(10f, -0.75f, -6f, 2, 1, 3),
                PartPose.offsetAndRotation(2f, -1.5f, -1f, 0f, 0f, 0f));
        PartDefinition hwingL = body.addOrReplaceChild("hwing_l", CubeListBuilder.create()
                .texOffs(72, 0).addBox(0f, -0.5f, 0f, 7, 1, 6)
                .texOffs(72, 7).addBox(2f, -0.5f, 6f, 2, 1, 4),
                PartPose.offsetAndRotation(2f, -1f, 2f, 0f, 0f, 0f));
        PartDefinition stone0 = root.addOrReplaceChild("stone0", CubeListBuilder.create()
                .texOffs(18, 9).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(92, 11).addBox(-0.5f, -1.75f, -0.5f, 1, 1, 1)
                .texOffs(106, 6).addBox(-2f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition stone1 = root.addOrReplaceChild("stone1", CubeListBuilder.create()
                .texOffs(18, 9).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(34, 12).addBox(-0.5f, -1.75f, -0.5f, 1, 1, 1)
                .texOffs(106, 6).addBox(-2f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition stone2 = root.addOrReplaceChild("stone2", CubeListBuilder.create()
                .texOffs(18, 9).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(38, 12).addBox(-0.5f, -1.75f, -0.5f, 1, 1, 1)
                .texOffs(106, 6).addBox(-2f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition stone3 = root.addOrReplaceChild("stone3", CubeListBuilder.create()
                .texOffs(18, 9).addBox(-1f, -1f, -1f, 2, 2, 2)
                .texOffs(42, 12).addBox(-0.5f, -1.75f, -0.5f, 1, 1, 1)
                .texOffs(106, 6).addBox(-2f, -0.5f, -2f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "abdomen" -> root.getChild("body").getChild("abdomen");
            case "head" -> root.getChild("body").getChild("head");
            case "antenna_r" -> root.getChild("body").getChild("head").getChild("antenna_r");
            case "wing_r" -> root.getChild("body").getChild("wing_r");
            case "hwing_r" -> root.getChild("body").getChild("hwing_r");
            case "antenna_l" -> root.getChild("body").getChild("head").getChild("antenna_l");
            case "wing_l" -> root.getChild("body").getChild("wing_l");
            case "hwing_l" -> root.getChild("body").getChild("hwing_l");
            case "stone0" -> root.getChild("stone0");
            case "stone1" -> root.getChild("stone1");
            case "stone2" -> root.getChild("stone2");
            case "stone3" -> root.getChild("stone3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
