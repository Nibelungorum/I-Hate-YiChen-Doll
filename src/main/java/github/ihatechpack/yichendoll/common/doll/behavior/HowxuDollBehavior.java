package github.ihatechpack.yichendoll.common.doll.behavior;

import github.ihatechpack.yichendoll.api.doll.DollBehavior;
import github.ihatechpack.yichendoll.api.doll.DollContext;
import github.ihatechpack.yichendoll.common.doll.DollFlight;

public final class HowxuDollBehavior implements DollBehavior {
    public static final HowxuDollBehavior INSTANCE = new HowxuDollBehavior();

    private HowxuDollBehavior() {}

    @Override
    public void onEquip(DollContext context) {
        DollFlight.updatePermission(context.player(), true);
    }

    @Override
    public void onUnequip(DollContext context) {
        DollFlight.updatePermission(context.player(), false);
    }

    @Override
    public void tick(DollContext context) {
        DollFlight.updatePermission(context.player(), true);
    }
}
