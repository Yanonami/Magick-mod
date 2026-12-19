package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (water_patron): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class WaterPatronMesh
{
    private WaterPatronMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-5f, -6f, -8f, 10, 6, 15)
                .texOffs(48, 21).addBox(-6f, -2.5f, -9f, 12, 2, 17),
                PartPose.offsetAndRotation(0f, 24f, 0f, 0f, 0f, 0f));
        PartDefinition shell = body.addOrReplaceChild("shell", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -12f, -6.5f, 10, 12, 14)
                .texOffs(0, 40).addBox(-4.5f, -14f, -5f, 9, 2, 11)
                .texOffs(106, 13).addBox(-4.5f, -10.5f, 7.5f, 9, 9, 2)
                .texOffs(40, 40).addBox(-4f, -12.5f, -11f, 8, 3, 5)
                .texOffs(106, 29).addBox(-3.5f, -10.5f, -12f, 7, 2, 2),
                PartPose.offsetAndRotation(0f, -6f, 1f, 0f, 0f, 0f));
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(0, 26).addBox(-5f, -6f, -5f, 10, 7, 7)
                .texOffs(122, 10).addBox(-1f, -1.5f, -5.6f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 19.5f, -8.5f, 0f, 0f, 0f));
        PartDefinition eyeR = head.addOrReplaceChild("eye_r", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-3f, -3f, -0.8f, 6, 6, 1)
                .texOffs(110, 7).addBox(-2.5f, -2.5f, -1.3f, 5, 5, 1),
                PartPose.offsetAndRotation(-3.2f, -3f, -4.6f, 0f, 0.35f, 0f));
        PartDefinition eyeL = head.addOrReplaceChild("eye_l", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-3f, -3f, -0.8f, 6, 6, 1)
                .texOffs(110, 7).addBox(-2.5f, -2.5f, -1.3f, 5, 5, 1),
                PartPose.offsetAndRotation(3.2f, -3f, -4.6f, 0f, -0.35f, 0f));
        PartDefinition earR = head.addOrReplaceChild("ear_r", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5f, 0f, -0.5f, 5, 12, 1),
                PartPose.offsetAndRotation(-4f, -5.5f, -2f, 0.25f, 0.35f, 2.05f));
        PartDefinition earL = head.addOrReplaceChild("ear_l", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-2.5f, 0f, -0.5f, 5, 12, 1),
                PartPose.offsetAndRotation(4f, -5.5f, -2f, 0.25f, -0.35f, -2.05f));
        PartDefinition flr0 = root.addOrReplaceChild("flr0", CubeListBuilder.create()
                .texOffs(106, 24).addBox(-3f, -1f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(-5f, 21.5f, -5f, 0f, 0.55f, -0.1f));
        PartDefinition flr1 = flr0.addOrReplaceChild("flr1", CubeListBuilder.create()
                .texOffs(66, 40).addBox(-7f, -0.5f, -1.5f, 7, 1, 5),
                PartPose.offsetAndRotation(-3f, 0f, 0f, 0f, 0.15f, 0f));
        PartDefinition flr2 = flr1.addOrReplaceChild("flr2", CubeListBuilder.create()
                .texOffs(34, 26).addBox(-4f, -0.5f, -0.5f, 4, 1, 3),
                PartPose.offsetAndRotation(-7f, 0f, 0.5f, 0f, 0.3f, 0f));
        PartDefinition tlr0 = root.addOrReplaceChild("tlr0", CubeListBuilder.create()
                .texOffs(118, 24).addBox(-1f, -1f, 0f, 2, 2, 3),
                PartPose.offsetAndRotation(-2.5f, 22.5f, 6.5f, 0.1f, -0.25f, 0f));
        PartDefinition tlr1 = tlr0.addOrReplaceChild("tlr1", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tlr2 = tlr1.addOrReplaceChild("tlr2", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tlr3 = tlr2.addOrReplaceChild("tlr3", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tlr4 = tlr3.addOrReplaceChild("tlr4", CubeListBuilder.create()
                .texOffs(34, 30).addBox(-1.5f, -0.5f, 0f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tlr5 = tlr4.addOrReplaceChild("tlr5", CubeListBuilder.create()
                .texOffs(98, 17).addBox(-1f, -0.5f, 0f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tar0 = root.addOrReplaceChild("tar0", CubeListBuilder.create()
                .texOffs(118, 24).addBox(-1f, -1f, 0f, 2, 2, 3),
                PartPose.offsetAndRotation(-4f, 22.5f, 4.5f, 0.15f, -0.9f, 0f));
        PartDefinition tar1 = tar0.addOrReplaceChild("tar1", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.25f, 0f, 0f));
        PartDefinition tar2 = tar1.addOrReplaceChild("tar2", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 2.5f, 0.25f, 0f, 0f));
        PartDefinition tar3 = tar2.addOrReplaceChild("tar3", CubeListBuilder.create()
                .texOffs(122, 7).addBox(-0.5f, -0.5f, 0f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 2.5f, 0.25f, 0f, 0f));
        PartDefinition fll0 = root.addOrReplaceChild("fll0", CubeListBuilder.create()
                .texOffs(106, 24).addBox(0f, -1f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(5f, 21.5f, -5f, 0f, -0.55f, 0.1f));
        PartDefinition fll1 = fll0.addOrReplaceChild("fll1", CubeListBuilder.create()
                .texOffs(66, 40).addBox(0f, -0.5f, -1.5f, 7, 1, 5),
                PartPose.offsetAndRotation(3f, 0f, 0f, 0f, -0.15f, 0f));
        PartDefinition fll2 = fll1.addOrReplaceChild("fll2", CubeListBuilder.create()
                .texOffs(34, 26).addBox(0f, -0.5f, -0.5f, 4, 1, 3),
                PartPose.offsetAndRotation(7f, 0f, 0.5f, 0f, -0.3f, 0f));
        PartDefinition tll0 = root.addOrReplaceChild("tll0", CubeListBuilder.create()
                .texOffs(118, 24).addBox(-1f, -1f, 0f, 2, 2, 3),
                PartPose.offsetAndRotation(2.5f, 22.5f, 6.5f, 0.1f, 0.25f, 0f));
        PartDefinition tll1 = tll0.addOrReplaceChild("tll1", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tll2 = tll1.addOrReplaceChild("tll2", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tll3 = tll2.addOrReplaceChild("tll3", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tll4 = tll3.addOrReplaceChild("tll4", CubeListBuilder.create()
                .texOffs(34, 30).addBox(-1.5f, -0.5f, 0f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tll5 = tll4.addOrReplaceChild("tll5", CubeListBuilder.create()
                .texOffs(98, 17).addBox(-1f, -0.5f, 0f, 2, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.12f, 0f, 0f));
        PartDefinition tal0 = root.addOrReplaceChild("tal0", CubeListBuilder.create()
                .texOffs(118, 24).addBox(-1f, -1f, 0f, 2, 2, 3),
                PartPose.offsetAndRotation(4f, 22.5f, 4.5f, 0.15f, 0.9f, 0f));
        PartDefinition tal1 = tal0.addOrReplaceChild("tal1", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 3f, 0.25f, 0f, 0f));
        PartDefinition tal2 = tal1.addOrReplaceChild("tal2", CubeListBuilder.create()
                .texOffs(98, 13).addBox(-0.5f, -0.5f, 0f, 1, 1, 3, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 2.5f, 0.25f, 0f, 0f));
        PartDefinition tal3 = tal2.addOrReplaceChild("tal3", CubeListBuilder.create()
                .texOffs(122, 7).addBox(-0.5f, -0.5f, 0f, 1, 1, 2),
                PartPose.offsetAndRotation(0f, 0f, 2.5f, 0.25f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "shell" -> root.getChild("body").getChild("shell");
            case "head" -> root.getChild("head");
            case "eye_r" -> root.getChild("head").getChild("eye_r");
            case "eye_l" -> root.getChild("head").getChild("eye_l");
            case "ear_r" -> root.getChild("head").getChild("ear_r");
            case "ear_l" -> root.getChild("head").getChild("ear_l");
            case "flr0" -> root.getChild("flr0");
            case "flr1" -> root.getChild("flr0").getChild("flr1");
            case "flr2" -> root.getChild("flr0").getChild("flr1").getChild("flr2");
            case "tlr0" -> root.getChild("tlr0");
            case "tlr1" -> root.getChild("tlr0").getChild("tlr1");
            case "tlr2" -> root.getChild("tlr0").getChild("tlr1").getChild("tlr2");
            case "tlr3" -> root.getChild("tlr0").getChild("tlr1").getChild("tlr2").getChild("tlr3");
            case "tlr4" -> root.getChild("tlr0").getChild("tlr1").getChild("tlr2").getChild("tlr3").getChild("tlr4");
            case "tlr5" -> root.getChild("tlr0").getChild("tlr1").getChild("tlr2").getChild("tlr3").getChild("tlr4").getChild("tlr5");
            case "tar0" -> root.getChild("tar0");
            case "tar1" -> root.getChild("tar0").getChild("tar1");
            case "tar2" -> root.getChild("tar0").getChild("tar1").getChild("tar2");
            case "tar3" -> root.getChild("tar0").getChild("tar1").getChild("tar2").getChild("tar3");
            case "fll0" -> root.getChild("fll0");
            case "fll1" -> root.getChild("fll0").getChild("fll1");
            case "fll2" -> root.getChild("fll0").getChild("fll1").getChild("fll2");
            case "tll0" -> root.getChild("tll0");
            case "tll1" -> root.getChild("tll0").getChild("tll1");
            case "tll2" -> root.getChild("tll0").getChild("tll1").getChild("tll2");
            case "tll3" -> root.getChild("tll0").getChild("tll1").getChild("tll2").getChild("tll3");
            case "tll4" -> root.getChild("tll0").getChild("tll1").getChild("tll2").getChild("tll3").getChild("tll4");
            case "tll5" -> root.getChild("tll0").getChild("tll1").getChild("tll2").getChild("tll3").getChild("tll4").getChild("tll5");
            case "tal0" -> root.getChild("tal0");
            case "tal1" -> root.getChild("tal0").getChild("tal1");
            case "tal2" -> root.getChild("tal0").getChild("tal1").getChild("tal2");
            case "tal3" -> root.getChild("tal0").getChild("tal1").getChild("tal2").getChild("tal3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
