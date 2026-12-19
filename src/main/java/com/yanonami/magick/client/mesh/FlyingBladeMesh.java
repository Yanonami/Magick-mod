package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (flying_blade): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FlyingBladeMesh
{
    private FlyingBladeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition sword = root.addOrReplaceChild("sword", CubeListBuilder.create()
                .texOffs(6, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1)
                .texOffs(10, 0).addBox(-2f, 0f, -1f, 4, 1, 2)
                .texOffs(0, 0).addBox(-0.5f, 1f, -1f, 1, 13, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 32, 32);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "sword" -> root.getChild("sword");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
