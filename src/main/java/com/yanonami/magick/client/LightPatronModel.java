package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.LightPatronMesh;
import com.yanonami.magick.entity.LightPatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Lumiku: a auréola gira devagar sobre a cabeça, a cabeça vira de lado como de coruja e o espelho flutua à frente.
 * Raio: aponta o espelho; Clarão: abre as asas; Sol Nascente: ergue o espelho e as asas, a auréola acelera;
 * Auréola: a auréola desce e cresce em volta dela.
 */
public class LightPatronModel extends PatronBeastModel<LightPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "light_patron"), "main");
    private final ModelPart halo, mirror, tail;

    public LightPatronModel(ModelPart root)
    {
        super(root, LightPatronMesh::get);
        halo = part("halo");
        mirror = part("mirror");
        tail = part("tail");
    }

    @Override
    protected void animate(LightPatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        halo.yRot += age * 0.03f;
        tail.xRot += Mth.sin(age * 0.07f) * 0.05f + amount * 0.2f;
        if (fallen)
        {
            halo.y += 4f;
            halo.zRot += 0.5f;
            mirror.y += 9f;
            mirror.xRot += 1.4f;
            return;
        }
        // Inclinação curiosa de coruja, de vez em quando.
        head.zRot += Mth.sin(age * 0.021f) > 0.85f ? 0.35f : 0f;
        mirror.y += Mth.sin(age * 0.1f) * 0.6f;
        mirror.zRot += Mth.sin(age * 0.04f) * 0.1f;

        float rt = p.anim(LightPatronEntity.RAY, age, LightPatronEntity.RAY_TICKS);
        if (rt > 0f)
        {
            float h = hold(rt, 0.2f);
            mirror.y -= 3f * h;
            mirror.z -= 2f * h;
            armR.zRot += 0.6f * h;
            armL.zRot -= 0.6f * h;
            head.xRot += 0.2f * h;
        }
        float ft = bump(p.anim(LightPatronEntity.FLASH, age, LightPatronEntity.FLASH_TICKS));
        if (ft > 0f)
        {
            armR.zRot += 1.6f * ft;
            armL.zRot -= 1.6f * ft;
            if (foreR != null) foreR.zRot += 0.4f * ft;
            if (foreL != null) foreL.zRot -= 0.4f * ft;
            body.xRot -= 0.15f * ft;
        }
        float bt = p.anim(LightPatronEntity.SUNBURST, age, LightPatronEntity.SUNBURST_TICKS);
        if (bt > 0f)
        {
            float split = LightPatronEntity.BURST_AT / (float) LightPatronEntity.SUNBURST_TICKS;
            float w = windup(bt, split);
            mirror.y -= 8f * w;
            mirror.xRot -= 0.6f * w;
            armR.zRot += 1.2f * w;
            armL.zRot -= 1.2f * w;
            halo.yRot += age * 0.4f * w;
            head.xRot -= 0.4f * w;
            root.y -= 2f * w;
        }
        float ht = p.anim(LightPatronEntity.HALO, age, LightPatronEntity.HALO_TICKS);
        if (ht > 0f)
        {
            float h = hold(ht, 0.2f);
            halo.y += 8f * h;
            halo.xScale = halo.zScale = 1f + 1.2f * h;
            armR.zRot -= 0.3f * h;
            armL.zRot += 0.3f * h;
            armR.xRot -= 0.5f * h;
            armL.xRot -= 0.5f * h;
        }
        float sw = bump(p.anim(LightPatronEntity.SWING, age, LightPatronEntity.SWING_TICKS));
        if (sw > 0f)
        {
            head.xRot += 0.7f * sw;
            body.xRot += 0.3f * sw;
            armR.zRot += 0.5f * sw;
            armL.zRot -= 0.5f * sw;
        }
    }
}
