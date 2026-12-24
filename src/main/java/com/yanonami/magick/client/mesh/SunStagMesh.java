package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (sun_stag): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class SunStagMesh
{
    private SunStagMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5f, -4f, -8f, 7, 7, 15)
                .texOffs(44, 10).addBox(-4f, -4.5f, -7f, 8, 4, 5)
                .texOffs(104, 9).addBox(-3f, -3f, -9f, 6, 6, 2)
                .texOffs(44, 0).addBox(-4f, -4.25f, -3f, 8, 4, 6)
                .texOffs(70, 10).addBox(-4.5f, -0.5f, -3f, 1, 1, 6)
                .texOffs(84, 10).addBox(3.5f, -0.5f, -3f, 1, 1, 6)
                .texOffs(120, 11).addBox(-1f, -5f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(120, 6).addBox(-1f, 0f, 0f, 2, 3, 2)
                .texOffs(120, 14).addBox(-1.5f, 0.5f, 0.5f, 3, 2, 1),
                PartPose.offsetAndRotation(0f, -3f, 7f, 0.5f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1.5f, -6f, -1.5f, 3, 7, 3)
                .texOffs(70, 17).addBox(-2f, -2f, -2f, 4, 3, 2)
                .texOffs(82, 17).addBox(-2f, -1f, -1.5f, 4, 1, 3)
                .texOffs(116, 7).addBox(-0.5f, 0f, -2.25f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -2f, -7f, -0.6f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-2f, -3f, -5f, 4, 4, 6)
                .texOffs(108, 17).addBox(-1.5f, -1.5f, -6.5f, 3, 2, 2)
                .texOffs(98, 10).addBox(-0.5f, -3.5f, -4.5f, 1, 1, 2)
                .texOffs(118, 17).addBox(-4f, -3f, -1f, 2, 1, 1)
                .texOffs(44, 19).addBox(2f, -3f, -1f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0.6f, 0f, 0f));
        PartDefinition antlerR = head.addOrReplaceChild("antler_r", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1)
                .texOffs(50, 19).addBox(-2.5f, -4f, -0.5f, 2, 1, 1)
                .texOffs(98, 13).addBox(-2.5f, -6f, -0.5f, 1, 2, 1)
                .texOffs(98, 13).addBox(-0.5f, -8f, 0.5f, 1, 2, 1)
                .texOffs(98, 13).addBox(-1.5f, -9f, -0.5f, 1, 2, 1)
                .texOffs(124, 17).addBox(0f, -7f, -1.5f, 1, 1, 1)
                .texOffs(124, 17).addBox(-3f, -7f, -0.5f, 1, 1, 1)
                .texOffs(56, 19).addBox(-3.5f, -7.875f, -0.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(60, 19).addBox(-0.5f, -10f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.5f, -3f, -1f, -0.2f, 0f, -0.35f));
        PartDefinition antlerL = head.addOrReplaceChild("antler_l", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1)
                .texOffs(50, 19).addBox(0.5f, -4f, -0.5f, 2, 1, 1)
                .texOffs(98, 13).addBox(1.5f, -6f, -0.5f, 1, 2, 1)
                .texOffs(98, 13).addBox(-0.5f, -8f, 0.5f, 1, 2, 1)
                .texOffs(98, 13).addBox(0.5f, -9f, -0.5f, 1, 2, 1)
                .texOffs(124, 17).addBox(-1f, -7f, -1.5f, 1, 1, 1)
                .texOffs(124, 17).addBox(2f, -7f, -0.5f, 1, 1, 1)
                .texOffs(64, 19).addBox(2f, -7.875f, -0.5f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(118, 19).addBox(-0.5f, -10f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1.5f, -3f, -1f, -0.2f, 0f, 0.35f));
        PartDefinition halo = head.addOrReplaceChild("halo", CubeListBuilder.create()
                .texOffs(122, 19).addBox(3f, -0.5f, -0.5f, 1, 1, 1)
                .texOffs(44, 21).addBox(2.6533911f, -0.5f, 1.0185931f, 1, 1, 1)
                .texOffs(48, 21).addBox(1.6822143f, -0.5f, 2.2364101f, 1, 1, 1)
                .texOffs(52, 21).addBox(0.27882326f, -0.5f, 2.9122477f, 1, 1, 1)
                .texOffs(56, 21).addBox(-1.2788233f, -0.5f, 2.9122477f, 1, 1, 1)
                .texOffs(60, 21).addBox(-2.6822143f, -0.5f, 2.2364101f, 1, 1, 1)
                .texOffs(64, 21).addBox(-3.6533911f, -0.5f, 1.0185931f, 1, 1, 1)
                .texOffs(82, 21).addBox(-4f, -0.5f, -0.5f, 1, 1, 1)
                .texOffs(86, 21).addBox(-3.6533911f, -0.5f, -2.018593f, 1, 1, 1)
                .texOffs(90, 21).addBox(-2.6822143f, -0.5f, -3.2364101f, 1, 1, 1)
                .texOffs(94, 21).addBox(-1.2788233f, -0.5f, -3.9122477f, 1, 1, 1)
                .texOffs(98, 21).addBox(0.27882326f, -0.5f, -3.9122477f, 1, 1, 1)
                .texOffs(102, 21).addBox(1.6822143f, -0.5f, -3.2364101f, 1, 1, 1)
                .texOffs(106, 21).addBox(2.6533911f, -0.5f, -2.018593f, 1, 1, 1)
                .texOffs(110, 21).addBox(2.8587573f, -0.5f, 2.8587573f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(114, 21).addBox(-3.8587573f, -0.5f, 2.8587573f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(118, 21).addBox(-3.8587573f, -0.5f, -3.8587573f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(122, 21).addBox(2.8587573f, -0.5f, -3.8587573f, 1, 1, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition legFr = root.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(120, 0).addBox(-1f, 5f, -1f, 2, 4, 2)
                .texOffs(96, 17).addBox(-1.5f, 9f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(-2.5f, 14f, -5.5f, 0f, 0f, 0f));
        PartDefinition legFl = root.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(120, 0).addBox(-1f, 5f, -1f, 2, 4, 2)
                .texOffs(96, 17).addBox(-1.5f, 9f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(2.5f, 14f, -5.5f, 0f, 0f, 0f));
        PartDefinition legBr = root.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(120, 0).addBox(-1f, 5f, -1f, 2, 4, 2)
                .texOffs(96, 17).addBox(-1.5f, 9f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(-2.5f, 14f, 5.5f, 0f, 0f, 0f));
        PartDefinition legBl = root.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, -1f, -1.5f, 3, 6, 3)
                .texOffs(120, 0).addBox(-1f, 5f, -1f, 2, 4, 2)
                .texOffs(96, 17).addBox(-1.5f, 9f, -1.875f, 3, 1, 3),
                PartPose.offsetAndRotation(2.5f, 14f, 5.5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "tail" -> root.getChild("body").getChild("tail");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "antler_r" -> root.getChild("body").getChild("neck").getChild("head").getChild("antler_r");
            case "antler_l" -> root.getChild("body").getChild("neck").getChild("head").getChild("antler_l");
            case "halo" -> root.getChild("body").getChild("neck").getChild("head").getChild("halo");
            case "leg_fr" -> root.getChild("leg_fr");
            case "leg_fl" -> root.getChild("leg_fl");
            case "leg_br" -> root.getChild("leg_br");
            case "leg_bl" -> root.getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
