package github.ihatechpack.yichendoll.integration.curios.client.loaded;

import github.ihatechpack.yichendoll.integration.curios.client.CuriosClientBridge;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.client.event.EntityRenderersEvent;

/** Client-only renderer registration, selected only when Curios is installed. */
public final class LoadedCuriosClientBridge implements CuriosClientBridge {
    @Override
    public boolean hasHeadDoll(LivingEntity entity) {
        return !DollItemRenderer.headDoll(entity).isEmpty();
    }

    @Override
    public void addEntityLayers(EntityRenderersEvent.AddLayers event) {
        if (event.getSkin("default") instanceof PlayerRenderer renderer) {
            renderer.addLayer(new DollItemRenderer<>(renderer, event.getContext().getItemInHandRenderer()));
        }
        if (event.getSkin("slim") instanceof PlayerRenderer renderer) {
            renderer.addLayer(new DollItemRenderer<>(renderer, event.getContext().getItemInHandRenderer()));
        }
    }
}
