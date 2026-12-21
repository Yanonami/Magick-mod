package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (aurael_mask): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class AuraelMaskMesh
{
    private AuraelMaskMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -8f, -6f, 12, 14, 12)
                .texOffs(48, 0).addBox(-7f, -9f, 1f, 14, 18, 6),
                PartPose.offsetAndRotation(0f, 16f, 0f, 0f, 0f, 0f));
        PartDefinition rightWing = head.addOrReplaceChild("right_wing", CubeListBuilder.create()
                .texOffs(48, 24).addBox(-16f, -2f, -1f, 16, 3, 2)
                .texOffs(88, 0).addBox(-16f, 1f, -0.5f, 16, 14, 1),
                PartPose.offsetAndRotation(-6f, -4f, 2f, 0f, -0.3f, 0.4f));
        PartDefinition leftWing = head.addOrReplaceChild("left_wing", CubeListBuilder.create()
                .texOffs(0, 26).addBox(0f, -2f, -1f, 16, 3, 2)
                .texOffs(88, 15).addBox(0f, 1f, -0.5f, 16, 14, 1),
                PartPose.offsetAndRotation(6f, -4f, 2f, 0f, 0.3f, -0.4f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "right_wing" -> root.getChild("head").getChild("right_wing");
            case "left_wing" -> root.getChild("head").getChild("left_wing");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
