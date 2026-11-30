package github.ihatechpack.yichendoll.mixin.compat.ae2lt;

import github.ihatechpack.yichendoll.integration.ae2lt.CelestweaveBypass;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.damagesource.DamageSource;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.moakiee.ae2lt.celestweave.CelestweaveArmorDamageHandler.IncomingDamageResult;

@Mixin(targets = "com.moakiee.ae2lt.celestweave.CelestweaveArmorDamageHandler", remap = false)
public abstract class CelestweaveArmorDamageHandlerMixin {
    @Inject(method = "onIncomingDamage", at = @At("HEAD"), cancellable = true)
    private static void yichendoll$skipMitigation(LivingEntity target,
            DamageSource source, float amount,
            CallbackInfoReturnable<IncomingDamageResult> result) {
        if (CelestweaveBypass.isPiercing(target, source)) {
            result.setReturnValue(new IncomingDamageResult(amount, false));
        }
    }

    @Inject(method = "onPre", at = @At("HEAD"), cancellable = true)
    private static void yichendoll$skipReflect(LivingDamageEvent event, CallbackInfo ci) {
        if (CelestweaveBypass.isPiercing(event.getEntity(), event.getSource())) ci.cancel();
    }
}
