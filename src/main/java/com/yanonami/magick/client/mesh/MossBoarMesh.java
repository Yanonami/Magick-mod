package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (moss_boar): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class MossBoarMesh
{
    private MossBoarMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5f, -4f, -7f, 9, 8, 14)
                .texOffs(72, 0).addBox(-5f, -4.5f, -6f, 10, 5, 6)
                .texOffs(72, 11).addBox(-4f, -4.75f, -2f, 8, 1, 7)
                .texOffs(90, 19).addBox(-0.5f, -6.5f, -5.5f, 1, 2, 1)
                .texOffs(94, 19).addBox(-0.5f, -6f, -3f, 1, 2, 1)
                .texOffs(98, 19).addBox(-0.5f, -6.5f, -0.5f, 1, 2, 1)
                .texOffs(102, 19).addBox(-0.5f, -6f, 2f, 1, 2, 1)
                .texOffs(106, 19).addBox(-0.5f, -6.5f, 4.5f, 1, 2, 1)
                .texOffs(122, 21).addBox(-3.625f, -5.25f, 0.875f, 1, 1, 1)
                .texOffs(70, 19).addBox(-4.125f, -6.125f, 0.375f, 2, 1, 2)
                .texOffs(0, 22).addBox(2.125f, -5.375f, 2.875f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(70, 19).addBox(1.5f, -5.95f, 2.25f, 2, 1, 2)
                .texOffs(4, 22).addBox(-2.5f, -5.625f, -4f, 1, 1, 1)
                .texOffs(8, 22).addBox(-2.5f, -6f, -4f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(12, 22).addBox(0f, -5.625f, -1f, 1, 1, 1)
                .texOffs(16, 22).addBox(0f, -6f, -1f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(20, 22).addBox(2.5f, -5.625f, 2f, 1, 1, 1)
                .texOffs(24, 22).addBox(2.5f, -6f, 2f, 1, 1, 1, new CubeDeformation(-0.25f))
                .texOffs(118, 7).addBox(-5f, -3.5f, -4.25f, 1, 4, 1)
                .texOffs(120, 0).addBox(-5f, -3.5f, -0.25f, 1, 6, 1)
                .texOffs(122, 7).addBox(-5f, -3.5f, 3.75f, 1, 4, 1)
                .texOffs(118, 12).addBox(4f, -3.5f, -4.25f, 1, 4, 1)
                .texOffs(124, 0).addBox(4f, -3.5f, -0.25f, 1, 6, 1)
                .texOffs(122, 12).addBox(4f, -3.5f, 3.75f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, 15f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(46, 0).addBox(-3.5f, -3f, -6f, 7, 6, 6)
                .texOffs(46, 12).addBox(-4f, -3.5f, -5f, 8, 2, 4)
                .texOffs(104, 7).addBox(-2f, -0.75f, -9f, 4, 4, 3)
                .texOffs(122, 17).addBox(-3.75f, 0.75f, -8.5f, 1, 3, 1)
                .texOffs(110, 19).addBox(-4f, -0.75f, -9.25f, 1, 2, 1)
                .texOffs(28, 22).addBox(-4.25f, -1.625f, -9f, 1, 1, 1)
                .texOffs(32, 22).addBox(-3.75f, -1.5f, -5f, 1, 1, 1)
                .texOffs(78, 19).addBox(-4.75f, -4f, -2f, 2, 2, 1)
                .texOffs(122, 17).addBox(2.75f, 0.75f, -8.5f, 1, 3, 1)
                .texOffs(110, 19).addBox(3f, -0.75f, -9.25f, 1, 2, 1)
                .texOffs(28, 22).addBox(3.25f, -1.625f, -9f, 1, 1, 1)
                .texOffs(36, 22).addBox(2.75f, -1.5f, -5f, 1, 1, 1)
                .texOffs(84, 19).addBox(2.75f, -4f, -2f, 2, 2, 1)
                .texOffs(114, 19).addBox(-2f, 3f, -6.25f, 1, 2, 1)
                .texOffs(66, 18).addBox(-0.9f, 3f, -5.25f, 1, 3, 1)
                .texOffs(114, 19).addBox(0.20000005f, 3f, -6.25f, 1, 2, 1)
                .texOffs(66, 18).addBox(1.3000002f, 3f, -5.25f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 0f, -7f, 0f, 0f, 0f));
        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(118, 17).addBox(-0.5f, 0f, 0f, 1, 4, 1)
                .texOffs(58, 18).addBox(-1f, 3.25f, -0.5f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -3f, 7f, 0f, 0f, 0f));
        PartDefinition legFr = body.addOrReplaceChild("leg_fr", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(46, 18).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(102, 14).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(-3f, 4f, -5f, 0f, 0f, 0f));
        PartDefinition legFl = body.addOrReplaceChild("leg_fl", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(46, 18).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(102, 14).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(3f, 4f, -5f, 0f, 0f, 0f));
        PartDefinition legBr = body.addOrReplaceChild("leg_br", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(46, 18).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(102, 14).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(-3f, 4f, 5f, 0f, 0f, 0f));
        PartDefinition legBl = body.addOrReplaceChild("leg_bl", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-2f, -1f, -2f, 4, 3, 4)
                .texOffs(46, 18).addBox(-1.5f, 2f, -1.5f, 3, 2, 3)
                .texOffs(102, 14).addBox(-2f, 4f, -2.375f, 4, 1, 4),
                PartPose.offsetAndRotation(3f, 4f, 5f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "tail" -> root.getChild("body").getChild("tail");
            case "leg_fr" -> root.getChild("body").getChild("leg_fr");
            case "leg_fl" -> root.getChild("body").getChild("leg_fl");
            case "leg_br" -> root.getChild("body").getChild("leg_br");
            case "leg_bl" -> root.getChild("body").getChild("leg_bl");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
