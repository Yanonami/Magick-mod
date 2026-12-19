package com.yanonami.magick.spell;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * Elemento de uma magia. Define a cor do papel da página e a aparência do ritual de criação
 * na Mesa Arcana (partículas e sons).
 */
public enum SpellElement
{
    DEATH("death", 0xB2AFAA, ChatFormatting.DARK_GRAY),
    NATURE("nature", 0xC2E3A0, ChatFormatting.GREEN);

    private final String id;
    /** Cor que tinge o papel (multiplica a textura clara do papel). */
    private final int paperColor;
    private final ChatFormatting textColor;

    SpellElement(String id, int paperColor, ChatFormatting textColor)
    {
        this.id = id;
        this.paperColor = paperColor;
        this.textColor = textColor;
    }

    public int paperColor()
    {
        return paperColor;
    }

    public Component displayName()
    {
        return Component.translatable("element.magick." + id).withStyle(textColor);
    }

    /** Cliente, a cada tick do ritual: partículas em volta do centro. progress vai de 0 a 1. */
    public void ritualParticles(Level level, Vec3 center, float progress, RandomSource random)
    {
        float ring = 1.1f - progress * 0.5f;
        for (int i = 0; i < 2; i++)
        {
            float a = random.nextFloat() * Mth.TWO_PI;
            double x = center.x + Mth.cos(a) * ring;
            double z = center.z + Mth.sin(a) * ring;
            double y = center.y - 0.3 + random.nextDouble() * 0.4;
            // Velocidade apontando para o centro: as partículas são "sugadas".
            double vx = (center.x - x) * 0.08, vz = (center.z - z) * 0.08;
            switch (this)
            {
                case DEATH -> {
                    level.addParticle(ParticleTypes.SOUL, x, y, z, vx, 0.02, vz);
                    level.addParticle(ParticleTypes.SMOKE, x, y, z, vx, 0.03, vz);
                }
                case NATURE -> {
                    level.addParticle(ParticleTypes.COMPOSTER, x, y, z, vx, 0.02, vz);
                    level.addParticle(ParticleTypes.HAPPY_VILLAGER, x, y, z, vx, 0.02, vz);
                }
            }
        }
        switch (this)
        {
            case DEATH -> {
                if (random.nextInt(3) == 0)
                    level.addParticle(ParticleTypes.SQUID_INK, center.x, center.y, center.z, 0, -0.02, 0);
                if (progress > 0.6f)
                    level.addParticle(ParticleTypes.SCULK_SOUL, center.x, center.y, center.z, 0, 0.04, 0);
            }
            case NATURE -> {
                if (random.nextInt(2) == 0)
                    level.addParticle(ParticleTypes.CHERRY_LEAVES, center.x + (random.nextDouble() - 0.5) * 1.6,
                            center.y + 1.2, center.z + (random.nextDouble() - 0.5) * 1.6, 0, 0, 0);
                if (progress > 0.6f)
                    level.addParticle(ParticleTypes.SPORE_BLOSSOM_AIR, center.x, center.y, center.z, 0, 0.02, 0);
            }
        }
    }

    /** Servidor: som quando o ritual começa. */
    public void playRitualStart(Level level, Vec3 at)
    {
        switch (this)
        {
            case DEATH -> level.playSound(null, at.x, at.y, at.z, SoundEvents.SOUL_ESCAPE, SoundSource.BLOCKS, 1.5f, 0.6f);
            case NATURE -> level.playSound(null, at.x, at.y, at.z, SoundEvents.AZALEA_LEAVES_PLACE, SoundSource.BLOCKS, 1.5f, 0.8f);
        }
        level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 0.6f, 1.6f);
    }

    /** Servidor: explosão de partículas e som quando a página fica pronta. */
    public void finishRitual(ServerLevel level, Vec3 at)
    {
        switch (this)
        {
            case DEATH -> {
                level.sendParticles(ParticleTypes.SOUL, at.x, at.y, at.z, 30, 0.3, 0.3, 0.3, 0.06);
                level.sendParticles(ParticleTypes.LARGE_SMOKE, at.x, at.y, at.z, 20, 0.3, 0.3, 0.3, 0.03);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.WITHER_AMBIENT, SoundSource.BLOCKS, 0.5f, 1.4f);
            }
            case NATURE -> {
                level.sendParticles(ParticleTypes.HAPPY_VILLAGER, at.x, at.y, at.z, 25, 0.4, 0.3, 0.4, 0.05);
                level.sendParticles(ParticleTypes.CHERRY_LEAVES, at.x, at.y + 0.4, at.z, 30, 0.6, 0.3, 0.6, 0.02);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.BONE_MEAL_USE, SoundSource.BLOCKS, 1.5f, 0.8f);
            }
        }
        level.playSound(null, at.x, at.y, at.z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5f, 1f);
        level.sendParticles(ParticleTypes.ENCHANT, at.x, at.y, at.z, 40, 0.3, 0.3, 0.3, 0.5);
    }
}
