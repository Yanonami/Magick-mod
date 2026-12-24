package com.yanonami.magick.client;

import com.yanonami.magick.entity.MagickBeast;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;

import java.util.function.BiFunction;

/** Base dos modelos dos mobs da segunda leva: acha as peças pelo nome e tem as curvas de animação. */
public abstract class BeastModel<T extends MagickBeast> extends HierarchicalModel<T>
{
    protected final ModelPart root;
    private final BiFunction<ModelPart, String, ModelPart> lookup;

    protected BeastModel(ModelPart root, BiFunction<ModelPart, String, ModelPart> lookup)
    {
        this.root = root;
        this.lookup = lookup;
    }

    protected ModelPart part(String name)
    {
        return lookup.apply(root, name);
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(T mob, float limbSwing, float limbSwingAmount, float age, float headYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        animate(mob, limbSwing, Math.min(limbSwingAmount, 1f), age, headYaw * Mth.DEG_TO_RAD, headPitch * Mth.DEG_TO_RAD);
    }

    protected abstract void animate(T mob, float walk, float amount, float age, float yaw, float pitch);

    /** Quatro patas: diagonais juntas. */
    protected static void trot(ModelPart fr, ModelPart fl, ModelPart br, ModelPart bl, float walk, float amount, float swing)
    {
        float c = Mth.cos(walk) * swing * amount;
        fr.xRot += c;
        bl.xRot += c;
        fl.xRot -= c;
        br.xRot -= c;
    }

    /** Pulso 0..1..0. */
    protected static float bump(float t)
    {
        return t <= 0f ? 0f : Mth.sin(t * Mth.PI);
    }

    /** Sobe rápido, fica, e solta no fim. */
    protected static float hold(float t, float edge)
    {
        return t <= 0f ? 0f : Math.min(1f, Math.min(t, 1f - t) / edge);
    }

    /** Preparação até "split" e golpe depois. */
    protected static float windup(float t, float split)
    {
        if (t <= 0f)
            return 0f;
        return t < split ? t / split : 1f - (t - split) / (1f - split);
    }
}
