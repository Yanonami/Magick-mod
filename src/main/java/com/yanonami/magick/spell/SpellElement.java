package com.yanonami.magick.spell;

import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

/**
 * Elemento de uma magia. Define a cor do papel da página, a paleta de energia usada pelos efeitos
 * ({@link SpellFx}) e a aparência do ritual de criação na Mesa Arcana.
 */
public enum SpellElement
{
    //       id         papel     texto                      brilho    núcleo
    DEATH("death", 0xB2AFAA, ChatFormatting.DARK_GRAY, 0xA8F03A, 0xF0FFC8),
    NATURE("nature", 0xC2E3A0, ChatFormatting.GREEN, 0x30D880, 0xFFE58A),
    GRAVITY("gravity", 0xC9A6E8, ChatFormatting.LIGHT_PURPLE, 0xC060FF, 0xFFD8FF),
    FIRE("fire", 0xF2B48C, ChatFormatting.RED, 0xFF7A1A, 0xFFE9A8),
    ICE("ice", 0xBFDDF2, ChatFormatting.AQUA, 0x6FD3FF, 0xEAFBFF),
    EARTH("earth", 0xD9C29A, ChatFormatting.GOLD, 0xE0A040, 0xFFF0C8),
    WATER("water", 0x9FC3E6, ChatFormatting.BLUE, 0x2F8CFF, 0xD6F0FF),
    LIGHTNING("lightning", 0xEDE3A0, ChatFormatting.YELLOW, 0xFFD83A, 0xFFFFE8),
    AIR("air", 0xD3EAE4, ChatFormatting.DARK_AQUA, 0x9FF0DC, 0xF4FFFC),
    LIGHT("light", 0xF5E6B0, ChatFormatting.GOLD, 0xFFC63A, 0xFFFBE6);

    private final String id;
    /** Cor que tinge o papel (multiplica a textura clara do papel). */
    private final int paperColor;
    private final ChatFormatting textColor;
    /** Cor da energia (faíscas, ondas de choque, contorno do raio). */
    private final int glowColor;
    /** Cor do miolo da energia, quase branca. */
    private final int coreColor;

    SpellElement(String id, int paperColor, ChatFormatting textColor, int glowColor, int coreColor)
    {
        this.id = id;
        this.paperColor = paperColor;
        this.textColor = textColor;
        this.glowColor = glowColor;
        this.coreColor = coreColor;
    }

    public String id()
    {
        return id;
    }

    public int paperColor()
    {
        return paperColor;
    }

    public int glowColor()
    {
        return glowColor;
    }

    public int coreColor()
    {
        return coreColor;
    }

    public ChatFormatting textColor()
    {
        return textColor;
    }

    public Component displayName()
    {
        return Component.translatable("element.magick." + id).withStyle(textColor);
    }

    /** Partícula "da casa" de cada elemento, misturada às faíscas padrão: tinta, folhas, portal. */
    public void accent(Level level, double x, double y, double z, double vx, double vy, double vz)
    {
        switch (this)
        {
            case DEATH -> SpellFx.emit(level, ParticleTypes.SQUID_INK, x, y, z, vx, vy, vz);
            case NATURE -> SpellFx.emit(level, ParticleTypes.CHERRY_LEAVES, x, y, z, vx, vy, vz);
            case GRAVITY -> SpellFx.emit(level, ParticleTypes.REVERSE_PORTAL, x, y, z, vx, vy, vz);
            case FIRE -> SpellFx.emit(level, ParticleTypes.FLAME, x, y, z, vx, vy, vz);
            case ICE -> SpellFx.emit(level, ParticleTypes.SNOWFLAKE, x, y, z, vx, vy, vz);
            case EARTH -> SpellFx.emit(level, EarthFx.dust(Blocks.COARSE_DIRT.defaultBlockState()), x, y, z, vx, vy, vz);
            case WATER -> SpellFx.emit(level, ParticleTypes.SPLASH, x, y, z, vx, vy + 0.1, vz);
            case LIGHTNING -> SpellFx.emit(level, ParticleTypes.ELECTRIC_SPARK, x, y, z, vx * 3, vy * 3, vz * 3);
            case AIR -> SpellFx.emit(level, ParticleTypes.CLOUD, x, y, z, vx * 0.3, vy * 0.3, vz * 0.3);
            case LIGHT -> SpellFx.emit(level, ParticleTypes.END_ROD, x, y, z, vx * 0.5, vy * 0.5, vz * 0.5);
        }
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
            SpellFx.emit(level, SpellFx.spark(this, false, 1f), x, y, z, vx, 0.02, vz);
            switch (this)
            {
                case DEATH -> level.addParticle(ParticleTypes.SMOKE, x, y, z, vx, 0.03, vz);
                case NATURE -> level.addParticle(ParticleTypes.COMPOSTER, x, y, z, vx, 0.02, vz);
                case GRAVITY -> level.addParticle(ParticleTypes.PORTAL, x, y, z, vx * 4, 0.1, vz * 4);
                case FIRE -> level.addParticle(ParticleTypes.FLAME, x, y, z, vx, 0.02, vz);
                case ICE -> level.addParticle(ParticleTypes.SNOWFLAKE, x, y, z, vx, 0.01, vz);
                case EARTH -> level.addParticle(EarthFx.dust(Blocks.STONE.defaultBlockState()), x, y, z, vx, 0.05, vz);
                case WATER -> level.addParticle(ParticleTypes.FALLING_WATER, x, y + 0.5, z, 0, 0, 0);
                case LIGHTNING -> level.addParticle(ParticleTypes.ELECTRIC_SPARK, x, y, z, vx * 2, 0.05, vz * 2);
                case AIR -> level.addParticle(ParticleTypes.CLOUD, x, y, z, -vz * 3, 0.02, vx * 3);
                case LIGHT -> level.addParticle(ParticleTypes.END_ROD, x, y, z, vx, 0.03, vz);
            }
        }
        if (random.nextInt(4) == 0)
            SpellFx.emit(level, SpellFx.mote(this, 1f), center.x + (random.nextDouble() - 0.5) * 1.2,
                    center.y - 0.2, center.z + (random.nextDouble() - 0.5) * 1.2, 0, 0.01, 0);
        if (progress > 0.5f && random.nextInt(6) == 0)
        {
            float a = random.nextFloat() * Mth.TWO_PI;
            SpellFx.crackle(level, this, center, center.add(Mth.cos(a) * ring, -0.3, Mth.sin(a) * ring), random);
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
            case GRAVITY -> {
                // Pedrinhas de "detrito" girando em órbita e subindo, como se a gravidade invertesse.
                float a = (level.getGameTime() % 40) / 40f * Mth.TWO_PI;
                level.addParticle(SpellFx.spark(this, true, 1.4f), center.x + Mth.cos(a) * ring * 0.8,
                        center.y + progress * 0.5, center.z + Mth.sin(a) * ring * 0.8, 0, 0, 0);
                if (progress > 0.6f)
                    level.addParticle(ParticleTypes.REVERSE_PORTAL, center.x, center.y, center.z, 0, 0.05, 0);
            }
            case FIRE -> {
                // Pilar de fogo subindo do centro, mais forte no fim.
                if (random.nextInt(2) == 0)
                    level.addParticle(ParticleTypes.FLAME, center.x + (random.nextDouble() - 0.5) * 0.3, center.y - 0.3,
                            center.z + (random.nextDouble() - 0.5) * 0.3, 0, 0.03 + progress * 0.05, 0);
                if (progress > 0.6f && random.nextInt(3) == 0)
                    level.addParticle(ParticleTypes.LAVA, center.x, center.y, center.z, 0, 0, 0);
            }
            case ICE -> {
                // Neve girando em volta e cristais se formando no centro.
                float a = (level.getGameTime() % 30) / 30f * Mth.TWO_PI;
                level.addParticle(ParticleTypes.SNOWFLAKE, center.x + Mth.cos(a) * ring, center.y + 0.3,
                        center.z + Mth.sin(a) * ring, 0, -0.01, 0);
                if (progress > 0.6f)
                    level.addParticle(SpellFx.spark(this, true, 1.2f), center.x, center.y, center.z, 0, 0, 0);
            }
            case EARTH -> {
                // Pedrinhas subindo do chão e poeira caindo de cima, como um tremor.
                if (random.nextInt(2) == 0)
                    level.addParticle(new BlockParticleOption(ParticleTypes.FALLING_DUST, Blocks.DIRT.defaultBlockState()),
                            center.x + (random.nextDouble() - 0.5) * 1.4, center.y + 1.2, center.z + (random.nextDouble() - 0.5) * 1.4, 0, 0, 0);
                if (progress > 0.6f)
                    level.addParticle(SpellFx.mote(this, 1.2f), center.x, center.y - 0.3, center.z, 0, 0.06, 0);
            }
            case WATER -> {
                // Gotas girando em volta e uma fonte borbulhando no centro.
                float a = (level.getGameTime() % 30) / 30f * Mth.TWO_PI;
                level.addParticle(SpellFx.mote(this, 1f), center.x + Mth.cos(a) * ring, center.y + 0.4, center.z + Mth.sin(a) * ring, 0, 0.02, 0);
                if (progress > 0.6f && random.nextInt(2) == 0)
                    level.addParticle(ParticleTypes.SPLASH, center.x, center.y, center.z, 0, 0.1, 0);
            }
            case LIGHTNING -> {
                // Raios curtos estalando entre o anel e o centro.
                if (random.nextInt(3) == 0)
                {
                    float a = random.nextFloat() * Mth.TWO_PI;
                    SpellFx.crackle(level, this, center, center.add(Mth.cos(a) * ring, 0.3, Mth.sin(a) * ring), random);
                }
                if (progress > 0.6f)
                    level.addParticle(ParticleTypes.ELECTRIC_SPARK, center.x, center.y, center.z, 0, 0.05, 0);
            }
            case AIR -> {
                // Um redemoinho: nuvens girando e subindo em espiral.
                float a = (level.getGameTime() % 20) / 20f * Mth.TWO_PI;
                level.addParticle(ParticleTypes.CLOUD, center.x + Mth.cos(a) * ring * 0.7, center.y - 0.2 + progress,
                        center.z + Mth.sin(a) * ring * 0.7, -Mth.sin(a) * 0.08, 0.03, Mth.cos(a) * 0.08);
                if (progress > 0.6f && random.nextInt(2) == 0)
                    level.addParticle(SpellFx.mote(this, 1f), center.x, center.y, center.z, 0, 0.06, 0);
            }
            case LIGHT -> {
                // Raios de luz subindo do centro, como um pilar.
                if (random.nextInt(2) == 0)
                    level.addParticle(ParticleTypes.END_ROD, center.x + (random.nextDouble() - 0.5) * 0.4, center.y - 0.3,
                            center.z + (random.nextDouble() - 0.5) * 0.4, 0, 0.04 + progress * 0.06, 0);
                if (progress > 0.6f)
                    level.addParticle(SpellFx.spark(this, true, 1.3f), center.x, center.y + 0.3, center.z, 0, 0, 0);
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
            case GRAVITY -> level.playSound(null, at.x, at.y, at.z, SoundEvents.RESPAWN_ANCHOR_CHARGE, SoundSource.BLOCKS, 1.2f, 0.7f);
            case FIRE -> level.playSound(null, at.x, at.y, at.z, SoundEvents.BLAZE_SHOOT, SoundSource.BLOCKS, 1f, 0.7f);
            case ICE -> level.playSound(null, at.x, at.y, at.z, SoundEvents.POWDER_SNOW_PLACE, SoundSource.BLOCKS, 1.5f, 0.6f);
            case EARTH -> level.playSound(null, at.x, at.y, at.z, SoundEvents.ROOTED_DIRT_BREAK, SoundSource.BLOCKS, 1.5f, 0.5f);
            case WATER -> level.playSound(null, at.x, at.y, at.z, SoundEvents.BUCKET_EMPTY, SoundSource.BLOCKS, 1.5f, 0.8f);
            case LIGHTNING -> level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_POWER_SELECT, SoundSource.BLOCKS, 1f, 1.8f);
            case AIR -> level.playSound(null, at.x, at.y, at.z, SoundEvents.ELYTRA_FLYING, SoundSource.BLOCKS, 0.4f, 1.4f);
            case LIGHT -> level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_POWER_SELECT, SoundSource.BLOCKS, 1f, 1.2f);
        }
        level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 0.6f, 1.6f);
    }

    /** Servidor: explosão de partículas e som quando a página fica pronta. */
    public void finishRitual(ServerLevel level, Vec3 at)
    {
        SpellFx.impact(level, this, at, 1.2f);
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
            case GRAVITY -> {
                level.sendParticles(ParticleTypes.REVERSE_PORTAL, at.x, at.y, at.z, 40, 0.4, 0.4, 0.4, 0.1);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.RESPAWN_ANCHOR_SET_SPAWN, SoundSource.BLOCKS, 1f, 1.3f);
            }
            case FIRE -> {
                level.sendParticles(ParticleTypes.FLAME, at.x, at.y, at.z, 40, 0.3, 0.3, 0.3, 0.08);
                level.sendParticles(ParticleTypes.LAVA, at.x, at.y, at.z, 8, 0.2, 0.2, 0.2, 0);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.FIRECHARGE_USE, SoundSource.BLOCKS, 1f, 0.8f);
            }
            case ICE -> {
                level.sendParticles(ParticleTypes.SNOWFLAKE, at.x, at.y, at.z, 40, 0.4, 0.4, 0.4, 0.05);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.GLASS_BREAK, SoundSource.BLOCKS, 1f, 1.4f);
            }
            case EARTH -> {
                level.sendParticles(EarthFx.dust(Blocks.STONE.defaultBlockState()), at.x, at.y, at.z, 40, 0.4, 0.3, 0.4, 0.1);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.STONE_BREAK, SoundSource.BLOCKS, 1.5f, 0.6f);
            }
            case WATER -> {
                level.sendParticles(ParticleTypes.SPLASH, at.x, at.y, at.z, 40, 0.4, 0.3, 0.4, 0.1);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 1f, 1f);
            }
            case LIGHTNING -> {
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 40, 0.4, 0.4, 0.4, 0.3);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.BLOCKS, 0.6f, 1.5f);
            }
            case AIR -> {
                level.sendParticles(ParticleTypes.CLOUD, at.x, at.y, at.z, 30, 0.4, 0.3, 0.4, 0.08);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.PHANTOM_FLAP, SoundSource.BLOCKS, 1.5f, 0.8f);
            }
            case LIGHT -> {
                level.sendParticles(ParticleTypes.END_ROD, at.x, at.y, at.z, 40, 0.3, 0.4, 0.3, 0.12);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_ACTIVATE, SoundSource.BLOCKS, 1f, 1.8f);
            }
        }
        level.playSound(null, at.x, at.y, at.z, SoundEvents.AMETHYST_BLOCK_CHIME, SoundSource.BLOCKS, 1.5f, 1f);
        level.sendParticles(ParticleTypes.ENCHANT, at.x, at.y, at.z, 40, 0.3, 0.3, 0.3, 0.5);
    }
}
