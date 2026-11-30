package github.ihatechpack.yichendoll.client.shader;

import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ihateyichendoll", value = Dist.CLIENT)
public final class ShaderSmoke {
    @SubscribeEvent
    public static void afterFirstReload(ScreenEvent.Render.Post event) {
        if (Minecraft.getInstance().getOverlay() != null) return;
        if (BudaiShieldShaders.shader() == null || CosmicWingsShaders.shader() == null
                || QuantumWingsShaders.shader() == null || QuantumWingsShaders.baseShader() == null
                || CosmicWingsShaders.wingMask == null) {
            throw new AssertionError("Doll shaders or wing sprites missing after resource reload");
        }
        for (var pass : java.util.List.of(BudaiShieldRenderTypes.ENERGY, CosmicWingsRenderTypes.BASE,
                CosmicWingsRenderTypes.COSMIC, CosmicWingsRenderTypes.GLOW, QuantumWingsRenderTypes.BASE,
                QuantumWingsRenderTypes.QUANTUM)) {
            pass.setupRenderState();
            pass.clearRenderState();
        }
        github.ihatechpack.yichendoll.IHateYiChenDoll.LOGGER.info("Doll client shader smoke passed");
        Minecraft.getInstance().stop();
    }
}
