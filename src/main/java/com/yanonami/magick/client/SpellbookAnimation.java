package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.item.SpellPageItem;
import com.yanonami.magick.item.SpellbookData;
import com.yanonami.magick.item.SpellbookItem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Livro de magias aberto na mão. Quando um jogador passa a segurar o livro, ele abre,
 * vira duas folhas e depois fica parado, aberto, enquanto estiver na mão. Trocar de página
 * (Shift + roda do mouse) vira as folhas de novo. A arte da página selecionada aparece na folha direita.
 *
 * O Minecraft já envia a todos os clientes o item que cada jogador segura; aqui cada cliente
 * percebe quando qualquer jogador próximo pega o livro e toca a animação para ele.
 * O desenho em primeira pessoa fica nesta classe; em terceira pessoa (o que os outros veem),
 * em {@link SpellbookHeldLayer}.
 */
@Mod.EventBusSubscriber(modid = Magick.MODID, value = Dist.CLIENT)
public final class SpellbookAnimation
{
    // Tempos em ticks (20 ticks = 1 segundo).
    /** Tempo para o livro abrir. */
    private static final float OPEN_TICKS = 6f;
    /** Tempo que cada folha leva para virar. */
    private static final float FLIP_TICKS = 10f;
    /** A segunda folha começa a virar este tanto depois da primeira. */
    private static final float SECOND_PAGE_DELAY = 5f;
    /** Tamanho do livro aberto na mão em primeira pessoa (1 = tamanho original do modelo). */
    private static final float BOOK_SCALE = 0.75f;
    /** Arte da página na folha: distância da lombada e tamanho do quadrado, em pixels do modelo. */
    private static final float ART_LEFT = 0.45f;
    private static final float ART_SIZE = 4.6f;
    /** Tempo usado quando não há animação em andamento: o livro aparece já aberto. */
    private static final float ALREADY_OPEN = 1000f;

    private static final ResourceLocation COVER_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/item/spellbook_open_cover.png");
    private static final ResourceLocation PAGES_TEXTURE =
            ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/item/spellbook_open_pages.png");

    /** Por jogador (id da entidade): se segurava o livro no último tick e quando começou a segurar, por mão. */
    private static final Map<Integer, HoldState> STATES = new HashMap<>();

    private static long clientTicks;
    private static ClientLevel trackedLevel;
    private static SpellbookOpenModel model;

    private SpellbookAnimation() {}

    private static final class HoldState
    {
        final boolean[] holding = new boolean[2];
        /** Quando o livro começou a abrir. */
        final long[] start = {Long.MIN_VALUE / 2, Long.MIN_VALUE / 2};
        /** Quando as folhas começaram a virar (ao abrir ou ao trocar de página). */
        final long[] flipStart = {Long.MIN_VALUE / 2, Long.MIN_VALUE / 2};
        final int[] selected = {-1, -1};
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END)
            return;
        clientTicks++;

        ClientLevel level = Minecraft.getInstance().level;
        if (level != trackedLevel)
        {
            STATES.clear();
            trackedLevel = level;
        }
        if (level == null)
            return;

        Set<Integer> present = new HashSet<>();
        for (Player player : level.players())
        {
            present.add(player.getId());
            HoldState state = STATES.get(player.getId());
            boolean firstSeen = state == null;
            if (firstSeen)
            {
                state = new HoldState();
                STATES.put(player.getId(), state);
            }
            for (InteractionHand hand : InteractionHand.values())
            {
                int i = hand.ordinal();
                ItemStack stack = player.getItemInHand(hand);
                boolean holding = stack.getItem() instanceof SpellbookItem;
                int selected = holding ? SpellbookData.getSelected(stack) : -1;
                // Jogador que acabou de aparecer já com o livro na mão: mostra aberto, sem animar.
                if (holding && !state.holding[i] && !firstSeen)
                {
                    state.start[i] = clientTicks;
                    state.flipStart[i] = clientTicks + (long) OPEN_TICKS;
                }
                else if (holding && state.holding[i] && selected != state.selected[i])
                {
                    // Trocou de página: as folhas viram de novo.
                    state.flipStart[i] = clientTicks;
                }
                state.holding[i] = holding;
                state.selected[i] = selected;
            }
        }
        STATES.keySet().retainAll(present);
    }

    /** Há quanto tempo (em ticks) a entidade segura o livro nessa mão; sem registro, considera já aberto. */
    public static float animationTime(LivingEntity entity, InteractionHand hand, float partialTick)
    {
        HoldState state = STATES.get(entity.getId());
        if (state == null)
            return ALREADY_OPEN;
        return Math.max(0f, clientTicks - state.start[hand.ordinal()] + partialTick);
    }

    /** Há quanto tempo (em ticks) as folhas começaram a virar; negativo se ainda vão começar. */
    public static float flipTime(LivingEntity entity, InteractionHand hand, float partialTick)
    {
        HoldState state = STATES.get(entity.getId());
        if (state == null)
            return ALREADY_OPEN;
        return clientTicks - state.flipStart[hand.ordinal()] + partialTick;
    }

    /**
     * Desenha o livro aberto no ponto atual do PoseStack. O livro tem a lombada no eixo Y
     * e o lado de dentro virado para +X.
     */
    public static void renderOpenBook(PoseStack pose, MultiBufferSource buffers, int light, ItemStack stack,
                                      float openTime, float flipTime)
    {
        if (!(stack.getItem() instanceof SpellbookItem book))
            return;

        float open = smooth(openTime / OPEN_TICKS);
        float flip1 = smooth(flipTime / FLIP_TICKS);
        float flip2 = smooth((flipTime - SECOND_PAGE_DELAY) / FLIP_TICKS);

        if (model == null)
            model = new SpellbookOpenModel(Minecraft.getInstance().getEntityModels().bakeLayer(SpellbookOpenModel.LAYER));
        model.setupAnim(open, flip1, flip2);

        int color = book.getColor(stack);
        float r = (color >> 16 & 0xFF) / 255f;
        float g = (color >> 8 & 0xFF) / 255f;
        float b = (color & 0xFF) / 255f;

        model.renderCover(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(COVER_TEXTURE)),
                light, OverlayTexture.NO_OVERLAY, r, g, b);
        // Folhas na cor do papel do elemento da página selecionada.
        ItemStack selected = SpellbookData.getSelectedPage(stack);
        float pr = 1f, pg = 1f, pb = 1f;
        if (selected.getItem() instanceof SpellPageItem page)
        {
            int paper = page.getElement().paperColor();
            pr = (paper >> 16 & 0xFF) / 255f;
            pg = (paper >> 8 & 0xFF) / 255f;
            pb = (paper & 0xFF) / 255f;
        }
        model.renderPages(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(PAGES_TEXTURE)),
                light, OverlayTexture.NO_OVERLAY, pr, pg, pb);

        // A arte da página selecionada, desenhada na folha da direita.
        if (open > 0.5f && selected.getItem() instanceof SpellPageItem page)
        {
            pose.pushPose();
            model.translateToRightPage(pose);
            VertexConsumer buffer = buffers.getBuffer(RenderType.entityCutoutNoCull(page.getArt()));
            Matrix4f matrix = pose.last().pose();
            Matrix3f normal = pose.last().normal();
            float x0 = ART_LEFT / 16f, x1 = (ART_LEFT + ART_SIZE) / 16f;
            float y0 = -ART_SIZE / 32f, y1 = ART_SIZE / 32f;
            float z = -0.03f / 16f;
            artVertex(buffer, matrix, normal, x0, y0, z, 0f, 0f, light);
            artVertex(buffer, matrix, normal, x0, y1, z, 0f, 1f, light);
            artVertex(buffer, matrix, normal, x1, y1, z, 1f, 1f, light);
            artVertex(buffer, matrix, normal, x1, y0, z, 1f, 0f, light);
            pose.popPose();
        }
    }

    private static void artVertex(VertexConsumer buffer, Matrix4f matrix, Matrix3f normal,
                                  float x, float y, float z, float u, float v, int light)
    {
        buffer.vertex(matrix, x, y, z).color(255, 255, 255, 255).uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY).uv2(light).normal(normal, 0f, 0f, -1f).endVertex();
    }

    /** Primeira pessoa: substitui o desenho normal do item na mão. */
    @SubscribeEvent
    public static void onRenderHand(RenderHandEvent event)
    {
        ItemStack stack = event.getItemStack();
        Player player = Minecraft.getInstance().player;
        if (!(stack.getItem() instanceof SpellbookItem) || player == null)
            return;
        event.setCanceled(true);

        HumanoidArm arm = event.getHand() == InteractionHand.MAIN_HAND
                ? player.getMainArm() : player.getMainArm().getOpposite();
        int side = arm == HumanoidArm.RIGHT ? 1 : -1;

        PoseStack pose = event.getPoseStack();
        pose.pushPose();
        // Mesma âncora que o Minecraft usa para itens na mão, puxada um pouco para o centro da tela.
        pose.translate(side * 0.56f, -0.52f + event.getEquipProgress() * -0.6f, -0.72f);
        pose.translate(side * -0.22f, 0.12f, 0f);
        pose.scale(BOOK_SCALE, BOOK_SCALE, BOOK_SCALE);
        pose.mulPose(Axis.YP.rotationDegrees(side * -12f));
        pose.mulPose(Axis.XP.rotationDegrees(-25f));
        // O lado de dentro do livro fica virado para a câmera.
        pose.mulPose(Axis.YP.rotationDegrees(-90f));
        // Modelos de entidade têm Y para baixo; vira para a arte da página não ficar de cabeça para baixo.
        pose.mulPose(Axis.XP.rotationDegrees(180f));

        renderOpenBook(pose, event.getMultiBufferSource(), event.getPackedLight(), stack,
                animationTime(player, event.getHand(), event.getPartialTick()),
                flipTime(player, event.getHand(), event.getPartialTick()));
        pose.popPose();
    }

    private static float smooth(float x)
    {
        x = Math.max(0f, Math.min(1f, x));
        return x * x * (3f - 2f * x);
    }
}
