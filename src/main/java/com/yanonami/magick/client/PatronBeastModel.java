package com.yanonami.magick.client;

import com.yanonami.magick.entity.PatronEntity;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;

import java.util.function.BiFunction;

/**
 * Base dos patronos detalhados (Terra, Raio, Gelo, Gravidade e Morte). Cuida do que é igual para
 * todos: andar (pernas, canelas e braços balançando, o corpo subindo e descendo), flutuar (para quem
 * não anda), respirar parado, a cabeça seguindo o olhar e o corpo mole quando caído. Tudo é somado
 * à pose de repouso do modelo (as rotações de Mobs.java). Cada patrono acrescenta as próprias peças
 * (orelhas, caudas, asas, armas) e os ataques em {@link #animate}.
 * Peças obrigatórias: body, head, arm_r, arm_l. Opcionais: forearm_r/l, leg_r/l, shin_r/l.
 */
public abstract class PatronBeastModel<T extends PatronEntity> extends HierarchicalModel<T>
{
    protected final ModelPart root, body, head, armR, armL;
    protected final @Nullable ModelPart foreR, foreL, legR, legL, shinR, shinL;
    private final BiFunction<ModelPart, String, ModelPart> lookup;

    protected PatronBeastModel(ModelPart root, BiFunction<ModelPart, String, ModelPart> lookup)
    {
        this.root = root;
        this.lookup = lookup;
        body = part("body");
        head = part("head");
        armR = part("arm_r");
        armL = part("arm_l");
        foreR = opt("forearm_r");
        foreL = opt("forearm_l");
        legR = opt("leg_r");
        legL = opt("leg_l");
        shinR = opt("shin_r");
        shinL = opt("shin_l");
    }

    protected ModelPart part(String name)
    {
        return lookup.apply(root, name);
    }

    protected @Nullable ModelPart opt(String name)
    {
        try
        {
            return lookup.apply(root, name);
        }
        catch (IllegalArgumentException e)
        {
            return null;
        }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    /** Se o patrono anda (false para quem flutua ou voa). */
    protected boolean walks()
    {
        return true;
    }

    @Override
    public void setupAnim(T patron, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float amount = Math.min(limbSwingAmount, 1f);
        float walk = limbSwing * 0.8f;
        if (patron.isFallen())
        {
            head.xRot += 0.5f;
            head.zRot += 0.2f;
            armR.zRot += 0.4f;
            armL.zRot -= 0.4f;
            if (foreR != null) foreR.xRot += 0.3f;
            if (foreL != null) foreL.xRot += 0.3f;
            if (legR != null) legR.xRot -= 0.3f;
            if (legL != null) legL.xRot -= 0.2f;
            animate(patron, limbSwing, 0f, age, true);
            return;
        }
        if (walks())
        {
            float c = Mth.cos(walk);
            if (legR != null) legR.xRot += c * 0.8f * amount;
            if (legL != null) legL.xRot -= c * 0.8f * amount;
            if (shinR != null) shinR.xRot += Math.max(0f, Mth.sin(walk)) * 0.7f * amount;
            if (shinL != null) shinL.xRot += Math.max(0f, -Mth.sin(walk)) * 0.7f * amount;
            root.y -= Math.abs(c) * 0.7f * amount;
            body.zRot += c * 0.05f * amount;
        }
        else
        {
            root.y += Mth.sin(age * 0.1f) * 1.0f;
            if (legR != null) legR.xRot += amount * 0.4f + Mth.sin(age * 0.1f) * 0.08f;
            if (legL != null) legL.xRot += amount * 0.4f - Mth.sin(age * 0.1f) * 0.08f;
            body.xRot += amount * 0.15f;
        }
        armR.xRot -= Mth.cos(walk) * 0.6f * amount;
        armL.xRot += Mth.cos(walk) * 0.6f * amount;
        if (foreR != null) foreR.xRot -= 0.2f * amount;
        if (foreL != null) foreL.xRot -= 0.2f * amount;
        // Respirando: ombros e cabeça sobem e descem de leve.
        float breath = Mth.sin(age * 0.08f);
        body.xRot += breath * 0.02f;
        armR.zRot += breath * 0.04f;
        armL.zRot -= breath * 0.04f;
        head.xRot += breath * 0.03f;
        head.yRot += netHeadYaw * Mth.DEG_TO_RAD * 0.8f;
        head.xRot += headPitch * Mth.DEG_TO_RAD * 0.6f;
        animate(patron, limbSwing, amount, age, false);
    }

    /** Peças próprias e ataques. Em "fallen" o patrono está caído (desmaiado). */
    protected abstract void animate(T patron, float limbSwing, float amount, float age, boolean fallen);

    /** Pulso de 0 a 1 a 0 ao longo da animação (0..1). */
    protected static float bump(float t)
    {
        return t <= 0f ? 0f : Mth.sin(t * Mth.PI);
    }

    /** Preparação (0..1 até "split") seguida do golpe (1..0 depois de "split"). */
    protected static float windup(float t, float split)
    {
        if (t <= 0f)
            return 0f;
        return t < split ? t / split : 1f - (t - split) / (1f - split);
    }

    /** Sobe rápido e fica (0..1), e solta no fim: para golpes sustentados. */
    protected static float hold(float t, float edge)
    {
        if (t <= 0f)
            return 0f;
        return Math.min(1f, Math.min(t, 1f - t) / edge);
    }
}
