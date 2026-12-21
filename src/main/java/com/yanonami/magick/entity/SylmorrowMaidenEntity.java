package com.yanonami.magick.entity;

import com.yanonami.magick.registry.ModEntities;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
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

import java.util.Comparator;
import java.util.List;

/**
 * Dama de Sylmorrow: atrás de até {@link #MAX} inimigos uma dama de madeira podre brota do chão
 * ({@link #GROW}) já com as portas de espinhos abertas, o inimigo é puxado para
 * dentro ({@link #PULL}) e elas batem fechando ({@link #SLAM}). Presa, a vítima é espremida e
 * envenenada enquanto escorre seiva; em {@link #BURST} a dama estoura em lascas e solta o que restou.
 */
public class SylmorrowMaidenEntity extends ForbiddenEffectEntity
{
    public static final int GROW = 18, OPEN = 20, PULL = 28, SLAM = 36, BURST = 80, LIFE = 98, MAX = 6;
    public static final float RADIUS = 10f;
    private static final float SLAM_DAMAGE = 14f, SQUEEZE = 2f, BURST_DAMAGE = 6f;
    private static final EntityDataAccessor<Integer>[] TARGETS = ForbiddenTargets.define(SylmorrowMaidenEntity.class, MAX);
    /** Onde cada dama brotou (no servidor, a cela; no cliente, guardado pelo renderizador). */
    public final Vec3[] spot = new Vec3[MAX];

    public SylmorrowMaidenEntity(EntityType<? extends SylmorrowMaidenEntity> type, Level level)
    {
        super(type, level);
    }

    public SylmorrowMaidenEntity(Level level, Player owner, Vec3 at)
    {
        this(ModEntities.SYLMORROW_MAIDEN.get(), level);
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
        return ForbiddenTargets.get(this, TARGETS[i]);
    }

    /** Quanto a dama já subiu do chão (0..1); afunda depois de estourar. */
    public static float grow(int i, float age)
    {
        float up = Math.max(0f, Math.min(1f, (age - i * 1.5f) / GROW));
        return up * (1f - Math.max(0f, Math.min(1f, (age - BURST - 6) / 10f)));
    }

    /** Abertura das portas (0 fechada .. 1 aberta; mais que 1 quando estoura). */
    public static float doors(float age)
    {
        if (age < SLAM - 2)
            return 1f;
        if (age < SLAM)
            return 1f - (age - SLAM + 2) / 2f;
        if (age < BURST)
            return 0f;
        return Math.min(1.5f, (age - BURST) / 3f * 1.5f);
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
        var wood = new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SPRUCE_PLANKS.defaultBlockState());
        var sap = new DustParticleOptions(new Vector3f(0.6f, 0.15f, 0.05f), 1.4f);
        if (tickCount == 1)
        {
            List<LivingEntity> foes = foes(server, c, RADIUS, 4);
            foes.sort(Comparator.comparingDouble(e -> e.distanceToSqr(c)));
            for (int i = 0; i < MAX; i++)
            {
                LivingEntity e = i < foes.size() ? foes.get(i) : null;
                entityData.set(TARGETS[i], e != null ? e.getId() : -1);
                spot[i] = e != null ? e.position() : null;
            }
            playSound(SoundEvents.ROOTED_DIRT_BREAK, 3f, 0.4f);
        }
        for (int i = 0; i < MAX; i++)
        {
            LivingEntity e = target(i);
            Vec3 at = spot[i];
            if (e == null || at == null)
                continue;
            if (tickCount < GROW && tickCount % 3 == 0)
            {
                server.sendParticles(wood, at.x, at.y + 0.3, at.z, 6, 0.5, 0.3, 0.5, 0.1);
                if (tickCount % 6 == 0)
                    e.playSound(SoundEvents.WOOD_PLACE, 1.5f, 0.5f);
            }
            if (tickCount < BURST)
            {
                // Preso no lugar; puxado para o fundo da dama quando as portas abrem.
                Vec3 to = at.subtract(e.position());
                Vec3 pull = tickCount >= PULL ? to.scale(0.5) : Vec3.ZERO;
                e.setDeltaMovement(pull.x, Math.min(0, e.getDeltaMovement().y), pull.z);
                e.hurtMarked = true;
                e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 10, 9, false, false));
            }
            if (tickCount == OPEN)
                e.playSound(SoundEvents.WOODEN_DOOR_OPEN, 2f, 0.4f);
            if (tickCount == SLAM)
            {
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), SLAM_DAMAGE);
                e.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1));
                e.playSound(SoundEvents.WOODEN_DOOR_CLOSE, 3f, 0.3f);
                e.playSound(SoundEvents.ANVIL_LAND, 1f, 0.5f);
                server.sendParticles(sap, e.getX(), e.getY() + 1, e.getZ(), 30, 0.4, 0.8, 0.4, 0);
            }
            if (tickCount > SLAM && tickCount < BURST)
            {
                if (tickCount % 10 == 0)
                {
                    e.invulnerableTime = 0;
                    e.hurt(damageSources().indirectMagic(this, owner), SQUEEZE);
                    if (owner instanceof LivingEntity lo)
                        lo.heal(0.5f);
                    e.playSound(SoundEvents.WOOD_HIT, 1.5f, 0.5f);
                }
                if (tickCount % 3 == 0)
                    server.sendParticles(sap, at.x + (random.nextDouble() - 0.5) * 0.8, at.y + 0.2, at.z + (random.nextDouble() - 0.5) * 0.8, 2, 0.05, 0, 0.05, 0);
                if (tickCount % 6 == 0)
                    server.sendParticles(ParticleTypes.SPORE_BLOSSOM_AIR, at.x, at.y + 3, at.z, 4, 0.4, 0.2, 0.4, 0.01);
            }
            if (tickCount == BURST)
            {
                e.invulnerableTime = 0;
                e.hurt(damageSources().indirectMagic(this, owner), BURST_DAMAGE);
                Vec3 push = e.position().subtract(c).multiply(1, 0, 1).normalize().scale(0.6);
                e.setDeltaMovement(push.x, 0.4, push.z);
                e.hurtMarked = true;
                server.sendParticles(wood, at.x, at.y + 1.5, at.z, 60, 0.6, 1.2, 0.6, 0.3);
                e.playSound(SoundEvents.WOOD_BREAK, 3f, 0.4f);
                SpellFx.impact(server, SpellElement.NATURE, at.add(0, 1.5, 0), 1.3f);
            }
        }
        if (tickCount == SLAM)
            playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 2f, 0.5f);
        if (tickCount == BURST)
            playSound(SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, 3f, 0.4f);
    }
}
