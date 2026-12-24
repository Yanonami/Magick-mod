package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_twin_volts): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class TwinVoltsMesh
{
    private TwinVoltsMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -1f, -1f, 2, 8, 2)
                .texOffs(20, 0).addBox(-3f, -2f, -1.5f, 6, 1, 3),
                PartPose.offsetAndRotation(0f, -3f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.003f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.006f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(54, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.009f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-0.5f, -1f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1f, -1f, -1f, 2, 8, 2)
                .texOffs(20, 0).addBox(-3f, -2f, -1.5f, 6, 1, 3),
                PartPose.offsetAndRotation(8f, -4f, 0f, 0f, 0f, 3.4906585f));
        PartDefinition s7 = orbit0.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(46, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(46, 0).addBox(-1.5f, -3f, -0.5f, 3, 3, 1, new CubeDeformation(-0.003f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.006f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.009f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(70, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -2.98f, 0f, 0f, 0f, 0f));
        PartDefinition s12 = s11.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-0.5f, -1f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -2.8f, 0f, 0f, 0f, 0f));
        PartDefinition chain0 = weapon.addOrReplaceChild("chain0", CubeListBuilder.create()
                .texOffs(16, 0).addBox(-0.5f, 0f, -0.5f, 1, 4, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(0f, 5f, 0f, 0f, 0f, 0.17453292f));
        PartDefinition chain1 = chain0.addOrReplaceChild("chain1", CubeListBuilder.create()
                .texOffs(74, 0).addBox(-1f, 0f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(0f, 3.6f, 0f, 0f, 0f, -0.17453292f));
        PartDefinition orbit1 = weapon.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-3f, -16f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit2 = weapon.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -17f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition orbit3 = weapon.addOrReplaceChild("orbit3", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(3f, -18f, 0f, 0f, 0f, 0.7853982f));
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
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "s7" -> root.getChild("weapon").getChild("orbit0").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("orbit0").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("orbit0").getChild("s7").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("orbit0").getChild("s7").getChild("s8").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("orbit0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("orbit0").getChild("s7").getChild("s8").getChild("s9").getChild("s10").getChild("s11").getChild("s12");
            case "chain0" -> root.getChild("weapon").getChild("chain0");
            case "chain1" -> root.getChild("weapon").getChild("chain0").getChild("chain1");
            case "orbit1" -> root.getChild("weapon").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("orbit2");
            case "orbit3" -> root.getChild("weapon").getChild("orbit3");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
