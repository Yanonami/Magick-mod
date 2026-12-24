package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.VoidSnailMesh;
import com.yanonami.magick.entity.VoidSnailEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Caracol do Vazio: o corpo ondula devagar; o anel gira em volta da concha, muito mais rápido quando ela puxa. */
public class VoidSnailModel extends BeastModel<VoidSnailEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "void_snail"), "main");
    private final ModelPart body, head, eyeR, eyeL, shell, ring;

    public VoidSnailModel(ModelPart root)
    {
        super(root, VoidSnailMesh::get);
        body = part("body");
        head = part("head");
        eyeR = part("eye_r");
        eyeL = part("eye_l");
        shell = part("shell");
        ring = part("ring");
    }

    @Override
    protected void animate(VoidSnailEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        body.zScale = 1 + Mth.sin(walk * 0.8f) * 0.06f * amount;
        head.yRot = yaw * 0.6f;
        eyeR.xRot = Mth.sin(age * 0.09f) * 0.2f;
        eyeL.xRot = Mth.sin(age * 0.09f + 1.5f) * 0.2f;
        float pull = hold(e.anim(com.yanonami.magick.entity.VoidSnailEntity.PULL, age, com.yanonami.magick.entity.VoidSnailEntity.PULL_TICKS), 0.2f);
        ring.yRot = age * (0.05f + 0.5f * pull);
        ring.zRot = 0.35f;
        shell.xScale = shell.yScale = shell.zScale = 1 + 0.12f * pull + Mth.sin(age * 1.5f) * 0.03f * pull;
        eyeR.xRot -= 0.8f * pull;
        eyeL.xRot -= 0.8f * pull;
    }
}
