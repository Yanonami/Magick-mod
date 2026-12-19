package com.yanonami.magick.particle;

import com.mojang.serialization.Codec;
import net.minecraft.core.particles.ParticleType;

public class MagicParticleType extends ParticleType<MagicParticleOptions>
{
    private final Codec<MagicParticleOptions> codec = MagicParticleOptions.codec(this);

    public MagicParticleType()
    {
        super(false, MagicParticleOptions.DESERIALIZER);
    }

    @Override
    public Codec<MagicParticleOptions> codec()
    {
        return codec;
    }
}
