package com.yanonami.magick.spell;

import com.yanonami.magick.entity.CrimsonLashEntity;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/** Açoite Carmesim (Grau I): tentáculos de sangue rompem do chão sob o alvo e o chicoteiam três vezes, curando quem lançou. */
public class CrimsonLashSpell implements Spell
{
    private static final double RANGE = 22;

    @Override
    public int manaCost()
    {
        return 28;
    }

    @Override
    public int cooldownTicks()
    {
        return 45;
    }

    /** O inimigo mais alinhado com a mira (até ~14 graus), visível. */
    static LivingEntity aimed(ServerLevel level, ServerPlayer caster, double range)
    {
        Vec3 eye = caster.getEyePosition(), look = caster.getLookAngle();
        LivingEntity target = null;
        double best = Math.cos(Math.toRadians(14));
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(range),
                e -> e.isAlive() && !e.isSpectator() && e != caster && !caster.isAlliedTo(e) && !(e instanceof Player p && p.isCreative())))
        {
            Vec3 to = e.getBoundingBox().getCenter().subtract(eye);
            double dot = to.normalize().dot(look);
            if (to.length() <= range && dot > best && caster.hasLineOfSight(e))
            {
                best = dot;
                target = e;
            }
        }
        return target;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        LivingEntity target = aimed(level, caster, RANGE);
        Vec3 at = target != null ? target.position() : PhoenixEntity.aim(caster);
        level.addFreshEntity(new CrimsonLashEntity(level, caster, at, target));
        Vec3 hand = SpellFx.handPosition(caster);
        level.sendParticles(CrimsonLashEntity.BLOOD, hand.x, hand.y, hand.z, 10, 0.15, 0.15, 0.15, 0.05);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.PLAYERS, 1.2f, 1.2f);
    }
}
