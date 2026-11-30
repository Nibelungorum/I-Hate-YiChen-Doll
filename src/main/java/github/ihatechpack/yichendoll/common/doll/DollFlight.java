package github.ihatechpack.yichendoll.common.doll;

import net.minecraft.server.level.ServerPlayer;

/** Only revoke mayfly when this doll granted it, never creative or spectator flight. */
public final class DollFlight {
    private static final String GRANTED = "ihateyichendoll:granted_flight";
    private DollFlight() {}

    public static void updatePermission(ServerPlayer player, boolean equipped) {
        var abilities = player.getAbilities();
        var data = player.getPersistentData();
        if (equipped && !abilities.mayfly) {
            abilities.mayfly = true;
            data.putBoolean(GRANTED, true);
            player.onUpdateAbilities();
        } else if (!equipped && data.getBoolean(GRANTED)) {
            data.remove(GRANTED);
            if (!player.isCreative() && !player.isSpectator()) {
                abilities.mayfly = false;
                abilities.flying = false;
                player.onUpdateAbilities();
            }
        }
    }
}
