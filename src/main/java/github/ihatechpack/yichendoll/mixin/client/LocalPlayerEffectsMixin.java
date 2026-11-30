package github.ihatechpack.yichendoll.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.ihatechpack.yichendoll.client.PortalVisualState;
import github.ihatechpack.yichendoll.common.doll.DollEffectProtection;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.effect.MobEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerEffectsMixin implements PortalVisualState.Access {
    @Unique private final PortalVisualState yichendoll$portalVisuals = new PortalVisualState();

    @Override
    public PortalVisualState yichendoll$portalVisualState() { return yichendoll$portalVisuals; }

    @ModifyExpressionValue(method = "handleNetherPortalClient",
            at = @At(value = "FIELD", target = "Lnet/minecraft/client/player/LocalPlayer;isInsidePortal:Z", ordinal = 0))
    private boolean yichendoll$trackPortal(boolean inside) {
        yichendoll$portalVisuals.tick(inside);
        return inside;
    }

    @WrapOperation(method = {"aiStep", "canStartSprinting"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/player/LocalPlayer;hasEffect(Lnet/minecraft/world/effect/MobEffect;)Z"))
    private boolean yichendoll$allowSprint(LocalPlayer player, MobEffect effect, Operation<Boolean> original) {
        return original.call(player, effect) && !DollEffectProtection.ignores(player, effect);
    }
}
