package github.ihatechpack.yichendoll.mixin.common;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import github.ihatechpack.yichendoll.common.doll.DollKeepInventory;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerPlayer.class)
public abstract class ServerPlayerKeepInventoryMixin {
    @Inject(method = "die", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerPlayer;dropAllDeathLoot(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;)V"))
    private void yichendoll$snapshotDeath(DamageSource cause, CallbackInfo ci) {
        DollKeepInventory.snapshot((ServerPlayer) (Object) this);
    }

    @ModifyExpressionValue(method = "restoreFrom", at = @At(value = "INVOKE", target = DollKeepInventory.RULE_READ))
    private boolean yichendoll$restoreInventory(boolean original, @Local(argsOnly = true) ServerPlayer source) {
        return original || DollKeepInventory.protectedDeath(source);
    }
}
