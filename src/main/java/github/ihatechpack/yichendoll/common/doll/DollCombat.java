package github.ihatechpack.yichendoll.common.doll;

import github.ihatechpack.yichendoll.IHateYiChenDoll;
import github.ihatechpack.yichendoll.registry.ModAttributes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;

/** Applies outgoing damage, vanilla post-hit cooldown, and final incoming damage reduction. */
@EventBusSubscriber(modid = IHateYiChenDoll.MOD_ID)
public final class DollCombat {
    private DollCombat() {}

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void outgoing(LivingHurtEvent event) {
        if (event.getSource().getEntity() instanceof ServerPlayer player
                && player != event.getEntity() && event.getAmount() > 0) {
            double bonus = player.getAttributeValue(ModAttributes.ALL_DAMAGE.get());
            if (bonus > 0) event.setAmount((float) Math.min(Float.MAX_VALUE, event.getAmount() + bonus));
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void incoming(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;
        double reduction = player.getAttributeValue(ModAttributes.DAMAGE_REDUCTION.get());
        if (reduction > 0) {
            event.setAmount((float) Math.max(0, event.getAmount() * (1 - Math.min(100, reduction) / 100)));
        }
    }
}
