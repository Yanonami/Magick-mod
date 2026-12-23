package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (quorvath_book): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class QuorvathBookMesh
{
    private QuorvathBookMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition base = all.addOrReplaceChild("base", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 22f, 0f, 0f, 0f, 0f));
        PartDefinition coverR = base.addOrReplaceChild("cover_r", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-11f, -1f, -8f, 11, 1, 16)
                .texOffs(54, 0).addBox(-10.5f, -3f, -7.5f, 10, 2, 15),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0.13962634f));
        PartDefinition s0 = coverR.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(108, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-10.5f, -1f, -7.5f, 0f, 0f, 0f));
        PartDefinition s1 = coverR.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(108, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-10.5f, -1f, 7.5f, 0f, 0f, 0f));
        PartDefinition s2 = coverR.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-11.2f, -0.5f, -5f, 0f, 0f, 1.3962634f));
        PartDefinition s3 = coverR.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-11.2f, -0.5f, -2.5f, 0f, 0f, 1.3962634f));
        PartDefinition s4 = coverR.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-11.2f, -0.5f, 0f, 0f, 0f, 1.3962634f));
        PartDefinition s5 = coverR.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-11.2f, -0.5f, 2.5f, 0f, 0f, 1.3962634f));
        PartDefinition s6 = coverR.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-11.2f, -0.5f, 5f, 0f, 0f, 1.3962634f));
        PartDefinition coverL = base.addOrReplaceChild("cover_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(0f, -1f, -8f, 11, 1, 16)
                .texOffs(0, 17).addBox(0.5f, -3f, -7.5f, 10, 2, 15),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -0.13962634f));
        PartDefinition s7 = coverL.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(108, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(10.5f, -1f, -7.5f, 0f, 0f, 0f));
        PartDefinition s8 = coverL.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(108, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(10.5f, -1f, 7.5f, 0f, 0f, 0f));
        PartDefinition s9 = coverL.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(11.2f, -0.5f, -5f, 0f, 0f, -1.3962634f));
        PartDefinition s10 = coverL.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(11.2f, -0.5f, -2.5f, 0f, 0f, -1.3962634f));
        PartDefinition s11 = coverL.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(11.2f, -0.5f, 0f, 0f, 0f, -1.3962634f));
        PartDefinition s12 = coverL.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(11.2f, -0.5f, 2.5f, 0f, 0f, -1.3962634f));
        PartDefinition s13 = coverL.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -1.5f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(11.2f, -0.5f, 5f, 0f, 0f, -1.3962634f));
        PartDefinition s14 = base.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(116, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -0.5f, -7f, 0f, 0f, 0f));
        PartDefinition s15 = base.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(116, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -0.5f, -4.2f, 0f, 0f, 0f));
        PartDefinition s16 = base.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(116, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -0.5f, -1.4f, 0f, 0f, 0f));
        PartDefinition s17 = base.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(116, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -0.5f, 1.4f, 0f, 0f, 0f));
        PartDefinition s18 = base.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(116, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -0.5f, 4.2f, 0f, 0f, 0f));
        PartDefinition s19 = base.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(116, 7).addBox(-1f, -1.5f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -0.5f, 7f, 0f, 0f, 0f));
        PartDefinition ribbon = base.addOrReplaceChild("ribbon", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, 0f, -0.5f, 1, 9, 1),
                PartPose.offsetAndRotation(0.5f, -2.5f, 7f, 1.2217305f, 0f, 0f));
        PartDefinition page = base.addOrReplaceChild("page", CubeListBuilder.create()
                .texOffs(50, 17).addBox(0f, -0.5f, -7f, 10, 1, 14),
                PartPose.offsetAndRotation(0f, -3.1f, 0f, 0f, 0f, 0f));
        PartDefinition mask = base.addOrReplaceChild("mask", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-3f, -3f, -1f, 6, 5, 2),
                PartPose.offsetAndRotation(0f, -10f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 64);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "base" -> root.getChild("all").getChild("base");
            case "cover_r" -> root.getChild("all").getChild("base").getChild("cover_r");
            case "s0" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s0");
            case "s1" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s1");
            case "s2" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s2");
            case "s3" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s3");
            case "s4" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s4");
            case "s5" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s5");
            case "s6" -> root.getChild("all").getChild("base").getChild("cover_r").getChild("s6");
            case "cover_l" -> root.getChild("all").getChild("base").getChild("cover_l");
            case "s7" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s7");
            case "s8" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s8");
            case "s9" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s9");
            case "s10" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s10");
            case "s11" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s11");
            case "s12" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s12");
            case "s13" -> root.getChild("all").getChild("base").getChild("cover_l").getChild("s13");
            case "s14" -> root.getChild("all").getChild("base").getChild("s14");
            case "s15" -> root.getChild("all").getChild("base").getChild("s15");
            case "s16" -> root.getChild("all").getChild("base").getChild("s16");
            case "s17" -> root.getChild("all").getChild("base").getChild("s17");
            case "s18" -> root.getChild("all").getChild("base").getChild("s18");
            case "s19" -> root.getChild("all").getChild("base").getChild("s19");
            case "ribbon" -> root.getChild("all").getChild("base").getChild("ribbon");
            case "page" -> root.getChild("all").getChild("base").getChild("page");
            case "mask" -> root.getChild("all").getChild("base").getChild("mask");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
