package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (velmorath_rift): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class VelmorathRiftMesh
{
    private VelmorathRiftMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-60f, -115f, -1f, 120, 230, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition barb0 = all.addOrReplaceChild("barb0", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(33.137047f, -110.57692f, 1f, 0f, 0f, -1.2217305f));
        PartDefinition barb1 = all.addOrReplaceChild("barb1", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(51.171497f, -101.73077f, 1f, 0f, 0f, 1.5983766f));
        PartDefinition barb2 = all.addOrReplaceChild("barb2", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(24.650896f, -92.88461f, -1f, 0f, 0f, -0.8414338f));
        PartDefinition barb3 = all.addOrReplaceChild("barb3", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(55.600075f, -84.03846f, -1f, 0f, 0f, 1.229067f));
        PartDefinition barb4 = all.addOrReplaceChild("barb4", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(15.256963f, -75.19231f, 1f, 0f, 0f, -1.5946196f));
        PartDefinition barb5 = all.addOrReplaceChild("barb5", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(54.468952f, -66.34615f, 1f, 0f, 0f, 0.8378908f));
        PartDefinition barb6 = all.addOrReplaceChild("barb6", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(3.1307852f, -57.5f, -1f, 0f, 0f, -1.2364013f));
        PartDefinition barb7 = all.addOrReplaceChild("barb7", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(48.156425f, -48.653847f, -1f, 0f, 0f, 1.5907571f));
        PartDefinition barb8 = all.addOrReplaceChild("barb8", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(-11.040231f, -39.807693f, 1f, 0f, 0f, -0.8344563f));
        PartDefinition barb9 = all.addOrReplaceChild("barb9", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(38.56636f, -30.961538f, 1f, 0f, 0f, 1.2437315f));
        PartDefinition barb10 = all.addOrReplaceChild("barb10", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(-24.936049f, -22.115385f, -1f, 0f, 0f, -1.5867903f));
        PartDefinition barb11 = all.addOrReplaceChild("barb11", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(28.506947f, -13.269231f, -1f, 0f, 0f, 0.8311313f));
        PartDefinition barb12 = all.addOrReplaceChild("barb12", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(-35.806713f, -4.423077f, 1f, 0f, 0f, -1.2510555f));
        PartDefinition barb13 = all.addOrReplaceChild("barb13", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(20.474056f, 4.423077f, 1f, 0f, 0f, 1.5827204f));
        PartDefinition barb14 = all.addOrReplaceChild("barb14", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(-41.783417f, 13.269231f, -1f, 0f, 0f, -0.82791674f));
        PartDefinition barb15 = all.addOrReplaceChild("barb15", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(15.528027f, 22.115385f, -1f, 0f, 0f, 1.2583712f));
        PartDefinition barb16 = all.addOrReplaceChild("barb16", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(-42.752594f, 30.961538f, 1f, 0f, 0f, -1.5785483f));
        PartDefinition barb17 = all.addOrReplaceChild("barb17", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(12.809666f, 39.807693f, 1f, 0f, 0f, 0.8248135f));
        PartDefinition barb18 = all.addOrReplaceChild("barb18", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(-40.403973f, 48.653847f, -1f, 0f, 0f, -1.2656766f));
        PartDefinition barb19 = all.addOrReplaceChild("barb19", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(9.92227f, 57.5f, -1f, 0f, 0f, 1.5742754f));
        PartDefinition barb20 = all.addOrReplaceChild("barb20", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(-37.42653f, 66.34615f, 1f, 0f, 0f, -0.8218225f));
        PartDefinition barb21 = all.addOrReplaceChild("barb21", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(3.9903347f, 75.19231f, 1f, 0f, 0f, 1.2729695f));
        PartDefinition barb22 = all.addOrReplaceChild("barb22", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(-36.193966f, 84.03846f, -1f, 0f, 0f, -1.5699028f));
        PartDefinition barb23 = all.addOrReplaceChild("barb23", CubeListBuilder.create()
                .texOffs(494, 27).addBox(-2f, -20f, -0.5f, 4, 20, 1),
                PartPose.offsetAndRotation(-7.1508727f, 92.88461f, -1f, 0f, 0f, 0.8189446f));
        PartDefinition barb24 = all.addOrReplaceChild("barb24", CubeListBuilder.create()
                .texOffs(490, 79).addBox(-2f, -12f, -0.5f, 4, 12, 1),
                PartPose.offsetAndRotation(-37.41634f, 101.73077f, 1f, 0f, 0f, -1.2802479f));
        PartDefinition barb25 = all.addOrReplaceChild("barb25", CubeListBuilder.create()
                .texOffs(480, 79).addBox(-2f, -16f, -0.5f, 4, 16, 1),
                PartPose.offsetAndRotation(-24.521284f, 110.57692f, 1f, 0f, 0f, 1.5654317f));
        PartDefinition rune0 = root.addOrReplaceChild("rune0", CubeListBuilder.create()
                .texOffs(494, 48).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune1 = root.addOrReplaceChild("rune1", CubeListBuilder.create()
                .texOffs(298, 52).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune2 = root.addOrReplaceChild("rune2", CubeListBuilder.create()
                .texOffs(316, 52).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune3 = root.addOrReplaceChild("rune3", CubeListBuilder.create()
                .texOffs(316, 87).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune4 = root.addOrReplaceChild("rune4", CubeListBuilder.create()
                .texOffs(440, 104).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune5 = root.addOrReplaceChild("rune5", CubeListBuilder.create()
                .texOffs(458, 104).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune6 = root.addOrReplaceChild("rune6", CubeListBuilder.create()
                .texOffs(244, 106).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rune7 = root.addOrReplaceChild("rune7", CubeListBuilder.create()
                .texOffs(262, 106).addBox(-4f, -3.5f, -0.5f, 8, 7, 1, new CubeDeformation(-0.25f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition eye0 = all.addOrReplaceChild("eye0", CubeListBuilder.create()
                .texOffs(418, 83).addBox(-15f, -10f, -0.5f, 30, 20, 1),
                PartPose.offsetAndRotation(28f, -91f, -1.5f, 0f, 0f, -0.5934119f));
        PartDefinition iris0 = eye0.addOrReplaceChild("iris0", CubeListBuilder.create()
                .texOffs(480, 96).addBox(-6f, -6f, -0.5f, 12, 12, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye1 = all.addOrReplaceChild("eye1", CubeListBuilder.create()
                .texOffs(298, 60).addBox(-9f, -13f, -0.5f, 18, 26, 1),
                PartPose.offsetAndRotation(44f, -57f, -1.5f, 0f, 0f, -0.34906584f));
        PartDefinition iris1 = eye1.addOrReplaceChild("iris1", CubeListBuilder.create()
                .texOffs(286, 102).addBox(-5f, -5f, -0.5f, 10, 10, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye2 = all.addOrReplaceChild("eye2", CubeListBuilder.create()
                .texOffs(416, 31).addBox(-19f, -14f, -0.5f, 38, 28, 1),
                PartPose.offsetAndRotation(14f, -53f, -1.5f, 0f, 0f, -0.2443461f));
        PartDefinition iris2 = eye2.addOrReplaceChild("iris2", CubeListBuilder.create()
                .texOffs(244, 85).addBox(-10f, -10f, -0.5f, 20, 20, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye3 = all.addOrReplaceChild("eye3", CubeListBuilder.create()
                .texOffs(244, 0).addBox(-22f, -17f, -0.5f, 44, 34, 1),
                PartPose.offsetAndRotation(-16f, -29f, -1.5f, 0f, 0f, -0.4537856f));
        PartDefinition iris3 = eye3.addOrReplaceChild("iris3", CubeListBuilder.create()
                .texOffs(244, 35).addBox(-13f, -13f, -0.5f, 26, 26, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye4 = all.addOrReplaceChild("eye4", CubeListBuilder.create()
                .texOffs(334, 0).addBox(-15f, -15f, -0.5f, 30, 30, 1),
                PartPose.offsetAndRotation(25f, -11f, -1.5f, 0f, 0f, 0.41887903f));
        PartDefinition iris4 = eye4.addOrReplaceChild("iris4", CubeListBuilder.create()
                .texOffs(244, 62).addBox(-11f, -11f, -0.5f, 22, 22, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye5 = all.addOrReplaceChild("eye5", CubeListBuilder.create()
                .texOffs(336, 60).addBox(-20f, -12f, -0.5f, 40, 24, 1),
                PartPose.offsetAndRotation(-5f, 9f, -1.5f, 0f, 0f, -0.4886922f));
        PartDefinition iris5 = eye5.addOrReplaceChild("iris5", CubeListBuilder.create()
                .texOffs(298, 35).addBox(-8f, -8f, -0.5f, 16, 16, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye6 = all.addOrReplaceChild("eye6", CubeListBuilder.create()
                .texOffs(396, 0).addBox(-11f, -15f, -0.5f, 22, 30, 1),
                PartPose.offsetAndRotation(-38f, 13f, -1.5f, 0f, 0f, 0.2443461f));
        PartDefinition iris6 = eye6.addOrReplaceChild("iris6", CubeListBuilder.create()
                .texOffs(378, 85).addBox(-7f, -7f, -0.5f, 14, 14, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye7 = all.addOrReplaceChild("eye7", CubeListBuilder.create()
                .texOffs(334, 31).addBox(-20f, -14f, -0.5f, 40, 28, 1),
                PartPose.offsetAndRotation(-20f, 41f, -1.5f, 0f, 0f, -0.38397244f));
        PartDefinition iris7 = eye7.addOrReplaceChild("iris7", CubeListBuilder.create()
                .texOffs(336, 85).addBox(-10f, -10f, -0.5f, 20, 20, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye8 = all.addOrReplaceChild("eye8", CubeListBuilder.create()
                .texOffs(442, 0).addBox(-15f, -13f, -0.5f, 30, 26, 1),
                PartPose.offsetAndRotation(10f, 49f, -1.5f, 0f, 0f, 0.5235988f));
        PartDefinition iris8 = eye8.addOrReplaceChild("iris8", CubeListBuilder.create()
                .texOffs(472, 60).addBox(-9f, -9f, -0.5f, 18, 18, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye9 = all.addOrReplaceChild("eye9", CubeListBuilder.create()
                .texOffs(418, 60).addBox(-13f, -11f, -0.5f, 26, 22, 1),
                PartPose.offsetAndRotation(-36f, 69f, -1.5f, 0f, 0f, -0.5235988f));
        PartDefinition iris9 = eye9.addOrReplaceChild("iris9", CubeListBuilder.create()
                .texOffs(286, 87).addBox(-7f, -7f, -0.5f, 14, 14, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        PartDefinition eye10 = all.addOrReplaceChild("eye10", CubeListBuilder.create()
                .texOffs(378, 104).addBox(-15f, -9f, -0.5f, 30, 18, 1),
                PartPose.offsetAndRotation(-14f, 82f, -1.5f, 0f, 0f, -0.31415927f));
        PartDefinition iris10 = eye10.addOrReplaceChild("iris10", CubeListBuilder.create()
                .texOffs(308, 102).addBox(-5f, -5f, -0.5f, 10, 10, 1),
                PartPose.offsetAndRotation(0f, 0f, -1f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 512, 512);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "barb0" -> root.getChild("all").getChild("barb0");
            case "barb1" -> root.getChild("all").getChild("barb1");
            case "barb2" -> root.getChild("all").getChild("barb2");
            case "barb3" -> root.getChild("all").getChild("barb3");
            case "barb4" -> root.getChild("all").getChild("barb4");
            case "barb5" -> root.getChild("all").getChild("barb5");
            case "barb6" -> root.getChild("all").getChild("barb6");
            case "barb7" -> root.getChild("all").getChild("barb7");
            case "barb8" -> root.getChild("all").getChild("barb8");
            case "barb9" -> root.getChild("all").getChild("barb9");
            case "barb10" -> root.getChild("all").getChild("barb10");
            case "barb11" -> root.getChild("all").getChild("barb11");
            case "barb12" -> root.getChild("all").getChild("barb12");
            case "barb13" -> root.getChild("all").getChild("barb13");
            case "barb14" -> root.getChild("all").getChild("barb14");
            case "barb15" -> root.getChild("all").getChild("barb15");
            case "barb16" -> root.getChild("all").getChild("barb16");
            case "barb17" -> root.getChild("all").getChild("barb17");
            case "barb18" -> root.getChild("all").getChild("barb18");
            case "barb19" -> root.getChild("all").getChild("barb19");
            case "barb20" -> root.getChild("all").getChild("barb20");
            case "barb21" -> root.getChild("all").getChild("barb21");
            case "barb22" -> root.getChild("all").getChild("barb22");
            case "barb23" -> root.getChild("all").getChild("barb23");
            case "barb24" -> root.getChild("all").getChild("barb24");
            case "barb25" -> root.getChild("all").getChild("barb25");
            case "rune0" -> root.getChild("rune0");
            case "rune1" -> root.getChild("rune1");
            case "rune2" -> root.getChild("rune2");
            case "rune3" -> root.getChild("rune3");
            case "rune4" -> root.getChild("rune4");
            case "rune5" -> root.getChild("rune5");
            case "rune6" -> root.getChild("rune6");
            case "rune7" -> root.getChild("rune7");
            case "eye0" -> root.getChild("all").getChild("eye0");
            case "iris0" -> root.getChild("all").getChild("eye0").getChild("iris0");
            case "eye1" -> root.getChild("all").getChild("eye1");
            case "iris1" -> root.getChild("all").getChild("eye1").getChild("iris1");
            case "eye2" -> root.getChild("all").getChild("eye2");
            case "iris2" -> root.getChild("all").getChild("eye2").getChild("iris2");
            case "eye3" -> root.getChild("all").getChild("eye3");
            case "iris3" -> root.getChild("all").getChild("eye3").getChild("iris3");
            case "eye4" -> root.getChild("all").getChild("eye4");
            case "iris4" -> root.getChild("all").getChild("eye4").getChild("iris4");
            case "eye5" -> root.getChild("all").getChild("eye5");
            case "iris5" -> root.getChild("all").getChild("eye5").getChild("iris5");
            case "eye6" -> root.getChild("all").getChild("eye6");
            case "iris6" -> root.getChild("all").getChild("eye6").getChild("iris6");
            case "eye7" -> root.getChild("all").getChild("eye7");
            case "iris7" -> root.getChild("all").getChild("eye7").getChild("iris7");
            case "eye8" -> root.getChild("all").getChild("eye8");
            case "iris8" -> root.getChild("all").getChild("eye8").getChild("iris8");
            case "eye9" -> root.getChild("all").getChild("eye9");
            case "iris9" -> root.getChild("all").getChild("eye9").getChild("iris9");
            case "eye10" -> root.getChild("all").getChild("eye10");
            case "iris10" -> root.getChild("all").getChild("eye10").getChild("iris10");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
