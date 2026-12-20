package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import com.yanonami.magick.client.mesh.DeathPatronMesh;
import com.yanonami.magick.entity.DeathPatronEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

/**
 * Higan: duas caudas de raposa ondulando, almas flutuando em volta, sombrinha no ombro e o lírio
 * na mão. No corte iai a katana sai da bainha (a lâmina na mão só aparece durante o golpe); na
 * Sombrinha Giratória ela gira à frente como um escudo.
 */
public class DeathPatronModel extends PatronBeastModel<DeathPatronEntity>
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "death_patron"), "main");
    private final ModelPart[][] tails = new ModelPart[2][3];
    private final ModelPart katana, blade, umbrella, canopy, lily, earR, earL, hair, wisp0, wisp1;

    public DeathPatronModel(ModelPart root)
    {
        super(root, DeathPatronMesh::get);
        for (int i = 0; i < 3; i++)
        {
            tails[0][i] = part("tail_r" + i);
            tails[1][i] = part("tail_l" + i);
        }
        katana = part("katana");
        blade = part("blade");
        umbrella = part("umbrella");
        canopy = part("canopy");
        lily = part("lily");
        earR = part("ear_r");
        earL = part("ear_l");
        hair = part("hair");
        wisp0 = part("wisp0");
        wisp1 = part("wisp1");
    }

    @Override
    protected void animate(DeathPatronEntity p, float limbSwing, float amount, float age, boolean fallen)
    {
        blade.visible = false;
        katana.visible = true;
        lily.visible = true;
        for (int s = 0; s < 2; s++)
            for (int i = 0; i < 3; i++)
            {
                float phase = age * 0.08f - i * 0.8f + s * 1.7f;
                tails[s][i].yRot += Mth.sin(phase) * (0.15f + i * 0.08f) * (s == 0 ? 1 : -1);
                tails[s][i].xRot += Mth.cos(phase) * 0.06f;
            }
        hair.xRot += amount * 0.4f + Mth.sin(age * 0.09f) * 0.05f;
        if (fallen)
        {
            earR.zRot -= 0.7f;
            earL.zRot += 0.7f;
            umbrella.zRot -= 1.0f;
            wisp0.visible = wisp1.visible = false;
            return;
        }
        wisp0.visible = wisp1.visible = true;
        earR.xRot += amount * 0.3f + Mth.sin(age * 0.07f) * 0.05f;
        earL.xRot += amount * 0.3f + Mth.sin(age * 0.07f + 1f) * 0.05f;
        canopy.yRot += Mth.sin(age * 0.05f) * 0.15f;
        // Almas girando devagar em volta.
        float wa = age * 0.06f;
        wisp0.x = Mth.cos(wa) * 9f;
        wisp0.z = Mth.sin(wa) * 9f;
        wisp0.y = 4f + Mth.sin(age * 0.13f) * 1.5f;
        wisp1.x = Mth.cos(wa + Mth.PI) * 9f;
        wisp1.z = Mth.sin(wa + Mth.PI) * 9f;
        wisp1.y = 4f + Mth.sin(age * 0.13f + 2f) * 1.5f;

        float st = p.anim(DeathPatronEntity.SLASH, age, DeathPatronEntity.SLASH_TICKS);
        if (st > 0f)
        {
            // Mão na bainha, saca e corta num arco largo, agachado.
            blade.visible = st > 0.2f;
            katana.visible = !blade.visible;
            lily.visible = false;
            float draw = st < 0.2f ? st / 0.2f : 0f;
            float cut = st >= 0.2f ? Math.min(1f, (st - 0.2f) / 0.25f) : 0f;
            float rest = st > 0.55f ? (st - 0.55f) / 0.45f : 0f;
            float swing = cut * (1f - rest);
            armL.xRot += -0.4f * draw - 1.3f * swing;
            armL.yRot += 0.9f * draw - 1.5f * swing;
            body.yRot += -0.5f * draw + 0.7f * swing;
            body.xRot += 0.3f * bump(st);
            root.y += 2f * bump(st);
            if (legR != null) legR.xRot -= 0.6f * bump(st);
            if (legL != null) legL.xRot += 0.5f * bump(st);
            hair.xRot += 0.8f * swing;
        }
        float pt = p.anim(DeathPatronEntity.PETALS, age, DeathPatronEntity.PETALS_TICKS);
        if (pt > 0f)
        {
            // Ergue o lírio e sopra as pétalas.
            float b = bump(pt);
            armL.xRot -= 1.0f * b;
            if (foreL != null) foreL.xRot -= 0.3f * b;
            head.xRot -= 0.15f * b;
            lily.yRot += pt * Mth.TWO_PI * 2f;
        }
        float sp = p.anim(DeathPatronEntity.SPIN, age, DeathPatronEntity.SPIN_TICKS);
        if (sp > 0f)
        {
            // Sombrinha à frente, girando como um escudo.
            float b = hold(sp, 0.12f);
            armR.xRot -= 1.2f * b;
            umbrella.xRot -= 1.0f * b;
            umbrella.zRot += 0.3f * b;
            canopy.yRot += age * 1.2f * b;
        }
        float ht = p.anim(DeathPatronEntity.HARVEST, age, DeathPatronEntity.HARVEST_TICKS);
        if (ht > 0f)
        {
            // Braços abertos, cabeça para trás, as almas fecham a roda.
            float b = hold(ht, 0.15f);
            armR.zRot += 0.9f * b;
            armL.zRot -= 1.1f * b;
            head.xRot -= 0.5f * b;
            root.y -= 1.5f * b;
            wisp0.x *= 1f - 0.6f * b;
            wisp0.z *= 1f - 0.6f * b;
            wisp1.x *= 1f - 0.6f * b;
            wisp1.z *= 1f - 0.6f * b;
        }
        float sw = bump(p.anim(DeathPatronEntity.SWING, age, DeathPatronEntity.SWING_TICKS));
        if (sw > 0f)
        {
            armL.xRot -= 1.5f * sw;
            armL.yRot += 0.4f * sw;
            body.yRot -= 0.2f * sw;
        }
    }
}
