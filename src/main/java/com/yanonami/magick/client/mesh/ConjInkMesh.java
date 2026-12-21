package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_ink): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjInkMesh
{
    private ConjInkMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition pool = all.addOrReplaceChild("pool", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-8f, -0.5f, -8f, 16, 1, 16),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition seg0 = all.addOrReplaceChild("seg0", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-3f, -6f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition seg1 = seg0.addOrReplaceChild("seg1", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-3f, -6f, -3f, 6, 6, 6),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition seg2 = seg1.addOrReplaceChild("seg2", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2.5f, -6f, -2.5f, 5, 6, 5),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition seg3 = seg2.addOrReplaceChild("seg3", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2f, -6f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition seg4 = seg3.addOrReplaceChild("seg4", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-2f, -6f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition seg5 = seg4.addOrReplaceChild("seg5", CubeListBuilder.create()
                .texOffs(108, 10).addBox(-1.5f, -6f, -1.5f, 3, 6, 3),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition seg6 = seg5.addOrReplaceChild("seg6", CubeListBuilder.create()
                .texOffs(120, 10).addBox(-1f, -6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        PartDefinition seg7 = seg6.addOrReplaceChild("seg7", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -5.5f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "pool" -> root.getChild("all").getChild("pool");
            case "seg0" -> root.getChild("all").getChild("seg0");
            case "seg1" -> root.getChild("all").getChild("seg0").getChild("seg1");
            case "seg2" -> root.getChild("all").getChild("seg0").getChild("seg1").getChild("seg2");
            case "seg3" -> root.getChild("all").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3");
            case "seg4" -> root.getChild("all").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4");
            case "seg5" -> root.getChild("all").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4").getChild("seg5");
            case "seg6" -> root.getChild("all").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4").getChild("seg5").getChild("seg6");
            case "seg7" -> root.getChild("all").getChild("seg0").getChild("seg1").getChild("seg2").getChild("seg3").getChild("seg4").getChild("seg5").getChild("seg6").getChild("seg7");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
