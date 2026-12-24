package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (weapon_folio_axe): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class FolioAxeMesh
{
    private FolioAxeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition weapon = root.addOrReplaceChild("weapon", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1f, -18f, -1f, 2, 30, 2)
                .texOffs(98, 0).addBox(-1.5f, -16f, -1.5f, 3, 1, 3)
                .texOffs(98, 0).addBox(-1.5f, -4f, -1.5f, 3, 1, 3)
                .texOffs(98, 0).addBox(-1.5f, 8f, -1.5f, 3, 1, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = weapon.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(14, 0).addBox(0f, -9f, -1.5f, 9, 9, 1)
                .texOffs(34, 0).addBox(0f, -8.5f, -0.5f, 8, 8, 1)
                .texOffs(52, 0).addBox(-7f, -7f, -1.5f, 7, 7, 1)
                .texOffs(76, 0).addBox(-6.5f, -6.5f, -0.5f, 6, 6, 1),
                PartPose.offsetAndRotation(0f, -16f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(8, 0).addBox(-0.5f, -9f, -1f, 1, 9, 2),
                PartPose.offsetAndRotation(9.2f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition orbit0 = s0.addOrReplaceChild("orbit0", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -2f, -0.2f, 3, 4, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(4f, -12f, 0f, 0f, 0f, -0.34906584f));
        PartDefinition orbit1 = s0.addOrReplaceChild("orbit1", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -2f, -0.2f, 3, 4, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(10f, -14.2f, 0f, 0.17453292f, 0.43633232f, -0.08726646f));
        PartDefinition orbit2 = s0.addOrReplaceChild("orbit2", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -2f, -0.2f, 3, 4, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(4f, -16.4f, 0f, 0.34906584f, 0.87266463f, 0.17453292f));
        PartDefinition orbit3 = s0.addOrReplaceChild("orbit3", CubeListBuilder.create()
                .texOffs(90, 0).addBox(-1.5f, -2f, -0.2f, 3, 4, 1, new CubeDeformation(-0.3f)),
                PartPose.offsetAndRotation(10f, -18.6f, 0f, 0.5235988f, 1.3089969f, 0.43633232f));
        PartDefinition ribbon0 = s0.addOrReplaceChild("ribbon0", CubeListBuilder.create()
                .texOffs(68, 0).addBox(-0.5f, 0f, -0.5f, 1, 7, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-1f, 0f, 0f, 0f, 0f, 3.0543263f));
        PartDefinition ribbon1 = s0.addOrReplaceChild("ribbon1", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-0.5f, 0f, -0.5f, 1, 7, 1, new CubeDeformation(-0.2f)),
                PartPose.offsetAndRotation(-1f, 0f, 0f, 0f, 0f, 2.7925267f));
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
            case "orbit0" -> root.getChild("weapon").getChild("s0").getChild("orbit0");
            case "orbit1" -> root.getChild("weapon").getChild("s0").getChild("orbit1");
            case "orbit2" -> root.getChild("weapon").getChild("s0").getChild("orbit2");
            case "orbit3" -> root.getChild("weapon").getChild("s0").getChild("orbit3");
            case "ribbon0" -> root.getChild("weapon").getChild("s0").getChild("ribbon0");
            case "ribbon1" -> root.getChild("weapon").getChild("s0").getChild("ribbon1");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
