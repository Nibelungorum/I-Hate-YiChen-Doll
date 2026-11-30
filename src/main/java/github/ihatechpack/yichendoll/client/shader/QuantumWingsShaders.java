package github.ihatechpack.yichendoll.client.shader;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import github.ihatechpack.yichendoll.Res;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RegisterShadersEvent;

import java.io.IOException;
import net.minecraft.world.inventory.InventoryMenu;

/** Registers the quantum shader used by the wing overlay. */
public final class QuantumWingsShaders {
    static final ResourceLocation STAR_ATLAS = InventoryMenu.BLOCK_ATLAS;

    private static ShaderInstance shader;
    private static ShaderInstance baseShader;

    private QuantumWingsShaders() {}

    static ShaderInstance shader() {
        return shader;
    }

    static ShaderInstance baseShader() {
        return baseShader;
    }

    public static void registerShaders(RegisterShadersEvent event) {
        try {
            event.registerShader(new ShaderInstance(event.getResourceProvider(),
                    Res.rl("quantum_wings"), DefaultVertexFormat.NEW_ENTITY),
                    instance -> shader = instance);
            event.registerShader(new ShaderInstance(event.getResourceProvider(),
                    Res.rl("quantum_wings_base"), DefaultVertexFormat.NEW_ENTITY),
                    instance -> baseShader = instance);
        } catch (IOException exception) {
            throw new RuntimeException("Failed to register quantum wings shader", exception);
        }
    }
}
