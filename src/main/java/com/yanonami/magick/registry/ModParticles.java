package com.yanonami.magick.registry;

import com.yanonami.magick.Magick;
import com.yanonami.magick.particle.MagicParticleType;
import net.minecraft.core.particles.ParticleType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModParticles
{
    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, Magick.MODID);

    /** Ponto de luz que encolhe e pisca. */
    public static final RegistryObject<MagicParticleType> SPARK = PARTICLES.register("spark", MagicParticleType::new);
    /** Folha caindo e balançando (Natureza). */
    public static final RegistryObject<MagicParticleType> LEAF = PARTICLES.register("leaf", MagicParticleType::new);
    /** Floco de cinza subindo (Morte). */
    public static final RegistryObject<MagicParticleType> ASH = PARTICLES.register("ash", MagicParticleType::new);
    /** Lasca de pedra flutuando e girando (Gravidade). */
    public static final RegistryObject<MagicParticleType> DEBRIS = PARTICLES.register("debris", MagicParticleType::new);
    /** Brasa que sobe piscando (Fogo). */
    public static final RegistryObject<MagicParticleType> EMBER = PARTICLES.register("ember", MagicParticleType::new);
    /** Floco de neve caindo devagar e girando (Gelo). */
    public static final RegistryObject<MagicParticleType> FROST = PARTICLES.register("frost", MagicParticleType::new);
    public static final RegistryObject<MagicParticleType> DROPLET = PARTICLES.register("droplet", MagicParticleType::new);
    public static final RegistryObject<MagicParticleType> BUBBLE = PARTICLES.register("bubble", MagicParticleType::new);
    /** Anel que cresce rápido e some (impactos e lançamentos). */
    public static final RegistryObject<MagicParticleType> SHOCKWAVE = PARTICLES.register("shockwave", MagicParticleType::new);

    private ModParticles() {}

    public static void register(IEventBus modBus)
    {
        PARTICLES.register(modBus);
    }
}
