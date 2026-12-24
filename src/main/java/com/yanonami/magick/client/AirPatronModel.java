package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.AirPatronMesh;
import com.yanonami.magick.entity.AirPatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Fuuga: o cachecol tremula no vento (mais forte correndo), as orelhas balançam e a cauda ondula. Foice: corte
 * cruzado; Passo: inclinado para a frente, braços para trás; Ciclone: o corpo inteiro gira; Mergulho: encolhe
 * no ar e gira para a frente.
 */
public class AirPatronModel extends PatronBeastModel<AirPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "air_patron"), "main");
    private final ModelPart scarf, scarfTip, tail, earR, earL;

    public AirPatronModel(ModelPart root)
    {
        super(root, AirPatronMesh::get);
        scarf = part("scarf");
        scarfTip = part("scarf_tip");
        tail = part("tail");
        earR = part("ear_r");
        earL = part("ear_l");
    }

    @Override
    protected void animate(AirPatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        float flap = Mth.sin(age * (0.3f + amount * 0.4f));
        scarf.xRot += flap * 0.1f - (fallen ? 0.6f : amount * 0.2f);
        scarf.yRot += Mth.cos(age * 0.2f) * 0.15f;
        scarfTip.xRot += Mth.sin(age * 0.35f + 1f) * 0.25f;
        tail.yRot += Mth.sin(age * 0.12f) * 0.25f;
        tail.xRot -= amount * 0.4f;
        if (fallen)
        {
            earR.zRot -= 0.8f;
            earL.zRot += 0.8f;
            return;
        }
        earR.zRot += Mth.sin(age * 0.1f) * 0.08f;
        earL.zRot -= Mth.sin(age * 0.1f + 0.7f) * 0.08f;
        earR.xRot += amount * 0.4f;
        earL.xRot += amount * 0.4f;

        float ct = bump(p.anim(AirPatronEntity.CUT, age, AirPatronEntity.CUT_TICKS));
        if (ct > 0f)
        {
            armR.xRot -= 1.8f * ct;
            armR.yRot += 0.8f * ct;
            armL.xRot -= 1.8f * ct;
            armL.yRot -= 0.8f * ct;
            body.yRot += 0.3f * ct;
        }
        float dt = bump(p.anim(AirPatronEntity.DASH, age, AirPatronEntity.DASH_TICKS));
        if (dt > 0f)
        {
            body.xRot += 0.6f * dt;
            head.xRot -= 0.3f * dt;
            armR.xRot += 1.2f * dt;
            armL.xRot += 1.2f * dt;
            root.y += 2f * dt;
            scarf.xRot -= 0.5f * dt;
        }
        float yt = p.anim(AirPatronEntity.CYCLONE, age, AirPatronEntity.CYCLONE_TICKS);
        if (yt > 0f)
        {
            float h = hold(yt, 0.15f);
            root.yRot += yt * Mth.TWO_PI * 6f;
            armR.zRot += 1.4f * h;
            armL.zRot -= 1.4f * h;
            scarf.xRot -= 0.7f * h;
        }
        float vt = p.anim(AirPatronEntity.DIVE, age, AirPatronEntity.DIVE_TICKS);
        if (vt > 0f)
        {
            float h = hold(vt, 0.1f);
            float spin = vt > 0.35f ? (vt - 0.35f) / 0.65f : 0f;
            root.xRot += spin * Mth.TWO_PI * 2f;
            body.xRot += 0.5f * h;
            if (legR != null) legR.xRot -= 1.0f * h;
            if (legL != null) legL.xRot -= 1.0f * h;
            armR.xRot -= 1.2f * h;
            armL.xRot -= 1.2f * h;
        }
        float sw = bump(p.anim(AirPatronEntity.SWING, age, AirPatronEntity.SWING_TICKS));
        if (sw > 0f)
        {
            armR.xRot -= 1.5f * sw;
            armR.zRot -= 0.4f * sw;
            body.yRot -= 0.25f * sw;
        }
    }
}
