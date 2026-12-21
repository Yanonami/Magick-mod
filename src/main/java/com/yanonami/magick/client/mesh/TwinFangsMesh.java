package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_twin_fangs): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class TwinFangsMesh
{
    private TwinFangsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -3f, -1f, 2, 7, 2)
                .texOffs(68, 0).addBox(-1.5f, -4f, -1.5f, 3, 1, 3)
                .texOffs(68, 0).addBox(-1.5f, 4f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2),
                PartPose.offsetAndRotation(0f, -11.4f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = weapon.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.99847f, -10.750658f, 0f, 0f, 0f, 0.62831855f));
        PartDefinition s2 = weapon.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2),
                PartPose.offsetAndRotation(3.2335923f, -9.050657f, 0f, 0f, 0f, 1.2566371f));
        PartDefinition s3 = weapon.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(3.233592f, -6.9493423f, 0f, 0f, 0f, 1.8849556f));
        PartDefinition s4 = weapon.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2),
                PartPose.offsetAndRotation(1.9984697f, -5.249342f, 0f, 0f, 0f, 2.5132742f));
        PartDefinition s5 = weapon.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-2.9723745E-7f, -4.6f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s6 = weapon.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2),
                PartPose.offsetAndRotation(-1.9984702f, -5.2493424f, 0f, 0f, 0f, 3.7699113f));
        PartDefinition s7 = weapon.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-3.233592f, -6.949342f, 0f, 0f, 0f, 4.3982296f));
        PartDefinition s8 = weapon.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2),
                PartPose.offsetAndRotation(-3.233592f, -9.050658f, 0f, 0f, 0f, 5.0265484f));
        PartDefinition s9 = weapon.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(102, 0).addBox(-1.5f, -0.5f, -1f, 3, 1, 2, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.9984701f, -10.750658f, 0f, 0f, 0f, 5.6548667f));
        PartDefinition s10 = weapon.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-1.3680806f, -4.2412295f, 0f, 0f, 0f, 3.4906585f));
        PartDefinition s11 = weapon.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.2766085f, -5.7056947f, 0f, 0f, 0f, 4.101524f));
        PartDefinition s12 = weapon.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(102, 3).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-4f, -8f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s13 = weapon.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(106, 3).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.2766085f, -10.294306f, 0f, 0f, 0f, 5.323254f));
        PartDefinition s14 = weapon.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(110, 3).addBox(-0.5f, -2f, -0.5f, 1, 2, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-1.3680815f, -11.75877f, 0f, 0f, 0f, 5.934119f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -1f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(0f, -8f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s15 = weapon.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-2.5f, -6f, -0.5f, 5, 6, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, -11.6f, 0f, 0f, 0f, 0f));
        PartDefinition s16 = s15.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-3.5f, -6f, -0.5f, 7, 6, 1, new CubeDeformation(0.08f)),
                PartPose.offsetAndRotation(0f, -5.8f, 0f, 0f, 0f, 0f));
        PartDefinition s17 = s15.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2.5f, -5f, -0.5f, 5, 5, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(0f, -11.6f, 0f, 0f, 0f, 0f));
        PartDefinition s18 = s15.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(56, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1),
                PartPose.offsetAndRotation(0f, -16.4f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = s15.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -20.2f, 0f, 0f, 0f, 0f));
        PartDefinition s20 = s15.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(64, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1),
                PartPose.offsetAndRotation(3f, -7f, 0f, 0f, 0f, 0.6981317f));
        PartDefinition chain0 = weapon.addOrReplaceChild("chain0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, -0.61086524f));
        PartDefinition s21 = chain0.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition chain1 = chain0.addOrReplaceChild("chain1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 2.3f, 0f, 0f, 0f, -0.4537856f));
        PartDefinition s22 = chain1.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition chain2 = chain1.addOrReplaceChild("chain2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 2.3f, 0f, 0f, 0f, -0.4537856f));
        PartDefinition s23 = chain2.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition chain3 = chain2.addOrReplaceChild("chain3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 2.3f, 0f, 0f, 0f, -0.4537856f));
        PartDefinition s24 = chain3.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition chain4 = chain3.addOrReplaceChild("chain4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 2.3f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s25 = chain4.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition chain5 = chain4.addOrReplaceChild("chain5", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 2.3f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s26 = chain5.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 1.5707964f, 0f));
        PartDefinition chain6 = chain5.addOrReplaceChild("chain6", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 2.3f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s27 = chain6.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(98, 0).addBox(-1f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f))
                .texOffs(98, 0).addBox(0f, 0f, -0.5f, 1, 3, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s28 = chain6.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1f, -1f, -1f, 2, 1, 2, new CubeDeformation(0.1f))
                .texOffs(48, 0).addBox(-1.5f, -5f, -0.5f, 3, 5, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(0f, 2.6f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s29 = s28.addOrReplaceChild("s29", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0f, 0f, 0f));
        PartDefinition s30 = s28.addOrReplaceChild("s30", CubeListBuilder.create()
                .texOffs(114, 3).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, -7.6f, 0f, 0f, 0f, 0f));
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
            case "s2" -> root.getChild("weapon").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s14");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "s15" -> root.getChild("weapon").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s15").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s15").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s15").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s15").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s15").getChild("s20");
            case "chain0" -> root.getChild("weapon").getChild("chain0");
            case "s21" -> root.getChild("weapon").getChild("chain0").getChild("s21");
            case "chain1" -> root.getChild("weapon").getChild("chain0").getChild("chain1");
            case "s22" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("s22");
            case "chain2" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2");
            case "s23" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("s23");
            case "chain3" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3");
            case "s24" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("s24");
            case "chain4" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4");
            case "s25" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("s25");
            case "chain5" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5");
            case "s26" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("s26");
            case "chain6" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6");
            case "s27" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s28");
            case "s29" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s28").getChild("s29");
            case "s30" -> root.getChild("weapon").getChild("chain0").getChild("chain1").getChild("chain2").getChild("chain3").getChild("chain4").getChild("chain5").getChild("chain6").getChild("s28").getChild("s30");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
