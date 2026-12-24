package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_rune_rifle): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class RuneRifleMesh
{
    private RuneRifleMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-1.5f, -2f, -1.5f, 3, 9, 3)
                .texOffs(58, 0).addBox(-2.5f, 7f, -2f, 5, 3, 4),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(12, 0).addBox(-3f, -12f, -2f, 6, 12, 4)
                .texOffs(96, 0).addBox(-3.3f, -11f, -1f, 7, 1, 2)
                .texOffs(48, 0).addBox(2.6f, -9f, -1.5f, 2, 5, 3)
                .texOffs(92, 0).addBox(-3.3f, -6f, -2.3f, 1, 4, 1)
                .texOffs(122, 0).addBox(1.5f, -7f, -2.3f, 1, 1, 1)
                .texOffs(122, 2).addBox(1.5f, -4.8f, -2.3f, 1, 1, 1)
                .texOffs(96, 3).addBox(1.5f, -2.6f, -2.3f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -2f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.5f, -14f, -1.5f, 3, 14, 3),
                PartPose.offsetAndRotation(0f, -12f, 0f, 0f, 0f, 0f));
        PartDefinition halo0 = s1.addOrReplaceChild("halo0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -4f, 0f, 1.5707964f, 0f, 0f));
        PartDefinition s2 = halo0.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -2.4f, 0f, 0f, 0f, 0f));
        PartDefinition s3 = halo0.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.6970563f, -1.6970563f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s4 = halo0.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(2.4f, 1.04907336E-7f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s5 = halo0.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.6970563f, 1.6970563f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s6 = halo0.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-2.0981467E-7f, 2.4f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s7 = halo0.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.6970562f, 1.6970564f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s8 = halo0.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-2.4f, -2.8619713E-8f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s9 = halo0.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(100, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.6970565f, -1.697056f, 0f, 0f, 0f, 5.497787f));
        PartDefinition halo1 = s1.addOrReplaceChild("halo1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -8.5f, 0f, 1.5707964f, 0f, 0f));
        PartDefinition s10 = halo1.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -2.1f, 0f, 0f, 0f, 0f));
        PartDefinition s11 = halo1.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.4849243f, -1.4849242f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s12 = halo1.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(2.1f, 9.179392E-8f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s13 = halo1.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.4849242f, 1.4849242f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s14 = halo1.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.8358784E-7f, 2.1f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s15 = halo1.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.4849241f, 1.4849243f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s16 = halo1.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-2.1f, -2.504225E-8f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s17 = halo1.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(104, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.4849244f, -1.4849241f, 0f, 0f, 0f, 5.497787f));
        PartDefinition halo2 = s1.addOrReplaceChild("halo2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, -13f, 0f, 1.5707964f, 0f, 0f));
        PartDefinition s18 = halo2.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(0f, -1.8f, 0f, 0f, 0f, 0f));
        PartDefinition s19 = halo2.addOrReplaceChild("s19", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.2727922f, -1.2727922f, 0f, 0f, 0f, 0.7853982f));
        PartDefinition s20 = halo2.addOrReplaceChild("s20", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(1.8f, 7.86805E-8f, 0f, 0f, 0f, 1.5707964f));
        PartDefinition s21 = halo2.addOrReplaceChild("s21", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(1.2727922f, 1.2727922f, 0f, 0f, 0f, 2.3561945f));
        PartDefinition s22 = halo2.addOrReplaceChild("s22", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.57361E-7f, 1.8f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition s23 = halo2.addOrReplaceChild("s23", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.2727921f, 1.2727923f, 0f, 0f, 0f, 3.9269907f));
        PartDefinition s24 = halo2.addOrReplaceChild("s24", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-1.8f, -2.1464786E-8f, 0f, 0f, 0f, 4.712389f));
        PartDefinition s25 = halo2.addOrReplaceChild("s25", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.01f)),
                PartPose.offsetAndRotation(-1.2727923f, -1.272792f, 0f, 0f, 0f, 5.497787f));
        PartDefinition s26 = s1.addOrReplaceChild("s26", CubeListBuilder.create()
                .texOffs(76, 0).addBox(-2f, -2f, -2f, 4, 2, 4),
                PartPose.offsetAndRotation(0f, -14f, 0f, 0f, 0f, 0f));
        PartDefinition s27 = s1.addOrReplaceChild("s27", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-1f, -1f, -1f, 2, 1, 2, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(0f, -15.8f, 0f, 0f, 0f, 0f));
        PartDefinition s28 = s0.addOrReplaceChild("s28", CubeListBuilder.create()
                .texOffs(44, 0).addBox(-0.5f, -8f, -0.5f, 1, 8, 1),
                PartPose.offsetAndRotation(-3f, -10f, 0f, 0f, 0f, -0.13962634f));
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
            case "halo0" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0");
            case "s2" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s4");
            case "s5" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s8");
            case "s9" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo0").getChild("s9");
            case "halo1" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1");
            case "s10" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s10");
            case "s11" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s11");
            case "s12" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s12");
            case "s13" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s13");
            case "s14" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s14");
            case "s15" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s15");
            case "s16" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s16");
            case "s17" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo1").getChild("s17");
            case "halo2" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2");
            case "s18" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s18");
            case "s19" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s19");
            case "s20" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s20");
            case "s21" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s21");
            case "s22" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s22");
            case "s23" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s23");
            case "s24" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s24");
            case "s25" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("halo2").getChild("s25");
            case "s26" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s26");
            case "s27" -> root.getChild("weapon").getChild("s0").getChild("s1").getChild("s27");
            case "s28" -> root.getChild("weapon").getChild("s0").getChild("s28");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
