package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_void_glaive): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class VoidGlaiveMesh
{
    private VoidGlaiveMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -18f, -1f, 2, 30, 2)
                .texOffs(72, 0).addBox(-1.5f, -16f, -1.5f, 3, 1, 3)
                .texOffs(72, 0).addBox(-1.5f, -4f, -1.5f, 3, 1, 3)
                .texOffs(72, 0).addBox(-1.5f, 8f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-2f, -4f, -2f, 4, 4, 4)
                .texOffs(98, 0).addBox(-1f, -3f, -2.3f, 2, 2, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(0f, -18f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2.5f, -4f, -0.5f, 5, 4, 1),
                PartPose.offsetAndRotation(1f, -3.5f, 0f, 0f, 0f, 0.17453292f));
        PartDefinition s2 = s1.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2.5f, -4f, -0.5f, 5, 4, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(36, 0).addBox(-2.5f, -4f, -0.5f, 5, 4, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s4 = s3.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.012f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-2f, -4f, -0.5f, 4, 4, 1, new CubeDeformation(-0.016f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s6 = s5.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(58, 0).addBox(-1.5f, -4f, -0.5f, 3, 4, 1, new CubeDeformation(-0.020000001f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(66, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.024f)),
                PartPose.offsetAndRotation(0f, -3.4f, 0f, 0f, 0f, 0.15707964f));
        PartDefinition s8 = s7.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -3.6f, 0f, 0f, 0f, 0.34906584f));
        PartDefinition s9 = s0.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-2f, -2f, 0f, 0f, 0f, -1.2217305f));
        PartDefinition s10 = s9.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1, new CubeDeformation(-0.004f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(94, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1, new CubeDeformation(-0.008f)),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, -0.2617994f));
        PartDefinition halo0 = s0.addOrReplaceChild("halo0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s12 = halo0.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition s13 = halo0.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(3.535534f, 0f, 3.535534f, 0f, 0.7853982f, 0f));
        PartDefinition s14 = halo0.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(5f, 0f, -2.1855695E-7f, 0f, 1.5707964f, 0f));
        PartDefinition s15 = halo0.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(3.535534f, 0f, -3.535534f, 0f, 2.3561945f, 0f));
        PartDefinition s16 = halo0.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-4.371139E-7f, 0f, -5f, 0f, 3.1415927f, 0f));
        PartDefinition s17 = halo0.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(124, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.5355337f, 0f, -3.5355341f, 0f, 3.9269907f, 0f));
        PartDefinition s18 = halo0.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(104, 2).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-5f, 0f, 5.9624405E-8f, 0f, 4.712389f, 0f));
        PartDefinition s19 = halo0.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(108, 2).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(-3.5355344f, 0f, 3.5355334f, 0f, 5.497787f, 0f));
        PartDefinition ribbon0 = s0.addOrReplaceChild("ribbon0", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(-1.4f, 0f, 0f, 0f, 0f, 2.7052603f));
        PartDefinition ribbon1 = s0.addOrReplaceChild("ribbon1", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 2.9670596f));
        PartDefinition ribbon2 = s0.addOrReplaceChild("ribbon2", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-0.5f, 0f, -0.5f, 1, 6, 1, new CubeDeformation(-0.15f)),
                PartPose.offsetAndRotation(1.4f, 0f, 0f, 0f, 0f, 3.2288592f));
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
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s2").getChild("s3").getChild("s4").getChild("s5").getChild("s6").getChild("s7").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s9");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s9").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s9").getChild("s10").getChild("s11");
            case "halo0" -> root.getChild("weapon").getChild("s0").getChild("halo0");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s17");
            case "s18" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s0").getChild("halo0").getChild("s19");
            case "ribbon0" -> root.getChild("weapon").getChild("s0").getChild("ribbon0");
            case "ribbon1" -> root.getChild("weapon").getChild("s0").getChild("ribbon1");
            case "ribbon2" -> root.getChild("weapon").getChild("s0").getChild("ribbon2");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
