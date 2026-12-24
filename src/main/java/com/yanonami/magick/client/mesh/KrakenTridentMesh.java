package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_kraken_trident): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class KrakenTridentMesh
{
    private KrakenTridentMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -20f, -1f, 2, 32, 2)
                .texOffs(30, 0).addBox(-1.5f, -18f, -1.5f, 3, 1, 3)
                .texOffs(30, 0).addBox(-1.5f, -6f, -1.5f, 3, 1, 3)
                .texOffs(30, 0).addBox(-1.5f, 6f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-4f, -3f, -1.5f, 8, 3, 3)
                .texOffs(70, 0).addBox(-1f, -2.5f, -1.8f, 2, 2, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(0f, -20f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.003f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.006f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.009f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s6 = s0.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-3.4f, -2.5f, 0f, 0f, 0f, -0.20943952f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.10471976f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.10471976f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.10471976f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.6981317f));
        PartDefinition chain4 = s0.addOrReplaceChild("chain4", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-4f, -1f, 0f, 0f, 0f, -2.6179938f));
        PartDefinition chain5 = chain4.addOrReplaceChild("chain5", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition chain6 = chain5.addOrReplaceChild("chain6", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition chain7 = chain6.addOrReplaceChild("chain7", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition s11 = s0.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(3.4f, -2.5f, 0f, 0f, 0f, 0.20943952f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.10471976f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.10471976f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.10471976f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, -0.6981317f));
        PartDefinition chain0 = s0.addOrReplaceChild("chain0", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(4f, -1f, 0f, 0f, 0f, 2.6179938f));
        PartDefinition chain1 = chain0.addOrReplaceChild("chain1", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition chain2 = chain1.addOrReplaceChild("chain2", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition chain3 = chain2.addOrReplaceChild("chain3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0.2617994f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(3f, -30f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "s1" -> root.getChild("weapon").getChild("s0").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s6").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s6").getChild("s7").getChild("s8").getChild("s9").getChild("s10");
            case "chain4" -> root.getChild("weapon").getChild("s0").getChild("chain4");
            case "chain5" -> root.getChild("weapon").getChild("s0").getChild("chain4").getChild("chain5");
            case "chain6" -> root.getChild("weapon").getChild("s0").getChild("chain4").getChild("chain5").getChild("chain6");
            case "chain7" -> root.getChild("weapon").getChild("s0").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("s11").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s0").getChild("s11").getChild("s12").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s0").getChild("s11").getChild("s12").getChild("s13").getChild("s14").getChild("s15");
            case "chain0" -> root.getChild("weapon").getChild("s0").getChild("chain0");
            case "chain1" -> root.getChild("weapon").getChild("s0").getChild("chain0").getChild("chain1");
            case "chain2" -> root.getChild("weapon").getChild("s0").getChild("chain0").getChild("chain1").getChild("chain2");
            case "chain3" -> root.getChild("weapon").getChild("s0").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
