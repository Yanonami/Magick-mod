package com.yanonami.magick.domain;

import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/**
 * A coreografia de cada domínio, calculada igual no servidor (o dano, em {@link DomainEntity}) e no cliente (o
 * desenho, em DomainHazardRenderer): tudo sai de (semente do domínio, tick desde a abertura), sem nada sincronizado.
 * Posições relativas ao centro do domínio, no chão (y = 0).
 */
public final class DomainHazards
{
    private DomainHazards() {}

    private static final float R = DomainEntity.RADIUS;

    /** Número entre 0 e 1 a partir de (semente, i, canal). */
    public static float hash(long seed, int i, int ch)
    {
        long h = seed * 0x9E3779B97F4A7C15L + i * 0xC2B2AE3D27D4EB4FL + ch * 0x165667B19E3779F9L;
        h ^= h >>> 29;
        h *= 0xBF58476D1CE4E5B9L;
        h ^= h >>> 32;
        return (h & 0xFFFFFF) / (float) 0x1000000;
    }

    /** Ponto do chão dentro do raio r, a partir da semente. */
    public static Vec3 spot(long seed, int i, double r)
    {
        double a = hash(seed, i, 1) * Math.PI * 2, d = Math.sqrt(hash(seed, i, 2)) * r;
        return new Vec3(Math.cos(a) * d, 0, Math.sin(a) * d);
    }

    // ---- Terra: chuva de meteoros ----
    public static final int METEOR_EVERY = 3, METEOR_FALL = 22;

    /** Onde o meteoro i cai, de onde ele vem e quando cai (t de impacto). */
    public static Vec3 meteorTarget(long seed, int i)
    {
        return spot(seed, i, R - 1.5);
    }

    public static Vec3 meteorFrom(long seed, int i)
    {
        double a = hash(seed, i, 3) * Math.PI * 2;
        return meteorTarget(seed, i).add(Math.cos(a) * 7, 24, Math.sin(a) * 7);
    }

    public static int meteorLands(int i)
    {
        return i * METEOR_EVERY + METEOR_FALL;
    }

    // ---- Fogo: ondas de chama saindo do sol ----
    public static final int FLARE_EVERY = 45, FLARE_RUN = 22;

    /** Raio da frente da onda agora, ou -1 se não há onda. */
    public static float flareRadius(int t)
    {
        int k = t % FLARE_EVERY;
        return k < FLARE_RUN ? 3 + (R - 3) * k / FLARE_RUN : -1;
    }

    // ---- Água: maremoto atravessando o domínio ----
    public static final int WAVE_EVERY = 55, WAVE_RUN = 30;

    /** Direção da onda k (no chão). */
    public static Vec3 waveDir(long seed, int k)
    {
        double a = hash(seed, k, 4) * Math.PI * 2;
        return new Vec3(Math.cos(a), 0, Math.sin(a));
    }

    /** Onde a frente da onda está ao longo da direção (de -R a R), ou NaN se não há onda. */
    public static double waveFront(int t)
    {
        int k = t % WAVE_EVERY;
        return k < WAVE_RUN ? -R + 2 * R * k / (double) WAVE_RUN : Double.NaN;
    }

    // ---- Raio: cercas de raio girando entre os pilares ----
    public static final int FENCE_EVERY = 40, FENCE_ON = 22, FENCES = 4;

    public static boolean fenceOn(int t)
    {
        return t % FENCE_EVERY < FENCE_ON;
    }

    /** Ângulo do raio j (cada um é um diâmetro do domínio). */
    public static double fenceAngle(int t, int j)
    {
        return t * 0.018 + j * Math.PI / FENCES;
    }

    // ---- Gravidade: o horizonte se inverte e solta ----
    public static final int FLIP_EVERY = 70, FLIP_UP = 30;

    public static boolean flipped(int t)
    {
        return t % FLIP_EVERY < FLIP_UP;
    }

    // ---- Natureza: as raízes prendem e soltam espinhos ----
    public static final int ROOT_EVERY = 50, ROOT_HOLD = 26;

    public static boolean rooted(int t)
    {
        return t % ROOT_EVERY < ROOT_HOLD;
    }

    // ---- Luz: colunas de sol andando pelo chão ----
    public static final int COLUMNS = 4;
    public static final double COLUMN_R = 1.9;

    public static Vec3 column(long seed, int t, int j)
    {
        float p = hash(seed, j, 5) * 6.28f, q = hash(seed, j, 6) * 6.28f;
        double r = (R - 3) * (0.35 + 0.65 * Math.abs(Mth.sin(t * 0.006f + p)));
        double a = t * (0.012 + j * 0.004) * (j % 2 == 0 ? 1 : -1) + q;
        return new Vec3(Math.cos(a) * r, 0, Math.sin(a) * r);
    }

    // ---- Ar: lâminas de vento cruzando o domínio ----
    public static final int BLADE_EVERY = 7, BLADE_RUN = 16;

    /** Começo e fim do caminho (uma corda do círculo) da lâmina k. */
    public static Vec3[] bladePath(long seed, int k)
    {
        double a = hash(seed, k, 7) * Math.PI * 2, b = a + Math.PI * (0.6 + 0.8 * hash(seed, k, 8));
        double r = R - 0.5;
        return new Vec3[] {new Vec3(Math.cos(a) * r, 0, Math.sin(a) * r), new Vec3(Math.cos(b) * r, 0, Math.sin(b) * r)};
    }

    // ---- Morte: o olhar da galeria ----
    public static final int GAZE_EVERY = 36, GAZE_LOCK = 22;

    // ---- Gelo: congelar até virar estátua e estilhaçar ----
    public static final int ENCASE = 40;
}
