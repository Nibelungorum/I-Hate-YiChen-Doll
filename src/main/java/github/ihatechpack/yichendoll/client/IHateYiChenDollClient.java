package github.ihatechpack.yichendoll.client;

import github.ihatechpack.yichendoll.IHateYiChenDoll;
import github.ihatechpack.yichendoll.client.render.shield.BudaiShieldLayer;
import github.ihatechpack.yichendoll.client.render.wings.CosmicWingsLayer;
import github.ihatechpack.yichendoll.client.render.wings.QuantumWingsLayer;
import github.ihatechpack.yichendoll.client.shader.BudaiShieldShaders;
import github.ihatechpack.yichendoll.client.shader.CosmicWingsShaders;
import github.ihatechpack.yichendoll.client.shader.QuantumWingsShaders;
import github.ihatechpack.yichendoll.integration.curios.client.CuriosClientBridge;
import net.minecraftforge.eventbus.api.IEventBus;
import github.ihatechpack.yichendoll.common.doll.DollTooltips;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * @description: TODO
 * @author: HowXu
 * @date: 2026/1/11 14:31
 */
public class IHateYiChenDollClient {

    public static void initialize() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        DollTooltips.setShiftDown(Screen::hasShiftDown);
        modBus.addListener(CuriosClientBridge.get()::addEntityLayers);
        modBus.addListener(BudaiShieldLayer::register);
        modBus.addListener(CosmicWingsLayer::register);
        modBus.addListener(QuantumWingsLayer::register);
        modBus.addListener(BudaiShieldShaders::registerShaders);
        modBus.addListener(CosmicWingsShaders::registerShaders);
        modBus.addListener(QuantumWingsShaders::registerShaders);
        modBus.addListener(CosmicWingsShaders::onAtlasStitched);
    }

}
