package com.yanonami.magick.spell;

import com.yanonami.magick.particle.MagicParticleOptions;
import com.yanonami.magick.registry.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * O padrão visual de todas as magias, em quatro momentos: lançamento (anel na mão + faíscas),
 * rastro (núcleo claro, faíscas e partículas do elemento), impacto (ondas de choque, faíscas e raios) e aura
 * (espiral de faíscas em volta de quem está sob o efeito). Cada elemento usa a sua paleta e
 * mistura a sua partícula própria ({@link SpellElement#accent}).
 *
 * Funciona nos dois lados: no servidor envia as partículas aos jogadores por perto, no cliente cria direto.
 */
public final class SpellFx
{
    private SpellFx() {}

    public static MagicParticleOptions spark(SpellElement element, boolean core, float scale)
    {
        // Água não solta faíscas: no lugar delas, bolhas.
        if (element == SpellElement.WATER)
            return MagicParticleOptions.of(ModParticles.BUBBLE.get(), core ? 0xEAF7FF : 0x9FD6FF, scale * 0.9f);
        return MagicParticleOptions.of(ModParticles.SPARK.get(), core ? element.coreColor() : element.glowColor(), scale);
    }

    /**
     * A partícula "de matéria" do elemento: folhas na Natureza, cinzas na Morte, lascas de pedra
     * na Gravidade, brasas no Fogo, flocos de neve no Gelo. Elemento novo: escolha (ou crie) a partícula dele aqui.
     */
    public static MagicParticleOptions mote(SpellElement element, float scale)
    {
        return switch (element)
        {
            case NATURE -> MagicParticleOptions.of(ModParticles.LEAF.get(), 0x5DB83A, scale);
            case DEATH -> MagicParticleOptions.of(ModParticles.ASH.get(), 0x3B3442, scale);
            case GRAVITY -> MagicParticleOptions.of(ModParticles.DEBRIS.get(), 0x8C7FA6, scale);
            case FIRE -> MagicParticleOptions.of(ModParticles.EMBER.get(), 0xFF8A2A, scale);
            case ICE -> MagicParticleOptions.of(ModParticles.FROST.get(), 0xDDF4FF, scale);
            case EARTH -> MagicParticleOptions.of(ModParticles.DEBRIS.get(), 0x8A6A45, scale);
            case WATER -> MagicParticleOptions.of(ModParticles.DROPLET.get(), 0x5AA8FF, scale);
            case LIGHTNING -> MagicParticleOptions.of(ModParticles.SPARK.get(), 0xFFF3A0, scale * 0.8f);
            case AIR -> MagicParticleOptions.of(ModParticles.ASH.get(), 0xE6FFF8, scale);
            case LIGHT -> MagicParticleOptions.of(ModParticles.SPARK.get(), 0xFFE07A, scale);
        };
    }

    public static MagicParticleOptions shockwave(SpellElement element, boolean core, float scale)
    {
        return MagicParticleOptions.of(ModParticles.SHOCKWAVE.get(), core ? element.coreColor() : element.glowColor(), scale);
    }

    /** Uma partícula com velocidade, no servidor ou no cliente. */
    public static void emit(Level level, ParticleOptions particle, double x, double y, double z, double vx, double vy, double vz)
    {
        if (level instanceof ServerLevel server)
            server.sendParticles(particle, x, y, z, 0, vx, vy, vz, 1.0);
        else
            level.addParticle(particle, x, y, z, vx, vy, vz);
    }

    /** Ponto aproximado da mão que segura o livro, um pouco à frente do jogador. */
    public static Vec3 handPosition(Player player)
    {
        Vec3 look = player.getViewVector(1f);
        Vec3 right = look.cross(new Vec3(0, 1, 0));
        right = right.lengthSqr() < 1e-4 ? new Vec3(1, 0, 0) : right.normalize();
        return player.getEyePosition().add(look.scale(0.6)).add(right.scale(0.3)).add(0, -0.3, 0);
    }

    /** Lançamento: onda de choque na mão e um cone de faíscas na direção do feitiço. */
    public static void castBurst(Level level, SpellElement element, Vec3 at, Vec3 dir)
    {
        RandomSource random = level.random;
        emit(level, shockwave(element, false, 1.1f), at.x, at.y, at.z, 0, 0, 0);
        emit(level, shockwave(element, true, 0.6f), at.x, at.y, at.z, 0, 0, 0);
        for (int i = 0; i < 12; i++)
        {
            Vec3 v = dir.scale(0.15 + random.nextDouble() * 0.25).add(jitter(random, 0.08));
            emit(level, spark(element, i % 3 == 0, 1.2f), at.x, at.y, at.z, v.x, v.y, v.z);
        }
        for (int i = 0; i < 6; i++)
        {
            Vec3 v = dir.scale(0.06).add(jitter(random, 0.07));
            emit(level, mote(element, 1f), at.x, at.y, at.z, v.x, v.y + 0.02, v.z);
        }
        element.accent(level, at.x, at.y, at.z, dir.x * 0.1, dir.y * 0.1, dir.z * 0.1);
    }

    /** Rastro de um projétil, a cada tick (cliente). */
    public static void trail(Level level, SpellElement element, Vec3 pos, RandomSource random)
    {
        level.addParticle(spark(element, true, 1.8f), pos.x, pos.y, pos.z, 0, 0, 0);
        for (int i = 0; i < 2; i++)
        {
            Vec3 v = jitter(random, 0.03);
            level.addParticle(spark(element, false, 1.1f), pos.x + v.x * 4, pos.y + v.y * 4, pos.z + v.z * 4, v.x, v.y, v.z);
        }
        if (random.nextInt(3) == 0)
            level.addParticle(mote(element, 0.8f), pos.x, pos.y, pos.z, 0, 0.005, 0);
        if (random.nextInt(5) == 0)
            crackle(level, element, pos, pos.add(jitter(random, 0.6)), random);
    }

    /** Impacto: duas ondas de choque, faíscas para todo lado, partículas do elemento e raios curtos. */
    public static void impact(Level level, SpellElement element, Vec3 at, float radius)
    {
        RandomSource random = level.random;
        emit(level, shockwave(element, false, 2.2f * radius), at.x, at.y, at.z, 0, 0, 0);
        emit(level, shockwave(element, true, 1.2f * radius), at.x, at.y, at.z, 0, 0, 0);
        for (int i = 0; i < 22; i++)
        {
            Vec3 v = jitter(random, 0.5).normalize().scale(0.12 + random.nextDouble() * 0.2 * radius);
            emit(level, spark(element, i % 4 == 0, 1.3f), at.x, at.y, at.z, v.x, v.y, v.z);
        }
        for (int i = 0; i < 12; i++)
        {
            Vec3 o = jitter(random, 0.4 * radius);
            emit(level, mote(element, 1.1f), at.x + o.x, at.y + o.y, at.z + o.z, o.x * 0.25, 0.05 + o.y * 0.1, o.z * 0.25);
        }
        for (int i = 0; i < 3; i++)
            crackle(level, element, at, at.add(jitter(random, 1.6 * radius)), random);
        for (int i = 0; i < 6; i++)
        {
            Vec3 v = jitter(random, 0.15);
            element.accent(level, at.x, at.y, at.z, v.x, v.y, v.z);
        }
    }

    /** Aura de quem está sob o efeito de uma magia: fios de faísca subindo em espiral. */
    public static void aura(Level level, SpellElement element, LivingEntity entity, int strands)
    {
        double radius = entity.getBbWidth() * 0.75 + 0.25;
        double height = entity.getBbHeight();
        float spin = entity.tickCount * 0.35f;
        for (int i = 0; i < strands; i++)
        {
            float angle = spin + i * Mth.TWO_PI / strands;
            double rise = ((entity.tickCount * 0.06 + (double) i / strands) % 1.0) * height;
            emit(level, spark(element, i == 0, 1f), entity.getX() + Mth.cos(angle) * radius, entity.getY() + rise,
                    entity.getZ() + Mth.sin(angle) * radius, 0, 0.01, 0);
        }
        if (entity.tickCount % 6 == 0)
            emit(level, mote(element, 0.9f), entity.getX() + (level.random.nextDouble() - 0.5) * radius * 2,
                    entity.getY() + level.random.nextDouble() * height,
                    entity.getZ() + (level.random.nextDouble() - 0.5) * radius * 2, 0, 0.01, 0);
    }

    /** Raio elétrico em zigue-zague de "from" a "to", feito de faíscas. */
    public static void crackle(Level level, SpellElement element, Vec3 from, Vec3 to, RandomSource random)
    {
        if (element == SpellElement.WATER)
        {
            // Na Água, no lugar do raio: uma fileira de bolhas.
            for (int i = 0; i < 5; i++)
            {
                Vec3 q = from.lerp(to, random.nextDouble()).add(jitter(random, 0.1));
                emit(level, spark(element, i % 2 == 0, 1.1f), q.x, q.y, q.z, 0, 0.02, 0);
            }
            return;
        }
        int segments = 7;
        Vec3 step = to.subtract(from).scale(1.0 / segments);
        double wobble = step.length() * 0.6;
        Vec3 p = from;
        for (int i = 1; i <= segments; i++)
        {
            Vec3 next = from.add(step.scale(i));
            if (i < segments)
                next = next.add(jitter(random, wobble));
            for (int k = 0; k < 3; k++)
            {
                Vec3 q = p.lerp(next, k / 3.0);
                emit(level, spark(element, true, 0.7f), q.x, q.y, q.z, 0, 0, 0);
            }
            p = next;
        }
    }

    private static Vec3 jitter(RandomSource random, double size)
    {
        return new Vec3((random.nextDouble() - 0.5) * 2 * size, (random.nextDouble() - 0.5) * 2 * size,
                (random.nextDouble() - 0.5) * 2 * size);
    }
}
