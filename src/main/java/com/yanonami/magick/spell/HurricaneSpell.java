package com.yanonami.magick.spell;

import com.yanonami.magick.entity.HurricaneEntity;
import com.yanonami.magick.mana.ManaCapability;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Furacão (Ar), contínuo: segurando o botão direito, um furacão cresce na frente do mago, gastando
 * mana o tempo todo; ao soltar (ou se a mana acabar), ele é lançado para a frente.
 */
public class HurricaneSpell implements Spell
{
    /** Mana gasta a cada DRAIN_INTERVAL ticks segurando. */
    private static final int DRAIN = 2;
    private static final int DRAIN_INTERVAL = 5;

    /** Jogador → furacão que ele está segurando. */
    private static final Map<UUID, Integer> HELD = new HashMap<>();

    @Override
    public int manaCost()
    {
        return 15;
    }

    @Override
    public int cooldownTicks()
    {
        return 160;
    }

    @Override
    public boolean isChanneled()
    {
        return true;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        release(level, caster); // por garantia, nunca dois ao mesmo tempo
        HurricaneEntity hurricane = new HurricaneEntity(level, caster);
        level.addFreshEntity(hurricane);
        HELD.put(caster.getUUID(), hurricane.getId());
        SpellFx.castBurst(level, SpellElement.AIR, SpellFx.handPosition(caster), caster.getViewVector(1f));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.ELYTRA_FLYING, SoundSource.PLAYERS, 0.5f, 1.3f);
    }

    @Override
    public boolean channelTick(ServerLevel level, ServerPlayer caster, int ticks)
    {
        Integer id = HELD.get(caster.getUUID());
        if (id == null || !(level.getEntity(id) instanceof HurricaneEntity hurricane) || !hurricane.isAlive())
            return false;
        if (ticks > 0 && ticks % DRAIN_INTERVAL == 0
                && !ManaCapability.get(caster).map(mana -> mana.consume(DRAIN)).orElse(false))
        {
            caster.displayClientMessage(Component.translatable("message.magick.not_enough_mana", DRAIN)
                    .withStyle(ChatFormatting.BLUE), true);
            return false;
        }
        hurricane.grow();
        return true;
    }

    @Override
    public void channelStop(ServerLevel level, ServerPlayer caster)
    {
        Integer id = HELD.remove(caster.getUUID());
        if (id != null && level.getEntity(id) instanceof HurricaneEntity hurricane && hurricane.isAlive())
            hurricane.launch(BoulderSpell.flatLook(caster));
    }

    private static void release(ServerLevel level, ServerPlayer caster)
    {
        Integer id = HELD.remove(caster.getUUID());
        if (id != null && level.getEntity(id) instanceof HurricaneEntity old && old.isAlive() && !old.isLaunched())
            old.dissipate();
    }
}
