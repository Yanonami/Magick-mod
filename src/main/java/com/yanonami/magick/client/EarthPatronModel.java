package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.EarthPatronMesh;
import com.yanonami.magick.entity.EarthPatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/** Akatsuchi: oni corcunda; a cauda de dragão serpenteia, as penas tremulam, a clava pesa. */
public class EarthPatronModel extends PatronBeastModel<EarthPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "earth_patron"), "main");
    private final ModelPart[] tail = new ModelPart[5];
    private final ModelPart featherR, featherL, club;

    public EarthPatronModel(ModelPart root)
    {
        super(root, EarthPatronMesh::get);
        for (int i = 0; i < 4; i++)
            tail[i] = part("tail" + i);
        tail[4] = part("tail_tip");
        featherR = part("feather_r");
        featherL = part("feather_l");
        club = part("club");
    }

    @Override
    protected void animate(EarthPatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        for (int i = 0; i < tail.length; i++)
            tail[i].yRot += Mth.sin(age * 0.09f - i * 0.6f + limbSwing * 0.3f) * (0.12f + i * 0.05f);
        if (fallen)
        {
            tail[0].xRot += 0.5f;
            return;
        }
        featherR.zRot += Mth.sin(age * 0.17f) * 0.08f;
        featherL.zRot -= Mth.sin(age * 0.17f + 1f) * 0.08f;
        // A clava balança com o passo.
        club.xRot += Mth.cos(limbSwing * 0.8f) * 0.15f * amount;

        float qt = p.anim(EarthPatronEntity.QUAKE, age, EarthPatronEntity.QUAKE_TICKS);
        if (qt > 0f)
        {
            // Ergue a clava com as duas mãos por cima da cabeça e martela o chão.
            float up = qt < 0.5f ? qt / 0.5f : 0f;
            float down = qt >= 0.5f ? 1f - (qt - 0.5f) * 2f : 0f;
            armR.xRot += -2.6f * up + 0.2f * down;
            armL.xRot += -2.6f * up + 0.2f * down;
            armL.zRot += 0.5f * (up + down);
            armR.zRot -= 0.3f * (up + down);
            club.xRot += 1.4f * up;
            body.xRot += -0.25f * up + 0.45f * down;
            head.xRot += 0.3f * down;
            if (legR != null) legR.xRot -= 0.4f * (up + down);
        }
        float spikes = bump(p.anim(EarthPatronEntity.SPIKES, age, EarthPatronEntity.SPIKES_TICKS));
        if (spikes > 0f)
        {
            // Crava a clava no chão à frente e a arrasta.
            armR.xRot -= 1.0f * spikes;
            if (foreR != null) foreR.xRot += 0.4f * spikes;
            body.xRot += 0.3f * spikes;
            body.yRot -= 0.3f * spikes;
        }
        float t = p.anim(EarthPatronEntity.THROW, age, EarthPatronEntity.THROW_TICKS);
        if (t > 0f)
        {
            // Arranca a rocha com a mão esquerda e arremessa por cima do ombro.
            armL.xRot += t < 0.45f ? -2.9f * (t / 0.45f) : -2.9f + 3.6f * ((t - 0.45f) / 0.55f);
            body.yRot += (t < 0.45f ? 0.4f : -0.3f) * bump(t);
        }
        float skin = bump(p.anim(EarthPatronEntity.SKIN, age, EarthPatronEntity.SKIN_TICKS));
        if (skin > 0f)
        {
            // Se encolhe e bate no peito, endurecendo a pele.
            armR.xRot -= 1.1f * skin;
            armL.xRot -= 1.1f * skin;
            armR.zRot += 0.6f * skin;
            armL.zRot -= 0.6f * skin;
            head.xRot += 0.3f * skin;
            root.y += 1.5f * skin;
        }
        float sw = p.anim(EarthPatronEntity.SWING, age, EarthPatronEntity.SWING_TICKS);
        if (sw > 0f)
        {
            float w = windup(sw, 0.4f);
            armR.xRot += sw < 0.4f ? -2.0f * w : -2.0f * w + 0.6f * (1f - w);
            club.xRot += 0.8f * w;
            body.yRot += 0.35f * bump(sw);
        }
    }
}
