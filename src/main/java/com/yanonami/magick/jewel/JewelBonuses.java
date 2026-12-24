package com.yanonami.magick.jewel;

import com.yanonami.magick.Magick;
import com.yanonami.magick.skill.Skills;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * O que as joias dão. Cada tipo tem a sua base (anel: mana e dano no próprio elemento; colar: vida e regeneração de
 * mana; bracelete: recarga menor e armadura) e cada elemento soma um toque próprio em todas as suas joias (PERK).
 * Os bônus de atributo são modificadores com UUID fixo, refeitos sempre que as joias mudam, no login e ao renascer.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID)
public final class JewelBonuses
{
    public static final int RING_MANA = 15, RING_DAMAGE = 6, NECKLACE_HEALTH = 4, BRACELET_ARMOR = 1, BRACELET_COOLDOWN = 5;
    public static final double NECKLACE_REGEN = 0.5;

    /** Os toques de cada elemento. */
    enum Perk { DAMAGE, REGEN, ARMOR, ATTACK_SPEED, TOUGHNESS, KNOCKBACK, LIFESTEAL, HEALTH, MANA, SPEED }

    static Perk perk(SpellElement e)
    {
        return switch (e)
        {
            case FIRE -> Perk.DAMAGE;
            case WATER -> Perk.REGEN;
            case EARTH -> Perk.ARMOR;
            case LIGHTNING -> Perk.ATTACK_SPEED;
            case ICE -> Perk.TOUGHNESS;
            case GRAVITY -> Perk.KNOCKBACK;
            case DEATH -> Perk.LIFESTEAL;
            case NATURE -> Perk.HEALTH;
            case LIGHT -> Perk.MANA;
            case AIR -> Perk.SPEED;
        };
    }

    /** Quanto cada toque vale por joia (porcentagens em pontos). */
    static double perkValue(Perk p)
    {
        return switch (p)
        {
            case DAMAGE -> 3;        // % em todas as magias
            case REGEN -> 0.3;       // mana por segundo
            case ARMOR, TOUGHNESS -> 1;
            case ATTACK_SPEED -> 5;  // %
            case KNOCKBACK -> 0.05;
            case LIFESTEAL -> 3;     // % do dano das magias
            case HEALTH -> 2;
            case MANA -> 10;
            case SPEED -> 3;         // %
        };
    }

    private JewelBonuses() {}

    // ---------- somas ----------

    private static double perks(Player p, Perk perk)
    {
        double sum = 0;
        for (JewelItem j : JewelData.worn(p))
            if (perk(j.element) == perk)
                sum += perkValue(perk);
        return sum;
    }

    private static int count(Player p, JewelKind kind)
    {
        int n = 0;
        for (JewelItem j : JewelData.worn(p))
            if (j.kind == kind)
                n++;
        return n;
    }

    public static int bonusMana(Player p)
    {
        return count(p, JewelKind.RING) * RING_MANA + (int) perks(p, Perk.MANA);
    }

    public static double bonusRegen(Player p)
    {
        return count(p, JewelKind.NECKLACE) * NECKLACE_REGEN + perks(p, Perk.REGEN);
    }

    /** Bônus somado ao multiplicador do dano das magias de "element" (0.06 = +6%). */
    public static double spellBonus(Player p, SpellElement element)
    {
        double pct = perks(p, Perk.DAMAGE);
        for (JewelItem j : JewelData.worn(p))
            if (j.kind == JewelKind.RING && j.element == element)
                pct += RING_DAMAGE;
        return pct / 100.0;
    }

    /** Fração da recarga cortada (0.05 = -5%). */
    public static double cooldownCut(Player p)
    {
        return count(p, JewelKind.BRACELET) * BRACELET_COOLDOWN / 100.0;
    }

    /** Roubo de vida das magias (joias da Morte): cura uma parte do dano causado. */
    public static void onSpellHit(ServerPlayer p, float damage)
    {
        double pct = perks(p, Perk.LIFESTEAL);
        if (pct > 0 && p.getHealth() < p.getMaxHealth())
            p.heal((float) (damage * pct / 100.0));
    }

    // ---------- atributos ----------

    private static final UUID HEALTH = UUID.fromString("6a1f8e2c-4b1d-4c7e-9a3f-1e2d3c4b5a01"),
            ARMOR = UUID.fromString("6a1f8e2c-4b1d-4c7e-9a3f-1e2d3c4b5a02"),
            TOUGHNESS = UUID.fromString("6a1f8e2c-4b1d-4c7e-9a3f-1e2d3c4b5a03"),
            KNOCKBACK = UUID.fromString("6a1f8e2c-4b1d-4c7e-9a3f-1e2d3c4b5a04"),
            SPEED = UUID.fromString("6a1f8e2c-4b1d-4c7e-9a3f-1e2d3c4b5a05"),
            ATTACK_SPEED = UUID.fromString("6a1f8e2c-4b1d-4c7e-9a3f-1e2d3c4b5a06");

    private static void modifier(Player p, Attribute attribute, UUID id, double amount, AttributeModifier.Operation op)
    {
        AttributeInstance inst = p.getAttribute(attribute);
        if (inst == null)
            return;
        inst.removeModifier(id);
        if (amount != 0)
            inst.addPermanentModifier(new AttributeModifier(id, "magick jewels", amount, op));
    }

    /** Refaz todos os bônus das joias (atributos e mana). */
    public static void refresh(ServerPlayer p)
    {
        modifier(p, Attributes.MAX_HEALTH, HEALTH, count(p, JewelKind.NECKLACE) * NECKLACE_HEALTH + perks(p, Perk.HEALTH), AttributeModifier.Operation.ADDITION);
        modifier(p, Attributes.ARMOR, ARMOR, count(p, JewelKind.BRACELET) * BRACELET_ARMOR + perks(p, Perk.ARMOR), AttributeModifier.Operation.ADDITION);
        modifier(p, Attributes.ARMOR_TOUGHNESS, TOUGHNESS, perks(p, Perk.TOUGHNESS), AttributeModifier.Operation.ADDITION);
        modifier(p, Attributes.KNOCKBACK_RESISTANCE, KNOCKBACK, perks(p, Perk.KNOCKBACK), AttributeModifier.Operation.ADDITION);
        modifier(p, Attributes.MOVEMENT_SPEED, SPEED, perks(p, Perk.SPEED) / 100.0, AttributeModifier.Operation.MULTIPLY_BASE);
        modifier(p, Attributes.ATTACK_SPEED, ATTACK_SPEED, perks(p, Perk.ATTACK_SPEED) / 100.0, AttributeModifier.Operation.MULTIPLY_BASE);
        if (p.getHealth() > p.getMaxHealth())
            p.setHealth(p.getMaxHealth());
        Skills.applyMana(p);
    }

    /** As linhas de bônus de uma joia, para a dica do item. */
    public static List<Component> describe(JewelItem j)
    {
        List<Component> out = new ArrayList<>();
        switch (j.kind)
        {
            case RING -> {
                out.add(Component.translatable("jewel.magick.stat.mana", RING_MANA));
                out.add(Component.translatable("jewel.magick.stat.element_damage", RING_DAMAGE, j.element.displayName()));
            }
            case NECKLACE -> {
                out.add(Component.translatable("jewel.magick.stat.health", NECKLACE_HEALTH));
                out.add(Component.translatable("jewel.magick.stat.regen", String.valueOf(NECKLACE_REGEN)));
            }
            case BRACELET -> {
                out.add(Component.translatable("jewel.magick.stat.cooldown", BRACELET_COOLDOWN));
                out.add(Component.translatable("jewel.magick.stat.armor", BRACELET_ARMOR));
            }
        }
        Perk perk = perk(j.element);
        double v = perkValue(perk);
        out.add(Component.translatable("jewel.magick.perk." + perk.name().toLowerCase(),
                v == Math.rint(v) ? String.valueOf((int) v) : String.valueOf(v)));
        return out;
    }

    // ---------- eventos ----------

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event)
    {
        if (event.getEntity() instanceof ServerPlayer p)
            refresh(p);
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event)
    {
        if (event.getEntity() instanceof ServerPlayer p)
            refresh(p);
    }

    /** Morrendo sem "keepInventory", as joias caem no chão como o resto do inventário. */
    @SubscribeEvent
    public static void onDeath(LivingDeathEvent event)
    {
        if (!(event.getEntity() instanceof ServerPlayer p) || p.level().getGameRules().getBoolean(GameRules.RULE_KEEPINVENTORY))
            return;
        for (int i = 0; i < JewelData.SLOTS; i++)
        {
            ItemStack stack = JewelData.get(p, i);
            if (!stack.isEmpty())
            {
                p.drop(stack, true, false);
                JewelData.set(p, i, ItemStack.EMPTY);
            }
        }
    }
}
