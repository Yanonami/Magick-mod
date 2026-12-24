package com.yanonami.magick.client.beast;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.BeastModel;
import com.yanonami.magick.client.mesh.GeodeTortoiseMesh;
import com.yanonami.magick.entity.GeodeTortoiseEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Tartaruga Geodo: anda devagar balançando o casco; recolhe cabeça e patas no casco; os cristais crescem ao explodir. */
public class GeodeTortoiseModel extends BeastModel<GeodeTortoiseEntity>
{
    public static final ModelLayerLocation LAYER = new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "geode_tortoise"), "main");
    private final ModelPart body, head, crystals, tail, fr, fl, br, bl;

    public GeodeTortoiseModel(ModelPart root)
    {
        super(root, GeodeTortoiseMesh::get);
        body = part("body");
        head = part("head");
        crystals = part("crystals");
        tail = part("tail");
        fr = part("leg_fr");
        fl = part("leg_fl");
        br = part("leg_br");
        bl = part("leg_bl");
    }

    @Override
    protected void animate(GeodeTortoiseEntity t, float walk, float amount, float age, float yaw, float pitch)
    {
        trot(fr, fl, br, bl, walk * 0.6f, amount, 0.5f);
        body.zRot = Mth.sin(walk * 0.6f) * 0.04f * amount;
        head.yRot = yaw * 0.6f;
        head.xRot = pitch * 0.5f + Mth.sin(age * 0.05f) * 0.05f;
        tail.yRot = Mth.sin(age * 0.1f) * 0.3f;
        float pulse = 1f + Mth.sin(age * 0.08f) * 0.05f;
        crystals.xScale = crystals.yScale = crystals.zScale = pulse;
        float hide = hold(t.anim(GeodeTortoiseEntity.HIDE, age, GeodeTortoiseEntity.HIDE_TICKS), 0.12f);
        if (hide > 0f)
        {
            head.z += 4f * hide;
            head.xRot = 0f;
            tail.z -= 2f * hide;
            for (ModelPart leg : new ModelPart[] {fr, fl, br, bl})
            {
                leg.xRot = 0f;
                leg.y -= 3.5f * hide;
                leg.yScale = 1f - 0.6f * hide;
            }
            root.y += 3.5f * hide;
            body.zRot = Mth.sin(age * 0.9f) * 0.03f * hide;
        }
        float burst = bump(t.anim(GeodeTortoiseEntity.BURST, age, GeodeTortoiseEntity.BURST_TICKS));
        if (burst > 0f)
        {
            crystals.xScale = crystals.zScale = pulse + 0.5f * burst;
            crystals.yScale = pulse + 1.2f * burst;
            body.y -= 1.5f * burst;
        }
    }
}
