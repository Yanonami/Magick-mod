package com.yanonami.magick.client.devourer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.Magick;
import com.yanonami.magick.devourer.QuorvathEntity;
import com.yanonami.magick.patron.Patrons;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.EnumMap;
import java.util.Map;

/**
 * Quorvath nas três formas: a cerimônia (os fragmentos sobem, os patronos nascem em roda, ele sobe da tinta, puxa cada
 * um para a bocarra e encolhe até o ombro do dono), o bichinho no ombro direito do dono e o grimório no chão.
 */
public class QuorvathRenderer extends EntityRenderer<QuorvathEntity>
{
    static final ResourceLocation TEXTURE = tex("quorvath"), GLOW = tex("quorvath_glow"), BOOK = tex("quorvath_book"), BOOK_GLOW = tex("quorvath_book_glow");
    /** Os patronos da cerimônia: entidades só do cliente, nunca postas no mundo. */
    private static final Map<SpellElement, LivingEntity> DUMMIES = new EnumMap<>(SpellElement.class);
    private static Level dummyLevel;

    private final QuorvathModel model;
    private final QuorvathBookModel book;

    public QuorvathRenderer(EntityRendererProvider.Context context)
    {
        super(context);
        model = new QuorvathModel(context.bakeLayer(QuorvathModel.LAYER));
        book = new QuorvathBookModel(context.bakeLayer(QuorvathBookModel.LAYER));
    }

    private static ResourceLocation tex(String id)
    {
        return ResourceLocation.fromNamespaceAndPath(Magick.MODID, "textures/entity/" + id + ".png");
    }

    @Override
    public void render(QuorvathEntity e, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float age = e.tickCount + partial;
        switch (e.mode())
        {
            case QuorvathEntity.RITE -> rite(e, partial, age, pose, buffers, light);
            case QuorvathEntity.SHOULDER -> {
                Player owner = e.owner();
                Minecraft mc = Minecraft.getInstance();
                if (owner == null || owner.isInvisible() || owner == mc.getCameraEntity() && mc.options.getCameraType().isFirstPerson())
                    return;
                pose.pushPose();
                shoulder(pose, e.getPosition(partial), owner, partial);
                beast(e, age, QuorvathEntity.SMALL, true, 0, pose, buffers, light);
                pose.popPose();
            }
            default -> {
                pose.pushPose();
                pose.translate(0, 0.08 + Mth.sin(age * 0.06f) * 0.03, 0);
                pose.mulPose(Axis.YP.rotationDegrees(180 - e.getYRot()));
                pose.scale(-1, -1, 1);
                pose.translate(0, -1.501f, 0);
                book.setupAnim(e, 0, 0, age, 0, 0);
                book.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(BOOK)), light, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
                book.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(BOOK_GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
                pose.popPose();
            }
        }
        super.render(e, yaw, partial, pose, buffers, light);
    }

    /** Da posição da entidade até o ombro direito do dono, virado para onde o corpo dele olha. */
    private static void shoulder(PoseStack pose, Vec3 at, Player owner, float partial)
    {
        Vec3 o = owner.getPosition(partial).subtract(at);
        pose.translate(o.x, o.y, o.z);
        pose.mulPose(Axis.YP.rotationDegrees(180 - Mth.rotLerp(partial, owner.yBodyRotO, owner.yBodyRot)));
        pose.translate(0.38, owner.isCrouching() ? 1.12 : 1.42, 0);
    }

    /** Desenha a fera na pose atual (o pé dela fica no ponto da pose). */
    private void beast(QuorvathEntity e, float age, float s, boolean perch, float jaw, PoseStack pose, MultiBufferSource buffers, int light)
    {
        pose.pushPose();
        pose.scale(-s, -s, s);
        pose.translate(0, -1.501f, 0);
        model.perch = perch;
        model.jawOpen = jaw;
        model.setupAnim(e, 0, 0, age, 0, 0);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)), light, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        model.renderToBuffer(pose, buffers.getBuffer(RenderType.eyes(GLOW)), LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        pose.popPose();
    }

    private void rite(QuorvathEntity e, float partial, float age, PoseStack pose, MultiBufferSource buffers, int light)
    {
        float t = e.riteTime(partial);
        Minecraft mc = Minecraft.getInstance();
        Vec3 at = e.getPosition(partial);
        // A fera: sobe da tinta, come, e no fim encolhe voando até o ombro do dono.
        Vec3 mouth = new Vec3(0, 3.2, 0);
        if (t >= QuorvathEntity.EMERGE)
        {
            float up = Mth.clamp((t - QuorvathEntity.EMERGE) / (QuorvathEntity.EMERGE_END - QuorvathEntity.EMERGE), 0, 1);
            float k = Mth.clamp((t - QuorvathEntity.SHRINK) / (QuorvathEntity.RITE_TICKS - QuorvathEntity.SHRINK), 0, 1);
            k = k * k * (3 - 2 * k);
            float s = Mth.lerp(k, QuorvathEntity.BIG, QuorvathEntity.SMALL);
            float jaw = QuorvathEntity.jaw(t);
            PoseStack where = new PoseStack();
            Player owner = e.owner();
            if (k > 0 && owner != null)
            {
                // Vai do altar até o ombro: a mesma conta de shoulder(), misturada com a pose do altar.
                PoseStack end = new PoseStack();
                shoulder(end, at, owner, partial);
                Vector3f p = end.last().pose().transformPosition(new Vector3f());
                where.translate(p.x * k, p.y * k, p.z * k);
                where.mulPose(Axis.YP.rotationDegrees(180 - Mth.rotLerp(k, e.getYRot(), Mth.rotLerp(partial, owner.yBodyRotO, owner.yBodyRot))));
            }
            else
                where.mulPose(Axis.YP.rotationDegrees(180 - e.getYRot()));
            where.translate(0, -3 * (1 - up * up), 0);
            pose.pushPose();
            pose.mulPoseMatrix(where.last().pose());
            pose.last().normal().mul(where.last().normal());
            beast(e, age, s, false, jaw, pose, buffers, light);
            pose.popPose();
            // Onde fica a bocarra (para os patronos serem puxados até lá).
            where.scale(-s, -s, s);
            where.translate(0, -1.501f, 0);
            model.toMouth(where);
            Vector3f m = where.last().pose().transformPosition(new Vector3f());
            mouth = new Vec3(m.x, m.y, m.z);
        }
        for (int i = 0; i < QuorvathEntity.FED.length; i++)
        {
            SpellElement el = QuorvathEntity.FED[i];
            float born = QuorvathEntity.BIRTH + i * QuorvathEntity.BIRTH_STEP, eatAt = QuorvathEntity.EAT + i * QuorvathEntity.EAT_STEP;
            Vec3 ring = QuorvathEntity.ring(i);
            if (t < born)
            {
                // O fragmento sobe do altar até o lugar do patrono, girando.
                float k = Mth.clamp(t / QuorvathEntity.BIRTH, 0, 1);
                Vec3 p = new Vec3(0, 0.5, 0).lerp(ring, k * k * (3 - 2 * k)).add(0, Mth.sin(age * 0.2f + i) * 0.1, 0);
                Item frag = Patrons.fragment(el);
                if (frag != null)
                {
                    pose.pushPose();
                    pose.translate(p.x, p.y, p.z);
                    pose.mulPose(Axis.YP.rotationDegrees(age * 8 + i * 50));
                    pose.scale(0.9f, 0.9f, 0.9f);
                    mc.getItemRenderer().renderStatic(frag.getDefaultInstance(), ItemDisplayContext.GROUND, LightTexture.FULL_BRIGHT, OverlayTexture.NO_OVERLAY, pose, buffers, e.level(), e.getId() + i);
                    pose.popPose();
                }
                continue;
            }
            if (t >= eatAt + QuorvathEntity.DRAG)
                continue;
            LivingEntity dummy = dummy(el, e.level());
            if (dummy == null)
                continue;
            float grow = Mth.clamp((t - born) / QuorvathEntity.GROW, 0, 1), drag = Mth.clamp((t - eatAt) / QuorvathEntity.DRAG, 0, 1);
            grow = grow * grow * (3 - 2 * grow);
            Vec3 p = ring.lerp(mouth, drag * drag);
            float face = (float) Math.toDegrees(Math.atan2(ring.x, -ring.z)) + drag * 720;
            dummy.tickCount = e.tickCount;
            dummy.setYRot(face);
            dummy.yRotO = face;
            dummy.yBodyRot = dummy.yBodyRotO = dummy.yHeadRot = dummy.yHeadRotO = face;
            float s = 0.45f * grow * (1 - drag * 0.95f);
            pose.pushPose();
            pose.translate(p.x, p.y - (1 - grow) * 0.5, p.z);
            pose.scale(s, s, s);
            mc.getEntityRenderDispatcher().getRenderer(dummy).render(dummy, face, partial, pose, buffers, LightTexture.FULL_BRIGHT);
            pose.popPose();
        }
    }

    private static LivingEntity dummy(SpellElement el, Level level)
    {
        if (dummyLevel != level)
        {
            DUMMIES.clear();
            dummyLevel = level;
        }
        return DUMMIES.computeIfAbsent(el, k -> {
            EntityType<?> type = Patrons.type(k);
            return type != null && type.create(level) instanceof LivingEntity living ? living : null;
        });
    }

    @Override
    public boolean shouldRender(QuorvathEntity e, Frustum frustum, double x, double y, double z)
    {
        return true;
    }

    @Override
    public ResourceLocation getTextureLocation(QuorvathEntity e)
    {
        return TEXTURE;
    }
}
