package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_soul_beast): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjSoulBeastMesh
{
    private ConjSoulBeastMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition head = all.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-6f, -6f, -4f, 12, 10, 12)
                .texOffs(48, 17).addBox(-4f, -3f, -14f, 8, 5, 10)
                .texOffs(84, 17).addBox(-4.5f, -4f, -5f, 9, 2, 3)
                .texOffs(122, 14).addBox(-3.9f, 2f, -13.5f, 1, 4, 1)
                .texOffs(122, 14).addBox(2.9f, 2f, -13.5f, 1, 4, 1)
                .texOffs(100, 14).addBox(-3.9f, 2f, -10.9f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.9f, 2f, -10.9f, 1, 2, 1)
                .texOffs(100, 14).addBox(-3.9f, 2f, -8.3f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.9f, 2f, -8.3f, 1, 2, 1)
                .texOffs(100, 14).addBox(-3.9f, 2f, -5.7000003f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.9f, 2f, -5.7000003f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition jaw = all.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-3.5f, 0f, -12f, 7, 3, 14)
                .texOffs(100, 14).addBox(-3.4f, -2f, -11.5f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.4f, -2f, -11.5f, 1, 2, 1)
                .texOffs(100, 14).addBox(-3.4f, -2f, -8.9f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.4f, -2f, -8.9f, 1, 2, 1)
                .texOffs(100, 14).addBox(-3.4f, -2f, -6.3f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.4f, -2f, -6.3f, 1, 2, 1)
                .texOffs(100, 14).addBox(-3.4f, -2f, -3.7000003f, 1, 2, 1)
                .texOffs(100, 14).addBox(2.4f, -2f, -3.7000003f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 3f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = head.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5f, -6f, -1.5f, 3, 6, 3),
                PartPose.offsetAndRotation(-4f, -5f, 2f, -0.87266463f, 0f, -0.43633232f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, -0.61086524f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0.61086524f, 0f, 0f));
        PartDefinition s3 = head.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5f, -6f, -1.5f, 3, 6, 3),
                PartPose.offsetAndRotation(4f, -5f, 2f, -0.87266463f, 0f, 0.43633232f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -6f, -1f, 2, 6, 2),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, -0.61086524f, 0f, 0f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(122, 8).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -5.4f, 0f, 0.61086524f, 0f, 0f));
        PartDefinition wisp0 = head.addOrReplaceChild("wisp0", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -9f, -1f, 3, 9, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -5f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp1 = head.addOrReplaceChild("wisp1", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1.5f, -12f, -1f, 3, 12, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(2.9389262f, -4.236068f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp2 = head.addOrReplaceChild("wisp2", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -15f, -1f, 3, 15, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(4.7552824f, -2.2360678f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp3 = head.addOrReplaceChild("wisp3", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -9f, -1f, 3, 9, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(4.7552824f, 0.23606817f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp4 = head.addOrReplaceChild("wisp4", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1.5f, -12f, -1f, 3, 12, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(2.938926f, 2.2360682f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp5 = head.addOrReplaceChild("wisp5", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -15f, -1f, 3, 15, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-4.371139E-7f, 3f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp6 = head.addOrReplaceChild("wisp6", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -9f, -1f, 3, 9, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-2.9389267f, 2.2360678f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp7 = head.addOrReplaceChild("wisp7", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-1.5f, -12f, -1f, 3, 12, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-4.7552824f, 0.23606841f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp8 = head.addOrReplaceChild("wisp8", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -15f, -1f, 3, 15, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-4.7552824f, -2.2360685f, 7f, -1.3613569f, 0f, 0f));
        PartDefinition wisp9 = head.addOrReplaceChild("wisp9", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -9f, -1f, 3, 9, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-2.9389267f, -4.236068f, 7f, -1.3613569f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "head" -> root.getChild("all").getChild("head");
            case "jaw" -> root.getChild("all").getChild("jaw");
            case "s0" -> root.getChild("all").getChild("head").getChild("s0");
            case "s1" -> root.getChild("all").getChild("head").getChild("s0").getChild("s1");
            case "s2" -> root.getChild("all").getChild("head").getChild("s0").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("all").getChild("head").getChild("s3");
            case "s4" -> root.getChild("all").getChild("head").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("all").getChild("head").getChild("s3").getChild("s4").getChild("s5");
            case "wisp0" -> root.getChild("all").getChild("head").getChild("wisp0");
            case "wisp1" -> root.getChild("all").getChild("head").getChild("wisp1");
            case "wisp2" -> root.getChild("all").getChild("head").getChild("wisp2");
            case "wisp3" -> root.getChild("all").getChild("head").getChild("wisp3");
            case "wisp4" -> root.getChild("all").getChild("head").getChild("wisp4");
            case "wisp5" -> root.getChild("all").getChild("head").getChild("wisp5");
            case "wisp6" -> root.getChild("all").getChild("head").getChild("wisp6");
            case "wisp7" -> root.getChild("all").getChild("head").getChild("wisp7");
            case "wisp8" -> root.getChild("all").getChild("head").getChild("wisp8");
            case "wisp9" -> root.getChild("all").getChild("head").getChild("wisp9");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
