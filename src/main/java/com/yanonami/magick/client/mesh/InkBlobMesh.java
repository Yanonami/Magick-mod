package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (ink_blob): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class InkBlobMesh
{
    private InkBlobMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3.5f, -6f, -3.5f, 7, 6, 7)
                .texOffs(48, 0).addBox(-4f, -2f, -1f, 1, 2, 2)
                .texOffs(54, 0).addBox(3f, -3f, 0f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        PartDefinition top = body.addOrReplaceChild("top", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-2.5f, -2f, -2.5f, 5, 2, 5)
                .texOffs(48, 4).addBox(-1f, -3f, -1f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 32);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "top" -> root.getChild("body").getChild("top");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
