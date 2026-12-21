package com.yanonami.magick.client.arcana;

import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.util.Mth;

/** Base dos modelos dos demônios: lê as ações da entidade como curvas 0..1 para cada modelo animar do seu jeito. */
public abstract class DemonModel extends HierarchicalModel<ArcanaDemonEntity>
{
    /** 0..1..0 dentro da ação (sobe rápido, segura, desce). */
    protected static float action(ArcanaDemonEntity demon, int action, float age)
    {
        return window(demon.since(action, age), ArcanaDemonEntity.LENGTH[action]);
    }

    static float window(float t, float length)
    {
        if (t < 0 || t > length)
            return 0;
        float u = t / length;
        float in = Mth.clamp(u / 0.2f, 0, 1), out = Mth.clamp((1 - u) / 0.3f, 0, 1);
        float k = Math.min(in, out);
        return k * k * (3 - 2 * k);
    }

    protected static float ease(float t)
    {
        t = Mth.clamp(t, 0, 1);
        return t * t * (3 - 2 * t);
    }

    /**
     * Golpe no chão: ergue (0 até o golpe-6), desce com tudo até o golpe, segura e volta.
     * Devolve 0 parado, 1 erguido; e {@code hit} dá o tranco da batida.
     */
    protected static float raise(ArcanaDemonEntity demon, float age)
    {
        float t = demon.since(ArcanaDemonEntity.SLAM, age);
        int hit = ArcanaDemonEntity.SLAM_HIT, len = ArcanaDemonEntity.LENGTH[ArcanaDemonEntity.SLAM];
        if (t < 0 || t > len)
            return 0;
        if (t < hit - 5)
            return ease(t / (hit - 5));
        if (t < hit)
            return 1 - ease((t - hit + 5) / 5f) * 1.25f;
        if (t < hit + 10)
            return -0.25f;
        return -0.25f * (1 - ease((t - hit - 10) / (len - hit - 10)));
    }

    /** Tremor logo depois da batida no chão (0..1). */
    protected static float impact(ArcanaDemonEntity demon, float age)
    {
        float t = demon.since(ArcanaDemonEntity.SLAM, age) - ArcanaDemonEntity.SLAM_HIT;
        return t < 0 || t > 12 ? 0 : 1 - t / 12f;
    }
}
