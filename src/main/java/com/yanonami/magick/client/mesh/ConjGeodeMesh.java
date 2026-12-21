package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (conj_geode): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ConjGeodeMesh
{
    private ConjGeodeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition all = root.addOrReplaceChild("all", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition s0 = all.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-2.5f, -18f, -2.5f, 5, 18, 5),
                PartPose.offsetAndRotation(0f, 1f, 0f, 0f, 0f, 0f));
        PartDefinition s1 = s0.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(60, 14).addBox(-1.5f, -3f, -1.5f, 3, 3, 3),
                PartPose.offsetAndRotation(0f, -17.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s2 = all.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(48, 0).addBox(-1.5f, -13f, -1.5f, 3, 13, 3),
                PartPose.offsetAndRotation(3f, 1f, 1f, 0.2443461f, 0f, 0.4886922f));
        PartDefinition s3 = s2.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(120, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -12.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s4 = all.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(32, 0).addBox(-2f, -12f, -2f, 4, 12, 4),
                PartPose.offsetAndRotation(-3f, 1f, 0f, -0.17453292f, 0f, -0.5235988f));
        PartDefinition s5 = s4.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(120, 0).addBox(-1f, -3f, -1f, 2, 3, 2),
                PartPose.offsetAndRotation(0f, -11.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s6 = all.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(60, 0).addBox(-1.5f, -11f, -1.5f, 3, 11, 3),
                PartPose.offsetAndRotation(1f, 1f, 3f, -0.55850536f, 0f, 0.10471976f));
        PartDefinition s7 = s6.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(124, 5).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -10.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s8 = all.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(20, 0).addBox(-1.5f, -14f, -1.5f, 3, 14, 3),
                PartPose.offsetAndRotation(-1f, 1f, -3f, 0.5235988f, 0f, -0.13962634f));
        PartDefinition s9 = s8.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(120, 9).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -13.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s10 = all.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(80, 0).addBox(-1f, -8f, -1f, 2, 8, 2),
                PartPose.offsetAndRotation(4f, 1f, -2f, 0.41887903f, 0f, 0.83775806f));
        PartDefinition s11 = s10.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(124, 9).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -7.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s12 = all.addOrReplaceChild("s12", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1f, -9f, -1f, 2, 9, 2),
                PartPose.offsetAndRotation(-4f, 1f, 2f, -0.43633232f, 0f, -0.9075712f));
        PartDefinition s13 = s12.addOrReplaceChild("s13", CubeListBuilder.create()
                .texOffs(120, 13).addBox(-0.5f, -3f, -0.5f, 1, 3, 1),
                PartPose.offsetAndRotation(0f, -8.7f, 0f, 0f, 0.7853982f, 0f));
        PartDefinition s14 = all.addOrReplaceChild("s14", CubeListBuilder.create()
                .texOffs(88, 0).addBox(-2f, -1.5f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(0f, 0f, 5f, 0f, 0f, 0f));
        PartDefinition s15 = all.addOrReplaceChild("s15", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-2f, -1.5f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(4.744923f, 0f, 1.5766118f, 0f, 0.6981317f, 0f));
        PartDefinition s16 = all.addOrReplaceChild("s16", CubeListBuilder.create()
                .texOffs(88, 7).addBox(-2f, -1.5f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(2.9923608f, 0f, -4.005718f, 0f, 1.3962634f, 0f));
        PartDefinition s17 = all.addOrReplaceChild("s17", CubeListBuilder.create()
                .texOffs(104, 7).addBox(-2f, -1.5f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(-2.8578067f, 0f, -4.1027966f, 0f, 2.0943952f, 0f));
        PartDefinition s18 = all.addOrReplaceChild("s18", CubeListBuilder.create()
                .texOffs(72, 11).addBox(-2f, -1.5f, -2f, 4, 3, 4),
                PartPose.offsetAndRotation(-4.7946215f, 0f, 1.4183109f, 0f, 2.7925267f, 0f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "all" -> root.getChild("all");
            case "s0" -> root.getChild("all").getChild("s0");
            case "s1" -> root.getChild("all").getChild("s0").getChild("s1");
            case "s2" -> root.getChild("all").getChild("s2");
            case "s3" -> root.getChild("all").getChild("s2").getChild("s3");
            case "s4" -> root.getChild("all").getChild("s4");
            case "s5" -> root.getChild("all").getChild("s4").getChild("s5");
            case "s6" -> root.getChild("all").getChild("s6");
            case "s7" -> root.getChild("all").getChild("s6").getChild("s7");
            case "s8" -> root.getChild("all").getChild("s8");
            case "s9" -> root.getChild("all").getChild("s8").getChild("s9");
            case "s10" -> root.getChild("all").getChild("s10");
            case "s11" -> root.getChild("all").getChild("s10").getChild("s11");
            case "s12" -> root.getChild("all").getChild("s12");
            case "s13" -> root.getChild("all").getChild("s12").getChild("s13");
            case "s14" -> root.getChild("all").getChild("s14");
            case "s15" -> root.getChild("all").getChild("s15");
            case "s16" -> root.getChild("all").getChild("s16");
            case "s17" -> root.getChild("all").getChild("s17");
            case "s18" -> root.getChild("all").getChild("s18");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
