package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (gorrumak_eye): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GorrumakEyeMesh
{
    private GorrumakEyeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition base = root.addOrReplaceChild("base", CubeListBuilder.create()
                .texOffs(92, 44).addBox(-14f, -6f, -14f, 28, 6, 28),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        PartDefinition ball = base.addOrReplaceChild("ball", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-11f, -11f, -11f, 22, 22, 22)
                .texOffs(0, 0).addBox(-12f, -12f, -10f, 24, 24, 22),
                PartPose.offsetAndRotation(0f, -18f, 0f, 0f, 0f, 0f));
        PartDefinition upperLid = ball.addOrReplaceChild("upper_lid", CubeListBuilder.create()
                .texOffs(180, 0).addBox(-12f, -1f, -2f, 24, 12, 3),
                PartPose.offsetAndRotation(0f, -11f, -11f, 0f, 0f, 0f));
        PartDefinition lowerLid = ball.addOrReplaceChild("lower_lid", CubeListBuilder.create()
                .texOffs(180, 15).addBox(-12f, -11f, -2f, 24, 12, 3),
                PartPose.offsetAndRotation(0f, 11f, -11f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 256, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "base" -> root.getChild("base");
            case "ball" -> root.getChild("base").getChild("ball");
            case "upper_lid" -> root.getChild("base").getChild("ball").getChild("upper_lid");
            case "lower_lid" -> root.getChild("base").getChild("ball").getChild("lower_lid");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
