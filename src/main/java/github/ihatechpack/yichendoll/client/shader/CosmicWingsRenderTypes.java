package github.ihatechpack.yichendoll.client.shader;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import github.ihatechpack.yichendoll.Res;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;

/** Render passes for the textured, cosmic and additive-glow wing layers. */
public final class CosmicWingsRenderTypes extends RenderStateShard {
    private static final ResourceLocation WING_TEXTURE = Res.rl("textures/entity/cosmic_wings.png");
    private static final ResourceLocation GLOW_TEXTURE = Res.rl("textures/entity/cosmic_wings_glow.png");

    public static final RenderType BASE = RenderType.create(
            Res.rl("cosmic_wings_base").toString(), DefaultVertexFormat.NEW_ENTITY,
            VertexFormat.Mode.QUADS, 1536, true, false,
            RenderType.CompositeState.builder()
                    .setShaderState(RENDERTYPE_ARMOR_CUTOUT_NO_CULL_SHADER)
                    .setTextureState(new TextureStateShard(WING_TEXTURE, false, false))
                    .setTransparencyState(NO_TRANSPARENCY)
                    .setCullState(NO_CULL)
                    .setLightmapState(LIGHTMAP)
                    .setOverlayState(OVERLAY)
                    .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .createCompositeState(false));

    public static final RenderType COSMIC = RenderType.create(
            Res.rl("cosmic_wings").toString(), DefaultVertexFormat.NEW_ENTITY,
            VertexFormat.Mode.QUADS, 2097152, true, false,
            RenderType.CompositeState.builder()
                    .setShaderState(new ShaderStateShard(CosmicWingsShaders::shader))
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setLightmapState(LIGHTMAP)
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setWriteMaskState(COLOR_WRITE)
                    .setCullState(NO_CULL)
                    .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                    .setTextureState(BLOCK_SHEET)
                    .createCompositeState(false));

    public static final RenderType GLOW = RenderType.create(
            Res.rl("cosmic_wings_glow").toString(), DefaultVertexFormat.NEW_ENTITY,
            VertexFormat.Mode.QUADS, 2097152, true, false,
            RenderType.CompositeState.builder()
                    .setShaderState(POSITION_COLOR_TEX_LIGHTMAP_SHADER)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setTransparencyState(LIGHTNING_TRANSPARENCY)
                    .setCullState(NO_CULL)
                    .setLayeringState(VIEW_OFFSET_Z_LAYERING)
                    .setTextureState(new TextureStateShard(GLOW_TEXTURE, false, false))
                    .createCompositeState(false));

    private CosmicWingsRenderTypes() { super("", () -> {}, () -> {}); }
}
