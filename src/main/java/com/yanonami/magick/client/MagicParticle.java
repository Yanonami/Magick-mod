package com.yanonami.magick.client;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.yanonami.magick.particle.MagicParticleOptions;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.client.particle.TextureSheetParticle;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.Mth;

/**
 * Partículas das magias. Faíscas e ondas de choque são energia: brilham no escuro e somam luz
 * (mistura aditiva). Folhas, cinzas e lascas de pedra são "matéria" de cada elemento: cor normal,
 * iluminadas pelo ambiente, cada uma com o seu movimento.
 */
public class MagicParticle extends TextureSheetParticle
{
    public enum Kind
    {
        SPARK(true), SHOCKWAVE(true), LEAF(false), ASH(false), DEBRIS(false), EMBER(true), FROST(false), DROPLET(false), BUBBLE(false);

        final boolean glows;

        Kind(boolean glows)
        {
            this.glows = glows;
        }
    }

    /** Partículas somam a cor ao fundo: o centro fica claro e não há borda escura. */
    public static final ParticleRenderType ADDITIVE = new ParticleRenderType()
    {
        @Override
        public void begin(BufferBuilder builder, TextureManager textures)
        {
            RenderSystem.depthMask(false);
            RenderSystem.enableBlend();
            RenderSystem.blendFunc(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
            RenderSystem.setShader(GameRenderer::getParticleShader);
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_PARTICLES);
            builder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        }

        @Override
        public void end(Tesselator tesselator)
        {
            tesselator.end();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(true);
        }

        @Override
        public String toString()
        {
            return "magick:additive";
        }
    };

    private final Kind kind;
    private final float baseSize;
    private final float spin;
    private final float phase;
    private final float baseR, baseG, baseB;

    protected MagicParticle(ClientLevel level, double x, double y, double z, double vx, double vy, double vz,
                            MagicParticleOptions options, SpriteSet sprites, Kind kind)
    {
        super(level, x, y, z);
        this.kind = kind;
        this.xd = vx;
        this.yd = vy;
        this.zd = vz;
        this.hasPhysics = false;
        this.gravity = 0f;
        this.phase = random.nextFloat() * Mth.TWO_PI;
        // Matéria varia um pouco de tom, para não ficar tudo igual.
        float shade = kind.glows ? 1f : 0.8f + random.nextFloat() * 0.35f;
        setColor(Math.min(1f, options.r() * shade), Math.min(1f, options.g() * shade), Math.min(1f, options.b() * shade));
        baseR = rCol;
        baseG = gCol;
        baseB = bCol;
        pickSprite(sprites);
        float size;
        switch (kind)
        {
            case SPARK -> {
                lifetime = 8 + random.nextInt(9);
                friction = 0.86f;
                size = 0.09f;
            }
            case SHOCKWAVE -> {
                lifetime = 9;
                friction = 1f;
                size = 0.5f;
            }
            case LEAF -> {
                lifetime = 40 + random.nextInt(25);
                friction = 0.94f;
                size = 0.11f;
                hasPhysics = true;
            }
            case ASH -> {
                lifetime = 30 + random.nextInt(25);
                friction = 0.93f;
                size = 0.08f;
            }
            case EMBER -> {
                lifetime = 20 + random.nextInt(20);
                friction = 0.92f;
                size = 0.07f;
            }
            case FROST -> {
                lifetime = 40 + random.nextInt(25);
                friction = 0.93f;
                size = 0.09f;
                hasPhysics = true;
            }
            case BUBBLE -> {
                lifetime = 18 + random.nextInt(18);
                friction = 0.9f;
                size = 0.1f;
            }
            case DROPLET -> {
                lifetime = 25 + random.nextInt(15);
                friction = 0.98f;
                size = 0.08f;
                hasPhysics = true;
            }
            default -> { // DEBRIS
                lifetime = 25 + random.nextInt(20);
                friction = 0.9f;
                size = 0.08f;
                hasPhysics = true;
            }
        }
        baseSize = size * options.scale() * (kind.glows ? 1f : 0.8f + random.nextFloat() * 0.4f);
        quadSize = baseSize;
        spin = (random.nextFloat() - 0.5f) * (kind == Kind.DEBRIS ? 0.5f : 0.2f);
        roll = random.nextFloat() * Mth.TWO_PI;
        oRoll = roll;
    }

    @Override
    public void tick()
    {
        super.tick();
        float t = age / (float) lifetime;
        oRoll = roll;
        switch (kind)
        {
            case SPARK -> {
                quadSize = baseSize * (1f - t * t);
                alpha = random.nextInt(5) == 0 ? 0.55f : 1f;
            }
            case SHOCKWAVE -> {
                quadSize = baseSize * (0.15f + 0.85f * Mth.sqrt(t));
                alpha = 1f - t;
                roll += spin;
            }
            case LEAF -> {
                // Cai devagar, balançando de um lado para o outro e girando.
                yd = Math.max(yd - 0.003, -0.06);
                xd += Mth.sin(age * 0.18f + phase) * 0.006;
                zd += Mth.cos(age * 0.15f + phase) * 0.006;
                roll += spin + Mth.sin(age * 0.18f + phase) * 0.05f;
                alpha = t > 0.75f ? (1f - t) * 4f : 1f;
                if (onGround)
                {
                    xd *= 0.5;
                    zd *= 0.5;
                }
            }
            case ASH -> {
                // Sobe devagar, como cinza de algo queimando, e se desfaz.
                yd = Math.min(yd + 0.002, 0.05);
                xd += (random.nextDouble() - 0.5) * 0.004;
                zd += (random.nextDouble() - 0.5) * 0.004;
                roll += spin;
                quadSize = baseSize * (1f - t * 0.5f);
                alpha = t > 0.6f ? (1f - t) * 2.5f : 1f;
            }
            case DEBRIS -> {
                // Lascas arrancadas que flutuam para cima, girando, como se a gravidade virasse.
                yd = Math.min(yd + 0.0025, 0.06);
                roll += spin;
                alpha = t > 0.8f ? (1f - t) * 5f : 1f;
            }
            case EMBER -> {
                // Brasa subindo no calor, balançando, piscando e apagando.
                yd = Math.min(yd + 0.003, 0.08);
                xd += Mth.sin(age * 0.3f + phase) * 0.003;
                quadSize = baseSize * (1f - t * 0.7f);
                alpha = random.nextInt(4) == 0 ? 0.5f : 1f - t * 0.5f;
                setColor(baseR, Math.max(0.2f, baseG * (1f - t * 0.6f)), baseB * (1f - t)); // amarelo -> vermelho
            }
            case BUBBLE -> {
                // Bolha subindo, balançando; no fim incha e estoura.
                yd = Math.min(yd + 0.002, 0.04);
                xd += Mth.sin(age * 0.4f + phase) * 0.003;
                if (t > 0.85f)
                {
                    quadSize = baseSize * (1f + (t - 0.85f) * 4f);
                    alpha = (1f - t) * 6.6f;
                }
                else
                    alpha = 0.85f;
            }
            case DROPLET -> {
                // Gota caindo e estourando ao tocar o chão.
                yd -= 0.025;
                if (onGround)
                    remove();
                alpha = t > 0.8f ? (1f - t) * 5f : 0.9f;
            }
            case FROST -> {
                // Floco de neve caindo devagar, girando e derretendo no fim.
                yd = Math.max(yd - 0.0015, -0.04);
                xd += Mth.sin(age * 0.1f + phase) * 0.002;
                roll += spin * 0.5f;
                alpha = t > 0.75f ? (1f - t) * 4f : 1f;
            }
        }
    }

    @Override
    public ParticleRenderType getRenderType()
    {
        return kind.glows ? ADDITIVE : ParticleRenderType.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    protected int getLightColor(float partialTick)
    {
        return kind.glows ? 0xF000F0 : super.getLightColor(partialTick);
    }

    public record Provider(SpriteSet sprites, Kind kind) implements ParticleProvider<MagicParticleOptions>
    {
        @Override
        public Particle createParticle(MagicParticleOptions options, ClientLevel level, double x, double y, double z,
                                       double vx, double vy, double vz)
        {
            return new MagicParticle(level, x, y, z, vx, vy, vz, options, sprites, kind);
        }
    }
}
