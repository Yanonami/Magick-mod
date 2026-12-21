package com.yanonami.magick.entity;

import com.yanonami.magick.arcana.Arcana;
import com.yanonami.magick.arcana.InnerSeal;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

/**
 * O demônio de uma Arcana, preso atrás do portão do mundo interior: gigante, intocável e imóvel (não
 * é um mob). Respira, acompanha o jogador com a cabeça e, sozinho, alterna ações: força as correntes,
 * esmurra o chão, ruge; quando o jogador chega no portão ele se debruça nas grades para olhar de perto.
 * Cada ação é um evento de entidade ({@link #ROAR}..{@link #LEAN}); o modelo de cada demônio lê
 * {@link #since(int, float)} para animar.
 */
public class ArcanaDemonEntity extends Entity
{
    public static final int ROAR = 0, STRAIN = 1, SLAM = 2, LEAN = 3;
    /** Duração de cada ação, em ticks. */
    public static final int[] LENGTH = {50, 60, 44, 80};
    /** Tick da ação em que as mãos batem no chão. */
    public static final int SLAM_HIT = 20;
    private static final byte EVENT_BASE = 60;      // 60..62 e 64 (63 é do jogo)
    private static final EntityDataAccessor<Integer> ARCANA = SynchedEntityData.defineId(ArcanaDemonEntity.class, EntityDataSerializers.INT);

    /** Quando começou cada ação (no cliente), em ticks da entidade. */
    private final int[] startedAt = {-1000, -1000, -1000, -1000};
    private int nextAction = 160, slamAt = -1, leanCooldown;
    private boolean greeted;

    public ArcanaDemonEntity(EntityType<? extends ArcanaDemonEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
        setInvulnerable(true);
    }

    @Override
    protected void defineSynchedData()
    {
        entityData.define(ARCANA, 0);
    }

    public Arcana arcana()
    {
        Arcana a = Arcana.byOrdinal(entityData.get(ARCANA));
        return a == null ? Arcana.EMBERBLOOD : a;
    }

    public void setArcana(Arcana arcana)
    {
        entityData.set(ARCANA, arcana.ordinal());
    }

    /** Ticks desde o começo da ação (negativo ou além da duração se ela não está acontecendo). */
    public float since(int action, float age)
    {
        return age - startedAt[action];
    }

    private static byte event(int action)
    {
        return (byte) (action == LEAN ? 64 : EVENT_BASE + action);
    }

    public void roar()
    {
        play(ROAR);
    }

    private void play(int action)
    {
        if (!(level() instanceof ServerLevel server))
            return;
        server.broadcastEntityEvent(this, event(action));
        startedAt[action] = tickCount;
        Vec3 head = position().add(0, 11, 0);
        switch (action)
        {
            case ROAR ->
            {
                server.playSound(null, head.x, head.y, head.z, roarSound(), SoundSource.HOSTILE, 3f, 0.5f);
                server.sendParticles(SpellFx.mote(element(), 1.4f), head.x, head.y, head.z - 3, 40, 1.5, 1, 1.5, 0.1);
            }
            case STRAIN ->
            {
                server.playSound(null, getX(), getY() + 4, getZ(), SoundEvents.CHAIN_BREAK, SoundSource.HOSTILE, 2f, 0.5f);
                server.playSound(null, getX(), getY() + 6, getZ(), SoundEvents.WARDEN_HEARTBEAT, SoundSource.HOSTILE, 3f, 0.6f);
            }
            case SLAM -> slamAt = tickCount + SLAM_HIT;
            case LEAN -> server.playSound(null, head.x, head.y, head.z, breathSound(), SoundSource.HOSTILE, 2.5f, 0.5f);
            default -> {}
        }
    }

    private SpellElement element()
    {
        return arcana().element;
    }

    private SoundEvent roarSound()
    {
        return switch (element())
        {
            case WATER -> SoundEvents.ELDER_GUARDIAN_CURSE;
            case EARTH -> SoundEvents.WARDEN_ROAR;
            case LIGHTNING -> SoundEvents.WOLF_HOWL;
            default -> SoundEvents.RAVAGER_ROAR;
        };
    }

    private SoundEvent breathSound()
    {
        return switch (element())
        {
            case WATER -> SoundEvents.GUARDIAN_AMBIENT;
            case EARTH -> SoundEvents.WARDEN_SNIFF;
            case LIGHTNING -> SoundEvents.WOLF_GROWL;
            default -> SoundEvents.BLAZE_AMBIENT;
        };
    }

    private ParticleOptions slamParticle()
    {
        return switch (element())
        {
            case WATER -> ParticleTypes.SPLASH;
            case EARTH -> ParticleTypes.CAMPFIRE_COSY_SMOKE;
            case LIGHTNING -> ParticleTypes.ELECTRIC_SPARK;
            default -> ParticleTypes.LAVA;
        };
    }

    @Override
    public void tick()
    {
        super.tick();
        if (!(level() instanceof ServerLevel server))
            return;
        if (tickCount == slamAt)
        {
            server.playSound(null, getX(), getY(), getZ() - 4, SoundEvents.GENERIC_EXPLODE, SoundSource.HOSTILE, 2.5f, 0.4f);
            server.playSound(null, getX(), getY(), getZ() - 4, SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 1.5f, 0.3f);
            for (int s = -1; s <= 1; s += 2)
            {
                server.sendParticles(slamParticle(), getX() + s * 5, getY() + 0.5, getZ() - 4, 30, 1.2, 0.3, 1.2, 0.1);
                server.sendParticles(SpellFx.shockwave(element(), true, 4f), getX() + s * 5, getY() + 0.1, getZ() - 4, 1, 0, 0, 0, 0);
            }
        }
        Player near = server.getNearestPlayer(this, 48);
        if (near == null)
        {
            greeted = false;
            return;
        }
        if (busy())
            return;
        double toGate = near.position().distanceTo(new Vec3(getX(), near.getY(), getZ() - (InnerSeal.DEMON_Z - InnerSeal.GATE_Z)));
        if (!greeted && near.distanceTo(this) < 30)
        {
            greeted = true;
            play(ROAR);
            return;
        }
        if (leanCooldown > 0)
            leanCooldown--;
        if (toGate < 7 && leanCooldown == 0)
        {
            leanCooldown = 200;
            play(LEAN);
            return;
        }
        if (--nextAction <= 0)
        {
            nextAction = 140 + random.nextInt(200);
            int r = random.nextInt(10);
            play(r < 4 ? STRAIN : r < 8 ? SLAM : ROAR);
        }
        if (tickCount % 100 == 0)
            server.playSound(null, getX(), getY() + 8, getZ(), breathSound(), SoundSource.HOSTILE, 1.2f, 0.4f);
    }

    /** Se alguma ação ainda está acontecendo (no servidor). */
    private boolean busy()
    {
        for (int i = 0; i < LENGTH.length; i++)
            if (tickCount - startedAt[i] < LENGTH[i] + 10)
                return true;
        return false;
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        for (int i = 0; i < LENGTH.length; i++)
            if (id == event(i))
            {
                startedAt[i] = tickCount;
                return;
            }
        super.handleEntityEvent(id);
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        return false;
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
    public boolean shouldRenderAtSqrDistance(double distance)
    {
        return distance < 128 * 128;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag)
    {
        Arcana a = Arcana.byId(tag.getString("arcana"));
        if (a != null)
            setArcana(a);
    }

    @Override
    protected void addAdditionalSaveData(CompoundTag tag)
    {
        tag.putString("arcana", arcana().id);
    }
}
