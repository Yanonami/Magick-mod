package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_wind_harp): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class WindHarpMesh
{
    private WindHarpMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -3f, -1f, 2, 10, 2)
                .texOffs(66, 0).addBox(-1.5f, 7f, -1.5f, 3, 2, 3)
                .texOffs(40, 0).addBox(-2f, -6f, -1.5f, 4, 3, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(114, 0).addBox(-0.5f, -2f, -0.5f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 9f, 0f, 0f, 0f, 3.1415927f));
        PartDefinition orbit0 = weapon.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(118, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(0.3f)),
                PartPose.offsetAndRotation(0f, -4.5f, -1.8f, 0f, 0f, 0.7853982f));
        PartDefinition wingLeft = weapon.addOrReplaceChild("wing_left", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.5f, -4.5f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = wingLeft.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1f, -8f, -0.5f, 2, 8, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, -1.0821041f));
        PartDefinition s2 = wingLeft.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1, new CubeDeformation(-0.13f)),
                PartPose.offsetAndRotation(0f, 0.5f, 0f, 0f, 0f, -1.3439035f));
        PartDefinition s3 = wingLeft.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.16f)),
                PartPose.offsetAndRotation(0f, 1f, 0f, 0f, 0f, -1.6057029f));
        PartDefinition s4 = wingLeft.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-1f, -2f, -0.5f, 2, 2, 1, new CubeDeformation(-0.19f)),
                PartPose.offsetAndRotation(0f, 1.5f, 0f, 0f, 0f, -1.8675023f));
        PartDefinition wingRight = weapon.addOrReplaceChild("wing_right", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.5f, -4.5f, 0f, 0f, 0f, 0f));
        PartDefinition s5 = wingRight.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(28, 0).addBox(-1f, -8f, -0.5f, 2, 8, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 1.0821041f));
        PartDefinition s6 = wingRight.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(34, 0).addBox(-1f, -6f, -0.5f, 2, 6, 1, new CubeDeformation(-0.13f)),
                PartPose.offsetAndRotation(0f, 0.5f, 0f, 0f, 0f, 1.3439035f));
        PartDefinition s7 = wingRight.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(78, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1, new CubeDeformation(-0.16f)),
                PartPose.offsetAndRotation(0f, 1f, 0f, 0f, 0f, 1.6057029f));
        PartDefinition s8 = wingRight.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-1f, -2f, -0.5f, 2, 2, 1, new CubeDeformation(-0.19f)),
                PartPose.offsetAndRotation(0f, 1.5f, 0f, 0f, 0f, 1.8675023f));
        PartDefinition ribLeft = weapon.addOrReplaceChild("rib_left", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-1f, -9f, -0.5f, 2, 9, 1, new CubeDeformation(0.1f))
                .texOffs(20, 0).addBox(0f, -18f, -0.5f, 1, 9, 1, new CubeDeformation(0.12f))
                .texOffs(54, 0).addBox(-1f, -14f, -0.5f, 2, 5, 1, new CubeDeformation(0.08f))
                .texOffs(54, 0).addBox(-1f, -23f, -0.5f, 2, 5, 1, new CubeDeformation(0.1f))
                .texOffs(104, 0).addBox(0f, -26f, -0.5f, 1, 3, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(-1f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition s9 = ribLeft.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(-0.8f, -20f, 0f, 0f, 0f, -0.9599311f));
        PartDefinition ribRight = weapon.addOrReplaceChild("rib_right", CubeListBuilder.create()
                .texOffs(14, 0).addBox(-1f, -9f, -0.5f, 2, 9, 1, new CubeDeformation(0.1f))
                .texOffs(24, 0).addBox(-1f, -18f, -0.5f, 1, 9, 1, new CubeDeformation(0.12f))
                .texOffs(60, 0).addBox(-1f, -14f, -0.5f, 2, 5, 1, new CubeDeformation(0.08f))
                .texOffs(60, 0).addBox(-1f, -23f, -0.5f, 2, 5, 1, new CubeDeformation(0.1f))
                .texOffs(104, 0).addBox(-1f, -26f, -0.5f, 1, 3, 1, new CubeDeformation(0.05f)),
                PartPose.offsetAndRotation(1f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition s10 = ribRight.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0.8f, -20f, 0f, 0f, 0f, 0.9599311f));
        PartDefinition string0 = weapon.addOrReplaceChild("string0", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, -11f, 0f, 0f, 0f, 0f));
        PartDefinition string1 = weapon.addOrReplaceChild("string1", CubeListBuilder.create()
                .texOffs(118, 2).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, -14.2f, 0f, 0f, 0f, 0f));
        PartDefinition string2 = weapon.addOrReplaceChild("string2", CubeListBuilder.create()
                .texOffs(122, 2).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, -17.4f, 0f, 0f, 0f, 0f));
        PartDefinition string3 = weapon.addOrReplaceChild("string3", CubeListBuilder.create()
                .texOffs(108, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, -20.6f, 0f, 0f, 0f, 0f));
        PartDefinition string4 = weapon.addOrReplaceChild("string4", CubeListBuilder.create()
                .texOffs(112, 3).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, -23.8f, 0f, 0f, 0f, 0f));
        PartDefinition string5 = weapon.addOrReplaceChild("string5", CubeListBuilder.create()
                .texOffs(104, 4).addBox(-0.5f, -0.5f, -0.5f, 1, 1, 1, new CubeDeformation(-0.35f)),
                PartPose.offsetAndRotation(0f, -27f, 0f, 0f, 0f, 0f));
        PartDefinition veil0 = weapon.addOrReplaceChild("veil0", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -6f, 0f, 0f, 0f, 0f));
        PartDefinition veil1 = veil0.addOrReplaceChild("veil1", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0f, 0f, 0f));
        PartDefinition veil2 = veil1.addOrReplaceChild("veil2", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0f, 0f, 0f));
        PartDefinition veil3 = veil2.addOrReplaceChild("veil3", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0f, 0f, 0f));
        PartDefinition veil4 = veil3.addOrReplaceChild("veil4", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -4f, -0.5f, 1, 4, 1, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -3.8f, 0f, 0f, 0f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "weapon" -> root.getChild("weapon");
            case "s0" -> root.getChild("weapon").getChild("s0");
            case "orbit0" -> root.getChild("weapon").getChild("orbit0");
            case "wing_left" -> root.getChild("weapon").getChild("wing_left");
            case "s1" -> root.getChild("weapon").getChild("wing_left").getChild("s1");
            case "s2" -> root.getChild("weapon").getChild("wing_left").getChild("s2");
            case "s3" -> root.getChild("weapon").getChild("wing_left").getChild("s3");
            case "s4" -> root.getChild("weapon").getChild("wing_left").getChild("s4");
            case "wing_right" -> root.getChild("weapon").getChild("wing_right");
            case "s5" -> root.getChild("weapon").getChild("wing_right").getChild("s5");
            case "s6" -> root.getChild("weapon").getChild("wing_right").getChild("s6");
            case "s7" -> root.getChild("weapon").getChild("wing_right").getChild("s7");
            case "s8" -> root.getChild("weapon").getChild("wing_right").getChild("s8");
            case "rib_left" -> root.getChild("weapon").getChild("rib_left");
            case "s9" -> root.getChild("weapon").getChild("rib_left").getChild("s9");
            case "rib_right" -> root.getChild("weapon").getChild("rib_right");
            case "s10" -> root.getChild("weapon").getChild("rib_right").getChild("s10");
            case "string0" -> root.getChild("weapon").getChild("string0");
            case "string1" -> root.getChild("weapon").getChild("string1");
            case "string2" -> root.getChild("weapon").getChild("string2");
            case "string3" -> root.getChild("weapon").getChild("string3");
            case "string4" -> root.getChild("weapon").getChild("string4");
            case "string5" -> root.getChild("weapon").getChild("string5");
            case "veil0" -> root.getChild("weapon").getChild("veil0");
            case "veil1" -> root.getChild("weapon").getChild("veil0").getChild("veil1");
            case "veil2" -> root.getChild("weapon").getChild("veil0").getChild("veil1").getChild("veil2");
            case "veil3" -> root.getChild("weapon").getChild("veil0").getChild("veil1").getChild("veil2").getChild("veil3");
            case "veil4" -> root.getChild("weapon").getChild("veil0").getChild("veil1").getChild("veil2").getChild("veil3").getChild("veil4");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
