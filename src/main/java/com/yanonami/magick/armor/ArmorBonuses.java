package com.yanonami.magick.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.advancement.ModTriggers;
import com.yanonami.magick.skill.Skills;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.FrostWalkerEnchantment;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.Nullable;

/**
 * O que as armaduras mágicas fazem. Cada peça: mais mana máxima e mais dano nas magias do seu elemento.
 * Conjunto completo (as quatro peças do mesmo elemento): um efeito do elemento, ver {@link #onTick},
 * {@link #onHurt} e {@link #onFall}.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class ArmorBonuses
{
    public static final int PIECE_MANA = 10, SET_MANA = 30, PIECE_DAMAGE_PERCENT = 4, SET_DAMAGE_PERCENT = 10;
    private static final EquipmentSlot[] SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

    private ArmorBonuses() {}

    /** Quantas peças mágicas (de qualquer elemento, ou só de "element" se não for nulo) a criatura veste. */
    public static int pieces(LivingEntity entity, @Nullable SpellElement element)
    {
        int n = 0;
        for (EquipmentSlot slot : SLOTS)
            if (entity.getItemBySlot(slot).getItem() instanceof MagickArmorItem armor && (element == null || armor.set().element == element))
                n++;
        return n;
    }

    /** O conjunto completo que a criatura veste, ou nulo. */
    public static @Nullable ArmorSet fullSet(LivingEntity entity)
    {
        ArmorSet found = null;
        for (EquipmentSlot slot : SLOTS)
        {
            if (!(entity.getItemBySlot(slot).getItem() instanceof MagickArmorItem armor))
                return null;
            if (found != null && found != armor.set())
                return null;
            found = armor.set();
        }
        return found;
    }

    public static boolean wearing(LivingEntity entity, SpellElement element)
    {
        ArmorSet set = fullSet(entity);
        return set != null && set.element == element;
    }

    public static int bonusMana(Player player)
    {
        return pieces(player, null) * PIECE_MANA + (fullSet(player) != null ? SET_MANA : 0);
    }

    /** Multiplicador do dano das magias de "element". */
    public static double spellMult(Player player, SpellElement element)
    {
        return 1 + (pieces(player, element) * PIECE_DAMAGE_PERCENT + (wearing(player, element) ? SET_DAMAGE_PERCENT : 0)) / 100.0;
    }

    // ---------- eventos ----------

    @SubscribeEvent
    public static void onEquip(LivingEquipmentChangeEvent event)
    {
        if (event.getEntity() instanceof ServerPlayer player && event.getSlot().isArmor())
        {
            Skills.applyMana(player);
            ArmorSet set = fullSet(player);
            if (set != null)
                ModTriggers.ARMOR_SET.trigger(player, set.element, null, 0);
        }
    }

    @SubscribeEvent
    public static void onTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player))
            return;
        ArmorSet set = fullSet(player);
        if (set == null)
            return;
        ServerLevel level = player.serverLevel();
        switch (set.element)
        {
            case FIRE -> keep(player, MobEffects.FIRE_RESISTANCE, 0);
            case WATER -> {
                keep(player, MobEffects.WATER_BREATHING, 0);
                if (player.isInWater())
                    keep(player, MobEffects.DOLPHINS_GRACE, 0);
            }
            case EARTH -> keep(player, MobEffects.DAMAGE_RESISTANCE, 0);
            case LIGHTNING, AIR -> keep(player, MobEffects.MOVEMENT_SPEED, 0);
            case LIGHT -> keep(player, MobEffects.NIGHT_VISION, 0);
            case ICE -> {
                if (player.onGround())
                    FrostWalkerEnchantment.onEntityMoved(player, level, player.blockPosition(), 1);
                player.setTicksFrozen(0);
            }
            case NATURE -> {
                player.removeEffect(MobEffects.POISON);
                if (player.tickCount % 80 == 0 && player.getHealth() < player.getMaxHealth())
                {
                    player.heal(1f);
                    level.sendParticles(ParticleTypes.HAPPY_VILLAGER, player.getX(), player.getY() + 1, player.getZ(), 4, 0.4, 0.5, 0.4, 0);
                }
            }
            case GRAVITY -> {
                // Agachado no ar: cai devagar.
                if (!player.onGround() && player.isShiftKeyDown() && player.getDeltaMovement().y < 0)
                    keep(player, MobEffects.SLOW_FALLING, 0);
            }
            case DEATH -> {
                if (player.tickCount % 10 == 0 && player.getDeltaMovement().horizontalDistanceSqr() > 0.002)
                    level.sendParticles(SpellFx.mote(SpellElement.DEATH, 0.9f), player.getX(), player.getY() + 0.2, player.getZ(), 2, 0.25, 0.1, 0.25, 0.01);
            }
        }
    }

    /** Mantém um efeito ligado (renovado antes de acabar, sem piscar no HUD). */
    private static void keep(Player player, MobEffect effect, int amplifier)
    {
        MobEffectInstance now = player.getEffect(effect);
        if (now == null || now.getDuration() < 230)
            player.addEffect(new MobEffectInstance(effect, 260, amplifier, true, false, true));
    }

    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onHurt(LivingHurtEvent event)
    {
        LivingEntity victim = event.getEntity();
        if (victim.level().isClientSide)
            return;
        Entity source = event.getSource().getEntity();
        // Quem veste o conjunto e é atingido.
        ArmorSet worn = fullSet(victim);
        if (worn != null && source instanceof LivingEntity attacker && attacker != victim)
        {
            switch (worn.element)
            {
                case FIRE -> attacker.setSecondsOnFire(4);
                case ICE -> {
                    attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                    attacker.setTicksFrozen(Math.max(attacker.getTicksFrozen(), 140));
                }
                case LIGHTNING -> {
                    if (victim.getRandom().nextFloat() < 0.3f)
                    {
                        attacker.hurt(victim.damageSources().indirectMagic(victim, victim), 4f);
                        if (victim.level() instanceof ServerLevel server)
                        {
                            server.sendParticles(ParticleTypes.ELECTRIC_SPARK, attacker.getX(), attacker.getY(0.5), attacker.getZ(), 20, 0.3, 0.5, 0.3, 0.2);
                            server.playSound(null, attacker.blockPosition(), SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.PLAYERS, 0.5f, 1.6f);
                        }
                    }
                }
                case GRAVITY -> attacker.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 25, 1));
                case WATER -> attacker.knockback(0.6, victim.getX() - attacker.getX(), victim.getZ() - attacker.getZ());
                default -> {}
            }
        }
        // Quem veste o conjunto e ataca.
        if (source instanceof LivingEntity attacker && attacker != victim)
        {
            ArmorSet set = fullSet(attacker);
            if (set != null && set.element == SpellElement.DEATH)
                attacker.heal(event.getAmount() * 0.15f);
            else if (set != null && set.element == SpellElement.LIGHT && victim.getMobType() == MobType.UNDEAD)
                event.setAmount(event.getAmount() * 1.25f);
        }
    }

    /** Máscara do Vazio: os monstros só notam quem a usa bem de perto. */
    @SubscribeEvent
    public static void onVisibility(net.minecraftforge.event.entity.living.LivingEvent.LivingVisibilityEvent event)
    {
        if (event.getEntity().getItemBySlot(EquipmentSlot.HEAD).getItem() instanceof RelicItem item && item.relic == Relic.VOID_MASK)
            event.modifyVisibility(0.35);
    }

    @SubscribeEvent
    public static void onFall(LivingFallEvent event)
    {
        LivingEntity e = event.getEntity();
        if (wearing(e, SpellElement.AIR) || wearing(e, SpellElement.GRAVITY))
            event.setDamageMultiplier(0f);
    }

    /** Pulo duplo do conjunto do ar (o cliente já subiu; aqui só se perdoa a queda e se mostra o vento). */
    public static void airJump(ServerPlayer player)
    {
        if (!wearing(player, SpellElement.AIR))
            return;
        player.fallDistance = 0;
        ServerLevel level = player.serverLevel();
        level.sendParticles(ParticleTypes.CLOUD, player.getX(), player.getY(), player.getZ(), 12, 0.3, 0.05, 0.3, 0.05);
        level.playSound(null, BlockPos.containing(player.position()), SoundEvents.PHANTOM_FLAP, SoundSource.PLAYERS, 0.6f, 1.4f);
    }

    static boolean isMagick(ItemStack stack)
    {
        return stack.getItem() instanceof MagickArmorItem;
    }
}
