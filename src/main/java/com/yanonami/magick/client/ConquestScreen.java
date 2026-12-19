package com.yanonami.magick.client;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.network.ConquestResultPacket;
import com.yanonami.magick.network.ModNetwork;
import com.yanonami.magick.patron.Patrons;
import net.minecraft.ChatFormatting;
import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.glfw.GLFW;

/**
 * Minijogo dos Selos, para conquistar um patrono caído. Um ponteiro gira em volta do círculo
 * arcano e é preciso clicar (ou apertar Espaço) quando ele passa pelos selos acesos:
 * - 5 rodadas, cada uma mais rápida e com selos menores;
 * - da 3ª em diante o ponteiro inverte o sentido de repente;
 * - nas duas últimas há dois selos acesos, e os dois precisam ser acertados.
 * Um clique fora de um selo, deixar o ponteiro dar 2 voltas sem acertar ou sair no meio gasta a
 * tentativa.
 */
public class ConquestScreen extends Screen
{
    private static final int DOTS = 72, RADIUS = 72;
    private static final float[] ARC = {32f, 26f, 22f, 17f, 13f}, SPEED = {230f, 280f, 320f, 360f, 410f};
    /** Rodadas (5, mais uma por sacrifício deste elemento, até 10). */
    private final int ROUNDS;
    /** Dificuldade: quantos patronos deste elemento o jogador já sacrificou. */
    private final int level;

    private enum Phase { WAIT, PLAY, WON, LOST }

    private final PatronEntity patron;
    private final RandomSource random = RandomSource.create();
    private Phase phase = Phase.WAIT;
    private int round;
    /** Selos acesos da rodada (ângulos); NaN = já acertado. */
    private final float[] seals = new float[2];
    private float pointer, dir = 1f, sinceHit;
    private long last, nextFlip, resultAt;

    public ConquestScreen(PatronEntity patron)
    {
        super(Component.translatable("gui.magick.conquest.title"));
        this.patron = patron;
        this.level = PatronClient.sacrifices(patron.element());
        this.ROUNDS = Math.min(10, 5 + level);
    }

    @Override
    public boolean isPauseScreen()
    {
        return false;
    }

    /** Tamanho dos selos da rodada: menores a cada rodada e a cada sacrifício. */
    private float arc(int r)
    {
        float base = r < ARC.length ? ARC[r] : Math.max(8f, 13f - (r - 4) * 1.5f);
        return Math.max(6f, base * (float) Math.pow(0.85, level));
    }

    /** Velocidade do ponteiro: mais rápido a cada rodada e a cada sacrifício. */
    private float speed(int r)
    {
        float base = r < SPEED.length ? SPEED[r] : 410f + (r - 4) * 40f;
        return base * (1f + 0.2f * level);
    }

    /** Avança o ponteiro até agora (inverte o sentido de repente nas rodadas difíceis). */
    private void advance()
    {
        long now = Util.getMillis();
        float dt = Math.min(0.1f, (now - last) / 1000f);
        last = now;
        if (phase != Phase.PLAY)
            return;
        pointer += dir * speed(round) * dt;
        sinceHit += speed(round) * dt;
        if (round >= 2 && now >= nextFlip)
        {
            dir = -dir;
            scheduleFlip(now);
        }
    }

    private void scheduleFlip(long now)
    {
        nextFlip = now + Math.max(250, 450 - level * 40) + random.nextInt(round >= 4 ? 500 : 800);
    }

    private void newRound()
    {
        sinceHit = 0f;
        if (round == 1 || round == 3)
            dir = -dir;
        float away = 100f + random.nextFloat() * 160f;
        seals[0] = Mth.wrapDegrees(pointer + dir * away);
        seals[1] = round >= 3 || level > 0 && round >= 2 ? Mth.wrapDegrees(seals[0] + 120f + random.nextFloat() * 120f) : Float.NaN;
        scheduleFlip(Util.getMillis());
    }

    private boolean roundDone()
    {
        return Float.isNaN(seals[0]) && Float.isNaN(seals[1]);
    }

    private void press()
    {
        advance();
        switch (phase)
        {
            case WAIT ->
            {
                phase = Phase.PLAY;
                round = 0;
                pointer = 0f;
                dir = 1f;
                last = Util.getMillis();
                newRound();
                play(SoundEvents.BEACON_ACTIVATE, 1.4f);
            }
            case PLAY ->
            {
                for (int i = 0; i < seals.length; i++)
                    if (!Float.isNaN(seals[i]) && Math.abs(Mth.wrapDegrees(pointer - seals[i])) <= arc(round) / 2f)
                    {
                        seals[i] = Float.NaN;
                        sinceHit = 0f;
                        play(SoundEvents.EXPERIENCE_ORB_PICKUP, 0.7f + round * 0.15f);
                        if (roundDone())
                        {
                            round++;
                            if (round >= ROUNDS)
                                finish(true);
                            else
                                newRound();
                        }
                        return;
                    }
                finish(false);
            }
            default -> {}
        }
    }

    private void finish(boolean won)
    {
        phase = won ? Phase.WON : Phase.LOST;
        resultAt = Util.getMillis();
        play(won ? SoundEvents.UI_TOAST_CHALLENGE_COMPLETE : SoundEvents.GLASS_BREAK, won ? 1f : 0.6f);
        ModNetwork.CHANNEL.sendToServer(new ConquestResultPacket(patron.getId(), won));
    }

    private void play(SoundEvent sound, float pitch)
    {
        if (minecraft != null)
            minecraft.getSoundManager().play(SimpleSoundInstance.forUI(sound, pitch));
    }

    @Override
    public void tick()
    {
        if (phase == Phase.WAIT || phase == Phase.PLAY)
        {
            if (patron.isRemoved() || !patron.isFallen())
            {
                phase = Phase.LOST;
                onClose();
                return;
            }
            advance();
            if (phase == Phase.PLAY && sinceHit > 360f * 2)
                finish(false);
        }
        else if (Util.getMillis() - resultAt > 1500)
            onClose();
    }

    @Override
    public void onClose()
    {
        if (phase == Phase.PLAY)
            finish(false);
        super.onClose();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button)
    {
        press();
        return true;
    }

    @Override
    public boolean keyPressed(int key, int scan, int modifiers)
    {
        if (key == GLFW.GLFW_KEY_SPACE || key == GLFW.GLFW_KEY_ENTER)
        {
            press();
            return true;
        }
        return super.keyPressed(key, scan, modifiers);
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick)
    {
        advance();
        renderBackground(g);
        int cx = width / 2, cy = height / 2 + 6;
        int glow = patron.element().glowColor() | 0xFF000000, core = patron.element().coreColor() | 0xFF000000;

        g.drawCenteredString(font, title.copy().withStyle(ChatFormatting.BOLD), cx, cy - RADIUS - 34, glow);
        Component info = phase == Phase.WAIT
                ? Component.translatable("gui.magick.conquest.start", patron.attemptsLeft())
                : Component.translatable("gui.magick.conquest.round", Math.min(round + 1, ROUNDS), ROUNDS, patron.attemptsLeft());
        g.drawCenteredString(font, info, cx, cy - RADIUS - 20, 0xFFE8DCC8);
        if (level > 0)
            g.drawCenteredString(font, Component.translatable("gui.magick.conquest.difficulty", 1 << Math.min(20, level)), cx, cy - RADIUS - 8, 0xFFFF7A6A);

        // Círculo de selos.
        for (int i = 0; i < DOTS; i++)
        {
            float a = i * 360f / DOTS;
            int x = cx + Math.round(Mth.sin(a * Mth.DEG_TO_RAD) * RADIUS), y = cy - Math.round(Mth.cos(a * Mth.DEG_TO_RAD) * RADIUS);
            boolean lit = false;
            if (phase == Phase.PLAY)
                for (float s : seals)
                    lit |= !Float.isNaN(s) && Math.abs(Mth.wrapDegrees(a - s)) <= arc(round) / 2f;
            int size = lit ? 3 : 2;
            g.fill(x - size, y - size, x + size, y + size, lit ? core : 0xFF5A4A3A);
            if (lit)
                g.fill(x - 1, y - 1, x + 1, y + 1, 0xFFFFFFFF);
        }
        // Anel interno com as rodadas vencidas.
        for (int r = 0; r < ROUNDS; r++)
        {
            float a = r * 360f / ROUNDS;
            int x = cx + Math.round(Mth.sin(a * Mth.DEG_TO_RAD) * 32), y = cy - Math.round(Mth.cos(a * Mth.DEG_TO_RAD) * 32);
            boolean done = r < round || phase == Phase.WON;
            g.fill(x - 4, y - 4, x + 4, y + 4, done ? glow : 0xFF3A3028);
        }
        // Ponteiro.
        if (phase == Phase.PLAY)
            for (int d = 18; d <= RADIUS + 6; d += 3)
            {
                int x = cx + Math.round(Mth.sin(pointer * Mth.DEG_TO_RAD) * d), y = cy - Math.round(Mth.cos(pointer * Mth.DEG_TO_RAD) * d);
                g.fill(x - 1, y - 1, x + 2, y + 2, d > RADIUS - 4 ? 0xFFFFFFFF : 0xFFFFE6B0);
            }
        // O fragmento do patrono no centro.
        Item icon = Patrons.fragment(patron.element());
        if (icon != null)
        {
            g.pose().pushPose();
            g.pose().translate(cx - 16, cy - 16, 0);
            g.pose().scale(2f, 2f, 1f);
            g.renderItem(new ItemStack(icon), 0, 0);
            g.pose().popPose();
        }

        Component hint = switch (phase)
        {
            case WAIT -> Component.translatable("gui.magick.conquest.hint_start");
            case PLAY -> Component.translatable(round >= 3 || level > 0 && round >= 2 ? "gui.magick.conquest.hint_two" : "gui.magick.conquest.hint");
            case WON -> Component.translatable("gui.magick.conquest.won").withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD);
            case LOST -> Component.translatable("gui.magick.conquest.lost").withStyle(ChatFormatting.RED, ChatFormatting.BOLD);
        };
        g.drawCenteredString(font, hint, cx, cy + RADIUS + 16, 0xFFE8DCC8);
        super.render(g, mouseX, mouseY, partialTick);
    }
}
