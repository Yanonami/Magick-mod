package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_spine_lash): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class SpineLashMesh
{
    private SpineLashMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -4f, -1f, 2, 13, 2)
                .texOffs(80, 0).addBox(-1.5f, 9f, -1.5f, 3, 2, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, 11f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-3f, -6f, -3f, 6, 5, 6)
                .texOffs(36, 0).addBox(-2f, -1f, -2.6f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, -4f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-2.6f, -4.5f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0.61086524f));
        PartDefinition s5 = s1.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(2.6f, -4.5f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition chain0 = s1.addOrReplaceChild("chain0", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, -0.13962634f));
        PartDefinition s8 = chain0.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s9 = chain0.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s10 = chain0.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain1 = chain0.addOrReplaceChild("chain1", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s11 = chain1.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(122, 2).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s12 = chain1.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1, new CubeDeformation(-0.01f)),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s13 = chain1.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, -6f, -0.5f, 1, 6, 1, new CubeDeformation(-0.01f)),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain2 = chain1.addOrReplaceChild("chain2", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s14 = chain2.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(118, 3).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s15 = chain2.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s16 = chain2.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(-0.02f)),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain3 = chain2.addOrReplaceChild("chain3", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s17 = chain3.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(104, 4).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s18 = chain3.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s19 = chain3.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(-0.03f)),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain4 = chain3.addOrReplaceChild("chain4", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s20 = chain4.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(108, 4).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s21 = chain4.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.04f)),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s22 = chain4.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.04f)),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain5 = chain4.addOrReplaceChild("chain5", CubeListBuilder.create()
                .texOffs(52, 0).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s23 = chain5.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(112, 4).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s24 = chain5.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.049999997f)),
                PartPose.offsetAndRotation(-1.2f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s25 = chain5.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.049999997f)),
                PartPose.offsetAndRotation(1.2f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain6 = chain5.addOrReplaceChild("chain6", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s26 = chain6.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s27 = chain6.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(-0.8f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s28 = chain6.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.06f)),
                PartPose.offsetAndRotation(0.8f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain7 = chain6.addOrReplaceChild("chain7", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s29 = chain7.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(80, 5).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s30 = chain7.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.07f)),
                PartPose.offsetAndRotation(-0.8f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s31 = chain7.addOrReplaceChild("s31", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.07f)),
                PartPose.offsetAndRotation(0.8f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition chain8 = chain7.addOrReplaceChild("chain8", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -3.7f, 0f, 0f, 0f, 0.061086524f));
        PartDefinition s32 = chain8.addOrReplaceChild("s32", CubeListBuilder.create()
                .texOffs(84, 5).addBox(-0.5f, -1f, -0.5f, 1, 1, 1, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition s33 = chain8.addOrReplaceChild("s33", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.08f)),
                PartPose.offsetAndRotation(-0.8f, -1f, 0f, 0f, 0f, -1.012291f));
        PartDefinition s34 = chain8.addOrReplaceChild("s34", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.08f)),
                PartPose.offsetAndRotation(0.8f, -1f, 0f, 0f, 0f, 1.012291f));
        PartDefinition s35 = chain8.addOrReplaceChild("s35", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-1.5f, -5f, -0.5f, 3, 5, 1),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, 0f));
        PartDefinition s36 = s35.addOrReplaceChild("s36", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "s1" -> root.getChild("weapon").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("s1").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s1").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s1").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s1").getChild("s5").getChild("s6").getChild("s7");
            case "chain0" -> root.getChild("weapon").getChild("s1").getChild("chain0");
            case "s8" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("s10");
            case "chain1" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1");
            case "s11" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("s13");
            case "chain2" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2");
            case "s14" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("s16");
            case "chain3" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3");
            case "s17" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("s19");
            case "chain4" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4");
            case "s20" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("s22");
            case "chain5" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5");
            case "s23" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("s25");
            case "chain6" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6");
            case "s26" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s28");
            case "chain7" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7");
            case "s29" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("s29");
            case "s30" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("s30");
            case "s31" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("s31");
            case "chain8" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("chain8");
            case "s32" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("chain8").getChild("s32");
            case "s33" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("chain8").getChild("s33");
            case "s34" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("chain8").getChild("s34");
            case "s35" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("chain8").getChild("s35");
            case "s36" -> root.getChild("weapon").getChild("s1").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("chain7").getChild("chain8").getChild("s35").getChild("s36");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
