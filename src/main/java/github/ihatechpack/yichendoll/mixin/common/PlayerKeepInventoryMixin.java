package github.ihatechpack.yichendoll.mixin.common;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import github.ihatechpack.yichendoll.common.doll.DollKeepInventory;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Player.class)
public abstract class PlayerKeepInventoryMixin {
    @ModifyExpressionValue(method = {"dropEquipment", "getBaseExperienceReward"},
            at = @At(value = "INVOKE", target = DollKeepInventory.RULE_READ), require = 2)
    private boolean yichendoll$keepDeathLoot(boolean original) {
        return original || DollKeepInventory.protectedDeath((Player) (Object) this);
    }
}
