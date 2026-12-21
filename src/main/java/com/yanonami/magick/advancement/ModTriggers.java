package com.yanonami.magick.advancement;

import net.minecraft.advancements.CriteriaTriggers;

/** Gatilhos de conquista do mod (registrados no setup comum, ver {@link #init()}). */
public final class ModTriggers
{
    public static final MagickTrigger CAST_SPELL = CriteriaTriggers.register(new MagickTrigger("cast_spell"));
    public static final MagickTrigger SKILL_UNLOCK = CriteriaTriggers.register(new MagickTrigger("skill_unlock"));
    public static final MagickTrigger PATRON_FALLEN = CriteriaTriggers.register(new MagickTrigger("patron_fallen"));
    public static final MagickTrigger PATRON_BOND = CriteriaTriggers.register(new MagickTrigger("patron_bond"));
    public static final MagickTrigger PATRON_REVIVE = CriteriaTriggers.register(new MagickTrigger("patron_revive"));
    public static final MagickTrigger PATRON_SACRIFICE = CriteriaTriggers.register(new MagickTrigger("patron_sacrifice"));
    public static final MagickTrigger ARMOR_SET = CriteriaTriggers.register(new MagickTrigger("armor_set"));
    public static final MagickTrigger PACT = CriteriaTriggers.register(new MagickTrigger("pact"));

    private ModTriggers() {}

    /** Carrega a classe (e com ela registra os gatilhos). */
    public static void init() {}
}
