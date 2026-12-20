package com.yanonami.magick.spell;

import com.yanonami.magick.entity.VoltChainEntity;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Corrente Voltaica (Grau I): um raio sai da mão e acerta o inimigo mirado (ou o mais próximo do centro
 * da mira), depois salta para o inimigo mais perto dele, até 5 alvos; cada salto tira um pouco menos.
 */
public class VoltChainSpell implements Spell
{
    private static final double RANGE = 20, HOP = 7;
    private static final int TARGETS = 5;

    @Override
    public int manaCost()
    {
        return 30;
    }

    @Override
    public int cooldownTicks()
    {
        return 30;
    }

    private static boolean foe(ServerPlayer caster, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != caster && !caster.isAlliedTo(e) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 eye = caster.getEyePosition(), look = caster.getLookAngle(), hand = SpellFx.handPosition(caster);
        Vec3 end = level.clip(new ClipContext(eye, eye.add(look.scale(RANGE)), ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, caster))
                .getLocation();
        // Primeiro alvo: o mais alinhado com a mira (dentro de ~14 graus) e visível.
        LivingEntity first = null;
        double best = Math.cos(Math.toRadians(14));
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, caster.getBoundingBox().inflate(RANGE), e -> foe(caster, e)))
        {
            Vec3 to = e.getBoundingBox().getCenter().subtract(eye);
            double dot = to.normalize().dot(look);
            if (to.length() <= RANGE && dot > best && caster.hasLineOfSight(e))
            {
                best = dot;
                first = e;
            }
        }
        List<Vec3> points = new ArrayList<>();
        List<LivingEntity> victims = new ArrayList<>();
        if (first == null)
            points.add(end);
        else
        {
            Set<LivingEntity> hit = new HashSet<>();
            LivingEntity cur = first;
            while (cur != null && hit.size() < TARGETS)
            {
                hit.add(cur);
                Vec3 c = cur.getBoundingBox().getCenter();
                points.add(c);
                victims.add(cur);
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, c.x, c.y, c.z, 14, 0.3, 0.4, 0.3, 0.3);
                LivingEntity next = null;
                double nd = HOP;
                for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, new AABB(c, c).inflate(HOP), e -> foe(caster, e) && !hit.contains(e)))
                {
                    double d = e.getBoundingBox().getCenter().distanceTo(c);
                    if (d < nd)
                    {
                        nd = d;
                        next = e;
                    }
                }
                cur = next;
            }
        }
        VoltChainEntity chain = new VoltChainEntity(level, hand, points);
        level.addFreshEntity(chain);
        float damage = 7f;
        for (LivingEntity v : victims)
        {
            v.hurt(level.damageSources().indirectMagic(chain, caster), damage);
            v.invulnerableTime = 0;
            damage = Math.max(3f, damage - 1f);
        }
        SpellFx.castBurst(level, SpellElement.LIGHTNING, hand, look);
        Vec3 last = points.get(points.size() - 1);
        level.sendParticles(ParticleTypes.ELECTRIC_SPARK, last.x, last.y, last.z, 10, 0.2, 0.2, 0.2, 0.25);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.PLAYERS, 0.7f, 1.6f);
        level.playSound(null, caster.getX(), caster.getY(), caster.getZ(), SoundEvents.BEACON_DEACTIVATE, SoundSource.PLAYERS, 0.6f, 2f);
    }
}
