package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.AbyssAnglerMesh;
import com.yanonami.magick.entity.AbyssAnglerEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Pescador Abissal: gingado nas nadadeiras; a isca balança e, no chamariz, se estica para a frente piscando; a mandíbula escancara na mordida. */
public class AbyssAnglerModel extends BeastModel<AbyssAnglerEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "abyss_angler"), "main");
    private final ModelPart body, jaw, lure, lureTip, finR, finL, tail;

    public AbyssAnglerModel(ModelPart root)
    {
        super(root, AbyssAnglerMesh::get);
        body = part("body");
        jaw = part("jaw");
        lure = part("lure");
        lureTip = part("lure_tip");
        finR = part("fin_r");
        finL = part("fin_l");
        tail = part("tail");
    }

    @Override
    protected void animate(AbyssAnglerEntity e, float walk, float amount, float age, float yaw, float pitch)
    {
        float w = walk * 1.1f;
        finR.xRot = Mth.cos(w) * 0.8f * amount;
        finL.xRot = -Mth.cos(w) * 0.8f * amount;
        body.zRot = Mth.sin(w) * 0.08f * amount;
        body.y += Math.abs(Mth.sin(w)) * -1f * amount;
        tail.yRot = Mth.sin(age * 0.2f) * 0.4f;
        lure.xRot = Mth.sin(age * 0.07f) * 0.15f;
        lureTip.xRot = Mth.sin(age * 0.07f + 1) * 0.25f;
        jaw.xRot = 0.1f + Mth.sin(age * 0.05f) * 0.05f;
        float lure = hold(e.anim(com.yanonami.magick.entity.AbyssAnglerEntity.LURE, age, com.yanonami.magick.entity.AbyssAnglerEntity.LURE_TICKS), 0.15f);
        this.lure.xRot -= 0.7f * lure;
        lureTip.xRot += 0.4f * lure + Mth.sin(age * 0.8f) * 0.1f * lure;
        jaw.xRot += 0.3f * lure;
        float bite = bump(e.anim(com.yanonami.magick.entity.AbyssAnglerEntity.BITE, age, com.yanonami.magick.entity.AbyssAnglerEntity.BITE_TICKS));
        jaw.xRot += 1.0f * bite;
        body.xRot = -0.2f * bite;
    }
}
