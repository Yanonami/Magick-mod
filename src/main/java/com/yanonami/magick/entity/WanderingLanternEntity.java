package com.yanonami.magick.entity;

import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightBlock;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Lanterna Andarilha (Luz): lanterninha de latão com uma chama de olhinhos, andando em três
 * pernas finas pela noite e pelas cavernas. Medrosa: foge de monstros, mas segue quem carrega
 * tocha ou lanterna. Ilumina de verdade o lugar por onde passa (um bloco de luz invisível que a
 * acompanha). Quando um monstro chega perto (ou alguém bate nela), solta um clarão:
 * queima os mortos-vivos em volta, faz todos os monstros brilharem (Brilho) e cega quem a atacou.
 */
public class WanderingLanternEntity extends PathfinderMob
{
    private static final byte FLASH_EVENT = 60;
    private int flashCooldown = 40;
    private int flashStart = Integer.MIN_VALUE / 2;
    /** Onde está o bloco de luz invisível que a lanterna colocou (ou null). */
    private BlockPos lightPos;
    private static final int LIGHT_LEVEL = 13;

    public WanderingLanternEntity(EntityType<? extends WanderingLanternEntity> type, Level level)
    {
        super(type, level);
        xpReward = 3;
    }

    public static AttributeSupplier.Builder createAttributes()
    {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 12)
                .add(Attributes.MOVEMENT_SPEED, 0.27)
                .add(Attributes.FOLLOW_RANGE, 16);
    }

    /** Aparece no escuro: à noite na superfície, ou nas cavernas. */
    public static boolean checkSpawn(EntityType<WanderingLanternEntity> type, ServerLevelAccessor level, MobSpawnType reason, BlockPos pos, RandomSource random)
    {
        if (!Mob.checkMobSpawnRules(type, level, reason, pos, random) || level.getBrightness(LightLayer.BLOCK, pos) > 0)
            return false;
        return level.getBrightness(LightLayer.SKY, pos) < 8 || level.getLevel().isNight();
    }

    @Override
    protected void registerGoals()
    {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.6));
        goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Monster.class, 7f, 1.1, 1.45));
        goalSelector.addGoal(3, new TemptGoal(this, 1.0, Ingredient.of(Items.TORCH, Items.SOUL_TORCH, Items.LANTERN, Items.SOUL_LANTERN), false));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    @Override
    public void aiStep()
    {
        super.aiStep();
        if (level().isClientSide)
        {
            if (random.nextInt(6) == 0)
                level().addParticle(ParticleTypes.SMALL_FLAME, getRandomX(0.2), getY() + 0.75, getRandomZ(0.2), 0, 0.01, 0);
            if (random.nextInt(10) == 0)
                level().addParticle(SpellFx.mote(SpellElement.LIGHT, 0.6f), getRandomX(0.8), getY() + 0.5 + random.nextDouble() * 0.5, getRandomZ(0.8), 0, 0.02, 0);
            return;
        }
        if (tickCount % 2 == 0)
            updateLight();
        if (flashCooldown > 0)
            flashCooldown--;
        else if (tickCount % 5 == 0 && !level().getEntitiesOfClass(Monster.class, getBoundingBox().inflate(4), Monster::isAlive).isEmpty())
            flash(null);
    }

    @Override
    public boolean hurt(DamageSource source, float amount)
    {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide && flashCooldown == 0 && isAlive())
            flash(source.getEntity() instanceof LivingEntity living ? living : null);
        return hurt;
    }

    /** Leva o bloco de luz junto: coloca onde a lanterna está (se for ar) e tira do lugar antigo. */
    private void updateLight()
    {
        BlockPos want = null;
        if (isAlive())
            for (BlockPos p : new BlockPos[] {blockPosition(), blockPosition().above()})
                if (p.equals(lightPos) || level().getBlockState(p).isAir())
                {
                    want = p;
                    break;
                }
        if (java.util.Objects.equals(want, lightPos))
            return;
        clearLight();
        if (want != null)
        {
            level().setBlock(want, Blocks.LIGHT.defaultBlockState().setValue(LightBlock.LEVEL, LIGHT_LEVEL), 3);
            lightPos = want;
        }
    }

    private void clearLight()
    {
        if (lightPos != null && !level().isClientSide && level().getBlockState(lightPos).is(Blocks.LIGHT))
            level().removeBlock(lightPos, false);
        lightPos = null;
    }

    @Override
    public void remove(RemovalReason reason)
    {
        // Ao descarregar o chunk a luz fica salva junto com a lanterna, que a recolhe quando voltar.
        if (reason != RemovalReason.UNLOADED_TO_CHUNK && reason != RemovalReason.UNLOADED_WITH_PLAYER)
            clearLight();
        super.remove(reason);
    }

    @Override
    public void addAdditionalSaveData(net.minecraft.nbt.CompoundTag tag)
    {
        super.addAdditionalSaveData(tag);
        if (lightPos != null)
            tag.putLong("LightPos", lightPos.asLong());
    }

    @Override
    public void readAdditionalSaveData(net.minecraft.nbt.CompoundTag tag)
    {
        super.readAdditionalSaveData(tag);
        if (tag.contains("LightPos"))
            lightPos = BlockPos.of(tag.getLong("LightPos"));
    }

    /** Clarão: queima mortos-vivos, marca monstros com Brilho e cega o agressor. */
    private void flash(LivingEntity attacker)
    {
        flashCooldown = 160 + random.nextInt(60);
        level().broadcastEntityEvent(this, FLASH_EVENT);
        playSound(SoundEvents.AMETHYST_BLOCK_RESONATE, 1.5f, 1.5f);
        playSound(SoundEvents.FIRECHARGE_USE, 0.6f, 1.8f);
        if (level() instanceof ServerLevel server)
        {
            server.sendParticles(SpellFx.shockwave(SpellElement.LIGHT, true, 2.5f), getX(), getY() + 0.1, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(ParticleTypes.FLASH, getX(), getY() + 0.7, getZ(), 1, 0, 0, 0, 0);
            server.sendParticles(SpellFx.spark(SpellElement.LIGHT, false, 1f), getX(), getY() + 0.7, getZ(), 25, 0.3, 0.3, 0.3, 0.25);
        }
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(6), LivingEntity::isAlive))
        {
            if (e == this)
                continue;
            if (e.getMobType() == MobType.UNDEAD)
            {
                e.hurt(damageSources().magic(), 4f);
                e.setSecondsOnFire(5);
            }
            if (e instanceof Monster)
                e.addEffect(new MobEffectInstance(MobEffects.GLOWING, 120, 0), this);
            if (e == attacker)
                e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0), this);
        }
    }

    @Override
    public void handleEntityEvent(byte id)
    {
        if (id == FLASH_EVENT)
            flashStart = tickCount;
        else
            super.handleEntityEvent(id);
    }

    /** Progresso (0..1) do clarão, ou 0. */
    public float flashAnim(float age)
    {
        float t = (age - flashStart) / 16f;
        return t >= 0f && t <= 1f ? t : 0f;
    }

    @Override
    protected SoundEvent getAmbientSound()
    {
        return SoundEvents.CANDLE_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source)
    {
        return SoundEvents.LANTERN_HIT;
    }

    @Override
    protected SoundEvent getDeathSound()
    {
        return SoundEvents.LANTERN_BREAK;
    }

    @Override
    protected void playStepSound(BlockPos pos, BlockState state)
    {
        playSound(SoundEvents.CHAIN_STEP, 0.3f, 1.6f);
    }

    @Override
    public float getVoicePitch()
    {
        return 1.4f;
    }
}
