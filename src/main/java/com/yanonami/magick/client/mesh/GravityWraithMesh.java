package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (gravity_wraith): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GravityWraithMesh
{
    private GravityWraithMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-3f, -6f, -2f, 6, 7, 4),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, -6f, -3f, 6, 6, 6)
                .texOffs(24, 11).addBox(-2f, -7f, -1f, 4, 1, 4),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition lower = body.addOrReplaceChild("lower", CubeListBuilder.create()
                .texOffs(44, 9).addBox(-2.5f, 0f, -1.5f, 5, 5, 3),
                PartPose.offsetAndRotation(0f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition tail = lower.addOrReplaceChild("tail", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, 0f, -1f, 3, 5, 2),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition tailTip = tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
                .texOffs(0, 12).addBox(-1f, 0f, -0.5f, 2, 4, 1),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = body.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-1f, 0f, -1f, 2, 7, 2)
                .texOffs(6, 12).addBox(-1f, 7f, -2f, 2, 2, 1),
                PartPose.offsetAndRotation(-3.5f, -5f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = body.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-1f, 0f, -1f, 2, 7, 2)
                .texOffs(6, 12).addBox(-1f, 7f, -2f, 2, 2, 1),
                PartPose.offsetAndRotation(3.5f, -5f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 64, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "head" -> root.getChild("body").getChild("head");
            case "lower" -> root.getChild("body").getChild("lower");
            case "tail" -> root.getChild("body").getChild("lower").getChild("tail");
            case "tail_tip" -> root.getChild("body").getChild("lower").getChild("tail").getChild("tail_tip");
            case "right_arm" -> root.getChild("body").getChild("right_arm");
            case "left_arm" -> root.getChild("body").getChild("left_arm");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
