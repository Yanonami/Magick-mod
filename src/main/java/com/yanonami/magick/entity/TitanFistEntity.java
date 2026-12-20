package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Punho do Titã: o chão treme sob o ponto mirado ({@link #RUMBLE} ticks), um braço de pedra rompe dando
 * um gancho para cima em {@link #UPPERCUT} (joga os inimigos alto), fica no ar com a mão aberta, fecha o
 * punho e esmaga o chão em {@link #SMASH} (onda de choque) e afunda de volta.
 */
public class TitanFistEntity extends Entity
{
    public static final int RUMBLE = 12, UPPERCUT = 17, CLENCH = 30, SMASH = 36, LIFE = 56;
    public static final float UP_RADIUS = 2.6f, SMASH_RADIUS = 4.5f;
    private static final float UP_DAMAGE = 9f, SMASH_DAMAGE = 10f;

    private @Nullable UUID ownerId;

    public TitanFistEntity(EntityType<? extends TitanFistEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public TitanFistEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.TITAN_FIST.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        Vec3 toward = owner.position().subtract(at);
        setYRot((float) Math.toDegrees(Math.atan2(-toward.x, toward.z)));
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData() {}

    /** Altura do topo do braço acima do chão no tempo dado. */
    public static float rise(float age)
    {
        if (age < RUMBLE)
            return -4.5f;
        if (age < UPPERCUT)
        {
            float t = (age - RUMBLE) / (UPPERCUT - RUMBLE);
            return -4.5f + 10f * (1 - (1 - t) * (1 - t));
        }
        if (age < CLENCH + 2)
            return 5.5f + (float) Math.sin(age * 0.3) * 0.15f;
        if (age < SMASH)
        {
            float t = (age - CLENCH - 2) / (SMASH - CLENCH - 2);
            return 5.5f - 5.0f * t * t;
        }
        if (age < SMASH + 6)
            return 0.5f;
        return 0.5f - (age - SMASH - 6) * 0.35f;
    }

    private void hit(ServerLevel server, float radius, float damage, double lift)
    {
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(radius, 4, radius),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative())))
        {
            double d = e.position().distanceTo(position());
            if (d > radius + 0.5)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), damage * (float) (1 - 0.35 * d / radius));
            Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(lift > 1 ? 0.15 : 0.7);
            e.setDeltaMovement(push.x, lift, push.z);
            e.hurtMarked = true;
        }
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
        var dirt = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.COBBLED_DEEPSLATE.defaultBlockState());
        if (tickCount < RUMBLE)
        {
            server.sendParticles(dirt, getX(), getY() + 0.1, getZ(), 6, 1.2, 0.05, 1.2, 0.05);
            if (tickCount % 4 == 0)
                playSound(SoundEvents.ROOTED_DIRT_BREAK, 1.5f, 0.4f);
        }
        if (tickCount == RUMBLE)
            playSound(SoundEvents.ANCIENT_DEBRIS_BREAK, 2f, 0.5f);
        if (tickCount == UPPERCUT - 2)
        {
            hit(server, UP_RADIUS, UP_DAMAGE, 1.25);
            server.sendParticles(dirt, getX(), getY() + 0.5, getZ(), 60, 1, 0.5, 1, 0.35);
            server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, true, 3f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            playSound(SoundEvents.GENERIC_EXPLODE, 1.2f, 0.8f);
            playSound(SoundEvents.IRON_GOLEM_ATTACK, 2f, 0.5f);
        }
        if (tickCount == CLENCH)
            playSound(SoundEvents.IRON_GOLEM_REPAIR, 1.5f, 0.5f);
        if (tickCount == SMASH)
        {
            hit(server, SMASH_RADIUS, SMASH_DAMAGE, 0.45);
            server.sendParticles(dirt, getX(), getY() + 0.3, getZ(), 100, 2, 0.3, 2, 0.4);
            server.sendParticles(ParticleTypes.EXPLOSION, getX(), getY() + 0.5, getZ(), 2, 0.5, 0.2, 0.5, 0);
            server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, true, SMASH_RADIUS + 2), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            SpellFx.impact(server, SpellElement.EARTH, position().add(0, 0.5, 0), 1.6f);
            playSound(SoundEvents.GENERIC_EXPLODE, 2f, 0.6f);
            playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.4f);
        }
        if (tickCount == SMASH + 8)
            playSound(SoundEvents.STONE_BREAK, 2f, 0.4f);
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
