package github.ihatechpack.yichendoll.common.doll;

import github.ihatechpack.yichendoll.integration.curios.CuriosBridge;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;

/** Snapshot on the dying entity: Curios may empty its slots before the player respawns. */
public final class DollKeepInventory {
    private static final String KEY = "ihateyichendoll:keep_inventory_on_death";
    public static final String RULE_READ = "Lnet/minecraft/world/level/GameRules;getBoolean(Lnet/minecraft/world/level/GameRules$Key;)Z";

    private DollKeepInventory() {}

    public static void snapshot(ServerPlayer player) {
        if (!CuriosBridge.get().activeStacks(player, "m_xm_").isEmpty()) {
            player.getPersistentData().putBoolean(KEY, true);
        } else {
            player.getPersistentData().remove(KEY);
        }
    }

    public static boolean protectedDeath(LivingEntity entity) {
        return entity instanceof ServerPlayer player && player.getPersistentData().getBoolean(KEY);
    }
}
