package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.EmberSalamanderMesh;
import com.yanonami.magick.entity.EmberSalamanderEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Salamandra de Brasa: anda serpenteando o corpo com as patas abertas; ergue a cabeça e abre a boca ao cuspir. */
public class EmberSalamanderModel extends BeastModel<EmberSalamanderEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "ember_salamander"), "main");
    private final ModelPart body, head, jaw, tail, tailTip, legFr, legFl, legBr, legBl;

    public EmberSalamanderModel(ModelPart root)
    {
        super(root, EmberSalamanderMesh::get);
        body = part("body");
        head = part("head");
        jaw = part("jaw");
        tail = part("tail");
        tailTip = part("tail_tip");
        legFr = part("leg_fr");
        legFl = part("leg_fl");
        legBr = part("leg_br");
        legBl = part("leg_bl");
    }

    @Override
    protected void animate(EmberSalamanderEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float w = walk * 1.2f;
        body.yRot = Mth.sin(w) * 0.25f * amount;
        tail.yRot = -Mth.sin(w + 0.6f) * 0.4f * amount + Mth.sin(age * 0.1f) * 0.15f;
        tailTip.yRot = -Mth.sin(w + 1.2f) * 0.4f * amount + Mth.sin(age * 0.1f + 1) * 0.2f;
        legFr.yRot = legBl.yRot = Mth.cos(w) * 0.7f * amount;
        legFl.yRot = legBr.yRot = Mth.cos(w) * 0.7f * amount;
        head.yRot = yaw * 0.7f - body.yRot;
        head.xRot = pitch * 0.5f;
        float spit = bump(e.anim(com.yanonami.magick.entity.EmberSalamanderEntity.SPIT, age, com.yanonami.magick.entity.EmberSalamanderEntity.SPIT_TICKS));
        head.xRot -= 0.5f * spit;
        jaw.xRot = 0.8f * spit;
    }
}
