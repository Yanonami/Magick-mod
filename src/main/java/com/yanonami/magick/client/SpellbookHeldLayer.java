package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.item.SpellbookItem;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

/**
 * Terceira pessoa: desenha o livro aberto (e animado) na mão de quem o segura, para todos verem.
 * O livro fechado normal é escondido nessas vistas por {@link SpellbookModelWrapper}.
 */
public class SpellbookHeldLayer<T extends LivingEntity, M extends EntityModel<T> & ArmedModel> extends RenderLayer<T, M>
{
    /** Tamanho do livro aberto na mão vista de fora. */
    private static final float SCALE = 0.6f;
    /** Inclinação do livro em direção ao rosto de quem lê. */
    private static final float READING_TILT = -35f;

    /**
     * Gira o modelo do livro (lado de dentro para +X, lombada em Y, abre em Z) para ficar deitado
     * na mão: lado de dentro para cima, lombada apontando para frente, folhas abrindo para os lados.
     * No espaço do modelo da entidade, -Y é para cima e -Z é para frente.
     */
    private static final Matrix4f FACE_UP = new Matrix4f(
            0f, -1f, 0f, 0f,   // X do livro -> para cima
            0f, 0f, -1f, 0f,   // Y do livro (lombada) -> para frente
            1f, 0f, 0f, 0f,    // Z do livro -> para o lado
            0f, 0f, 0f, 1f);

    public SpellbookHeldLayer(RenderLayerParent<T, M> parent)
    {
        super(parent);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, T entity, float limbSwing,
                       float limbSwingAmount, float partialTick, float ageInTicks, float netHeadYaw, float headPitch)
    {
        for (HumanoidArm arm : HumanoidArm.values())
        {
            InteractionHand hand = arm == entity.getMainArm() ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            ItemStack stack = entity.getItemInHand(hand);
            if (!(stack.getItem() instanceof SpellbookItem))
                continue;

            int side = arm == HumanoidArm.RIGHT ? 1 : -1;
            pose.pushPose();
            getParentModel().translateToHand(arm, pose);
            // Centro da mão: o braço tem 12 px a partir do ombro; o livro fica logo abaixo da palma e à frente.
            pose.translate(-side / 16f, 11f / 16f, -2.5f / 16f);
            pose.mulPose(Axis.XP.rotationDegrees(READING_TILT));
            pose.mulPoseMatrix(FACE_UP);
            pose.scale(SCALE, SCALE, SCALE);
            SpellbookAnimation.renderOpenBook(pose, buffers, light, stack,
                    SpellbookAnimation.animationTime(entity, hand, partialTick),
                    SpellbookAnimation.flipTime(entity, hand, partialTick));
            pose.popPose();
        }
    }
}
