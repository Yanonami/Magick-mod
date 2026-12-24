package com.yanonami.magick.client;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderType;

/** Tipos de render próprios. Estende RenderType só para enxergar os "pedaços" de estado protegidos. */
public final class MagickRenderTypes extends RenderType
{
    /**
     * Energia: só cor, soma luz ao que está atrás (aditivo), sem esconder nada atrás de si
     * (não grava profundidade) e visível dos dois lados.
     */
    public static final RenderType ENERGY = create("magick_energy", DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.QUADS, 8192, false, true,
            CompositeState.builder()
                    .setShaderState(RENDERTYPE_LIGHTNING_SHADER)
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));

    /** Casca: só cor, translúcida (escurece o que está atrás), sem gravar profundidade, dos dois lados. */
    public static final RenderType SHELL = create("magick_shell", DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.QUADS, 8192, false, true,
            CompositeState.builder()
                    .setShaderState(RENDERTYPE_LIGHTNING_SHADER)
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .createCompositeState(false));

    private MagickRenderTypes(String name, VertexFormat format, VertexFormat.Mode mode, int bufferSize,
                              boolean crumbling, boolean sort, Runnable setup, Runnable clear)
    {
        super(name, format, mode, bufferSize, crumbling, sort, setup, clear);
    }
}
