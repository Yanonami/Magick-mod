package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (void_skull): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class VoidSkullMesh
{
    private VoidSkullMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, -8f, -4f, 8, 7, 8)
                .texOffs(32, 8).addBox(-3f, -1f, -4f, 6, 1, 5),
                PartPose.offsetAndRotation(0f, 20f, 0f, 0f, 0f, 0f));
        PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3f, 0f, -6f, 6, 2, 6),
                PartPose.offsetAndRotation(0f, -1f, 2f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 32);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "jaw" -> root.getChild("head").getChild("jaw");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
