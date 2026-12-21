package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Caçada de Zhaerak: o cão da tempestade salta de quem lança e caça até {@link #MAX_BITES} inimigos,
 * um atrás do outro: corre num raio até cada um ({@link #LEAP} ticks) e morde com um trovão
 * (dano e eletrocutado); sem mais presas, some numa descarga.
 */
public class ZhaerakHoundEntity extends ForbiddenEffectEntity
{
    public static final int LEAP = 7, MAX_BITES = 6, LIFE = 120;
    public static final float SEARCH = 14f;
    private static final float DAMAGE = 12f;

    private final Set<UUID> bitten = new HashSet<>();
    private Vec3 from = Vec3.ZERO;
    private int leapAge, bites;
    private LivingEntity prey;

    public ZhaerakHoundEntity(EntityType<? extends ZhaerakHoundEntity> type, Level level)
    {
        super(type, level);
    }

    public ZhaerakHoundEntity(Level level, Player owner)
    {
        this(ModEntities.ZHAERAK_HOUND.get(), level);
        ownerId = owner.getUUID();
        setPos(owner.position().add(owner.getLookAngle().multiply(1, 0, 1).normalize().scale(1.5)));
        setYRot(owner.getYRot());
        yRotO = getYRot();
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        if (tickCount > LIFE)
        {
            vanish(server);
            return;
        }
        if (prey == null || !prey.isAlive())
        {
            prey = next(server);
            if (prey == null)
            {
                vanish(server);
                return;
            }
            from = position();
            leapAge = 0;
        }
        leapAge++;
        Vec3 to = prey.position();
        float t = Math.min(1f, leapAge / (float) LEAP);
        Vec3 pos = from.lerp(to, t).add(0, Math.sin(t * Math.PI) * 1.6, 0);
        Vec3 dir = to.subtract(from);
        if (dir.horizontalDistanceSqr() > 0.01)
        {
            yRotO = getYRot();
            setYRot((float) Math.toDegrees(Math.atan2(-dir.x, dir.z)));
        }
        setPos(pos);
        server.sendParticles(ParticleTypes.ELECTRIC_SPARK, pos.x, pos.y + 0.8, pos.z, 6, 0.4, 0.4, 0.4, 0.1);
        if (t >= 1f)
            bite(server);
    }

    private LivingEntity next(ServerLevel server)
    {
        if (bites >= MAX_BITES)
            return null;
        return foes(server, position(), SEARCH).stream().filter(e -> !bitten.contains(e.getUUID()))
                .min(Comparator.comparingDouble(e -> e.distanceToSqr(this))).orElse(null);
    }

    private void bite(ServerLevel server)
    {
        Entity owner = owner(server);
        prey.invulnerableTime = 0;
        prey.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
        prey.addEffect(new MobEffectInstance(ModEffects.ELECTROCUTED.get(), 60, 0));
        bitten.add(prey.getUUID());
        bites++;
        Vec3 p = prey.position();
        server.sendParticles(SpellFx.shockwave(SpellElement.LIGHTNING, true, 2.5f), p.x, p.y + 0.1, p.z, 1, 0, 0, 0, 0);
        SpellFx.impact(server, SpellElement.LIGHTNING, p.add(0, 1, 0), 1.2f);
        playSound(SoundEvents.WOLF_GROWL, 2f, 0.5f);
        playSound(SoundEvents.LIGHTNING_BOLT_IMPACT, 1.2f, 1.2f);
        prey = null;
    }

    private void vanish(ServerLevel server)
    {
        server.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 1, getZ(), 40, 0.6, 0.6, 0.6, 0.3);
        playSound(SoundEvents.LIGHTNING_BOLT_THUNDER, 1f, 1.6f);
        discard();
    }

    /** Fase do salto (0..1) para o modelo esticar e recolher as patas; no cliente vem do movimento. */
    public float leap()
    {
        return Math.min(1f, leapAge / (float) LEAP);
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}
}
