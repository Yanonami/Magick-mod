package com.yanonami.magick.particle;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Locale;

/**
 * Partícula mágica colorida (faísca, onda de choque, folha, cinza ou lasca). A textura é branca; a cor e o
 * tamanho vêm daqui, para cada elemento usar o mesmo desenho com a sua paleta.
 */
public record MagicParticleOptions(MagicParticleType type, float r, float g, float b, float scale) implements ParticleOptions
{
    @SuppressWarnings("deprecation")
    public static final Deserializer<MagicParticleOptions> DESERIALIZER = new Deserializer<>()
    {
        @Override
        public MagicParticleOptions fromCommand(ParticleType<MagicParticleOptions> type, StringReader reader) throws CommandSyntaxException
        {
            reader.expect(' ');
            float r = reader.readFloat();
            reader.expect(' ');
            float g = reader.readFloat();
            reader.expect(' ');
            float b = reader.readFloat();
            reader.expect(' ');
            float scale = reader.readFloat();
            return new MagicParticleOptions((MagicParticleType) type, r, g, b, scale);
        }

        @Override
        public MagicParticleOptions fromNetwork(ParticleType<MagicParticleOptions> type, FriendlyByteBuf buf)
        {
            return new MagicParticleOptions((MagicParticleType) type, buf.readFloat(), buf.readFloat(), buf.readFloat(), buf.readFloat());
        }
    };

    public static Codec<MagicParticleOptions> codec(MagicParticleType type)
    {
        return RecordCodecBuilder.create(instance -> instance.group(
                Codec.FLOAT.fieldOf("r").forGetter(MagicParticleOptions::r),
                Codec.FLOAT.fieldOf("g").forGetter(MagicParticleOptions::g),
                Codec.FLOAT.fieldOf("b").forGetter(MagicParticleOptions::b),
                Codec.FLOAT.fieldOf("scale").forGetter(MagicParticleOptions::scale)
        ).apply(instance, (r, g, b, scale) -> new MagicParticleOptions(type, r, g, b, scale)));
    }

    /** Cor em 0xRRGGBB. */
    public static MagicParticleOptions of(MagicParticleType type, int color, float scale)
    {
        return new MagicParticleOptions(type, (color >> 16 & 0xFF) / 255f, (color >> 8 & 0xFF) / 255f, (color & 0xFF) / 255f, scale);
    }

    @Override
    public ParticleType<?> getType()
    {
        return type;
    }

    @Override
    public void writeToNetwork(FriendlyByteBuf buf)
    {
        buf.writeFloat(r);
        buf.writeFloat(g);
        buf.writeFloat(b);
        buf.writeFloat(scale);
    }

    @Override
    public String writeToString()
    {
        return String.format(Locale.ROOT, "%s %.2f %.2f %.2f %.2f", ForgeRegistries.PARTICLE_TYPES.getKey(type), r, g, b, scale);
    }
}
