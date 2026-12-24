package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (kite_serpent): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class KiteSerpentMesh
{
    private KiteSerpentMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -3f, -5f, 6, 5, 7)
                .texOffs(0, 17).addBox(-2f, -2f, -5.75f, 4, 2, 1)
                .texOffs(106, 15).addBox(-1.625f, -1.875f, -6.375f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(102, 19).addBox(0.625f, -1.875f, -6.375f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(38, 16).addBox(-3.5f, -4f, -1f, 7, 1, 3)
                .texOffs(94, 18).addBox(-6f, -4f, -1f, 3, 1, 1)
                .texOffs(0, 20).addBox(-8f, -4.5f, -1.25f, 2, 1, 1)
                .texOffs(18, 12).addBox(-2.5f, -6f, 0f, 1, 3, 1)
                .texOffs(60, 11).addBox(-3f, -7.25f, -0.5f, 2, 2, 2)
                .texOffs(102, 10).addBox(-4f, -2f, 1.5f, 1, 3, 2)
                .texOffs(94, 18).addBox(3f, -4f, -1f, 3, 1, 1)
                .texOffs(6, 20).addBox(6f, -4.5f, -1.25f, 2, 1, 1)
                .texOffs(18, 12).addBox(1.5f, -6f, 0f, 1, 3, 1)
                .texOffs(60, 11).addBox(1f, -7.25f, -0.5f, 2, 2, 2)
                .texOffs(102, 10).addBox(3f, -2f, 1.5f, 1, 3, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-2.5f, 0f, -4f, 5, 1, 4)
                .texOffs(16, 19).addBox(-2f, -0.75f, -4f, 4, 1, 1)
                .texOffs(10, 17).addBox(-1f, 1f, -3f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 2f, -1f, 0f, 0f, 0f));
        PartDefinition seg0 = head.addOrReplaceChild("seg0", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-2.5f, -2.5f, 0f, 5, 5, 5)
                .texOffs(26, 11).addBox(-0.5f, -3.25f, 0f, 1, 1, 5)
                .texOffs(26, 17).addBox(-0.5f, -4f, 1.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 2f, 0f, 0f, 0f));
        PartDefinition seg1 = seg0.addOrReplaceChild("seg1", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-2.5f, -2.5f, 0f, 5, 5, 5)
                .texOffs(26, 11).addBox(-0.5f, -3.25f, 0f, 1, 1, 5)
                .texOffs(32, 17).addBox(-0.5f, -4f, 1.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition wingR = seg1.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(38, 11).addBox(-7f, -0.5f, 0f, 7, 1, 4)
                .texOffs(58, 16).addBox(-10f, -0.5f, 0.5f, 3, 1, 3)
                .texOffs(106, 18).addBox(-10f, -1f, 1.5f, 10, 1, 1)
                .texOffs(22, 12).addBox(-11f, 0f, 1.25f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.5f, -1f, 1f, 0f, 0f, 0f));
        PartDefinition wingL = seg1.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(38, 11).addBox(0f, -0.5f, 0f, 7, 1, 4)
                .texOffs(58, 16).addBox(7f, -0.5f, 0.5f, 3, 1, 3)
                .texOffs(106, 18).addBox(0f, -1f, 1.5f, 10, 1, 1)
                .texOffs(102, 15).addBox(10f, 0f, 1.25f, 1, 3, 1),
                PartPose.offsetAndRotation(2.5f, -1f, 1f, 0f, 0f, 0f));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-2f, -2f, 0f, 4, 4, 5)
                .texOffs(26, 11).addBox(-0.5f, -2.75f, 0f, 1, 1, 5)
                .texOffs(70, 18).addBox(-0.5f, -3.5f, 1.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create()
                .texOffs(110, 9).addBox(-2f, -2f, 0f, 4, 4, 5)
                .texOffs(26, 11).addBox(-0.5f, -2.75f, 0f, 1, 1, 5)
                .texOffs(76, 18).addBox(-0.5f, -3.5f, 1.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create()
                .texOffs(70, 10).addBox(-1.5f, -1.5f, 0f, 3, 3, 5)
                .texOffs(26, 11).addBox(-0.5f, -2.25f, 0f, 1, 1, 5)
                .texOffs(82, 18).addBox(-0.5f, -3f, 1.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create()
                .texOffs(86, 10).addBox(-1.5f, -1.5f, 0f, 3, 3, 5)
                .texOffs(26, 11).addBox(-0.5f, -2.25f, 0f, 1, 1, 5)
                .texOffs(88, 18).addBox(-0.5f, -3f, 1.5f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition ribbon0 = seg5.addOrReplaceChild("ribbon0", CubeListBuilder.create()
                .texOffs(26, 0).addBox(-0.5f, -0.5f, 0f, 1, 1, 10)
                .texOffs(18, 16).addBox(-1f, -0.5f, 9f, 2, 1, 2),
                PartPose.offsetAndRotation(-0.8f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition ribbon1 = seg5.addOrReplaceChild("ribbon1", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-0.5f, -0.5f, 0f, 1, 1, 10)
                .texOffs(18, 16).addBox(-1f, -0.5f, 9f, 2, 1, 2),
                PartPose.offsetAndRotation(0.8f, 0f, 5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "jaw" -> root.getChild("head").getChild("jaw");
            case "seg0" -> root.getChild("head").getChild("seg0");
            case "seg1" -> root.getChild("head").getChild("seg0").getChild("seg1");
            case "wing_r" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("wing_r");
            case "wing_l" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("wing_l");
            case "seg2" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("seg2");
            case "seg3" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3");
            case "seg4" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4");
            case "seg5" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4").getChild("seg5");
            case "ribbon0" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4").getChild("seg5").getChild("ribbon0");
            case "ribbon1" -> root.getChild("head").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4").getChild("seg5").getChild("ribbon1");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
