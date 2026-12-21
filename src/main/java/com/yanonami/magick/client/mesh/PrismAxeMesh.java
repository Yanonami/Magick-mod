package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_prism_axe): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class PrismAxeMesh
{
    private PrismAxeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -22f, -1f, 2, 34, 2)
                .texOffs(78, 10).addBox(-1.5f, -10f, -1.5f, 3, 1, 3)
                .texOffs(78, 10).addBox(-1.5f, 0f, -1.5f, 3, 1, 3)
                .texOffs(78, 10).addBox(-1.5f, 9f, -1.5f, 3, 1, 3)
                .texOffs(94, 7).addBox(-1.5f, 12f, -1.5f, 3, 2, 3)
                .texOffs(78, 0).addBox(-2f, -20f, -2f, 4, 6, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(106, 7).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, -22f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 0.6806784f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s3 = weapon.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(18, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.13f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 0.9773844f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2, new CubeDeformation(0.03f)),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s5 = weapon.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 1.2740904f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s7 = weapon.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.13f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2, new CubeDeformation(0.03f)),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s9 = weapon.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 1.8675023f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s11 = weapon.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.13f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 2.1642082f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2, new CubeDeformation(0.03f)),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s13 = weapon.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-2f, -11f, -0.5f, 4, 11, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(1.2f, -17f, 0f, 0f, 0f, 2.4609141f));
        PartDefinition s14 = s13.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(110, 7).addBox(-2.5f, -2f, -1f, 5, 2, 2),
                PartPose.offsetAndRotation(0f, -10.8f, 0f, 0f, 0f, 0f));
        PartDefinition s15 = weapon.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-1.5f, -6f, -0.5f, 3, 6, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-1.2f, -17f, 0f, 0f, 0f, -2.0682151f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5f, -2f, -1f, 3, 2, 2),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, 0f));
        PartDefinition s17 = weapon.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -6f, -0.5f, 3, 6, 1, new CubeDeformation(0.13f)),
                PartPose.offsetAndRotation(-1.2f, -17f, 0f, 0f, 0f, -1.7366027f));
        PartDefinition s18 = s17.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5f, -2f, -1f, 3, 2, 2, new CubeDeformation(0.03f)),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = weapon.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(110, 0).addBox(-1.5f, -6f, -0.5f, 3, 6, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-1.2f, -17f, 0f, 0f, 0f, -1.4049901f));
        PartDefinition s20 = s19.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5f, -2f, -1f, 3, 2, 2),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, 0f));
        PartDefinition s21 = weapon.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-1.5f, -6f, -0.5f, 3, 6, 1, new CubeDeformation(0.13f)),
                PartPose.offsetAndRotation(-1.2f, -17f, 0f, 0f, 0f, -1.0733775f));
        PartDefinition s22 = s21.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(110, 11).addBox(-1.5f, -2f, -1f, 3, 2, 2, new CubeDeformation(0.03f)),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, 0f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(124, 7).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(15f, -27f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit1 = weapon.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(124, 9).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(13f, -6f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit2 = weapon.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(90, 10).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(16f, -16f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit3 = weapon.addOrReplaceChild("orbit3", CubeListBuilder.create()
                .texOffs(120, 11).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(-10f, -23f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit4 = weapon.addOrReplaceChild("orbit4", CubeListBuilder.create()
                .texOffs(124, 11).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.25f)),
                PartPose.offsetAndRotation(8f, -31f, 0f, 0f, 0f, 0.7853982f));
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
            case "s3" -> root.getChild("weapon").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s3").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s11").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s13").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s17").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s19").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s21").getChild("s22");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "orbit1" -> root.getChild("weapon").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("orbit2");
            case "orbit3" -> root.getChild("weapon").getChild("orbit3");
            case "orbit4" -> root.getChild("weapon").getChild("orbit4");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
