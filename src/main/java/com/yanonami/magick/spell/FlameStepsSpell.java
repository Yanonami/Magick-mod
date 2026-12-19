package com.yanonami.magick.spell;

import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.SpellVisualPacket;
import com.yanonami.magick.registry.ModEffects;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PacketDistributor;

/** Passos de Fogo: os pés do mago pegam fogo por 15 s; ele corre muito rápido e deixa marcas queimadas por onde passa. */
public class FlameStepsSpell implements Spell
{
    public static final int DURATION = 300;

    @Override
    public int manaCost()
    {
        return 35;
    }

    @Override
    public int cooldownTicks()
    {
        return 360;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        caster.addEffect(new MobEffectInstance(ModEffects.FLAME_STEPS.get(), DURATION, 0, false, false, true));
        ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> caster),
                new SpellVisualPacket(caster.getId(), SpellVisualPacket.FLAME_STEPS, DURATION));

        // Anel de fogo acendendo em volta dos pés.
        Vec3 feet = caster.position().add(0, 0.1, 0);
        for (int i = 0; i < 24; i++)
        {
            float a = i * Mth.TWO_PI / 24;
            level.sendParticles(ParticleTypes.FLAME, feet.x + Mth.cos(a) * 0.6, feet.y, feet.z + Mth.sin(a) * 0.6,
                    0, Mth.cos(a) * 0.08, 0.05, Mth.sin(a) * 0.08, 1);
        }
        SpellFx.castBurst(level, SpellElement.FIRE, feet, new Vec3(0, 1, 0));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.FIRECHARGE_USE, SoundSource.PLAYERS, 1f, 0.8f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BLAZE_SHOOT, SoundSource.PLAYERS, 0.6f, 1.4f);
    }
}
