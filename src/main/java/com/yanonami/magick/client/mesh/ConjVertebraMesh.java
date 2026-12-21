package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_vertebra): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjVertebraMesh
{
    private ConjVertebraMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = all.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = all.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -1f, 1.4f, -0.9599311f, 0f, 0f));
        PartDefinition s2 = all.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(12, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.0821041f));
        PartDefinition s3 = all.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(12, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.0821041f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "s0" -> root.getChild("all").getChild("s0");
            case "s1" -> root.getChild("all").getChild("s1");
            case "s2" -> root.getChild("all").getChild("s2");
            case "s3" -> root.getChild("all").getChild("s3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
