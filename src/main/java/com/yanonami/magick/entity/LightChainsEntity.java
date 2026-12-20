package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Random;
import java.util.UUID;

/**
 * Correntes de Luz: dezesseis correntes douradas saem de círculos de luz no chão, no céu e em volta
 * do alvo, uma atrás da outra, e prendem os braços e as pernas dele (cada corrente agarra o lado do
 * corpo virado para a sua âncora). Preso, ele não anda, não pula, não voa e não fere ninguém.
 * No fim, as correntes se esticam e puxam de volta, um membro de cada vez (4 puxões): cada puxão
 * fere e arranca o alvo na direção das correntes daquele membro, até todas voltarem para as âncoras.
 * As âncoras são sorteadas a partir do UUID da entidade, iguais no servidor e no cliente.
 */
public class LightChainsEntity extends Entity
{
    public static final int COUNT = 16;
    /** Ticks até a última corrente chegar; cada uma leva {@link #REACH_TICKS} para esticar. */
    public static final int BIND_TICKS = 16, REACH_TICKS = 6;
    /** No fim: 4 puxões (braço direito, braço esquerdo, perna direita, perna esquerda), um a cada PULL_GAP ticks. */
    public static final int PULL_GAP = 6, TENSE_TICKS = 4, SNAP_TICKS = 4, PULLS = 4;
    private static final EntityDataAccessor<Integer> TARGET = SynchedEntityData.defineId(LightChainsEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DURATION = SynchedEntityData.defineId(LightChainsEntity.class, EntityDataSerializers.INT);

    private @Nullable UUID ownerId;
    private Vec3[] anchors;
    private float[] heights;

    public LightChainsEntity(EntityType<? extends LightChainsEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public LightChainsEntity(Level level, LivingEntity owner, LivingEntity target, int duration)
    {
        this(ModEntities.LIGHT_CHAINS.get(), level);
        ownerId = owner.getUUID();
        setPos(target.getX(), target.getY(), target.getZ());
        entityData.set(TARGET, target.getId());
        entityData.set(DURATION, duration);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(TARGET, -1);
        entityData.define(DURATION, 120);
    }

    /** Tick em que as correntes começam a puxar de volta. */
    public int duration()
    {
        return entityData.get(DURATION);
    }

    public @Nullable LivingEntity target()
    {
        return level().getEntity(entityData.get(TARGET)) instanceof LivingEntity living ? living : null;
    }

    /** Qual membro a corrente i prende: 0 braço direito, 1 braço esquerdo, 2 perna direita, 3 perna esquerda. */
    public static int limb(int i)
    {
        return i % PULLS;
    }

    /** De onde sai cada corrente, relativo à entidade. */
    public Vec3[] anchors()
    {
        if (anchors == null)
            build();
        return anchors;
    }

    private void build()
    {
        Random r = new Random(getUUID().getLeastSignificantBits() ^ getUUID().getMostSignificantBits());
        anchors = new Vec3[COUNT];
        heights = new float[COUNT];
        for (int i = 0; i < COUNT; i++)
        {
            int limb = limb(i);
            boolean right = limb % 2 == 0, arm = limb < 2;
            // Correntes do braço/perna direita saem do lado direito, e assim por diante (com um pouco de sorte).
            double a = (right ? Math.PI : 0) + (r.nextDouble() - 0.5) * 2.2;
            double radius, y;
            int kind = (i / PULLS) % 3;
            if (arm)
            {
                radius = kind == 0 ? 5 + r.nextDouble() * 3 : 2 + r.nextDouble() * 3;
                y = kind == 0 ? 1.5 + r.nextDouble() * 2 : 5 + r.nextDouble() * 3;               // braços: dos lados e do céu
            }
            else
            {
                radius = 3 + r.nextDouble() * 3.5;
                y = kind == 2 ? 0.6 + r.nextDouble() : -0.2;                                      // pernas: do chão
            }
            anchors[i] = new Vec3(Math.cos(a) * radius, y, Math.sin(a) * radius);
            heights[i] = arm ? 0.68f + r.nextFloat() * 0.1f : 0.12f + r.nextFloat() * 0.1f;
        }
    }

    /**
     * Onde a corrente i agarra o alvo (relativo à entidade): no membro, do lado virado para a âncora.
     * Antes do puxão, o membro já é esticado um pouco para fora.
     */
    public Vec3 attach(int i, Vec3 targetRel, float width, float height, float age)
    {
        if (heights == null)
            build();
        Vec3 anchor = anchors()[i];
        Vec3 side = new Vec3(anchor.x - targetRel.x, 0, anchor.z - targetRel.z);
        side = side.lengthSqr() < 1e-4 ? Vec3.ZERO : side.normalize();
        float stretch = tension(i, age) * 0.35f;
        return targetRel.add(side.scale(width * (0.4 + stretch))).add(0, height * heights[i], 0);
    }

    /** Tensão (0..1) da corrente i antes do puxão do seu membro. */
    public float tension(int i, float age)
    {
        float pull = pullStart(limb(i));
        float t = (age - (pull - TENSE_TICKS)) / TENSE_TICKS;
        return age >= pull ? 1f : Math.max(0f, Math.min(1f, t));
    }

    private float pullStart(int limb)
    {
        return duration() + TENSE_TICKS + limb * PULL_GAP;
    }

    /** Quanto a corrente i está esticada (0..1) neste instante: chega, segura, puxa de volta de uma vez. */
    public float reach(int i, float age)
    {
        float delay = i * (BIND_TICKS - REACH_TICKS) / (float) COUNT;
        float t = Math.min(1f, Math.max(0f, (age - delay) / REACH_TICKS));
        float out = 1f - (1f - t) * (1f - t);
        float pull = pullStart(limb(i));
        if (age > pull)
        {
            float back = Math.min(1f, (age - pull) / SNAP_TICKS);
            out *= 1f - back * back;
        }
        return out;
    }

    private int endTick()
    {
        return duration() + TENSE_TICKS + (PULLS - 1) * PULL_GAP + SNAP_TICKS + 1;
    }

    @Override
    public void tick()
    {
        super.tick();
        LivingEntity target = target();
        int end = duration();
        if (level().isClientSide)
        {
            // Brilhos correndo pelas correntes.
            if (target != null)
                for (int k = 0; k < 3; k++)
                {
                    int i = random.nextInt(COUNT);
                    float reach = reach(i, tickCount);
                    if (reach <= 0f)
                        continue;
                    Vec3 rel = target.position().subtract(position());
                    Vec3 a = position().add(anchors()[i]);
                    Vec3 b = position().add(attach(i, rel, target.getBbWidth(), target.getBbHeight(), tickCount));
                    Vec3 at = a.lerp(b, random.nextFloat() * reach);
                    level().addParticle(SpellFx.mote(SpellElement.LIGHT, 0.8f), at.x, at.y, at.z, 0, 0.01, 0);
                }
            return;
        }
        ServerLevel server = (ServerLevel) level();
        if (target == null || !target.isAlive())
        {
            if (tickCount > 2)
                discard();
            return;
        }
        Entity owner = ownerId == null ? null : server.getEntity(ownerId);
        LivingEntity source = owner instanceof LivingEntity l ? l : null;
        if (tickCount < endTick())
            target.addEffect(new MobEffectInstance(ModEffects.CHAINED.get(), 5, 0, false, false, true));
        if (tickCount < end)
        {
            if (tickCount % 4 == 0 && tickCount < BIND_TICKS)
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.CHAIN_PLACE, SoundSource.PLAYERS, 0.9f, 0.7f + random.nextFloat() * 0.6f);
            if (tickCount >= BIND_TICKS / 2 && target.distanceToSqr(position()) > 0.09)
                target.teleportTo(getX(), getY(), getZ());
            if (tickCount == BIND_TICKS)
            {
                target.hurt(damageSources().indirectMagic(this, source), 5f);
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.ANVIL_LAND, SoundSource.PLAYERS, 0.7f, 1.6f);
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.BEACON_POWER_SELECT, SoundSource.PLAYERS, 1.2f, 1.4f);
                server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 3f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            }
        }
        if (tickCount == end)
            server.playSound(null, getX(), getY(), getZ(), SoundEvents.CHAIN_STEP, SoundSource.PLAYERS, 2f, 0.5f);

        // Os puxões: cada membro é puxado pelas suas correntes, ferindo e arrancando o alvo.
        for (int limb = 0; limb < PULLS; limb++)
        {
            if (tickCount != (int) pullStart(limb))
                continue;
            Vec3 rel = target.position().subtract(position());
            Vec3 pull = Vec3.ZERO;
            for (int i = 0; i < COUNT; i++)
            {
                if (limb(i) != limb)
                    continue;
                Vec3 hold = position().add(attach(i, rel, target.getBbWidth(), target.getBbHeight(), tickCount));
                pull = pull.add(position().add(anchors()[i]).subtract(hold).normalize());
                server.sendParticles(SpellFx.spark(SpellElement.LIGHT, true, 0.9f), hold.x, hold.y, hold.z, 8, 0.1, 0.1, 0.1, 0.25);
            }
            target.invulnerableTime = 0;
            target.hurt(damageSources().indirectMagic(this, source), 3f);
            if (pull.lengthSqr() > 1e-4)
            {
                pull = pull.normalize();
                target.setDeltaMovement(pull.x * 0.45, Math.max(0.15, pull.y * 0.3), pull.z * 0.45);
                target.hurtMarked = true;
            }
            server.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.CHAIN_BREAK, SoundSource.PLAYERS, 1.6f, 0.6f + limb * 0.12f);
            server.playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.PLAYER_ATTACK_STRONG, SoundSource.PLAYERS, 1f, 0.7f);
            if (limb == PULLS - 1)
            {
                server.playSound(null, getX(), getY(), getZ(), SoundEvents.AMETHYST_CLUSTER_BREAK, SoundSource.PLAYERS, 1.5f, 1.2f);
                server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 2.5f), target.getX(), target.getY() + target.getBbHeight() * 0.5, target.getZ(), 1, 0, 0, 0, 0);
            }
        }
        if (tickCount > endTick())
            discard();
    }

    @Override
    public AABB getBoundingBoxForCulling()
    {
        return getBoundingBox().inflate(11);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 96 * 96;
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    public boolean isPushable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        discard();                                                                               // não sobrevive a recarregar o mundo
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}
}
