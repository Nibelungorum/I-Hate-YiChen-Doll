package github.ihatechpack.yichendoll.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.ihatechpack.yichendoll.client.DollVisuals;
import github.ihatechpack.yichendoll.common.doll.DollEffectProtection;
import net.minecraftforge.client.gui.overlay.VanillaGuiOverlay;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = VanillaGuiOverlay.class, remap = false)
public abstract class GuiEffectsMixin {
    @WrapOperation(method = "lambda$static$4", at = @At(remap = true, value = "FIELD",
            target = "Lnet/minecraft/client/player/LocalPlayer;oSpinningEffectIntensity:F"))
    private static float yichendoll$previousPortal(LocalPlayer player, Operation<Float> original) {
        return DollVisuals.spinning(player, true, original.call(player));
    }

    @WrapOperation(method = "lambda$static$4", at = @At(remap = true, value = "FIELD",
            target = "Lnet/minecraft/client/player/LocalPlayer;spinningEffectIntensity:F"))
    private static float yichendoll$currentPortal(LocalPlayer player, Operation<Float> original) {
        return DollVisuals.spinning(player, false, original.call(player));
    }

    @WrapOperation(method = "lambda$static$4", at = @At(remap = true, value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/world/effect/MobEffect;)Z"))
    private static boolean yichendoll$normalPortalOverlay(LocalPlayer player, MobEffect effect,
            Operation<Boolean> original) {
        return original.call(player, effect) && !DollEffectProtection.ignores(player, effect);
    }
}
