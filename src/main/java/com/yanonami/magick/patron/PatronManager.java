package com.yanonami.magick.patron;

import com.yanonami.magick.entity.PatronEntity;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.spell.SpellFx;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

/**
 * Mantém o patrono de cada jogador no mundo: a criatura não é salva no mapa; enquanto o patrono
 * estiver ativo, ela é criada ao lado do dono quando ele entra, troca de dimensão ou se a
 * criatura sumiu. A vida fica guardada nos dados do jogador.
 */
public final class PatronManager
{
    private PatronManager() {}

    /** A criatura do patrono do jogador, se estiver no mesmo mundo que ele. */
    public static @Nullable PatronEntity find(ServerPlayer player)
    {
        UUID id = PatronData.entityId(player);
        if (id == null)
            return null;
        Entity e = player.serverLevel().getEntity(id);
        return e instanceof PatronEntity patron && !patron.isRemoved() ? patron : null;
    }

    /** Chamado a cada meio segundo para cada jogador. */
    public static void tick(ServerPlayer player)
    {
        SpellElement element = PatronData.element(player);
        if (element == null)
            return;
        switch (PatronData.state(player))
        {
            case ACTIVE ->
            {
                if (!player.isAlive() || player.isSpectator())
                    return;
                PatronEntity patron = find(player);
                if (patron == null)
                    spawn(player, null);
                else if (patron.isAlive() && patron.distanceToSqr(player) > 48 * 48)
                    patron.teleportNear(player);
            }
            case STORED ->
            {
                // Descansando, recupera a vida aos poucos.
                float health = PatronData.health(player);
                if (health > 0f)
                    PatronData.setHealth(player, health + 1f);
            }
            default -> {}
        }
    }

    /** Cria a criatura do patrono ao lado do jogador (ou num ponto dado, como o altar do ritual). */
    public static @Nullable PatronEntity spawn(ServerPlayer player, @Nullable Vec3 at)
    {
        SpellElement element = PatronData.element(player);
        EntityType<? extends PatronEntity> type = element == null ? null : Patrons.type(element);
        if (type == null)
            return null;
        ServerLevel level = player.serverLevel();
        PatronEntity patron = type.create(level);
        if (patron == null)
            return null;
        patron.prepareBonded(player, PatronData.health(player));
        if (at != null)
            patron.moveTo(at.x, at.y, at.z, player.getYRot(), 0f);
        else
        {
            patron.moveTo(player.getX(), player.getY(), player.getZ(), player.getYRot(), 0f);
            patron.teleportNear(player);
        }
        level.addFreshEntity(patron);
        PatronData.setEntityId(player, patron.getUUID());
        PatronData.setHealth(player, patron.getHealth());
        level.sendParticles(SpellFx.mote(element, 1.4f), patron.getX(), patron.getY() + 1, patron.getZ(), 30, 0.5, 0.8, 0.5, 0.05);
        level.playSound(null, patron.getX(), patron.getY(), patron.getZ(), SoundEvents.ILLUSIONER_MIRROR_MOVE, SoundSource.NEUTRAL, 1f, 0.8f);
        return patron;
    }

    /** Tira a criatura do mundo guardando a vida (ao sair do jogo, trocar de dimensão ou recolher). */
    public static void recall(ServerPlayer player, @Nullable ServerLevel from)
    {
        UUID id = PatronData.entityId(player);
        if (id == null)
            return;
        Entity e = (from == null ? player.serverLevel() : from).getEntity(id);
        if (e instanceof PatronEntity patron && patron.isAlive())
        {
            PatronData.setHealth(player, patron.getHealth());
            patron.discard();
        }
    }

    /** O botão do inventário: recolhe ou chama o patrono. */
    public static void toggle(ServerPlayer player)
    {
        SpellElement element = PatronData.element(player);
        if (element == null)
            return;
        switch (PatronData.state(player))
        {
            case ACTIVE ->
            {
                PatronEntity patron = find(player);
                if (patron != null)
                    player.serverLevel().sendParticles(SpellFx.mote(element, 1.4f), patron.getX(), patron.getY() + 1, patron.getZ(), 30, 0.5, 0.8, 0.5, 0.05);
                recall(player, null);
                PatronData.setState(player, PatronData.State.STORED);
                player.displayClientMessage(Component.translatable("message.magick.patron.stored"), true);
            }
            case STORED ->
            {
                PatronData.setState(player, PatronData.State.ACTIVE);
                spawn(player, null);
                player.displayClientMessage(Component.translatable("message.magick.patron.summoned"), true);
            }
            case DEAD -> player.displayClientMessage(Component.translatable("message.magick.patron.needs_ritual"), true);
            default -> {}
        }
        PatronData.sync(player);
    }
}
