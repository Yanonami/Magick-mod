package com.yanonami.magick.spell;

import com.yanonami.magick.entity.PhoenixEntity;
import com.yanonami.magick.entity.WindHawkEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

/** Garra do Gavião (Grau II): um gavião de vento mergulha no inimigo mirado, ergue-o bem alto e o solta. */
public class WindHawkSpell implements Spell
{
    private static final double RANGE = 30;

    @Override
    public int manaCost()
    {
        return 50;
    }

    @Override
    public int cooldownTicks()
    {
        return 200;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 eye = caster.getEyePosition(), look = caster.getLookAngle();
        LivingEntity target = null;
        double best = Math.cos(Math.toRadians(12));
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
        level.addFreshEntity(new WindHawkEntity(level, caster, target, PhoenixEntity.aim(caster)));
        SpellFx.castBurst(level, SpellElement.AIR, SpellFx.handPosition(caster), look);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.PARROT_IMITATE_PHANTOM, SoundSource.PLAYERS, 1.2f, 1.3f);
    }
}
