package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.effect.BurnEffect;
import com.yanonami.magick.effect.DecayEffect;
import com.yanonami.magick.effect.RootedEffect;
import com.yanonami.magick.effect.SuspendedEffect;
import com.yanonami.magick.effect.StoneFistsEffect;
import com.yanonami.magick.effect.ElectrocutedEffect;
import com.yanonami.magick.effect.FlameStepsEffect;
import net.minecraft.world.effect.MobEffect;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEffects
{
    public static final DeferredRegister<MobEffect> EFFECTS = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Magick.MODID);

    public static final RegistryObject<MobEffect> DECAY = EFFECTS.register("decay", DecayEffect::new);
    public static final RegistryObject<MobEffect> ROOTED = EFFECTS.register("rooted", RootedEffect::new);
    public static final RegistryObject<MobEffect> SUSPENDED = EFFECTS.register("suspended", SuspendedEffect::new);
    public static final RegistryObject<MobEffect> BURN = EFFECTS.register("burn", BurnEffect::new);
    public static final RegistryObject<MobEffect> STONE_FISTS = EFFECTS.register("stone_fists", StoneFistsEffect::new);
    public static final RegistryObject<MobEffect> FLAME_STEPS = EFFECTS.register("flame_steps", FlameStepsEffect::new);
    public static final RegistryObject<MobEffect> ELECTROCUTED = EFFECTS.register("electrocuted", ElectrocutedEffect::new);
    public static final RegistryObject<MobEffect> CHAINED = EFFECTS.register("chained", com.yanonami.magick.effect.ChainedEffect::new);

    private ModEffects() {}

    public static void register(IEventBus modBus)
    {
        EFFECTS.register(modBus);
    }
}
