package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_dragon): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjDragonMesh
{
    private ConjDragonMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition head = all.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(46, 0).addBox(-5f, -5f, -4f, 10, 8, 10)
                .texOffs(86, 0).addBox(-3.5f, -3f, -15f, 7, 4, 11)
                .texOffs(96, 30).addBox(-3f, -4f, -15f, 6, 1, 3)
                .texOffs(92, 30).addBox(-3.4f, 1f, -14.5f, 1, 4, 1)
                .texOffs(0, 32).addBox(-3.4f, 1f, -11.7f, 1, 2, 1)
                .texOffs(0, 32).addBox(-3.4f, 1f, -8.9f, 1, 2, 1)
                .texOffs(0, 32).addBox(-3.4f, 1f, -6.1000004f, 1, 2, 1)
                .texOffs(92, 30).addBox(2.4f, 1f, -14.5f, 1, 4, 1)
                .texOffs(0, 32).addBox(2.4f, 1f, -11.7f, 1, 2, 1)
                .texOffs(0, 32).addBox(2.4f, 1f, -8.9f, 1, 2, 1)
                .texOffs(0, 32).addBox(2.4f, 1f, -6.1000004f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = head.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(26, 19).addBox(-1f, -1f, -3f, 2, 2, 7),
                PartPose.offsetAndRotation(-4f, -5f, -3f, 0.2443461f, 0f, -0.20943952f));
        PartDefinition s1 = head.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(74, 18).addBox(-1.5f, -7f, -1.5f, 3, 7, 3),
                PartPose.offsetAndRotation(-3.5f, -4.5f, 4f, -1.0821041f, 0f, -0.38397244f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(116, 26).addBox(-1f, -7f, -1f, 2, 7, 2),
                PartPose.offsetAndRotation(0f, -6.4f, 0f, 0.38397244f, 0f, 0.20943952f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(124, 26).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -6.4f, 0f, 0.34906584f, 0f, 0f));
        PartDefinition s4 = head.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(32, 28).addBox(-1f, -7f, -0.5f, 2, 7, 1),
                PartPose.offsetAndRotation(-5f, 1f, 4f, -1.2217305f, 0f, -1.0471976f));
        PartDefinition wisp1 = head.addOrReplaceChild("wisp1", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -12f, -0.5f, 1, 12, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(-3.4f, -1f, -13f, -1.3962634f, 0f, -0.9599311f));
        PartDefinition s5 = head.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(26, 19).addBox(-1f, -1f, -3f, 2, 2, 7),
                PartPose.offsetAndRotation(4f, -5f, -3f, 0.2443461f, 0f, 0.20943952f));
        PartDefinition s6 = head.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(74, 18).addBox(-1.5f, -7f, -1.5f, 3, 7, 3),
                PartPose.offsetAndRotation(3.5f, -4.5f, 4f, -1.0821041f, 0f, 0.38397244f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(116, 26).addBox(-1f, -7f, -1f, 2, 7, 2),
                PartPose.offsetAndRotation(0f, -6.4f, 0f, 0.38397244f, 0f, -0.20943952f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(124, 26).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(0f, -6.4f, 0f, 0.34906584f, 0f, 0f));
        PartDefinition s9 = head.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(32, 28).addBox(-1f, -7f, -0.5f, 2, 7, 1),
                PartPose.offsetAndRotation(5f, 1f, 4f, -1.2217305f, 0f, 1.0471976f));
        PartDefinition wisp0 = head.addOrReplaceChild("wisp0", CubeListBuilder.create()
                .texOffs(122, 13).addBox(-0.5f, -12f, -0.5f, 1, 12, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(3.4f, -1f, -13f, -1.3962634f, 0f, 0.9599311f));
        PartDefinition jaw = all.addOrReplaceChild("jaw", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-3f, 0f, -14f, 6, 2, 17)
                .texOffs(0, 32).addBox(-2.9f, -2f, -13.5f, 1, 2, 1)
                .texOffs(0, 32).addBox(1.9000001f, -2f, -13.5f, 1, 2, 1)
                .texOffs(0, 32).addBox(-2.9f, -2f, -10.7f, 1, 2, 1)
                .texOffs(0, 32).addBox(1.9000001f, -2f, -10.7f, 1, 2, 1)
                .texOffs(0, 32).addBox(-2.9f, -2f, -7.9f, 1, 2, 1)
                .texOffs(0, 32).addBox(1.9000001f, -2f, -7.9f, 1, 2, 1)
                .texOffs(0, 32).addBox(-2.9f, -2f, -5.1000004f, 1, 2, 1)
                .texOffs(0, 32).addBox(1.9000001f, -2f, -5.1000004f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 2.5f, 1f, 0f, 0f, 0f));
        PartDefinition neck0 = head.addOrReplaceChild("neck0", CubeListBuilder.create()
                .texOffs(86, 15).addBox(-4f, -4f, 0f, 8, 8, 7),
                PartPose.offsetAndRotation(0f, 0f, 4f, -0.17453292f, 0f, 0f));
        PartDefinition wisp2 = neck0.addOrReplaceChild("wisp2", CubeListBuilder.create()
                .texOffs(116, 15).addBox(-1f, -8f, -0.5f, 2, 8, 1),
                PartPose.offsetAndRotation(0f, -4f, 3f, -0.87266463f, 0f, 0f));
        PartDefinition neck1 = neck0.addOrReplaceChild("neck1", CubeListBuilder.create()
                .texOffs(86, 15).addBox(-4f, -4f, 0f, 8, 8, 7, new CubeDeformation(-0.05f)),
                PartPose.offsetAndRotation(0f, 0f, 6.4f, -0.29670596f, 0f, 0f));
        PartDefinition wisp3 = neck1.addOrReplaceChild("wisp3", CubeListBuilder.create()
                .texOffs(26, 28).addBox(-1f, -8f, -0.5f, 2, 8, 1),
                PartPose.offsetAndRotation(0f, -4f, 3f, -0.87266463f, 0f, 0f));
        PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create()
                .texOffs(46, 18).addBox(-3.5f, -3.5f, 0f, 7, 7, 7, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 6.4f, -0.29670596f, 0f, 0f));
        PartDefinition wisp4 = neck2.addOrReplaceChild("wisp4", CubeListBuilder.create()
                .texOffs(38, 28).addBox(-1f, -7f, -0.5f, 2, 7, 1),
                PartPose.offsetAndRotation(0f, -3.5f, 3f, -0.87266463f, 0f, 0f));
        PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create()
                .texOffs(46, 18).addBox(-3.5f, -3.5f, 0f, 7, 7, 7, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, 0f, 6.4f, -0.29670596f, 0f, 0f));
        PartDefinition wisp5 = neck3.addOrReplaceChild("wisp5", CubeListBuilder.create()
                .texOffs(74, 28).addBox(-1f, -7f, -0.5f, 2, 7, 1),
                PartPose.offsetAndRotation(0f, -3.5f, 3f, -0.87266463f, 0f, 0f));
        PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-3f, -3f, 0f, 6, 6, 7, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 6.4f, -0.29670596f, 0f, 0f));
        PartDefinition wisp6 = neck4.addOrReplaceChild("wisp6", CubeListBuilder.create()
                .texOffs(80, 28).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(0f, -3f, 3f, -0.87266463f, 0f, 0f));
        PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create()
                .texOffs(0, 19).addBox(-3f, -3f, 0f, 6, 6, 7, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 6.4f, -0.29670596f, 0f, 0f));
        PartDefinition wisp7 = neck5.addOrReplaceChild("wisp7", CubeListBuilder.create()
                .texOffs(86, 30).addBox(-1f, -6f, -0.5f, 2, 6, 1),
                PartPose.offsetAndRotation(0f, -3f, 3f, -0.87266463f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "head" -> root.getChild("all").getChild("head");
            case "s0" -> root.getChild("all").getChild("head").getChild("s0");
            case "s1" -> root.getChild("all").getChild("head").getChild("s1");
            case "s2" -> root.getChild("all").getChild("head").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("all").getChild("head").getChild("s1").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("all").getChild("head").getChild("s4");
            case "wisp1" -> root.getChild("all").getChild("head").getChild("wisp1");
            case "s5" -> root.getChild("all").getChild("head").getChild("s5");
            case "s6" -> root.getChild("all").getChild("head").getChild("s6");
            case "s7" -> root.getChild("all").getChild("head").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("all").getChild("head").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("all").getChild("head").getChild("s9");
            case "wisp0" -> root.getChild("all").getChild("head").getChild("wisp0");
            case "jaw" -> root.getChild("all").getChild("jaw");
            case "neck0" -> root.getChild("all").getChild("head").getChild("neck0");
            case "wisp2" -> root.getChild("all").getChild("head").getChild("neck0").getChild("wisp2");
            case "neck1" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1");
            case "wisp3" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("wisp3");
            case "neck2" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2");
            case "wisp4" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("wisp4");
            case "neck3" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("neck3");
            case "wisp5" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("neck3").getChild("wisp5");
            case "neck4" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("neck3").getChild("neck4");
            case "wisp6" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("neck3").getChild("neck4").getChild("wisp6");
            case "neck5" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("neck3").getChild("neck4").getChild("neck5");
            case "wisp7" -> root.getChild("all").getChild("head").getChild("neck0").getChild("neck1").getChild("neck2").getChild("neck3").getChild("neck4").getChild("neck5").getChild("wisp7");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
