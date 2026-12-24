package com.yanonami.magick.client.domain;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.yanonami.magick.client.EnergyShapes;
import com.yanonami.magick.client.MagickRenderTypes;
import com.yanonami.magick.client.weapon.WeaponModels;
import com.yanonami.magick.domain.DomainEntity;
import com.yanonami.magick.spell.SpellElement;
import com.yanonami.magick.weapon.ArcaneWeapon;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

/**
 * O cenário dentro de cada Expansão de Domínio: uma construção própria do elemento (feita de blocos desenhados em
 * escala) e cópias gigantes das armas do elemento cravadas no chão. Tudo sobe do chão ao abrir e afunda ao fechar.
 */
final class DomainProps
{
    private static final int LIGHT = 0xF000F0;

    private DomainProps() {}

    static void render(DomainEntity d, float t, float partial, PoseStack pose, MultiBufferSource buffers)
    {
        float grow = Mth.clamp(d.radius(partial) / DomainEntity.RADIUS, 0f, 1f);
        float rise = grow * grow * (3 - 2 * grow);
        SpellElement el = d.element();
        RandomSource rnd = RandomSource.create(el.ordinal() * 7919L + 17);
        pose.pushPose();
        switch (el)
        {
            case FIRE -> {
                // Um sol caído meio enterrado no centro, com uma coroa de colunas de obsidiana em chamas.
                pose.pushPose();
                pose.translate(0, -3 + rise * 2.2, 0);
                pose.mulPose(Axis.YP.rotationDegrees(t * 0.4f));
                cube(pose, buffers, Blocks.MAGMA_BLOCK.defaultBlockState(), 0, 0, 0, 4.5f, 0, 45, 35);
                cube(pose, buffers, Blocks.SHROOMLIGHT.defaultBlockState(), 0, 0, 0, 3.6f, 0, 0, 0);
                pose.popPose();
                for (int i = 0; i < 8; i++)
                {
                    double a = i * Math.PI / 4;
                    float x = (float) Math.cos(a) * 9.5f, z = (float) Math.sin(a) * 9.5f, h = 5 + (i % 2) * 2;
                    column(pose, buffers, Blocks.OBSIDIAN.defaultBlockState(), x, z, 1.4f, h, rise);
                    block(pose, buffers, Blocks.MAGMA_BLOCK.defaultBlockState(), x, h * rise, z, 1.8f, 0.6f, 1.8f, i * 20, 0);
                }
            }
            case WATER -> {
                // Um mar escuro e parado no chão, arcos de prismarinho e um olho enorme no fundo do céu.
                block(pose, buffers, Blocks.BLUE_STAINED_GLASS.defaultBlockState(), 0, 0.02f, 0, DomainEntity.RADIUS * 1.9f * grow, 0.1f, DomainEntity.RADIUS * 1.9f * grow, 0, 0);
                for (int i = 0; i < 6; i++)
                {
                    pose.pushPose();
                    pose.mulPose(Axis.YP.rotationDegrees(i * 60));
                    column(pose, buffers, Blocks.DARK_PRISMARINE.defaultBlockState(), 9, -2, 1f, 6, rise);
                    column(pose, buffers, Blocks.DARK_PRISMARINE.defaultBlockState(), 9, 2, 1f, 6, rise);
                    block(pose, buffers, Blocks.PRISMARINE_BRICKS.defaultBlockState(), 9, 6 * rise, 0, 1.2f, 1f, 5.2f, 0, 0);
                    pose.popPose();
                }
                pose.pushPose();
                pose.translate(0, 9 * rise + Mth.sin(t * 0.05f) * 0.3f, 0);
                cube(pose, buffers, Blocks.SEA_LANTERN.defaultBlockState(), 0, 0, 0, 2.6f * rise, t * 0.6f, 45, 0);
                cube(pose, buffers, Blocks.BLACK_CONCRETE.defaultBlockState(), 0, 0, 0, 1.2f * rise, 0, 0, 0);
                pose.popPose();
            }
            case EARTH -> {
                // A cripta: pilares de pedra de todas as alturas e um sarcófago no meio.
                for (int i = 0; i < 26; i++)
                {
                    double a = rnd.nextDouble() * Math.PI * 2, r = 5 + rnd.nextDouble() * 7.5;
                    float h = 2 + rnd.nextFloat() * 7;
                    BlockState s = i % 3 == 0 ? Blocks.POLISHED_BASALT.defaultBlockState() : i % 3 == 1 ? Blocks.DEEPSLATE_TILES.defaultBlockState() : Blocks.CHISELED_STONE_BRICKS.defaultBlockState();
                    column(pose, buffers, s, (float) (Math.cos(a) * r), (float) (Math.sin(a) * r), 0.9f + rnd.nextFloat() * 0.6f, h, rise);
                }
                block(pose, buffers, Blocks.CHISELED_DEEPSLATE.defaultBlockState(), 0, -1.2f + rise * 1.2f, 0, 1.6f, 1.1f, 3.4f, 0, 0);
                block(pose, buffers, Blocks.GILDED_BLACKSTONE.defaultBlockState(), 0, -0.1f + rise * 1.2f, 0, 1.8f, 0.3f, 3.6f, 0, 0);
            }
            case LIGHTNING -> {
                // A catedral: pilares de quartzo em volta, arcos de cobre no alto e um cristal de tempestade flutuando.
                for (int i = 0; i < 8; i++)
                {
                    double a = i * Math.PI / 4;
                    float x = (float) Math.cos(a) * 11, z = (float) Math.sin(a) * 11;
                    column(pose, buffers, Blocks.QUARTZ_PILLAR.defaultBlockState(), x, z, 1.2f, 8, rise);
                    block(pose, buffers, Blocks.LIGHTNING_ROD.defaultBlockState(), x, 8 * rise, z, 1f, 2f, 1f, 0, 0);
                    pose.pushPose();
                    pose.mulPose(Axis.YP.rotationDegrees(-i * 45 - 22.5f));
                    block(pose, buffers, Blocks.OXIDIZED_CUT_COPPER.defaultBlockState(), 10.2f, 8 * rise, 0, 0.8f, 0.8f, 8.5f, 0, 0);
                    pose.popPose();
                }
                pose.pushPose();
                pose.translate(0, 6 * rise + Mth.sin(t * 0.1f) * 0.4f, 0);
                cube(pose, buffers, Blocks.AMETHYST_BLOCK.defaultBlockState(), 0, 0, 0, 1.8f * rise, t * 3f, 45, 45);
                pose.popPose();
            }
            case ICE -> {
                // Jardim de cristal: agulhas de gelo e árvores congeladas.
                for (int i = 0; i < 14; i++)
                {
                    double a = rnd.nextDouble() * Math.PI * 2, r = 4 + rnd.nextDouble() * 8;
                    float x = (float) (Math.cos(a) * r), z = (float) (Math.sin(a) * r), h = 3 + rnd.nextFloat() * 5;
                    for (int k = 0; k < 4; k++)
                        block(pose, buffers, (k % 2 == 0 ? Blocks.PACKED_ICE : Blocks.BLUE_ICE).defaultBlockState(), x, (h * k / 4f - h + h) * rise - (1 - rise) * h,
                                z, 1.4f - k * 0.3f, h / 4 + 0.2f, 1.4f - k * 0.3f, i * 37 + k * 20, 6);
                }
                for (int i = 0; i < 3; i++)
                {
                    double a = i * Math.PI * 2 / 3 + 0.5;
                    float x = (float) Math.cos(a) * 6, z = (float) Math.sin(a) * 6;
                    column(pose, buffers, Blocks.STRIPPED_BIRCH_LOG.defaultBlockState(), x, z, 0.8f, 4, rise);
                    block(pose, buffers, Blocks.ICE.defaultBlockState(), x, 4 * rise, z, 3.4f, 2.4f, 3.4f, 20, 0);
                }
            }
            case GRAVITY -> {
                // O horizonte: um buraco negro no alto, com o disco girando, e pedaços do chão orbitando.
                pose.pushPose();
                pose.translate(0, 10 * rise, 0);
                cube(pose, buffers, Blocks.BLACK_CONCRETE.defaultBlockState(), 0, 0, 0, 3f * rise, t * 0.3f, 0, 0);
                pose.mulPose(Axis.XP.rotationDegrees(80));
                pose.mulPose(Axis.ZP.rotationDegrees(t * 2));
                float[] c = EnergyShapes.rgb(el.glowColor()), w = EnergyShapes.rgb(el.coreColor());
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 4.5f * rise, 1.4f, c, 0.7f);
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 3.4f * rise, 0.3f, w, 0.9f);
                pose.popPose();
                BlockState[] rocks = {Blocks.OBSIDIAN.defaultBlockState(), Blocks.CRYING_OBSIDIAN.defaultBlockState(), Blocks.END_STONE.defaultBlockState(), Blocks.BLACKSTONE.defaultBlockState()};
                for (int i = 0; i < 22; i++)
                {
                    double a = rnd.nextDouble() * Math.PI * 2 + t * (0.004 + rnd.nextDouble() * 0.006), r = 4 + rnd.nextDouble() * 8;
                    float y = (1 + rnd.nextFloat() * 8) * rise;
                    cube(pose, buffers, rocks[i % 4], (float) (Math.cos(a) * r), y, (float) (Math.sin(a) * r), 0.6f + rnd.nextFloat() * 1.2f, t * (1 + i % 3), i * 30, i * 50);
                }
            }
            case DEATH -> {
                // Dentro das costelas de um gigante: arcos de osso por cima e lanternas de alma pelo chão.
                for (int i = 0; i < 9; i++)
                    for (int s : new int[] {-1, 1})
                        for (int k = 0; k < 7; k++)
                        {
                            double a = k / 6.0 * Math.PI * 0.55;
                            float x = (i - 4) * 2.6f, z = s * (float) (Math.cos(a) * 9), y = (float) Math.sin(a) * 9 * rise - (1 - rise) * 4;
                            block(pose, buffers, Blocks.BONE_BLOCK.defaultBlockState(), x, y, z, 1f, 1.6f, 1f, 0, (float) Math.toDegrees(a) * -s);
                        }
                block(pose, buffers, Blocks.BONE_BLOCK.defaultBlockState(), 0, 9 * rise, 0, 24, 1.2f, 1.2f, 0, 0);
                for (int i = 0; i < 12; i++)
                {
                    double a = i * Math.PI / 6;
                    block(pose, buffers, Blocks.SOUL_LANTERN.defaultBlockState(), (float) Math.cos(a) * 6, -1 + rise, (float) Math.sin(a) * 6, 1f, 1f, 1f, 0, 0);
                }
            }
            case NATURE -> {
                // A primeira árvore: um tronco gigante no centro, copa florida e um anel de musgo e flores.
                column(pose, buffers, Blocks.OAK_LOG.defaultBlockState(), 0, 0, 2.4f, 8, rise);
                for (int i = 0; i < 6; i++)
                {
                    double a = i * Math.PI / 3;
                    block(pose, buffers, (i % 2 == 0 ? Blocks.FLOWERING_AZALEA_LEAVES : Blocks.AZALEA_LEAVES).defaultBlockState(),
                            (float) Math.cos(a) * 3.5f, 7.5f * rise, (float) Math.sin(a) * 3.5f, 4.5f * rise, 3f * rise, 4.5f * rise, i * 25, 0);
                    pose.pushPose();
                    pose.mulPose(Axis.YP.rotationDegrees(i * 60 + 30));
                    block(pose, buffers, Blocks.OAK_LOG.defaultBlockState(), 2.4f, 0, 0, 3.5f, 1f, 1f, 0, 0);
                    pose.popPose();
                }
                block(pose, buffers, Blocks.AZALEA_LEAVES.defaultBlockState(), 0, 10 * rise, 0, 6f * rise, 3f * rise, 6f * rise, 0, 0);
                for (int i = 0; i < 18; i++)
                {
                    double a = rnd.nextDouble() * Math.PI * 2, r = 6 + rnd.nextDouble() * 6;
                    block(pose, buffers, (i % 3 == 0 ? Blocks.FLOWERING_AZALEA : Blocks.MOSS_BLOCK).defaultBlockState(),
                            (float) (Math.cos(a) * r), -1 + rise, (float) (Math.sin(a) * r), 1.2f, 1f, 1.2f, i * 40, 0);
                }
            }
            case LIGHT -> {
                // O santuário: colunas de ouro, um halo enorme no alto e lanças de luz caindo devagar.
                for (int i = 0; i < 10; i++)
                {
                    double a = i * Math.PI / 5;
                    column(pose, buffers, Blocks.GOLD_BLOCK.defaultBlockState(), (float) Math.cos(a) * 10, (float) Math.sin(a) * 10, 0.9f, 6, rise);
                    block(pose, buffers, Blocks.GLOWSTONE.defaultBlockState(), (float) Math.cos(a) * 10, 6 * rise, (float) Math.sin(a) * 10, 1.3f, 1.3f, 1.3f, 45, 0);
                }
                pose.pushPose();
                pose.translate(0, 11 * rise, 0);
                pose.mulPose(Axis.XP.rotationDegrees(90));
                pose.mulPose(Axis.ZP.rotationDegrees(t));
                float[] c = EnergyShapes.rgb(el.coreColor()), g = EnergyShapes.rgb(el.glowColor());
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 6 * rise, 0.6f, g, 0.8f);
                EnergyShapes.ring(buffers.getBuffer(MagickRenderTypes.ENERGY), pose.last().pose(), 5 * rise, 0.15f, c, 1f);
                pose.popPose();
            }
            case AIR -> {
                // Céu sem chão: ilhas de nuvem flutuando e girando em volta, cada vez mais alto.
                for (int i = 0; i < 14; i++)
                {
                    double a = i * Math.PI * 2 / 14 + t * 0.006 * (i % 2 == 0 ? 1 : -1), r = 6 + (i % 3) * 3;
                    float y = (1 + (i % 5) * 1.8f + Mth.sin(t * 0.04f + i) * 0.4f) * rise;
                    float x = (float) (Math.cos(a) * r), z = (float) (Math.sin(a) * r);
                    block(pose, buffers, Blocks.WHITE_WOOL.defaultBlockState(), x, y, z, 3.2f, 0.9f, 2.4f, i * 25, 0);
                    block(pose, buffers, Blocks.SNOW_BLOCK.defaultBlockState(), x + 0.6f, y + 0.6f, z, 1.8f, 0.8f, 1.6f, i * 25, 0);
                }
            }
        }
        pose.popPose();
        weapons(d, el, t, rise, pose, buffers);
    }

    /** Cópias gigantes das armas do elemento, cravadas de ponta no chão em volta (e girando devagar no ar, no Ar). */
    private static void weapons(DomainEntity d, SpellElement el, float t, float rise, PoseStack pose, MultiBufferSource buffers)
    {
        java.util.List<ArcaneWeapon> own = java.util.Arrays.stream(ArcaneWeapon.values()).filter(w -> w.element == el).toList();
        int n = 8;
        for (int i = 0; i < n; i++)
        {
            ArcaneWeapon w = own.get(i % own.size());
            double a = i * Math.PI * 2 / n + Math.PI / n;
            float r = 12.2f, x = (float) Math.cos(a) * r, z = (float) Math.sin(a) * r;
            pose.pushPose();
            pose.translate(x, el == SpellElement.AIR ? 4 + Mth.sin(t * 0.05f + i) : 3.2f * rise - 1.5f, z);
            pose.mulPose(Axis.YP.rotation((float) -a + Mth.HALF_PI));
            pose.mulPose(Axis.XP.rotationDegrees(el == SpellElement.AIR ? t * 2 + i * 40 : 180 + 12 * (i % 2 == 0 ? 1 : -1)));
            pose.scale(3.4f * rise + 0.01f, 3.4f * rise + 0.01f, 3.4f * rise + 0.01f);
            pose.translate(0, -0.6, 0);
            WeaponModels.render(w, pose, buffers, LIGHT, OverlayTexture.NO_OVERLAY, t, 0.6f, false);
            pose.popPose();
        }
    }

    /** Coluna em pé de altura h, subindo do chão conforme "rise". */
    private static void column(PoseStack pose, MultiBufferSource buffers, BlockState s, float x, float z, float w, float h, float rise)
    {
        block(pose, buffers, s, x, -h * (1 - rise), z, w, h, w, 0, 0);
    }

    /** Um bloco esticado: base centrada em (x, y, z), tamanho (sx, sy, sz), girado em Y e depois em Z. */
    private static void block(PoseStack pose, MultiBufferSource buffers, BlockState s, float x, float y, float z, float sx, float sy, float sz, float yaw, float roll)
    {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(Axis.YP.rotationDegrees(yaw));
        pose.mulPose(Axis.ZP.rotationDegrees(roll));
        pose.scale(sx, sy, sz);
        pose.translate(-0.5, 0, -0.5);
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(s, pose, buffers, LIGHT, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }

    /** Um cubo de lado "size" centrado em (x, y, z), girado nos três eixos. */
    private static void cube(PoseStack pose, MultiBufferSource buffers, BlockState s, float x, float y, float z, float size, float ry, float rx, float rz)
    {
        pose.pushPose();
        pose.translate(x, y, z);
        pose.mulPose(Axis.YP.rotationDegrees(ry));
        pose.mulPose(Axis.XP.rotationDegrees(rx));
        pose.mulPose(Axis.ZP.rotationDegrees(rz));
        pose.scale(size, size, size);
        pose.translate(-0.5, -0.5, -0.5);
        Minecraft.getInstance().getBlockRenderer().renderSingleBlock(s, pose, buffers, LIGHT, OverlayTexture.NO_OVERLAY);
        pose.popPose();
    }
}
