package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_card): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjCardMesh
{
    private ConjCardMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition suit0 = all.addOrReplaceChild("suit0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4.5f, -6.5f, -0.5f, 9, 13, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition suit1 = all.addOrReplaceChild("suit1", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-4.5f, -6.5f, -0.5f, 9, 13, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition suit2 = all.addOrReplaceChild("suit2", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-4.5f, -6.5f, -0.5f, 9, 13, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition suit3 = all.addOrReplaceChild("suit3", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-4.5f, -6.5f, -0.5f, 9, 13, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "suit0" -> root.getChild("all").getChild("suit0");
            case "suit1" -> root.getChild("all").getChild("suit1");
            case "suit2" -> root.getChild("all").getChild("suit2");
            case "suit3" -> root.getChild("all").getChild("suit3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
