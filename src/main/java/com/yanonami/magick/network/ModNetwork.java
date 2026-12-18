package com.yanonami.magick.network;

import com.yanonami.magick.Magick;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork
{
    private static final String PROTOCOL = "1";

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
    }
}
