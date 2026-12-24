package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.SparkFerretMesh;
import com.yanonami.magick.entity.SparkFerretEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Furão Faísca: corre ondulando o corpo comprido; o rabo eriça e treme no choque; estica-se todo no bote. */
public class SparkFerretModel extends BeastModel<SparkFerretEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "spark_ferret"), "main");
    private final ModelPart body, head, tail, tip, fr, fl, br, bl;

    public SparkFerretModel(ModelPart root)
    {
        super(root, SparkFerretMesh::get);
        body = part("body");
        head = part("head");
        tail = part("tail");
        tip = part("tail_tip");
        fr = part("leg_fr");
        fl = part("leg_fl");
        br = part("leg_br");
        bl = part("leg_bl");
    }

    @Override
    protected void animate(SparkFerretEntity f, float walk, float amount, float age, float yaw, float pitch)
    {
        float w = walk * 1.4f;
        fr.xRot = fl.xRot = Mth.cos(w) * 0.9f * amount;          // galope: as da frente juntas
        br.xRot = bl.xRot = -Mth.cos(w) * 0.9f * amount;
        body.xRot = Mth.sin(w) * 0.12f * amount;
        body.y -= Math.abs(Mth.sin(w)) * 1.2f * amount;
        head.yRot = yaw;
        head.xRot = pitch - body.xRot;
        tail.yRot = Mth.sin(age * 0.15f) * 0.4f;
        tail.xRot += Mth.sin(w) * 0.2f * amount;
        tip.yRot = Mth.sin(age * 0.15f + 1f) * 0.3f;
        float zap = bump(f.anim(SparkFerretEntity.ZAP, age, SparkFerretEntity.ZAP_TICKS));
        if (zap > 0f)
        {
            tail.xRot -= 1.2f * zap;
            tip.yRot += Mth.sin(age * 3f) * 0.3f * zap;
            tip.xScale = tip.yScale = tip.zScale = 1f + 0.4f * zap;
            head.xRot -= 0.3f * zap;
        }
        float dash = f.anim(SparkFerretEntity.DASH, age, SparkFerretEntity.DASH_TICKS);
        if (dash > 0f)
        {
            fr.xRot = fl.xRot = -1.2f;
            br.xRot = bl.xRot = 1.2f;
            body.xRot = 0f;
            tail.xRot = 0.3f;
        }
    }
}
