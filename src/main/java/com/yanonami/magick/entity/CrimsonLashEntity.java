package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEffects;
import com.yanonami.magick.registry.ModEntities;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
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
import org.joml.Vector3f;

import java.util.UUID;

/**
 * Açoite Carmesim: três tentáculos de sangue rompem do chão em volta do ponto (o alvo fica preso),
 * erguem-se e chicoteiam o centro um de cada vez em {@link #lash}; cada golpe tira vida e cura quem
 * lançou; o último deixa o alvo sangrando. Depois afundam.
 */
public class CrimsonLashEntity extends Entity
{
    public static final int TENDRILS = 3, RISE = 7, RETRACT = 30, LIFE = 40;
    public static final float RING = 1.4f, HIT_RADIUS = 1.9f;
    private static final float DAMAGE = 5f, HEAL = 1.5f;
    public static final DustParticleOptions BLOOD = new DustParticleOptions(new Vector3f(0.6f, 0.02f, 0.05f), 1.4f);

    private @Nullable UUID ownerId;

    public CrimsonLashEntity(EntityType<? extends CrimsonLashEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public CrimsonLashEntity(Level level, Player owner, Vec3 at, @Nullable LivingEntity target)
    {
        this(ModEntities.CRIMSON_LASH.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        if (target != null)
            target.addEffect(new MobEffectInstance(ModEffects.ROOTED.get(), RETRACT, 0));
    }

    /** Tick do golpe do tentáculo k. */
    public static int lash(int k)
    {
        return 10 + k * 6;
    }

    @Override
    protected void defineSynchedData() {}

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
        var dirt = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.NETHER_WART_BLOCK.defaultBlockState());
        if (tickCount == 1)
        {
            server.sendParticles(dirt, getX(), getY() + 0.2, getZ(), 30, RING, 0.2, RING, 0.2);
            playSound(SoundEvents.SCULK_BLOCK_BREAK, 1.5f, 0.6f);
            playSound(SoundEvents.SLIME_SQUISH, 1.2f, 0.5f);
        }
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        for (int k = 0; k < TENDRILS; k++)
        {
            if (tickCount == lash(k) - 3)
                playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1f, 0.6f);
            if (tickCount != lash(k))
                continue;
            boolean hitAny = false;
            for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(HIT_RADIUS, 3, HIT_RADIUS),
                    e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative())))
            {
                if (e.position().subtract(position()).horizontalDistance() > HIT_RADIUS)
                    continue;
                e.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
                e.invulnerableTime = 0;
                if (k == TENDRILS - 1)
                    e.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0));
                server.sendParticles(BLOOD, e.getX(), e.getY() + e.getBbHeight() * 0.6, e.getZ(), 18, 0.3, 0.4, 0.3, 0.1);
                hitAny = true;
            }
            server.sendParticles(dirt, getX(), getY() + 0.2, getZ(), 12, 0.8, 0.1, 0.8, 0.15);
            playSound(SoundEvents.PLAYER_ATTACK_STRONG, 1.2f, 0.6f);
            if (hitAny && owner instanceof LivingEntity living)
            {
                living.heal(HEAL);
                server.sendParticles(BLOOD, living.getX(), living.getY() + 1, living.getZ(), 6, 0.3, 0.4, 0.3, 0.02);
            }
        }
        if (tickCount == RETRACT)
            playSound(SoundEvents.SCULK_BLOCK_BREAK, 1.2f, 0.5f);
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
