package com.yanonami.magick.network;

import com.yanonami.magick.Magick;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork
{
    private static final String PROTOCOL = "9";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(Magick.MODID, "main"),
            () -> PROTOCOL,
            PROTOCOL::equals,
            PROTOCOL::equals);

    private ModNetwork() {}

    public static void register()
    {
        int id = 0;
        CHANNEL.messageBuilder(ManaSyncPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(ManaSyncPacket::encode)
                .decoder(ManaSyncPacket::new)
                .consumerMainThread(ManaSyncPacket::handle)
                .add();
        CHANNEL.messageBuilder(SelectPagePacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(SelectPagePacket::encode)
                .decoder(SelectPagePacket::new)
                .consumerMainThread(SelectPagePacket::handle)
                .add();
        CHANNEL.messageBuilder(GravityBeamPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(GravityBeamPacket::encode)
                .decoder(GravityBeamPacket::new)
                .consumerMainThread(GravityBeamPacket::handle)
                .add();
        CHANNEL.messageBuilder(GravityControlPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(GravityControlPacket::encode)
                .decoder(GravityControlPacket::new)
                .consumerMainThread(GravityControlPacket::handle)
                .add();
        CHANNEL.messageBuilder(IceLaunchPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(IceLaunchPacket::encode)
                .decoder(IceLaunchPacket::new)
                .consumerMainThread(IceLaunchPacket::handle)
                .add();
        CHANNEL.messageBuilder(SpellVisualPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(SpellVisualPacket::encode)
                .decoder(SpellVisualPacket::new)
                .consumerMainThread(SpellVisualPacket::handle)
                .add();
        CHANNEL.messageBuilder(PatronSyncPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(PatronSyncPacket::encode)
                .decoder(PatronSyncPacket::new)
                .consumerMainThread(PatronSyncPacket::handle)
                .add();
        CHANNEL.messageBuilder(TogglePatronPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(TogglePatronPacket::encode)
                .decoder(TogglePatronPacket::new)
                .consumerMainThread(TogglePatronPacket::handle)
                .add();
        CHANNEL.messageBuilder(PatronColorsPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(PatronColorsPacket::encode)
                .decoder(PatronColorsPacket::new)
                .consumerMainThread(PatronColorsPacket::handle)
                .add();
        CHANNEL.messageBuilder(ConquestResultPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(ConquestResultPacket::encode)
                .decoder(ConquestResultPacket::new)
                .consumerMainThread(ConquestResultPacket::handle)
                .add();
        CHANNEL.messageBuilder(SkillSyncPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(SkillSyncPacket::encode)
                .decoder(SkillSyncPacket::new)
                .consumerMainThread(SkillSyncPacket::handle)
                .add();
        CHANNEL.messageBuilder(UnlockSkillPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(UnlockSkillPacket::encode)
                .decoder(UnlockSkillPacket::new)
                .consumerMainThread(UnlockSkillPacket::handle)
                .add();
        CHANNEL.messageBuilder(AirJumpPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(AirJumpPacket::encode)
                .decoder(AirJumpPacket::new)
                .consumerMainThread(AirJumpPacket::handle)
                .add();
        CHANNEL.messageBuilder(ArcanaSyncPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(ArcanaSyncPacket::encode).decoder(ArcanaSyncPacket::new).consumerMainThread(ArcanaSyncPacket::handle).add();
        CHANNEL.messageBuilder(MirrorFxPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(MirrorFxPacket::encode).decoder(MirrorFxPacket::new).consumerMainThread(MirrorFxPacket::handle).add();
        CHANNEL.messageBuilder(OpenPactPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(OpenPactPacket::encode).decoder(OpenPactPacket::new).consumerMainThread(OpenPactPacket::handle).add();
        CHANNEL.messageBuilder(PactPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(PactPacket::encode).decoder(PactPacket::new).consumerMainThread(PactPacket::handle).add();
        CHANNEL.messageBuilder(GrimoireOpenPacket.class, id++, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(GrimoireOpenPacket::encode).decoder(GrimoireOpenPacket::new).consumerMainThread(GrimoireOpenPacket::handle).add();
        CHANNEL.messageBuilder(GrimoireSummonPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(GrimoireSummonPacket::encode).decoder(GrimoireSummonPacket::new).consumerMainThread(GrimoireSummonPacket::handle).add();
        CHANNEL.messageBuilder(OpenJewelsPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(OpenJewelsPacket::encode).decoder(OpenJewelsPacket::new).consumerMainThread(OpenJewelsPacket::handle).add();
        CHANNEL.messageBuilder(CastDomainPacket.class, id++, NetworkDirection.PLAY_TO_SERVER)
                .encoder(CastDomainPacket::encode).decoder(CastDomainPacket::new).consumerMainThread(CastDomainPacket::handle).add();
    }
}
