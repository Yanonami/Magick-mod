package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (armor_crimson_vestige): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ArmorCrimsonVestigeMesh
{
    private ArmorCrimsonVestigeMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild("head", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition hat = root.addOrReplaceChild("hat", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-4f, 0f, -2f, 8, 12, 4, new CubeDeformation(0.9f))
                .texOffs(40, 0).addBox(-5f, -1f, -3f, 10, 3, 6, new CubeDeformation(0.1f)),
                PartPose.offsetAndRotation(0f, 0f, 0f, 0f, 0f, 0f));
        PartDefinition rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-3f, -2f, -2f, 4, 7, 4, new CubeDeformation(0.7f)),
                PartPose.offsetAndRotation(-5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create()
                .texOffs(24, 0).addBox(-1f, -2f, -2f, 4, 7, 4, new CubeDeformation(0.7f)),
                PartPose.offsetAndRotation(5f, 2f, 0f, 0f, 0f, 0f));
        PartDefinition rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(),
                PartPose.offsetAndRotation(1.9f, 12f, 0f, 0f, 0f, 0f));
        PartDefinition tendril0 = body.addOrReplaceChild("tendril0", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3f, 2f, 2.6f, 0f, 0f, 0f));
        PartDefinition s0 = tendril0.addOrReplaceChild("s0", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -1.0471976f, 0f, -0.7853982f));
        PartDefinition tendril6 = s0.addOrReplaceChild("tendril6", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, -0.31415927f));
        PartDefinition tendril12 = tendril6.addOrReplaceChild("tendril12", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, 0.4886922f));
        PartDefinition tendril18 = tendril12.addOrReplaceChild("tendril18", CubeListBuilder.create()
                .texOffs(92, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, 0.5235988f));
        PartDefinition tendril1 = body.addOrReplaceChild("tendril1", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3f, 2f, 2.6f, 0f, 0f, 0f));
        PartDefinition s1 = tendril1.addOrReplaceChild("s1", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -1.0471976f, 0f, 0.7853982f));
        PartDefinition tendril7 = s1.addOrReplaceChild("tendril7", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, 0.31415927f));
        PartDefinition tendril13 = tendril7.addOrReplaceChild("tendril13", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, -0.4886922f));
        PartDefinition tendril19 = tendril13.addOrReplaceChild("tendril19", CubeListBuilder.create()
                .texOffs(96, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, -0.5235988f));
        PartDefinition tendril2 = body.addOrReplaceChild("tendril2", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-3f, 5f, 2.6f, 0f, 0f, 0f));
        PartDefinition s2 = tendril2.addOrReplaceChild("s2", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.6981317f, 0f, -1.2217305f));
        PartDefinition tendril8 = s2.addOrReplaceChild("tendril8", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, -0.31415927f));
        PartDefinition tendril14 = tendril8.addOrReplaceChild("tendril14", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, 0.4886922f));
        PartDefinition tendril20 = tendril14.addOrReplaceChild("tendril20", CubeListBuilder.create()
                .texOffs(100, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, 0.5235988f));
        PartDefinition tendril3 = body.addOrReplaceChild("tendril3", CubeListBuilder.create(),
                PartPose.offsetAndRotation(3f, 5f, 2.6f, 0f, 0f, 0f));
        PartDefinition s3 = tendril3.addOrReplaceChild("s3", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.6981317f, 0f, 1.2217305f));
        PartDefinition tendril9 = s3.addOrReplaceChild("tendril9", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, 0.31415927f));
        PartDefinition tendril15 = tendril9.addOrReplaceChild("tendril15", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, -0.4886922f));
        PartDefinition tendril21 = tendril15.addOrReplaceChild("tendril21", CubeListBuilder.create()
                .texOffs(104, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, -0.5235988f));
        PartDefinition tendril4 = body.addOrReplaceChild("tendril4", CubeListBuilder.create(),
                PartPose.offsetAndRotation(-2.5f, 9f, 2.6f, 0f, 0f, 0f));
        PartDefinition s4 = tendril4.addOrReplaceChild("s4", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.2617994f, 0f, -0.61086524f));
        PartDefinition tendril10 = s4.addOrReplaceChild("tendril10", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, -0.31415927f));
        PartDefinition tendril16 = tendril10.addOrReplaceChild("tendril16", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, 0.4886922f));
        PartDefinition tendril22 = tendril16.addOrReplaceChild("tendril22", CubeListBuilder.create()
                .texOffs(108, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, 0.5235988f));
        PartDefinition tendril5 = body.addOrReplaceChild("tendril5", CubeListBuilder.create(),
                PartPose.offsetAndRotation(2.5f, 9f, 2.6f, 0f, 0f, 0f));
        PartDefinition s5 = tendril5.addOrReplaceChild("s5", CubeListBuilder.create()
                .texOffs(72, 0).addBox(-1.5f, -5f, -1.5f, 3, 5, 3),
                PartPose.offsetAndRotation(0f, 0f, 0f, -0.2617994f, 0f, 0.61086524f));
        PartDefinition tendril11 = s5.addOrReplaceChild("tendril11", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(0.2f)),
                PartPose.offsetAndRotation(0f, -4.6f, 0f, 0.43633232f, 0f, 0.31415927f));
        PartDefinition tendril17 = tendril11.addOrReplaceChild("tendril17", CubeListBuilder.create()
                .texOffs(84, 0).addBox(-1f, -5f, -1f, 2, 5, 2, new CubeDeformation(-0.1f)),
                PartPose.offsetAndRotation(0f, -4.8f, 0f, 0.4886922f, 0f, -0.4886922f));
        PartDefinition tendril23 = tendril17.addOrReplaceChild("tendril23", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-0.5f, -5f, -0.5f, 1, 5, 1),
                PartPose.offsetAndRotation(0f, -4.7f, 0f, 0.5235988f, 0f, -0.5235988f));
        PartDefinition s6 = rightArm.addOrReplaceChild("s6", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1),
                PartPose.offsetAndRotation(-1.5f, -2.4f, 1f, -0.34906584f, 0f, -0.43633232f));
        PartDefinition s7 = rightArm.addOrReplaceChild("s7", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(-1.5f, -1.4f, 0f, -0.08726646f, 0f, -0.87266463f));
        PartDefinition s8 = rightArm.addOrReplaceChild("s8", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-1f, -2f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(-1.5f, -0.4f, -1f, 0.17453292f, 0f, -1.3089969f));
        PartDefinition s9 = leftArm.addOrReplaceChild("s9", CubeListBuilder.create()
                .texOffs(116, 0).addBox(-1f, -4f, -0.5f, 2, 4, 1),
                PartPose.offsetAndRotation(1.5f, -2.4f, 1f, -0.34906584f, 0f, 0.43633232f));
        PartDefinition s10 = leftArm.addOrReplaceChild("s10", CubeListBuilder.create()
                .texOffs(122, 0).addBox(-1f, -3f, -0.5f, 2, 3, 1),
                PartPose.offsetAndRotation(1.5f, -1.4f, 0f, -0.08726646f, 0f, 0.87266463f));
        PartDefinition s11 = leftArm.addOrReplaceChild("s11", CubeListBuilder.create()
                .texOffs(122, 4).addBox(-1f, -2f, -0.5f, 2, 2, 1),
                PartPose.offsetAndRotation(1.5f, -0.4f, -1f, 0.17453292f, 0f, 1.3089969f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "head" -> root.getChild("head");
            case "hat" -> root.getChild("hat");
            case "body" -> root.getChild("body");
            case "right_arm" -> root.getChild("right_arm");
            case "left_arm" -> root.getChild("left_arm");
            case "right_leg" -> root.getChild("right_leg");
            case "left_leg" -> root.getChild("left_leg");
            case "tendril0" -> root.getChild("body").getChild("tendril0");
            case "s0" -> root.getChild("body").getChild("tendril0").getChild("s0");
            case "tendril6" -> root.getChild("body").getChild("tendril0").getChild("s0").getChild("tendril6");
            case "tendril12" -> root.getChild("body").getChild("tendril0").getChild("s0").getChild("tendril6").getChild("tendril12");
            case "tendril18" -> root.getChild("body").getChild("tendril0").getChild("s0").getChild("tendril6").getChild("tendril12").getChild("tendril18");
            case "tendril1" -> root.getChild("body").getChild("tendril1");
            case "s1" -> root.getChild("body").getChild("tendril1").getChild("s1");
            case "tendril7" -> root.getChild("body").getChild("tendril1").getChild("s1").getChild("tendril7");
            case "tendril13" -> root.getChild("body").getChild("tendril1").getChild("s1").getChild("tendril7").getChild("tendril13");
            case "tendril19" -> root.getChild("body").getChild("tendril1").getChild("s1").getChild("tendril7").getChild("tendril13").getChild("tendril19");
            case "tendril2" -> root.getChild("body").getChild("tendril2");
            case "s2" -> root.getChild("body").getChild("tendril2").getChild("s2");
            case "tendril8" -> root.getChild("body").getChild("tendril2").getChild("s2").getChild("tendril8");
            case "tendril14" -> root.getChild("body").getChild("tendril2").getChild("s2").getChild("tendril8").getChild("tendril14");
            case "tendril20" -> root.getChild("body").getChild("tendril2").getChild("s2").getChild("tendril8").getChild("tendril14").getChild("tendril20");
            case "tendril3" -> root.getChild("body").getChild("tendril3");
            case "s3" -> root.getChild("body").getChild("tendril3").getChild("s3");
            case "tendril9" -> root.getChild("body").getChild("tendril3").getChild("s3").getChild("tendril9");
            case "tendril15" -> root.getChild("body").getChild("tendril3").getChild("s3").getChild("tendril9").getChild("tendril15");
            case "tendril21" -> root.getChild("body").getChild("tendril3").getChild("s3").getChild("tendril9").getChild("tendril15").getChild("tendril21");
            case "tendril4" -> root.getChild("body").getChild("tendril4");
            case "s4" -> root.getChild("body").getChild("tendril4").getChild("s4");
            case "tendril10" -> root.getChild("body").getChild("tendril4").getChild("s4").getChild("tendril10");
            case "tendril16" -> root.getChild("body").getChild("tendril4").getChild("s4").getChild("tendril10").getChild("tendril16");
            case "tendril22" -> root.getChild("body").getChild("tendril4").getChild("s4").getChild("tendril10").getChild("tendril16").getChild("tendril22");
            case "tendril5" -> root.getChild("body").getChild("tendril5");
            case "s5" -> root.getChild("body").getChild("tendril5").getChild("s5");
            case "tendril11" -> root.getChild("body").getChild("tendril5").getChild("s5").getChild("tendril11");
            case "tendril17" -> root.getChild("body").getChild("tendril5").getChild("s5").getChild("tendril11").getChild("tendril17");
            case "tendril23" -> root.getChild("body").getChild("tendril5").getChild("s5").getChild("tendril11").getChild("tendril17").getChild("tendril23");
            case "s6" -> root.getChild("right_arm").getChild("s6");
            case "s7" -> root.getChild("right_arm").getChild("s7");
            case "s8" -> root.getChild("right_arm").getChild("s8");
            case "s9" -> root.getChild("left_arm").getChild("s9");
            case "s10" -> root.getChild("left_arm").getChild("s10");
            case "s11" -> root.getChild("left_arm").getChild("s11");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
