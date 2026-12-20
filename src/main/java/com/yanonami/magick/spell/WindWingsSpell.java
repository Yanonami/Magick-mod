package com.yanonami.magick.spell;

import com.yanonami.magick.entity.WindWingsEntity;
import com.yanonami.magick.mana.ManaCapability;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.phys.Vec3;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Asas do Vendaval (Ar), contínuo: asas de vento surgem nas costas e dão um impulso para onde o mago
 * olha; segurando o botão direito ele plana (a queda fica lenta e o vento empurra para a frente),
 * gastando mana. Ao soltar, tocar o chão ou a mana acabar, as asas se recolhem e a queda fica suave.
 */
public class WindWingsSpell implements Spell
{
    private static final int DRAIN = 1, DRAIN_INTERVAL = 4, MAX_TICKS = 120;
    private static final Map<UUID, Integer> HELD = new HashMap<>();

    @Override
    public int manaCost()
    {
        return 18;
    }

    @Override
    public int cooldownTicks()
    {
        return 60;
    }

    @Override
    public boolean isChanneled()
    {
        return true;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        channelStop(level, caster);
        WindWingsEntity wings = new WindWingsEntity(level, caster);
        level.addFreshEntity(wings);
        HELD.put(caster.getUUID(), wings.getId());
        Vec3 look = caster.getLookAngle();
        caster.setDeltaMovement(look.scale(1.35).add(0, 0.45, 0));
        caster.hurtMarked = true;
        caster.fallDistance = 0;
        SpellFx.castBurst(level, SpellElement.AIR, caster.position().add(0, 1, 0), look.scale(-1));
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.ENDER_DRAGON_FLAP, SoundSource.PLAYERS, 1f, 1.4f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PHANTOM_SWOOP, SoundSource.PLAYERS, 0.8f, 1.3f);
    }

    @Override
    public boolean channelTick(ServerLevel level, ServerPlayer caster, int ticks)
    {
        Integer id = HELD.get(caster.getUUID());
        if (id == null || !(level.getEntity(id) instanceof WindWingsEntity wings) || !wings.isAlive() || ticks > MAX_TICKS)
            return false;
        if (ticks > 6 && caster.onGround())
            return false;
        if (ticks > 0 && ticks % DRAIN_INTERVAL == 0 && !ManaCapability.get(caster).map(m -> m.consume(DRAIN)).orElse(false))
        {
            caster.displayClientMessage(Component.translatable("message.magick.not_enough_mana", DRAIN).withStyle(ChatFormatting.BLUE), true);
            return false;
        }
        Vec3 v = caster.getDeltaMovement(), look = caster.getLookAngle();
        Vec3 flat = look.multiply(1, 0, 1).normalize();
        v = v.add(flat.scale(0.07));
        double horiz = v.horizontalDistance();
        if (horiz > 1.1)
            v = new Vec3(v.x / horiz * 1.1, v.y, v.z / horiz * 1.1);
        // Olhando para cima sobe um pouco; a queda nunca passa de lenta.
        double lift = look.y > 0.3 ? 0.06 : 0;
        v = new Vec3(v.x, Math.max(-0.12, v.y + lift), v.z);
        caster.setDeltaMovement(v);
        caster.hurtMarked = true;
        caster.fallDistance = 0;
        if (ticks % 10 == 0)
            level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PHANTOM_FLAP, SoundSource.PLAYERS, 0.8f, 1.2f);
        return true;
    }

    @Override
    public void channelStop(ServerLevel level, ServerPlayer caster)
    {
        Integer id = HELD.remove(caster.getUUID());
        if (id != null && level.getEntity(id) instanceof WindWingsEntity wings && wings.isAlive())
        {
            wings.fold();
            caster.fallDistance = 0;
            caster.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, 40, 0, false, false));
        }
    }
}
