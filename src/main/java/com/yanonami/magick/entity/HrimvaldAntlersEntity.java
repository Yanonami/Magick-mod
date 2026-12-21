package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;

/**
 * Chifres de Hrimvald: a geada se espalha pelo chão em volta do ponto mirado ({@link #FROST}) e
 * prende até {@link #MAX} inimigos em blocos de gelo ({@link #ENCASE}); o crânio gigante de Hrimvald
 * sobe do meio ({@link #SKULL}) e ruge ({@link #ROAR}); debaixo de cada preso rompe um chifre de gelo
 * gigante que estilhaça o bloco e arremessa o inimigo. No fim tudo afunda de volta.
 */
public class HrimvaldAntlersEntity extends ForbiddenEffectEntity
{
    public static final int FROST = 12, ENCASE = 16, SKULL = 20, ROAR = 46, SINK = 72, LIFE = 92, MAX = 8;
    public static final float RADIUS = 9f;
    private static final float IMPALE = 18f;
    @SuppressWarnings("unchecked")
    /** Onde cada chifre rompe (só no cliente, guardado pelo renderizador enquanto o preso está no gelo). */
    public final Vec3[] antlerAt = new Vec3[MAX];
    private static final EntityDataAccessor<Integer>[] TARGETS = new EntityDataAccessor[MAX];

    static
    {
        for (int i = 0; i < MAX; i++)
            TARGETS[i] = SynchedEntityData.defineId(HrimvaldAntlersEntity.class, EntityDataSerializers.INT);
    }

    public HrimvaldAntlersEntity(EntityType<? extends HrimvaldAntlersEntity> type, Level level)
    {
        super(type, level);
    }

    public HrimvaldAntlersEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.HRIMVALD_ANTLERS.get(), level);
        setup(owner, at);
    }

    @Override
    protected void defineSynchedData()
    {
        for (EntityDataAccessor<Integer> t : TARGETS)
            entityData.define(t, -1);
    }

    public @Nullable LivingEntity target(int i)
    {
        int id = entityData.get(TARGETS[i]);
        return id >= 0 && level().getEntity(id) instanceof LivingEntity le && le.isAlive() ? le : null;
    }

    /** Quanto a geada já cobriu o chão (0..1). */
    public static float frost(float age)
    {
        return Math.min(1f, age / FROST) * (1f - Math.max(0f, Math.min(1f, (age - LIFE + 12) / 12f)));
    }

    /** Altura do crânio gigante (sobe do chão, fica, afunda). */
    public static float skull(float age)
    {
        if (age < SKULL)
            return -9f;
        if (age < ROAR - 6)
        {
            float t = (age - SKULL) / (ROAR - 6 - SKULL);
            return -9f + 9f * (1 - (1 - t) * (1 - t) * (1 - t));
        }
        if (age < SINK)
            return 0f;
        float t = Math.min(1f, (age - SINK) / (LIFE - SINK - 2));
        return -9f * t * t;
    }

    /** Quanto o bloco de gelo em volta de cada preso já cresceu (0..1); some ao estilhaçar. */
    public static float coffin(float age)
    {
        return age < ROAR ? Math.max(0f, Math.min(1f, (age - ENCASE + 2) / 5f)) : 0f;
    }

    /** Altura do chifre de gelo (0..1): rompe no rugido, fica, afunda. */
    public static float antler(float age)
    {
        if (age < ROAR)
            return 0f;
        if (age < SINK)
            return Math.min(1f, (age - ROAR) / 3f);
        return 1f - Math.min(1f, (age - SINK) / 14f);
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Vec3 c = position();
        Entity owner = owner(server);
        var ice = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.PACKED_ICE.defaultBlockState());
        if (tickCount < FROST)
        {
            double r = RADIUS * frost(tickCount);
            for (int i = 0; i < 10; i++)
            {
                double a = random.nextDouble() * Math.PI * 2;
                server.sendParticles(ParticleTypes.SNOWFLAKE, c.x + Math.cos(a) * r, c.y + 0.2, c.z + Math.sin(a) * r, 1, 0, 0.1, 0, 0.02);
            }
            if (tickCount % 4 == 0)
                playSound(SoundEvents.POWDER_SNOW_PLACE, 2f, 0.5f);
        }
        if (tickCount < ROAR)
            for (LivingEntity e : foes(server, c, RADIUS))
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 2, false, false));
        if (tickCount == ENCASE - 2)
        {
            List<LivingEntity> foes = foes(server, c, RADIUS);
            foes.sort(Comparator.comparingDouble(e -> e.distanceToSqr(c)));
            for (int i = 0; i < MAX; i++)
                entityData.set(TARGETS[i], i < foes.size() ? foes.get(i).getId() : -1);
            playSound(SoundEvents.GLASS_PLACE, 3f, 0.4f);
        }
        if (tickCount >= ENCASE && tickCount < ROAR)
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = target(i);
                if (e == null)
                    continue;
                // Preso no gelo: não se mexe e congela.
                e.setDeltaMovement(0, Math.min(0, e.getDeltaMovement().y), 0);
                e.hurtMarked = true;
                e.setTicksFrozen(Math.min(e.getTicksRequiredToFreeze() + 100, e.getTicksFrozen() + 6));
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 9, false, false));
                e.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 10, 3, false, false));
                if (tickCount == ENCASE)
                    server.sendParticles(ice, e.getX(), e.getY() + e.getBbHeight() * 0.5, e.getZ(), 20, 0.4, 0.6, 0.4, 0.05);
            }
        if (tickCount >= SKULL && tickCount < ROAR - 6)
        {
            server.sendParticles(ice, c.x, c.y + 0.3, c.z, 14, 2, 0.2, 2, 0.15);
            if (tickCount % 3 == 0)
                playSound(SoundEvents.GLASS_BREAK, 2f, 0.3f);
        }
        if (tickCount == ROAR - 8)
            playSound(SoundEvents.SKELETON_HORSE_AMBIENT, 3f, 0.3f);
        if (tickCount == ROAR)
        {
            playSound(SoundEvents.SKELETON_HORSE_DEATH, 3f, 0.3f);
            playSound(SoundEvents.POLAR_BEAR_WARNING, 3f, 0.3f);
            server.sendParticles(SpellFx.shockwave(SpellElement.ICE, true, RADIUS + 2), c.x, c.y + 0.1, c.z, 1, 0, 0, 0, 0);
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = target(i);
                if (e == null)
                    continue;
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), IMPALE);
                e.setDeltaMovement(0, 1.1, 0);
                e.hurtMarked = true;
                e.setTicksFrozen(e.getTicksRequiredToFreeze() + 60);
                server.sendParticles(ice, e.getX(), e.getY() + 1, e.getZ(), 50, 0.5, 0.8, 0.5, 0.3);
                e.playSound(SoundEvents.GLASS_BREAK, 2f, 0.5f);
                SpellFx.impact(server, SpellElement.ICE, e.position().add(0, 1, 0), 1.2f);
            }
        }
        if (tickCount == SINK)
            playSound(SoundEvents.GLASS_BREAK, 2.5f, 0.4f);
    }
}
