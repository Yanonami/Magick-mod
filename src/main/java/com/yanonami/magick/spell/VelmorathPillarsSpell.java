package com.yanonami.magick.spell;

import com.yanonami.magick.boss.VelmorathOmenEntity;
import com.yanonami.magick.entity.ForbiddenEffectEntity;
import com.yanonami.magick.entity.PhoenixEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.List;

/**
 * Colunas de Velmorath (Luz, só cai do chefe): o ataque dele nas mãos de quem o vence. Olhos se abrem no chão sob os
 * inimigos perto do ponto mirado, em três ondas, e cada um vira uma coluna de sol (as mesmas do chefe).
 */
public class VelmorathPillarsSpell implements Spell
{
    static final double RADIUS = 12;
    static final int WAVES = 3, WAVE_GAP = 10, MAX_TARGETS = 6, STRAY = 3;

    @Override
    public int manaCost()
    {
        return 55;
    }

    @Override
    public int cooldownTicks()
    {
        return 400;
    }

    @Override
    public void cast(ServerLevel level, ServerPlayer caster)
    {
        Vec3 aim = PhoenixEntity.aim(caster);
        List<LivingEntity> foes = level.getEntitiesOfClass(LivingEntity.class, new AABB(aim, aim).inflate(RADIUS),
                        e -> e != caster && e.isAlive() && ForbiddenEffectEntity.hostile(e, caster))
                .stream().sorted(Comparator.comparingDouble(e -> e.distanceToSqr(aim))).limit(MAX_TARGETS).toList();
        for (int w = 0; w < WAVES; w++)
        {
            int delay = w * WAVE_GAP;
            // Cada onda mira onde o inimigo estará: as colunas de depois caem um pouco à frente de quem corre.
            for (LivingEntity e : foes)
                VelmorathOmenEntity.pillar(level, caster, e.position().add(e.getDeltaMovement().scale(26 + delay)), delay);
            for (int i = 0; i < STRAY; i++)
            {
                double a = level.random.nextDouble() * Math.PI * 2, r = 1.5 + level.random.nextDouble() * 5;
                VelmorathOmenEntity.pillar(level, caster, aim.add(Math.cos(a) * r, 0, Math.sin(a) * r), delay + level.random.nextInt(6));
            }
        }
        SpellFx.castBurst(level, SpellElement.LIGHT, SpellFx.handPosition(caster), caster.getLookAngle());
        level.playSound(null, caster.blockPosition(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 1.5f, 0.5f);
        level.playSound(null, caster.blockPosition(), SoundEvents.ENDERMAN_STARE, SoundSource.PLAYERS, 0.8f, 0.6f);
    }
}
