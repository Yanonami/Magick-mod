package com.yanonami.magick.client.armor;

import com.yanonami.magick.Magick;
import com.yanonami.magick.armor.ArmorBonuses;
import com.yanonami.magick.network.AirJumpPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Pulo duplo do conjunto do ar: apertar pular de novo no ar dá mais um impulso. */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class AirJumpClient
{
    private static boolean wasDown;
    private static int jumps;

    private AirJumpClient() {}

    @SubscribeEvent
    public static void onTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer p = mc.player;
        if (p == null)
            return;
        boolean down = mc.options.keyJump.isDown();
        if (p.onGround() || p.isInWater() || p.getAbilities().flying || p.onClimbable())
            jumps = 1;
        else if (down && !wasDown && jumps > 0 && !p.isFallFlying() && mc.screen == null && ArmorBonuses.wearing(p, SpellElement.AIR))
        {
            jumps--;
            Vec3 v = p.getDeltaMovement();
            p.setDeltaMovement(v.x * 1.15, 0.62, v.z * 1.15);
            p.fallDistance = 0;
            for (int i = 0; i < 10; i++)
                p.level().addParticle(ParticleTypes.CLOUD, p.getX(), p.getY(), p.getZ(), (p.getRandom().nextDouble() - 0.5) * 0.2, -0.05,
                        (p.getRandom().nextDouble() - 0.5) * 0.2);
            ModNetwork.CHANNEL.sendToServer(new AirJumpPacket());
        }
        wasDown = down;
    }
}
