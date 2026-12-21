package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Mão de Vulkhar: a fenda abre no alto ({@link #RIFT}), o braço desce com a mão aberta e crava as
 * garras no chão em {@link #SMASH} (dano grande, fogo e chamas no chão), aperta, e sobe de volta.
 */
public class VulkharHandEntity extends Entity
{
    public static final int RIFT = 16, SMASH = 26, GRIP = 34, RISE = 46, LIFE = 62;
    public static final float RADIUS = 6f, HEIGHT = 11f;
    private static final float DAMAGE = 20f;

    private @Nullable UUID ownerId;

    public VulkharHandEntity(EntityType<? extends VulkharHandEntity> type, Level level)
    {
        super(type, level);
        noPhysics = true;
    }

    public VulkharHandEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.VULKHAR_HAND.get(), level);
        ownerId = owner.getUUID();
        setPos(at);
        Vec3 toward = owner.position().subtract(at);
        setYRot((float) Math.toDegrees(Math.atan2(-toward.x, toward.z)));
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData() {}

    /** Altura do fundo da mão acima do chão no tempo dado. */
    public static float drop(float age)
    {
        if (age < RIFT)
            return HEIGHT;
        if (age < SMASH)
        {
            float t = (age - RIFT) / (SMASH - RIFT);
            return HEIGHT * (1 - t * t);
        }
        if (age < RISE)
            return -0.6f;
        float t = Math.min(1f, (age - RISE) / (LIFE - RISE - 2));
        return -0.6f + (HEIGHT + 2) * t * t;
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
        double top = getY() + HEIGHT + 8;
        if (tickCount < RISE + 6 && tickCount % 2 == 0)
        {
            server.sendParticles(ParticleTypes.LAVA, getX(), top, getZ(), 2, 1.6, 0.2, 1.6, 0);
            server.sendParticles(SpellFx.mote(SpellElement.FIRE, 1.2f), getX(), top, getZ(), 6, 2, 0.2, 2, 0.02);
        }
        if (tickCount < SMASH && tickCount % 3 == 0)
            server.sendParticles(ParticleTypes.FLAME, getX(), getY() + 0.1, getZ(), 8, RADIUS * 0.5, 0.05, RADIUS * 0.5, 0.01);
        if (tickCount == 1)
        {
            playSound(SoundEvents.PORTAL_TRIGGER, 1.5f, 0.5f);
            playSound(SoundEvents.BLAZE_SHOOT, 2f, 0.4f);
        }
        if (tickCount == RIFT)
            playSound(SoundEvents.CHAIN_BREAK, 2f, 0.5f);
        if (tickCount == SMASH)
            smash(server);
        if (tickCount == GRIP)
            playSound(SoundEvents.RAVAGER_ROAR, 2f, 0.5f);
        if (tickCount == RISE)
            playSound(SoundEvents.CHAIN_PLACE, 2f, 0.4f);
    }

    private void smash(ServerLevel server)
    {
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(RADIUS, 4, RADIUS),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e)) && !(e instanceof Player p && p.isCreative())))
        {
            double d = e.position().distanceTo(position());
            if (d > RADIUS + 0.5)
                continue;
            e.hurt(damageSources().indirectMagic(this, owner), DAMAGE * (float) (1 - 0.4 * d / RADIUS));
            e.setSecondsOnFire(8);
            Vec3 push = e.position().subtract(position()).multiply(1, 0, 1).normalize().scale(0.9);
            e.setDeltaMovement(push.x, 0.5, push.z);
            e.hurtMarked = true;
        }
        server.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 0.5, getZ(), 1, 0, 0, 0, 0);
        server.sendParticles(ParticleTypes.LAVA, getX(), getY() + 0.5, getZ(), 40, 2, 0.4, 2, 0);
        server.sendParticles(ParticleTypes.FLAME, getX(), getY() + 0.3, getZ(), 160, RADIUS * 0.5, 0.3, RADIUS * 0.5, 0.15);
        server.sendParticles(SpellFx.shockwave(SpellElement.FIRE, true, RADIUS + 3), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
        SpellFx.impact(server, SpellElement.FIRE, position().add(0, 0.5, 0), 2f);
        playSound(SoundEvents.GENERIC_EXPLODE, 3f, 0.5f);
        playSound(SoundEvents.ANVIL_LAND, 2f, 0.3f);
        // Chamas no chão em volta (se o mundo deixa as criaturas mexerem nos blocos).
        if (server.getGameRules().getBoolean(GameRules.RULE_MOBGRIEFING))
            for (int i = 0; i < 18; i++)
            {
                BlockPos p = BlockPos.containing(getX() + (random.nextDouble() - 0.5) * RADIUS * 1.6, getY() + 1,
                        getZ() + (random.nextDouble() - 0.5) * RADIUS * 1.6);
                for (int dy = 0; dy < 3; dy++, p = p.below())
                    if (server.isEmptyBlock(p) && BaseFireBlock.canBePlacedAt(server, p, net.minecraft.core.Direction.UP))
                    {
                        server.setBlockAndUpdate(p, BaseFireBlock.getState(server, p));
                        break;
                    }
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
