package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (hrimvald_skull): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class HrimvaldSkullMesh
{
    private HrimvaldSkullMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5f, -6f, -6f, 9, 7, 8)
                .texOffs(34, 0).addBox(-2.5f, -4f, -15f, 5, 5, 9),
                PartPose.offsetAndRotation(0f, 20f, 4f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-2.5f, 0f, -10f, 5, 2, 10),
                PartPose.offsetAndRotation(0f, 1f, -5f, 0f, 0f, 0f));
        PartDefinition rightAntler = head.addOrReplaceChild("right_antler", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(116, 0).addBox(-0.5f, -7f, -5f, 1, 1, 4),
                PartPose.offsetAndRotation(-4f, -5f, -2f, -0.3f, 0f, -0.9f));
        PartDefinition rightAntler2 = rightAntler.addOrReplaceChild("right_antler2", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(116, 5).addBox(-5f, -6f, -0.5f, 4, 1, 1)
                .texOffs(104, 0).addBox(-0.5f, -9f, -0.5f, 1, 1, 5),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, 0.8f));
        PartDefinition rightAntler3 = rightAntler2.addOrReplaceChild("right_antler3", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0.3f, 0f, 0.5f));
        PartDefinition leftAntler = head.addOrReplaceChild("left_antler", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(116, 0).addBox(-0.5f, -7f, -5f, 1, 1, 4),
                PartPose.offsetAndRotation(4f, -5f, -2f, -0.3f, 0f, 0.9f));
        PartDefinition leftAntler2 = leftAntler.addOrReplaceChild("left_antler2", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -10f, -1f, 2, 10, 2)
                .texOffs(116, 5).addBox(1f, -6f, -0.5f, 4, 1, 1)
                .texOffs(104, 0).addBox(-0.5f, -9f, -0.5f, 1, 1, 5),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, -0.8f));
        PartDefinition leftAntler3 = leftAntler2.addOrReplaceChild("left_antler3", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0.3f, 0f, -0.5f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "jaw" -> root.getChild("head").getChild("jaw");
            case "right_antler" -> root.getChild("head").getChild("right_antler");
            case "right_antler2" -> root.getChild("head").getChild("right_antler").getChild("right_antler2");
            case "right_antler3" -> root.getChild("head").getChild("right_antler").getChild("right_antler2").getChild("right_antler3");
            case "left_antler" -> root.getChild("head").getChild("left_antler");
            case "left_antler2" -> root.getChild("head").getChild("left_antler").getChild("left_antler2");
            case "left_antler3" -> root.getChild("head").getChild("left_antler").getChild("left_antler2").getChild("left_antler3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
