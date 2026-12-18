package com.yanonami.magick.mana;

import com.yanonami.magick.Magick;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.common.capabilities.CapabilityToken;
import net.minecraftforge.common.capabilities.ICapabilitySerializable;
import net.minecraftforge.common.capabilities.RegisterCapabilitiesEvent;
import net.minecraftforge.common.util.LazyOptional;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class ManaCapability
{
    public static final Capability<PlayerMana> MANA = CapabilityManager.get(new CapabilityToken<>() {});
    public static final ResourceLocation ID = ResourceLocation.fromNamespaceAndPath(Magick.MODID, "mana");

    private ManaCapability() {}

    /** Atalho para ler a mana de um jogador (vazio se o jogador ainda não tiver a capability). */
    public static Optional<PlayerMana> get(Player player)
    {
        return player.getCapability(MANA).resolve();
    }

    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event)
    {
        event.register(PlayerMana.class);
    }

    /** Anexa a mana ao jogador e a salva junto com os dados dele no mundo. */
    public static class Provider implements ICapabilitySerializable<CompoundTag>
    {
        private final PlayerMana mana = new PlayerMana();
        private final LazyOptional<PlayerMana> optional = LazyOptional.of(() -> mana);

        @Override
        public @NotNull <T> LazyOptional<T> getCapability(@NotNull Capability<T> cap, @Nullable Direction side)
        {
            return MANA.orEmpty(cap, optional);
        }

        @Override
        public CompoundTag serializeNBT()
        {
            return mana.save();
        }

        @Override
        public void deserializeNBT(CompoundTag tag)
        {
            mana.load(tag);
        }

        public void invalidate()
        {
            optional.invalidate();
        }
    }
}
