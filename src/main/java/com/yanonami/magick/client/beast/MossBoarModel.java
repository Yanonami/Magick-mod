package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.MossBoarMesh;
import com.yanonami.magick.entity.MossBoarEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Javali de Musgo: trote pesado; na investida baixa a cabeça, galopa e sacode as presas. */
public class MossBoarModel extends BeastModel<MossBoarEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "moss_boar"), "main");
    private final ModelPart body, head, tail, legFr, legFl, legBr, legBl;

    public MossBoarModel(ModelPart root)
    {
        super(root, MossBoarMesh::get);
        body = part("body");
        head = part("head");
        tail = part("tail");
        legFr = part("leg_fr");
        legFl = part("leg_fl");
        legBr = part("leg_br");
        legBl = part("leg_bl");
    }

    @Override
    protected void animate(MossBoarEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        trot(legFr, legFl, legBr, legBl, walk * 1.2f, amount, 0.9f);
        head.yRot = yaw * 0.6f;
        head.xRot = pitch * 0.5f + Mth.sin(age * 0.07f) * 0.04f;
        tail.zRot = Mth.sin(age * 0.4f) * 0.4f;
        float charge = hold(e.anim(com.yanonami.magick.entity.MossBoarEntity.CHARGE, age, com.yanonami.magick.entity.MossBoarEntity.CHARGE_TICKS), 0.15f);
        head.xRot += 0.6f * charge;
        head.zRot = Mth.sin(age * 0.9f) * 0.12f * charge;
        if (charge > 0)
        {
            float g = Mth.cos(age * 1.1f) * 1.0f * charge;
            legFr.xRot = legFl.xRot = g;
            legBr.xRot = legBl.xRot = -g;
        }
    }
}
