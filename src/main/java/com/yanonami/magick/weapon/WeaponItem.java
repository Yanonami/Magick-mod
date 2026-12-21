package com.yanonami.magick.weapon;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import com.yanonami.magick.mana.ManaCapability;
import com.yanonami.magick.skill.Skills;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraftforge.client.extensions.common.IClientItemExtensions;
import net.minecraftforge.common.ForgeMod;
import net.minecraftforge.common.ToolAction;
import net.minecraftforge.common.ToolActions;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.UUID;
import java.util.function.Consumer;

/**
 * Arma arcana: golpe comum com um toque do elemento e um poder (botão direito, gasta mana). Três seguram o botão
 * ({@link #holds}): a Rosa da Umbra abre como guarda-chuva (defende como escudo) e solta o poder ao fechar; o Arco
 * Azul puxa a corda e atira ao soltar; o Chicote de Ossos segura um inimigo até soltar.
 */
public class WeaponItem extends SwordItem
{
    private static final UUID REACH = UUID.fromString("6b1f2f0e-2f0b-4b0e-9d5a-6f1f3f6a7c10");
    private static final String OPEN = "magick_open", SHUT = "magick_shut";
    private static final int HOLD = 72000;
    /** Ticks que a arma leva para abrir ou fechar. */
    private static final float SWING_OPEN = 6f;
    /** Ticks até a corda do arco estar toda puxada, e a mana de uma flecha solta antes disso. */
    public static final int FULL_DRAW = 20, ARROW_MANA = 6;

    private final ArcaneWeapon weapon;

    public WeaponItem(ArcaneWeapon weapon)
    {
        super(weapon, weapon.damage - 1, weapon.speed - 4f, weapon.element == SpellElement.FIRE ? new Properties().fireResistant() : new Properties());
        this.weapon = weapon;
    }

    public ArcaneWeapon weapon()
    {
        return weapon;
    }

    private boolean isUmbrella()
    {
        return weapon == ArcaneWeapon.UMBRA_ROSE;
    }

    private boolean holds()
    {
        return isUmbrella() || weapon == ArcaneWeapon.AZURE_BOW || weapon == ArcaneWeapon.SPINE_LASH;
    }

    @Override
    @SuppressWarnings("deprecation")
    public Multimap<Attribute, AttributeModifier> getDefaultAttributeModifiers(EquipmentSlot slot)
    {
        Multimap<Attribute, AttributeModifier> base = super.getDefaultAttributeModifiers(slot);
        if (slot != EquipmentSlot.MAINHAND || weapon.reach <= 0)
            return base;
        return ImmutableMultimap.<Attribute, AttributeModifier>builder().putAll(base)
                .put(ForgeMod.ENTITY_REACH.get(), new AttributeModifier(REACH, "Weapon modifier", weapon.reach, AttributeModifier.Operation.ADDITION))
                .build();
    }

    // ---------- abrir e fechar (animação do modelo, igual para todos que veem a arma) ----------

    private static void open(ItemStack stack, long from, long until)
    {
        CompoundTag tag = stack.getOrCreateTag();
        tag.putLong(OPEN, from);
        tag.putLong(SHUT, until);
    }

    /** Quanto a arma está aberta/ativa neste instante (0 a 1). */
    public static float openness(ItemStack stack, long time, float partial)
    {
        CompoundTag tag = stack.getTag();
        if (tag == null || !tag.contains(SHUT))
            return 0f;
        float in = (time - tag.getLong(OPEN) + partial) / (stack.getItem() instanceof WeaponItem item && item.weapon == ArcaneWeapon.AZURE_BOW ? FULL_DRAW : SWING_OPEN), out = 1f - (time - tag.getLong(SHUT) + partial) / SWING_OPEN;
        return Math.max(0f, Math.min(1f, Math.min(in, out)));
    }

    /** Abrir muda o NBT da arma; isso não deve fazer o braço "guardar e pegar" a arma de novo. */
    @Override
    public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged)
    {
        return slotChanged || oldStack.getItem() != newStack.getItem();
    }

    // ---------- poder ----------

    /** Agachado, a arma deixa a vez para a outra mão (o Livro de Magias, por exemplo). */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand)
    {
        ItemStack stack = player.getItemInHand(hand);
        if (player.isShiftKeyDown())
            return InteractionResultHolder.pass(stack);
        if (holds())
        {
            // O chicote precisa de um inimigo na mira, e gasta a mana ao agarrar.
            if (weapon == ArcaneWeapon.SPINE_LASH && (WeaponStrikeEntity.grabbable(player) == null
                    || player instanceof ServerPlayer caster && !unleash(caster, stack, hand)))
                return InteractionResultHolder.fail(stack);
            open(stack, level.getGameTime(), level.getGameTime() + HOLD);
            player.startUsingItem(hand);
            if (weapon != ArcaneWeapon.SPINE_LASH)
                player.playSound(isUmbrella() ? SoundEvents.AZALEA_LEAVES_PLACE : SoundEvents.CROSSBOW_LOADING_MIDDLE, 1f, 0.7f);
            return InteractionResultHolder.consume(stack);
        }
        if (player instanceof ServerPlayer caster && !unleash(caster, stack, hand))
            return InteractionResultHolder.fail(stack);
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide);
    }

    /** Gasta a mana e solta o poder; false se faltou mana. */
    private boolean unleash(ServerPlayer caster, ItemStack stack, InteractionHand hand)
    {
        if (!ManaCapability.get(caster).map(mana -> mana.consume(weapon.mana)).orElse(false))
        {
            caster.displayClientMessage(Component.translatable("message.magick.not_enough_mana", weapon.mana).withStyle(ChatFormatting.BLUE), true);
            return false;
        }
        long now = caster.level().getGameTime();
        if (!holds())
            open(stack, now, now + 24);
        if (weapon != ArcaneWeapon.SPINE_LASH && weapon != ArcaneWeapon.AZURE_BOW) // taparia o agarrado; no arco, só a flecha
            SpellFx.castBurst(caster.level(), weapon.element, SpellFx.handPosition(caster), caster.getLookAngle());
        WeaponStrikeEntity.unleash(caster, weapon);
        caster.getCooldowns().addCooldown(this, weapon.cooldown);
        Skills.addAffinity(caster, weapon.mana * 0.04f); // como lançar uma magia do mesmo custo
        stack.hurtAndBreak(1, caster, p -> p.broadcastBreakEvent(hand));
        return true;
    }

    @Override
    public int getUseDuration(ItemStack stack)
    {
        return holds() ? HOLD : 0;
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack)
    {
        return isUmbrella() ? UseAnim.BLOCK : weapon == ArcaneWeapon.AZURE_BOW ? UseAnim.BOW : UseAnim.NONE;
    }

    @Override
    public boolean canPerformAction(ItemStack stack, ToolAction action)
    {
        return isUmbrella() && action == ToolActions.SHIELD_BLOCK || super.canPerformAction(stack, action);
    }

    @Override
    public void releaseUsing(ItemStack stack, Level level, LivingEntity entity, int left)
    {
        // Só com a rosa bem aberta (meio segundo): um toque rápido no botão não gasta mana.
        if (isUmbrella() && HOLD - left >= 10 && entity instanceof ServerPlayer caster)
            unleash(caster, stack, caster.getUsedItemHand());
        if (weapon != ArcaneWeapon.AZURE_BOW || !(entity instanceof ServerPlayer archer) || HOLD - left < 4)
            return;
        // Corda toda puxada: a flecha que salta. Antes disso, ou sem mana para ela, uma flecha comum.
        int mana = ManaCapability.get(archer).map(m -> m.getMana()).orElse(0);
        if (HOLD - left >= FULL_DRAW && mana >= weapon.mana)
            unleash(archer, stack, archer.getUsedItemHand());
        else if (ManaCapability.get(archer).map(m -> m.consume(ARROW_MANA)).orElse(false))
        {
            WeaponStrikeEntity.shoot(archer, Math.min(1f, (HOLD - left) / (float) FULL_DRAW), false);
            stack.hurtAndBreak(1, archer, p -> p.broadcastBreakEvent(archer.getUsedItemHand()));
        }
        else
            archer.displayClientMessage(Component.translatable("message.magick.not_enough_mana", ARROW_MANA).withStyle(ChatFormatting.BLUE), true);
    }

    /** Chamado sempre que o uso acaba (soltou, trocou de item, escudo quebrado por machado). */
    @Override
    public void onStopUsing(ItemStack stack, LivingEntity entity, int count)
    {
        long now = entity.level().getGameTime();
        open(stack, now - (long) SWING_OPEN, now);
    }

    // ---------- golpe comum ----------

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker)
    {
        if (!attacker.level().isClientSide)
            switch (weapon.element)
            {
                case FIRE -> target.setSecondsOnFire(4);
                case WATER -> target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 80, 1), attacker);
                case EARTH -> target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 60), attacker);
                case LIGHTNING -> attacker.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 1));
                case ICE -> target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1), attacker);
                case GRAVITY -> target.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 12, 1), attacker);
                case DEATH -> attacker.heal(1f);
                case NATURE -> target.addEffect(new MobEffectInstance(MobEffects.POISON, 60), attacker);
                case LIGHT -> {
                    target.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100), attacker);
                    if (target.getMobType() == MobType.UNDEAD)
                        target.setSecondsOnFire(3);
                }
                case AIR -> target.push(0, 0.25, 0);
            }
        return super.hurtEnemy(stack, target, attacker);
    }

    // ---------- cliente ----------

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer)
    {
        consumer.accept(new IClientItemExtensions()
        {
            @Override
            public net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer getCustomRenderer()
            {
                return com.yanonami.magick.client.weapon.WeaponItemRenderer.get();
            }

            /** Arco sendo puxado: vem para perto do centro da tela (a pose padrão foi feita para o arco comum, chato). */
            @Override
            public boolean applyForgeHandTransform(com.mojang.blaze3d.vertex.PoseStack pose, net.minecraft.client.player.LocalPlayer player,
                    net.minecraft.world.entity.HumanoidArm arm, ItemStack stack, float partial, float equip, float swing)
            {
                if (weapon != ArcaneWeapon.AZURE_BOW || !player.isUsingItem() || player.getUseItem() != stack)
                    return false;
                float draw = openness(stack, player.level().getGameTime(), partial);
                int side = arm == net.minecraft.world.entity.HumanoidArm.RIGHT ? 1 : -1;
                pose.translate(side * (0.56f - 0.26f * draw), -0.52f + 0.16f * draw, -0.72f - 0.1f * draw);
                return true;
            }
        });
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag)
    {
        String key = "weapon.magick." + weapon.id;
        tooltip.add(Component.translatable(key + ".hit").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable(holds() ? "weapon.magick.power_hold" : "weapon.magick.power",
                Component.translatable(key + ".power"), weapon.mana).withStyle(weapon.element.textColor()));
        tooltip.add(Component.literal(" ").append(Component.translatable(key + ".text")).withStyle(ChatFormatting.GRAY));
    }
}
