package com.yanonami.magick.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.CrimsonLashEntity;
import com.yanonami.magick.entity.ForbiddenEffectEntity;
import net.minecraft.ChatFormatting;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

/** Uma {@link Relic}. A Máscara do Vazio esconde quem a usa (ver ArmorBonuses.onVisibility); o Vestígio Carmesim ataca sozinho; as Asas de Cristal planam. */
public class RelicItem extends ArmorItem
{
    private static final int LASH_EVERY = 30;
    private static final double LASH_REACH = 4.5, MASK_REACH = 8;

    public final Relic relic;

    public RelicItem(Relic relic)
    {
        super(relic, relic.type, new Properties());
        this.relic = relic;
    }

    /** A cada segundo e meio, um tentáculo do Vestígio açoita o inimigo mais perto e devolve um pouco de vida. */
    @Override
    public void onArmorTick(ItemStack stack, Level level, Player player)
    {
        switch (relic)
        {
            case EMBER_WINGS -> { emberWings(level, player); return; }
            case STORM_WINGS -> { stormWings(level, player); return; }
            case SHADOW_CAPE -> { shadowCape(level, player); return; }
            case GALE_CAPE -> { galeCape(level, player); return; }
            default -> {}
        }
        if (relic == Relic.VELMORATH_MASK)
        {
            mask(level, player);
            return;
        }
        if (relic != Relic.CRIMSON_VESTIGE || !(level instanceof ServerLevel server) || player.tickCount % LASH_EVERY != 0 || player.isSpectator())
            return;
        level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(LASH_REACH),
                        e -> e != player && e.isAlive() && ForbiddenEffectEntity.hostile(e, player) && player.hasLineOfSight(e))
                .stream().min(Comparator.comparingDouble(player::distanceToSqr)).ifPresent(e -> {
                    e.hurt(player.damageSources().indirectMagic(player, player), 4f);
                    player.heal(1f);
                    Vec3 from = player.position().add(0, 1.2, 0), to = e.getBoundingBox().getCenter();
                    for (int i = 1; i <= 12; i++)
                    {
                        Vec3 p = from.lerp(to, i / 12.0).add(0, Math.sin(i / 12.0 * Math.PI) * 0.6, 0);
                        server.sendParticles(CrimsonLashEntity.BLOOD, p.x, p.y, p.z, 2, 0.04, 0.04, 0.04, 0);
                    }
                    level.playSound(null, player.blockPosition(), SoundEvents.PLAYER_ATTACK_SWEEP, SoundSource.PLAYERS, 0.6f, 0.6f);
                });
    }

    /** Asas de Brasa: planando, a cada meio segundo uma chuva de brasas queima os inimigos logo abaixo. */
    private static void emberWings(Level level, Player player)
    {
        if (!(level instanceof ServerLevel server) || !player.isFallFlying() || player.tickCount % 10 != 0)
            return;
        net.minecraft.world.phys.AABB below = player.getBoundingBox().inflate(3, 0, 3).expandTowards(0, -7, 0);
        server.sendParticles(net.minecraft.core.particles.ParticleTypes.FLAME, player.getX(), player.getY(), player.getZ(), 12, 1, 0.3, 1, 0.02);
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, below, e -> e != player && e.isAlive() && ForbiddenEffectEntity.hostile(e, player)))
        {
            e.hurt(player.damageSources().indirectMagic(player, player), 3f);
            e.setSecondsOnFire(4);
        }
    }

    /** Asas da Tempestade: planando, agachar dá um impulso de raio para a frente (uma vez a cada 3 segundos). */
    private static void stormWings(Level level, Player player)
    {
        if (!player.isFallFlying() || !player.isShiftKeyDown())
            return;
        // Os dois lados contam o tempo igual (o movimento do jogador é do cliente, o efeito é do servidor).
        long now = level.getGameTime();
        net.minecraft.nbt.CompoundTag tag = player.getPersistentData();
        if (now < tag.getLong("magick_storm_boost"))
            return;
        tag.putLong("magick_storm_boost", now + 60);
        player.setDeltaMovement(player.getDeltaMovement().add(player.getLookAngle().scale(1.6)));
        if (level instanceof ServerLevel server)
        {
            server.sendParticles(net.minecraft.core.particles.ParticleTypes.ELECTRIC_SPARK, player.getX(), player.getY() + 1, player.getZ(), 30, 0.6, 0.6, 0.6, 0.3);
            level.playSound(null, player.blockPosition(), SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.PLAYERS, 0.5f, 1.8f);
        }
    }

    /** Capa das Sombras: agachado, você some nas sombras. */
    private static void shadowCape(Level level, Player player)
    {
        if (level.isClientSide || !player.isShiftKeyDown())
            return;
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.INVISIBILITY, 30, 0, false, false, true));
        if (player.tickCount % 5 == 0)
            ((ServerLevel) level).sendParticles(net.minecraft.core.particles.ParticleTypes.SMOKE, player.getX(), player.getY() + 0.5, player.getZ(), 3, 0.3, 0.4, 0.3, 0.01);
    }

    /** Capa do Vendaval: caindo, a capa abre e você desce devagar, sem dano de queda. */
    private static void galeCape(Level level, Player player)
    {
        if (level.isClientSide || player.onGround() || player.isFallFlying() || player.fallDistance < 2.5f)
            return;
        player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.SLOW_FALLING, 10, 0, false, false, true));
        player.fallDistance = 0;
    }

    /** As duas faces: a cada dois segundos, os inimigos perto ficam marcados (brilho) e fracos diante de quem a usa. */
    private static void mask(Level level, Player player)
    {
        if (!(level instanceof ServerLevel server) || player.tickCount % 40 != 0 || player.isSpectator())
            return;
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, player.getBoundingBox().inflate(MASK_REACH),
                e -> e != player && e.isAlive() && ForbiddenEffectEntity.hostile(e, player)))
        {
            e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.GLOWING, 60, 0, false, false), player);
            e.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.WEAKNESS, 60, 0, false, true), player);
            server.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD, e.getX(), e.getY() + e.getBbHeight() + 0.3, e.getZ(), 2, 0.2, 0.1, 0.2, 0.01);
        }
    }

    @Override
    public boolean canElytraFly(ItemStack stack, LivingEntity entity)
    {
        return (relic == Relic.CRYSTAL_WINGS || relic == Relic.EMBER_WINGS || relic == Relic.STORM_WINGS) && stack.getDamageValue() < stack.getMaxDamage() - 1;
    }

    /** Planar gasta as asas como o élitro (um ponto por segundo), e elas param antes de quebrar. */
    @Override
    public boolean elytraFlightTick(ItemStack stack, LivingEntity entity, int flightTicks)
    {
        if (!entity.level().isClientSide && (flightTicks + 1) % 20 == 0)
            stack.hurtAndBreak(1, entity, e -> e.broadcastBreakEvent(EquipmentSlot.CHEST));
        return true;
    }

    @Override
    public boolean isEnderMask(ItemStack stack, Player player, EnderMan enderman)
    {
        return relic == Relic.VOID_MASK;
    }

    @Override
    public @Nullable String getArmorTexture(ItemStack stack, Entity entity, EquipmentSlot slot, String type)
    {
        return Magick.MODID + ":textures/entity/armor_" + relic.id + ".png";
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer)
    {
        consumer.accept(new IClientItemExtensions()
        {
            @Override
            public @NotNull HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot,
                    HumanoidModel<?> original)
            {
                HumanoidModel<?> model = com.yanonami.magick.client.armor.ArmorModels.model(relic, entity);
                return model == null ? original : model;
            }
        });
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        tooltip.add(Component.translatable("relic.magick." + relic.id).withStyle(ChatFormatting.GRAY));
    }
}
