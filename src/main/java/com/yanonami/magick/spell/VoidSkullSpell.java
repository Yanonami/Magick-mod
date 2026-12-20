package com.yanonami.magick.spell;

import com.yanonami.magick.entity.VoidSkullEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/** Caveira do Abismo (Grau I): caveira que voa mordendo até o alvo e abre um poço de gravidade que esmaga. */
public class VoidSkullSpell implements Spell
{
    private static final double RANGE = 24;

    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 40;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 eye = caster.getEyePosition(), look = caster.getLookAngle(), hand = SpellFx.handPosition(caster);
        LivingEntity target = null;
        double best = Math.cos(Math.toRadians(15));
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(RANGE),
                e -> e.isAlive() && !e.isSpectator() && e != caster && !caster.isAlliedTo(e) && !(e instanceof Player p && p.isCreative())))
        {
            Vec3 to = e.getBoundingBox().getCenter().subtract(eye);
            double dot = to.normalize().dot(look);
            if (to.length() <= RANGE && dot > best && caster.hasLineOfSight(e))
            {
                best = dot;
                target = e;
            }
        }
        level.addFreshEntity(new VoidSkullEntity(level, caster, hand.add(look.scale(0.5)), look, target));
        SpellFx.castBurst(level, SpellElement.GRAVITY, hand, look);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.WITHER_SHOOT, SoundSource.PLAYERS, 0.6f, 1.5f);
    }
}
