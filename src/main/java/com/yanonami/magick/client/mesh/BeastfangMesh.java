package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_beastfang): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class BeastfangMesh
{
    private BeastfangMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -4f, -1f, 2, 13, 2)
                .texOffs(92, 0).addBox(-1.5f, 9f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-4f, -2f, -2f, 8, 2, 4)
                .texOffs(116, 0).addBox(-1.5f, -2.2f, -2.3f, 1, 1, 1)
                .texOffs(120, 0).addBox(0.5f, -2.2f, -2.3f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-3.4f, -1.6f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s2 = s0.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-2.3f, -1.6f, 0f, 0f, 0f, -0.31415927f));
        PartDefinition s3 = s0.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1.2f, -1.6f, 0f, 0f, 0f, -0.10471976f));
        PartDefinition s4 = s0.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(3.4f, -1.6f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s5 = s0.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(2.3f, -1.6f, 0f, 0f, 0f, 0.31415927f));
        PartDefinition s6 = s0.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1.2f, -1.6f, 0f, 0f, 0f, 0.10471976f));
        PartDefinition s7 = s0.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3f, -4f, -1f, 6, 4, 2),
                PartPose.offsetAndRotation(0.5f, -2f, 0f, 0f, 0f, 0.05235988f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3f, -4f, -1f, 6, 4, 2, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-3f, -4f, -1f, 6, 4, 2, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2.5f, -4f, -1f, 5, 4, 2, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(62, 0).addBox(-2f, -4f, -1f, 4, 4, 2, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-1.5f, -4f, -1f, 3, 4, 2, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -4f, -1f, 2, 4, 2, new CubeDeformation(-0.028f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, -0.05235988f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, -0.20943952f));
        PartDefinition s16 = s0.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3f, -5f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition s17 = s0.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.15f, -9.4f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition s18 = s0.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.3f, -13.8f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition s19 = s0.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.45f, -18.2f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition s20 = s0.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-3.6f, -22.6f, 0f, 0f, 0f, -0.9599311f));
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
            case "s2" -> root.getChild("weapon").getChild("s0").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s0").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s0").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s0").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12").getChild("s13").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s0").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s0").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s0").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s0").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s0").getChild("s20");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
