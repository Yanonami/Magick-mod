package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (vulkhar_hand): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class VulkharHandMesh
{
    private VulkharHandMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition arm = root.addOrReplaceChild("arm", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -34f, -5f, 10, 34, 10),
                PartPose.offsetAndRotation(0f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition cuff = arm.addOrReplaceChild("cuff", CubeListBuilder.create()
                .texOffs(40, 24).addBox(-6f, -14f, -6f, 12, 5, 12),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition chain = cuff.addOrReplaceChild("chain", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-1f, 0f, -1f, 2, 14, 2),
                PartPose.offsetAndRotation(6f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition hand = arm.addOrReplaceChild("hand", CubeListBuilder.create()
                .texOffs(40, 0).addBox(-7f, 0f, -7f, 14, 10, 14),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition finger0 = hand.addOrReplaceChild("finger0", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(96, 16).addBox(-1f, 8f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-5f, 9f, -5f, 0f, 0f, 0f));
        PartDefinition finger1 = hand.addOrReplaceChild("finger1", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(96, 16).addBox(-1f, 8f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(5f, 9f, -5f, 0f, 0f, 0f));
        PartDefinition finger2 = hand.addOrReplaceChild("finger2", CubeListBuilder.create()
                .texOffs(104, 12).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(96, 16).addBox(-1f, 8f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(-5f, 9f, 5f, 0f, 0f, 0f));
        PartDefinition finger3 = hand.addOrReplaceChild("finger3", CubeListBuilder.create()
                .texOffs(116, 12).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(96, 16).addBox(-1f, 8f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(5f, 9f, 5f, 0f, 0f, 0f));
        PartDefinition finger4 = hand.addOrReplaceChild("finger4", CubeListBuilder.create()
                .texOffs(88, 24).addBox(-1.5f, 0f, -1.5f, 3, 9, 3)
                .texOffs(96, 16).addBox(-1f, 8f, -1f, 2, 5, 2),
                PartPose.offsetAndRotation(0f, 9f, -6f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "arm" -> root.getChild("arm");
            case "cuff" -> root.getChild("arm").getChild("cuff");
            case "chain" -> root.getChild("arm").getChild("cuff").getChild("chain");
            case "hand" -> root.getChild("arm").getChild("hand");
            case "finger0" -> root.getChild("arm").getChild("hand").getChild("finger0");
            case "finger1" -> root.getChild("arm").getChild("hand").getChild("finger1");
            case "finger2" -> root.getChild("arm").getChild("hand").getChild("finger2");
            case "finger3" -> root.getChild("arm").getChild("hand").getChild("finger3");
            case "finger4" -> root.getChild("arm").getChild("hand").getChild("finger4");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
