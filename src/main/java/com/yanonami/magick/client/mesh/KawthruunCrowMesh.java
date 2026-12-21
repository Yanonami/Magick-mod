package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (kawthruun_crow): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class KawthruunCrowMesh
{
    private KawthruunCrowMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5f, -1.5f, -3f, 3, 3, 6)
                .texOffs(54, 0).addBox(-1f, -3f, -5f, 2, 2, 2)
                .texOffs(42, 4).addBox(-0.5f, -2.5f, -7f, 1, 1, 2)
                .texOffs(42, 0).addBox(-1.5f, -0.5f, 3f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 20f, 0f, 0f, 0f, 0f));
        PartDefinition rightWing = body.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-7f, 0f, -2f, 7, 1, 5),
                PartPose.offsetAndRotation(-1.5f, -1f, -1f, 0f, 0f, 0f));
        PartDefinition leftWing = body.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(18, 6).addBox(0f, 0f, -2f, 7, 1, 5),
                PartPose.offsetAndRotation(1.5f, -1f, -1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "right_wing" -> root.getChild("body").getChild("right_wing");
            case "left_wing" -> root.getChild("body").getChild("left_wing");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
