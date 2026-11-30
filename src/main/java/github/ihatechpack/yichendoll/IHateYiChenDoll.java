package github.ihatechpack.yichendoll;

import com.mojang.logging.LogUtils;
import github.ihatechpack.yichendoll.registry.ModCreativeTab;
import github.ihatechpack.yichendoll.registry.ModSounds;
import github.ihatechpack.yichendoll.registry.ModBlocks;
import github.ihatechpack.yichendoll.registry.ModItems;
import github.ihatechpack.yichendoll.datagen.DataGenRegistration;
import github.ihatechpack.yichendoll.integration.curios.CuriosBridge;
import github.ihatechpack.yichendoll.integration.ae2.AE2Bridge;
import github.ihatechpack.yichendoll.registry.ModAttributes;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import org.slf4j.Logger;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.api.distmarker.Dist;
import github.ihatechpack.yichendoll.client.IHateYiChenDollClient;

/**
 * @description: TODO
 * @author: HowXu
 * @date: 2026/1/11 13:08
 */
@Mod(IHateYiChenDoll.MOD_ID)
public final class IHateYiChenDoll {
    public static final String MOD_ID = "ihateyichendoll";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static IHateYiChenDoll instance;

    public IHateYiChenDoll(){
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
        // single instance mode
        instance = this;
        // common reg
        ModAttributes.REGISTER.register(modBus);
        ModBlocks.register(modBus);
        ModItems.register(modBus);
        ModCreativeTab.REGISTER.register(modBus);
        ModSounds.REGISTER.register(modBus);
        DataGenRegistration.init(modBus);
        DistExecutor.safeRunWhenOn(Dist.CLIENT,
                () -> IHateYiChenDollClient::initialize);
        modBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            CuriosBridge.get().commonSetup();
            AE2Bridge.get().initialize();
        }));
    }
}
