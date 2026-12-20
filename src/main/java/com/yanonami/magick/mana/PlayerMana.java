package com.yanonami.magick.mana;

import com.yanonami.magick.Config;
import net.minecraft.nbt.CompoundTag;

/**
 * Mana de um jogador. Fica no servidor (anexada ao jogador como capability) e é
 * enviada ao cliente sempre que muda, para o HUD poder desenhar.
 */
public class PlayerMana
{
    public static final int MAX_MANA = 200;

    private int mana = MAX_MANA;
    private int regenTicks = 0;
    /** Bônus da árvore do livro: mana máxima e regeneração por segundo. */
    private int bonusMax = 0;
    private double bonusRegen = 0, regenCarry = 0;
    private boolean dirty = true;

    public int getMana()
    {
        return mana;
    }

    public int getMaxMana()
    {
        return MAX_MANA + bonusMax;
    }

    public void setMana(int value)
    {
        int clamped = Math.max(0, Math.min(value, getMaxMana()));
        if (clamped != mana)
        {
            mana = clamped;
            dirty = true;
        }
    }

    public void addMana(int amount)
    {
        setMana(mana + amount);
    }

    /** Gasta mana se houver o suficiente. Devolve false (e não gasta nada) se faltar. */
    public boolean consume(int amount)
    {
        if (amount < 0 || mana < amount)
            return false;
        setMana(mana - amount);
        return true;
    }

    /** Chamado a cada tick do jogador no servidor: regenera uma vez por segundo. */
    public void tickRegen()
    {
        if (++regenTicks >= 20)
        {
            regenTicks = 0;
            if (mana < getMaxMana())
                {
                regenCarry += bonusRegen;
                int extra = (int) regenCarry;
                regenCarry -= extra;
                addMana(Config.manaRegenPerSecond + extra);
            }
        }
    }

    public void setBonus(int max, double regen)
    {
        if (max != bonusMax)
        {
            bonusMax = max;
            setMana(mana);
            dirty = true;
        }
        bonusRegen = regen;
    }

    public boolean isDirty()
    {
        return dirty;
    }

    public void markDirty()
    {
        dirty = true;
    }

    public void clearDirty()
    {
        dirty = false;
    }

    public void copyFrom(PlayerMana other)
    {
        bonusMax = other.bonusMax;
        bonusRegen = other.bonusRegen;
        setMana(other.mana);
    }

    public CompoundTag save()
    {
        CompoundTag tag = new CompoundTag();
        tag.putInt("bonus", bonusMax);
        tag.putInt("mana", mana);
        return tag;
    }

    public void load(CompoundTag tag)
    {
        bonusMax = tag.getInt("bonus");
        if (tag.contains("mana"))
            setMana(tag.getInt("mana"));
    }
}
