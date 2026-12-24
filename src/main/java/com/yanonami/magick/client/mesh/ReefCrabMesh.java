package com.yanonami.magick.client.mesh;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

/** GERADO por tools/Mobs.java (reef_crab): não edite à mão, mude a descrição lá e rode a ferramenta. */
public final class ReefCrabMesh
{
    private ReefCrabMesh() {}

    public static LayerDefinition create()
    {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-5f, -3f, -4f, 10, 4, 8)
                .texOffs(70, 0).addBox(-4f, -4f, -3f, 8, 1, 6)
                .texOffs(56, 0).addBox(-5.5f, -2f, -3f, 1, 2, 6)
                .texOffs(56, 0).addBox(4.5f, -2f, -3f, 1, 2, 6)
                .texOffs(62, 15).addBox(-5.875f, -2.625f, -2.625f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(4.875f, -2.625f, -2.625f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(-5.875f, -2.625f, -1.025f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(4.875f, -2.625f, -1.025f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(-5.875f, -2.625f, 0.57500005f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(4.875f, -2.625f, 0.57500005f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(-5.875f, -2.625f, 2.1750002f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(62, 15).addBox(4.875f, -2.625f, 2.1750002f, 1, 1, 1, new CubeDeformation(-0.125f))
                .texOffs(98, 0).addBox(-3f, 1f, -3f, 6, 1, 6)
                .texOffs(112, 12).addBox(-2f, -1f, -4.5f, 4, 2, 1)
                .texOffs(122, 5).addBox(-4f, -7f, -2f, 1, 3, 1)
                .texOffs(24, 12).addBox(-3f, -6f, 1f, 2, 2, 2)
                .texOffs(122, 0).addBox(1f, -8f, -1f, 1, 4, 1)
                .texOffs(70, 13).addBox(2f, -6f, 1f, 2, 2, 1)
                .texOffs(76, 13).addBox(-1f, -6f, 2f, 1, 2, 1)
                .texOffs(122, 9).addBox(3f, -7f, -3f, 1, 3, 1)
                .texOffs(62, 12).addBox(0f, -5f, -2f, 2, 1, 2)
                .texOffs(66, 15).addBox(-5f, -8f, -2f, 1, 1, 1)
                .texOffs(102, 15).addBox(0f, -9f, -1f, 1, 1, 1)
                .texOffs(106, 15).addBox(2f, -8f, -1f, 1, 1, 1)
                .texOffs(110, 15).addBox(-2f, -5f, -3f, 1, 1, 1)
                .texOffs(114, 15).addBox(-3.5f, -5f, -1f, 1, 1, 1)
                .texOffs(80, 13).addBox(-2f, -6f, -0.25f, 1, 2, 1)
                .texOffs(32, 12).addBox(-1.2f, -7f, -0.25f, 1, 3, 1)
                .texOffs(84, 13).addBox(-0.39999998f, -6f, -0.25f, 1, 2, 1)
                .texOffs(54, 12).addBox(0.4000001f, -7f, -0.25f, 1, 3, 1)
                .texOffs(88, 13).addBox(1.2f, -6f, -0.25f, 1, 2, 1),
                PartPose.offsetAndRotation(0f, 19f, 0f, 0f, 0f, 0f));
        PartDefinition eyeR = body.addOrReplaceChild("eye_r", CubeListBuilder.create()
                .texOffs(58, 12).addBox(-0.5f, -3f, -0.5f, 1, 3, 1)
                .texOffs(46, 12).addBox(-1f, -4.75f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(-1.5f, -3f, -3.5f, 0f, 0f, 0f));
        PartDefinition eyeL = body.addOrReplaceChild("eye_l", CubeListBuilder.create()
                .texOffs(58, 12).addBox(-0.5f, -3f, -0.5f, 1, 3, 1)
                .texOffs(46, 12).addBox(-1f, -4.75f, -1f, 2, 2, 2),
                PartPose.offsetAndRotation(1.5f, -3f, -3.5f, 0f, 0f, 0f));
        PartDefinition clawR = body.addOrReplaceChild("claw_r", CubeListBuilder.create()
                .texOffs(88, 7).addBox(-1f, -1f, -4f, 2, 2, 4)
                .texOffs(112, 7).addBox(-1.5f, -1.5f, -5.25f, 3, 3, 2)
                .texOffs(36, 0).addBox(-2.5f, -2.5f, -9f, 5, 3, 5)
                .texOffs(46, 8).addBox(-2f, -3.5f, -8f, 4, 1, 3)
                .texOffs(0, 12).addBox(-2.5f, -2.5f, -10.75f, 5, 2, 2)
                .texOffs(92, 15).addBox(-2f, -0.875f, -10.75f, 4, 1, 1),
                PartPose.offsetAndRotation(-5f, -1f, -3f, 0f, 0.5f, 0f));
        PartDefinition pincerR = clawR.addOrReplaceChild("pincer_r", CubeListBuilder.create()
                .texOffs(70, 7).addBox(-2f, 0f, -5f, 4, 1, 5)
                .texOffs(100, 12).addBox(-2f, 0.875f, -6.75f, 4, 1, 2),
                PartPose.offsetAndRotation(0f, 0.5f, -4f, 0f, 0f, 0f));
        PartDefinition clawL = body.addOrReplaceChild("claw_l", CubeListBuilder.create()
                .texOffs(36, 8).addBox(-1f, -1f, -3f, 2, 2, 3)
                .texOffs(100, 7).addBox(-1.5f, -1.5f, -6f, 3, 2, 3)
                .texOffs(36, 13).addBox(-1.5f, -1.75f, -7f, 3, 2, 1),
                PartPose.offsetAndRotation(5f, -1f, -3f, 0f, -0.4f, 0f));
        PartDefinition pincerL = clawL.addOrReplaceChild("pincer_l", CubeListBuilder.create()
                .texOffs(60, 8).addBox(-1f, 0f, -3f, 2, 1, 3)
                .texOffs(122, 13).addBox(-1f, -0.125f, -4f, 2, 1, 1),
                PartPose.offsetAndRotation(0f, 0.5f, -3f, 0f, 0f, 0f));
        PartDefinition leg0 = body.addOrReplaceChild("leg0", CubeListBuilder.create()
                .texOffs(14, 12).addBox(-3f, -1f, -1f, 3, 2, 2)
                .texOffs(92, 13).addBox(-5.75f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(62, 15).addBox(-6.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-5f, 0f, -2f, 0f, 0f, -0.9f));
        PartDefinition leg1 = body.addOrReplaceChild("leg1", CubeListBuilder.create()
                .texOffs(14, 12).addBox(-3f, -1f, -1f, 3, 2, 2)
                .texOffs(92, 13).addBox(-5.75f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(62, 15).addBox(-6.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-5f, 0f, 0f, 0f, 0f, -0.9f));
        PartDefinition leg2 = body.addOrReplaceChild("leg2", CubeListBuilder.create()
                .texOffs(14, 12).addBox(-3f, -1f, -1f, 3, 2, 2)
                .texOffs(92, 13).addBox(-5.75f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(62, 15).addBox(-6.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(-5f, 0f, 2f, 0f, 0f, -0.9f));
        PartDefinition leg3 = body.addOrReplaceChild("leg3", CubeListBuilder.create()
                .texOffs(14, 12).addBox(0f, -1f, -1f, 3, 2, 2)
                .texOffs(92, 13).addBox(2.75f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(62, 15).addBox(5.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(5f, 0f, -2f, 0f, 0f, 0.9f));
        PartDefinition leg4 = body.addOrReplaceChild("leg4", CubeListBuilder.create()
                .texOffs(14, 12).addBox(0f, -1f, -1f, 3, 2, 2)
                .texOffs(92, 13).addBox(2.75f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(62, 15).addBox(5.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(5f, 0f, 0f, 0f, 0f, 0.9f));
        PartDefinition leg5 = body.addOrReplaceChild("leg5", CubeListBuilder.create()
                .texOffs(14, 12).addBox(0f, -1f, -1f, 3, 2, 2)
                .texOffs(92, 13).addBox(2.75f, -0.5f, -0.5f, 3, 1, 1)
                .texOffs(62, 15).addBox(5.5f, -0.5f, -0.5f, 1, 1, 1),
                PartPose.offsetAndRotation(5f, 0f, 2f, 0f, 0f, 0.9f));
        return LayerDefinition.create(mesh, 128, 128);
    }

    /** A parte com esse nome, descendo pela hierarquia do modelo. */
    public static net.minecraft.client.model.geom.ModelPart get(net.minecraft.client.model.geom.ModelPart root, String name)
    {
        return switch (name)
        {
            case "body" -> root.getChild("body");
            case "eye_r" -> root.getChild("body").getChild("eye_r");
            case "eye_l" -> root.getChild("body").getChild("eye_l");
            case "claw_r" -> root.getChild("body").getChild("claw_r");
            case "pincer_r" -> root.getChild("body").getChild("claw_r").getChild("pincer_r");
            case "claw_l" -> root.getChild("body").getChild("claw_l");
            case "pincer_l" -> root.getChild("body").getChild("claw_l").getChild("pincer_l");
            case "leg0" -> root.getChild("body").getChild("leg0");
            case "leg1" -> root.getChild("body").getChild("leg1");
            case "leg2" -> root.getChild("body").getChild("leg2");
            case "leg3" -> root.getChild("body").getChild("leg3");
            case "leg4" -> root.getChild("body").getChild("leg4");
            case "leg5" -> root.getChild("body").getChild("leg5");
            default -> throw new IllegalArgumentException(name);
        };
    }
}
