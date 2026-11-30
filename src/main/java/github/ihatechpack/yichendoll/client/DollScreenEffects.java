package github.ihatechpack.yichendoll.client;

import github.ihatechpack.yichendoll.IHateYiChenDoll;
import github.ihatechpack.yichendoll.common.doll.DollEffectProtection;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.client.event.RenderBlockScreenEffectEvent;

@EventBusSubscriber(modid = IHateYiChenDoll.MOD_ID, value = Dist.CLIENT)
public final class DollScreenEffects {
    private DollScreenEffects() {}

    @SubscribeEvent
    public static void onScreenEffect(RenderBlockScreenEffectEvent event) {
        if (event.getOverlayType() == RenderBlockScreenEffectEvent.OverlayType.FIRE
                && DollEffectProtection.isWearing(event.getPlayer(), "cnansz")) {
            event.setCanceled(true);
        }
    }
}
