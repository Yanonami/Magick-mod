package com.yanonami.magick.client;

import com.yanonami.magick.Magick;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.gui.overlay.ForgeGui;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/**
 * Desenha a mana no canto superior direito: 10 bolinhas azuis, cada uma valendo
 * 1/10 da mana máxima (20 de 200). Uma bolinha parcialmente cheia enche de baixo para cima.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ManaHudOverlay
{
    private static final int ORBS = 10;
    private static final int ORB_SIZE = 7;
    private static final int SPACING = 1;
    private static final int MARGIN = 3;
    /** Tamanho das bolinhas em relação ao desenho base de 7x7 pixels. */
    private static final float SCALE = 1.05f;

    private static final int COLOR_BORDER = 0xFF0A1036;
    private static final int COLOR_EMPTY = 0xFF2A3050;
    private static final int COLOR_FULL = 0xFF2F6BFF;
    private static final int COLOR_SHINE = 0xFFA8D4FF;

    // Contorno da bolinha (7x7): {x inicial, largura} de cada linha.
    private static final int[][] OUTER = {{2, 3}, {1, 5}, {0, 7}, {0, 7}, {0, 7}, {1, 5}, {2, 3}};
    // Interior (linhas 1 a 5), o que fica azul quando cheio.
    private static final int[][] INNER = {{2, 3}, {1, 5}, {1, 5}, {1, 5}, {2, 3}};

    private ManaHudOverlay() {}

    @SubscribeEvent
    public static void onRegisterOverlays(RegisterGuiOverlaysEvent event)
    {
        event.registerAboveAll("mana", ManaHudOverlay::render);
    }

    private static void render(ForgeGui gui, GuiGraphics graphics, float partialTick, int screenWidth, int screenHeight)
    {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.options.hideGui || player.isSpectator())
            return;

        int totalWidth = ORBS * ORB_SIZE + (ORBS - 1) * SPACING;

        int maxMana = Math.max(1, ClientManaData.getMaxMana());
        float perOrb = maxMana / (float) ORBS;
        int mana = ClientManaData.getMana();

        // Escala a partir do canto superior direito, para continuar encostado no canto.
        graphics.pose().pushPose();
        graphics.pose().translate(screenWidth - MARGIN, MARGIN + effectIconsOffset(player), 0);
        graphics.pose().scale(SCALE, SCALE, 1f);

        for (int i = 0; i < ORBS; i++)
        {
            float orbMana = Math.max(0f, Math.min(perOrb, mana - i * perOrb));
            int filledRows = (int) Math.ceil(orbMana / perOrb * INNER.length);
            drawOrb(graphics, -totalWidth + i * (ORB_SIZE + SPACING), 0, filledRows);
        }

        graphics.pose().popPose();
    }

    private static void drawOrb(GuiGraphics graphics, int x, int y, int filledRows)
    {
        for (int row = 0; row < OUTER.length; row++)
            fillRow(graphics, x, y + row, OUTER[row], COLOR_BORDER);

        for (int row = 0; row < INNER.length; row++)
        {
            boolean filled = row >= INNER.length - filledRows;
            fillRow(graphics, x, y + 1 + row, INNER[row], filled ? COLOR_FULL : COLOR_EMPTY);
        }

        if (filledRows == INNER.length)
            graphics.fill(x + 2, y + 2, x + 3, y + 3, COLOR_SHINE);
    }

    private static void fillRow(GuiGraphics graphics, int x, int y, int[] span, int color)
    {
        graphics.fill(x + span[0], y, x + span[0] + span[1], y + 1, color);
    }

    /** O vanilla desenha os ícones de efeitos no mesmo canto; desce as bolinhas para não ficar por cima deles. */
    private static int effectIconsOffset(Player player)
    {
        boolean beneficial = false;
        boolean harmful = false;
        for (MobEffectInstance effect : player.getActiveEffects())
        {
            if (!effect.showIcon())
                continue;
            if (effect.getEffect().isBeneficial())
                beneficial = true;
            else
                harmful = true;
        }
        if (harmful)
            return 52;
        if (beneficial)
            return 26;
        return 0;
    }
}
