package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.Random;
import java.util.UUID;

/**
 * Jardim Escarlate: uma flor de sangue brota no ponto mirado e {@link #TENDRILS} tentáculos enormes
 * rompem em volta ({@link #FORM}). Até {@link #THRASH_END} cada um golpeia o chão duas vezes em pontos
 * sorteados ({@link #slamTime}, {@link #slamPoint}, iguais no cliente e no servidor) e os inimigos são
 * puxados para o centro; os tentáculos afundam e em {@link #FINALE} cinco lanças de carne rompem do
 * centro empalando tudo, curando quem lançou. Depois afunda.
 */
public class ScarletGardenEntity extends Entity
{
    public static final int TENDRILS = 10, FORM = 20, THRASH_END = 92, FINALE = 100, LIFE = 126, SLAMS = 2;
    public static final float RADIUS = 9f, SLAM_RADIUS = 2.3f, FINALE_RADIUS = 4.5f;
    private static final float SLAM_DAMAGE = 7f, FINALE_DAMAGE = 18f;

    private @Nullable UUID ownerId;

    public ScarletGardenEntity(EntityType<? extends ScarletGardenEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public ScarletGardenEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.SCARLET_GARDEN.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
    }

    @Override
    protected void defineSynchedData() {}

    /** Ângulo da base do tentáculo k. */
    public float baseAngle(int k)
    {
        return k * Mth.TWO_PI / TENDRILS + (getId() % 7) * 0.3f;
    }

    /** Distância da base do tentáculo k ao centro. */
    public static float baseRadius(int k)
    {
        return 3.0f + (k % 3) * 1.5f;
    }

    public static int slamTime(int k, int n)
    {
        return 24 + k * 6 + n * 34;
    }

    /** Ponto (relativo) onde o tentáculo k golpeia na vez n. */
    public Vec3 slamPoint(int k, int n)
    {
        Random r = new Random(getId() * 131L + k * 17L + n * 7919L);
        float a = baseAngle(k) + (r.nextFloat() - 0.5f) * 1.6f + Mth.PI * (r.nextFloat() < 0.4f ? 1 : 0);
        float d = 1.5f + r.nextFloat() * (RADIUS - 2f);
        return new Vec3(Mth.cos(a) * d, 0, Mth.sin(a) * d);
    }

    private boolean foe(@Nullable Entity owner, LivingEntity e)
    {
        return e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
            return;
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        var flesh = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.NETHER_WART_BLOCK.defaultBlockState());
        if (tickCount < FORM && tickCount % 2 == 0)
        {
            server.sendParticles(flesh, getX(), getY() + 0.2, getZ(), 20, RADIUS * 0.5, 0.2, RADIUS * 0.5, 0.2);
            if (tickCount % 6 == 0)
                playSound(SoundEvents.SCULK_BLOCK_BREAK, 2f, 0.4f);
        }
        if (tickCount == 4)
            playSound(SoundEvents.WARDEN_EMERGE, 1.5f, 0.8f);
        if (tickCount >= FORM && tickCount < THRASH_END)
        {
            // Puxão lento para o centro.
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS + 1, 3, RADIUS + 1), e -> foe(owner, e)))
            {
                Vec3 to = position().subtract(e.position()).multiply(1, 0, 1);
                if (to.length() > RADIUS + 1 || to.length() < 1)
                    continue;
                e.setDeltaMovement(e.getDeltaMovement().add(to.normalize().scale(0.06)));
                e.hurtMarked = true;
            }
            if (tickCount % 16 == 0)
                playSound(SoundEvents.WARDEN_HEARTBEAT, 2f, 0.7f);
        }
        for (int k = 0; k < TENDRILS; k++)
            for (int n = 0; n < SLAMS; n++)
            {
                int s = slamTime(k, n);
                if (s >= THRASH_END || tickCount != s)
                    continue;
                Vec3 at = position().add(slamPoint(k, n));
                for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, new AABB(at, at).inflate(SLAM_RADIUS, 2.5, SLAM_RADIUS), e -> foe(owner, e)))
                {
                    if (e.position().subtract(at).horizontalDistance() > SLAM_RADIUS)
                        continue;
                    e.hurt(damageSources().indirectMagic(this, owner), SLAM_DAMAGE);
                    e.invulnerableTime = 0;
                    e.setDeltaMovement(e.getDeltaMovement().add(0, 0.4, 0));
                    e.hurtMarked = true;
                    server.sendParticles(CrimsonLashEntity.BLOOD, e.getX(), e.getY() + 1, e.getZ(), 12, 0.3, 0.4, 0.3, 0.1);
                }
                server.sendParticles(flesh, at.x, at.y + 0.2, at.z, 25, 0.8, 0.1, 0.8, 0.2);
                server.sendParticles(CrimsonLashEntity.BLOOD, at.x, at.y + 0.3, at.z, 15, 0.8, 0.2, 0.8, 0.05);
                server.playSound(null, at.x, at.y, at.z, SoundEvents.PLAYER_ATTACK_STRONG, net.minecraft.sounds.SoundSource.PLAYERS, 1.2f, 0.5f);
                server.playSound(null, at.x, at.y, at.z, SoundEvents.SLIME_SQUISH, net.minecraft.sounds.SoundSource.PLAYERS, 1f, 0.4f);
            }
        if (tickCount == FINALE - 6)
            playSound(SoundEvents.WARDEN_ROAR, 1.5f, 0.9f);
        if (tickCount == FINALE)
        {
            float healed = 0;
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(FINALE_RADIUS, 4, FINALE_RADIUS), e -> foe(owner, e)))
            {
                if (e.position().subtract(position()).horizontalDistance() > FINALE_RADIUS)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), FINALE_DAMAGE);
                e.invulnerableTime = 0;
                e.setDeltaMovement(0, 1.1, 0);
                e.hurtMarked = true;
                e.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 1));
                healed += 3;
            }
            if (owner instanceof LivingEntity living && healed > 0)
                living.heal(Math.min(10, healed));
            server.sendParticles(CrimsonLashEntity.BLOOD, getX(), getY() + 1.5, getZ(), 120, 2, 1.5, 2, 0.3);
            server.sendParticles(flesh, getX(), getY() + 0.5, getZ(), 60, 2, 0.5, 2, 0.4);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 0.6f);
            playSound(SoundEvents.PLAYER_ATTACK_CRIT, 2f, 0.5f);
        }
    }

    @Override
    public boolean isPickable()
    {
        return false;
    }

    @Override
    protected void readAdditionalSaveData(CompoundTag tag) {}

    @Override
    protected void addAdditionalSaveData(CompoundTag tag) {}

    @Override
    public boolean shouldBeSaved()
    {
        return false;
    }
}
