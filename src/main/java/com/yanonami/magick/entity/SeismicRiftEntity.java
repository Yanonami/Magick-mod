package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Fenda Sísmica: uma rachadura corre pelo chão para a frente (sobe degraus, desce beiradas) por
 * {@link #RUN} ticks. Atrás dela rompem lascas de pedra (desenhadas pelo renderizador); quem estiver na
 * frente da rachadura leva dano e é jogado para cima, uma vez só.
 */
public class SeismicRiftEntity extends Entity
{
    public static final int RUN = 14, LIFE = 70;
    public static final double SPEED = 0.95;
    private static final float DAMAGE = 6f;

    private @Nullable UUID ownerId;
    private final Set<Integer> hit = new HashSet<>();
    /** Cliente: onde a rachadura passou, um ponto por tick (o renderizador põe as lascas ali). */
    public final java.util.List<Vec3> trail = new java.util.ArrayList<>();
    /** Criaturas cambaleando (id -> ticks restantes): a cada poucos ticks levam um empurrão para um lado qualquer. */
    private final java.util.Map<Integer, Integer> stagger = new java.util.HashMap<>();

    public SeismicRiftEntity(EntityType<? extends SeismicRiftEntity> type, Level level)
    {
        super(type, level);
        setMaxUpStep(1.1f);
    }

    public SeismicRiftEntity(Level level, Player owner)
    {
        this(ModEntities.SEISMIC_RIFT.get(), level);
        ownerId = owner.getUUID();
        Vec3 look = owner.getLookAngle();
        Vec3 flat = new Vec3(look.x, 0, look.z).normalize();
        setPos(owner.position().add(flat.scale(1.2)));
        setYRot((float) Math.toDegrees(Math.atan2(-flat.x, flat.z)));
        yRotO = getYRot();
    }

    @Override
    protected void defineSynchedData() {}

    public Vec3 heading()
    {
        return Vec3.directionFromRotation(0, getYRot());
    }

    @Override
    public void tick()
    {
        super.tick();
        if (level().isClientSide)
        {
            if (tickCount <= RUN + 1)
                trail.add(position());
            return;
        }
        ServerLevel server = (ServerLevel) level();
        if (tickCount > LIFE)
        {
            discard();
            return;
        }
        staggerTick(server);
        if (tickCount > RUN)
            return;
        Vec3 dir = heading();
        double vy = onGround() ? -0.1 : getDeltaMovement().y - 0.1;
        Vec3 v = new Vec3(dir.x * SPEED, vy, dir.z * SPEED);
        setDeltaMovement(v);
        move(MoverType.SELF, v);
        BlockState below = level().getBlockState(BlockPos.containing(getX(), getY() - 0.5, getZ()));
        if (below.isAir())
            below = Blocks.STONE.defaultBlockState();
        server.sendParticles(new BlockParticleOption(net.minecraft.core.particles.ParticleTypes.BLOCK, below), getX(), getY() + 0.2, getZ(),
                14, 0.4, 0.1, 0.4, 0.15);
        if (tickCount % 2 == 0)
            playSound(SoundEvents.STONE_BREAK, 1f, 0.6f + random.nextFloat() * 0.3f);
        Entity owner = ownerId != null ? server.getEntity(ownerId) : null;
        for (LivingEntity e : server.getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(1.3, 1, 1.3),
                e -> e.isAlive() && !e.isSpectator() && e != owner && !(owner != null && owner.isAlliedTo(e))
                        && !(e instanceof Player p && p.isCreative()) && !hit.contains(e.getId())))
        {
            hit.add(e.getId());
            e.hurt(damageSources().indirectMagic(this, owner), DAMAGE);
            // Desorienta: o chão some debaixo dos pés (pulinho e empurrão para o lado), náusea nos jogadores;
            // criaturas cambaleiam, viram para um lado qualquer e ficam lentas e fracas.
            Vec3 side = new Vec3(-dir.z, 0, dir.x).scale(random.nextBoolean() ? 0.45 : -0.45);
            e.setDeltaMovement(side.x, 0.32, side.z);
            e.hurtMarked = true;
            e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 80, 2));
            e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.WEAKNESS, 80, 0));
            if (e instanceof Player)
                e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.CONFUSION, 140, 0));
            else
            {
                float turn = e.getYRot() + 90f + random.nextFloat() * 180f;
                e.setYRot(turn);
                e.setYHeadRot(turn);
                if (e instanceof net.minecraft.world.entity.Mob mob)
                    mob.getNavigation().stop();
                stagger.put(e.getId(), 40);
            }
            server.sendParticles(SpellFx.shockwave(SpellElement.EARTH, false, 1.4f), e.getX(), e.getY() + 0.1, e.getZ(), 1, 0, 0, 0, 0);
            playSound(SoundEvents.ANCIENT_DEBRIS_BREAK, 1.2f, 0.8f);
        }
    }

    private void staggerTick(ServerLevel server)
    {
        stagger.entrySet().removeIf(en -> {
            Entity e = server.getEntity(en.getKey());
            int left = en.getValue() - 1;
            en.setValue(left);
            if (!(e instanceof LivingEntity living) || !living.isAlive() || left <= 0)
                return true;
            if (left % 6 == 0 && living.onGround())
            {
                double a = random.nextDouble() * Math.PI * 2;
                living.push(Math.cos(a) * 0.25, 0.05, Math.sin(a) * 0.25);
                living.hurtMarked = true;
                float turn = living.getYRot() + (random.nextFloat() - 0.5f) * 140f;
                living.setYRot(turn);
                living.setYHeadRot(turn);
                if (living instanceof net.minecraft.world.entity.Mob mob)
                    mob.getNavigation().stop();
            }
            return false;
        });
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
