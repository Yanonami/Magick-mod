package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (phoenix): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class PhoenixMesh
{
    private PhoenixMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-3f, -3f, -5f, 6, 6, 10)
                .texOffs(80, 27).addBox(-3.5f, -2f, -6.5f, 7, 6, 4),
                PartPose.offsetAndRotation(0f, 8f, 0f, 0f, 0f, 0f));
        PartDefinition neck = body.addOrReplaceChild("neck", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-1.5f, -5f, -1.5f, 3, 6, 3),
                PartPose.offsetAndRotation(0f, -2f, -5f, -0.6f, 0f, 0f));
        PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(108, 9).addBox(-2f, -3f, -3f, 4, 3, 4)
                .texOffs(38, 30).addBox(-0.5f, -2f, -6f, 1, 1, 3),
                PartPose.offsetAndRotation(0f, -5f, 0f, 0.6f, 0f, 0f));
        PartDefinition crest = head.addOrReplaceChild("crest", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -6f, 0f, 1, 6, 1)
                .texOffs(124, 0).addBox(-1.5f, -4f, 0.5f, 1, 4, 1)
                .texOffs(124, 0).addBox(0.5f, -4f, 0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, -0.7f, 0f, 0f));
        PartDefinition wingR = body.addOrReplaceChild("wing_r", CubeListBuilder.create()
                .texOffs(0, 30).addBox(-11f, -0.5f, -3f, 11, 1, 8),
                PartPose.offsetAndRotation(-3f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition wingR2 = wingR.addOrReplaceChild("wing_r2", CubeListBuilder.create()
                .texOffs(76, 16).addBox(-14f, -0.5f, -3f, 14, 1, 10)
                .texOffs(48, 19).addBox(-16f, -0.5f, 3f, 4, 1, 5),
                PartPose.offsetAndRotation(-11f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition wingL = body.addOrReplaceChild("wing_l", CubeListBuilder.create()
                .texOffs(80, 37).addBox(0f, -0.5f, -3f, 11, 1, 8),
                PartPose.offsetAndRotation(3f, -2f, -2f, 0f, 0f, 0f));
        PartDefinition wingL2 = wingL.addOrReplaceChild("wing_l2", CubeListBuilder.create()
                .texOffs(0, 19).addBox(0f, -0.5f, -3f, 14, 1, 10)
                .texOffs(38, 38).addBox(12f, -0.5f, 3f, 4, 1, 5),
                PartPose.offsetAndRotation(11f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition tail0 = body.addOrReplaceChild("tail0", CubeListBuilder.create()
                .texOffs(102, 27).addBox(-2f, -0.5f, 0f, 4, 1, 8),
                PartPose.offsetAndRotation(0f, -1f, 5f, 0.15f, 0f, 0f));
        PartDefinition tail1 = tail0.addOrReplaceChild("tail1", CubeListBuilder.create()
                .texOffs(48, 27).addBox(-3f, -0.5f, 0f, 6, 1, 10),
                PartPose.offsetAndRotation(0f, 0f, 8f, 0f, 0f, 0f));
        PartDefinition streamerR = body.addOrReplaceChild("streamer_r", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-0.5f, -0.5f, 0f, 1, 1, 18)
                .texOffs(66, 19).addBox(-1f, -1f, 16f, 2, 2, 3),
                PartPose.offsetAndRotation(-1.5f, -1f, 5f, 0.1f, -0.25f, 0f));
        PartDefinition streamerL = body.addOrReplaceChild("streamer_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-0.5f, -0.5f, 0f, 1, 1, 18)
                .texOffs(66, 19).addBox(-1f, -1f, 16f, 2, 2, 3),
                PartPose.offsetAndRotation(1.5f, -1f, 5f, 0.1f, 0.25f, 0f));
        PartDefinition legs = body.addOrReplaceChild("legs", CubeListBuilder.create()
                .texOffs(124, 5).addBox(-2f, 0f, -1f, 1, 3, 1)
                .texOffs(124, 5).addBox(1f, 0f, -1f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 3f, 1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "neck" -> root.getChild("body").getChild("neck");
            case "head" -> root.getChild("body").getChild("neck").getChild("head");
            case "crest" -> root.getChild("body").getChild("neck").getChild("head").getChild("crest");
            case "wing_r" -> root.getChild("body").getChild("wing_r");
            case "wing_r2" -> root.getChild("body").getChild("wing_r").getChild("wing_r2");
            case "wing_l" -> root.getChild("body").getChild("wing_l");
            case "wing_l2" -> root.getChild("body").getChild("wing_l").getChild("wing_l2");
            case "tail0" -> root.getChild("body").getChild("tail0");
            case "tail1" -> root.getChild("body").getChild("tail0").getChild("tail1");
            case "streamer_r" -> root.getChild("body").getChild("streamer_r");
            case "streamer_l" -> root.getChild("body").getChild("streamer_l");
            case "legs" -> root.getChild("body").getChild("legs");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
