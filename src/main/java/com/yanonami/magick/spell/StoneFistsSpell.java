package com.yanonami.magick.spell;

import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.network.SpellVisualPacket;
import com.yanonami.magick.registry.ModEffects;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.network.PacketDistributor;

/** Punhos de Pedra: envolve as mãos em rocha por 30 segundos (ver StoneFistsEffect). */
public class StoneFistsSpell implements Spell
{
    public static final int DURATION = 600;

    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 60;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        caster.addEffect(new MobEffectInstance(ModEffects.STONE_FISTS.get(), DURATION, 0, false, false, true));
        // Avisa quem está vendo, para desenhar as luvas de pedra.
        ModNetwork.CHANNEL.send(PacketDistributor.TRACKING_ENTITY_AND_SELF.with(() -> caster),
                new SpellVisualPacket(caster.getId(), SpellVisualPacket.STONE_FISTS, DURATION));

        // Pedrinhas subindo do chão até as mãos.
        Vec3 hand = SpellFx.handPosition(caster);
        for (int i = 0; i < 16; i++)
        {
            double ox = (level.random.nextDouble() - 0.5) * 1.6, oz = (level.random.nextDouble() - 0.5) * 1.6;
            Vec3 from = caster.position().add(ox, 0.1, oz);
            Vec3 v = hand.subtract(from).scale(0.12);
            SpellFx.emit(level, EarthFx.dust(Blocks.STONE.defaultBlockState()), from.x, from.y, from.z, v.x, v.y + 0.1, v.z);
        }
        SpellFx.castBurst(level, SpellElement.EARTH, hand, caster.getLookAngle());
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.DEEPSLATE_PLACE, SoundSource.PLAYERS, 1.2f, 0.7f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.ANVIL_PLACE, SoundSource.PLAYERS, 0.3f, 1.6f);
    }
}
