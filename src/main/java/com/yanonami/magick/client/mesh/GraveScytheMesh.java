package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_grave_scythe): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class GraveScytheMesh
{
    private GraveScytheMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -24f, -1f, 2, 36, 2),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(42, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, 12f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-3f, -5f, -3f, 6, 5, 6),
                PartPose.offsetAndRotation(0f, -24f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1),
                PartPose.offsetAndRotation(3f, -3f, 0f, 0f, 0f, 1.6057029f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.38397244f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.38397244f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.38397244f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(50, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.38397244f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.38397244f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.38397244f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s10 = weapon.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1f, -18f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s12 = weapon.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1f, -18f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s14 = weapon.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1f, -14f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s15 = s14.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s16 = weapon.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1f, -14f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s17 = s16.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s18 = weapon.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1f, -10f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s19 = s18.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s20 = weapon.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1f, -10f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s21 = s20.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition s22 = weapon.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(-1f, -6f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s23 = s22.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, -0.5235988f));
        PartDefinition s24 = weapon.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(1f, -6f, 0f, 0f, 0f, 1.2217305f));
        PartDefinition s25 = s24.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -1.4f, 0f, 0f, 0f, 0.5235988f));
        PartDefinition orbit0 = s1.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-3.75f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition orbit1 = s1.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.25f, -9f, 0f, 0f, 0f, 0f));
        PartDefinition orbit2 = s1.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1.25f, -7f, 0f, 0f, 0f, 0f));
        PartDefinition orbit3 = s1.addOrReplaceChild("orbit3", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(3.75f, -9f, 0f, 0f, 0f, 0f));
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
            case "s5" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s14").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s16").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s18").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s20").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("s22").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("s24").getChild("s25");
            case "orbit0" -> root.getChild("weapon").getChild("s1").getChild("orbit0");
            case "orbit1" -> root.getChild("weapon").getChild("s1").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("s1").getChild("orbit2");
            case "orbit3" -> root.getChild("weapon").getChild("s1").getChild("orbit3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
