package github.ihatechpack.yichendoll.mixin.client;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import github.ihatechpack.yichendoll.common.doll.DollEffectProtection;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogRendererEffectsMixin {
    // In 1.20.1 the priority list contains only blindness and darkness.
    @Inject(method = "getPriorityFogFunction", at = @At("HEAD"), cancellable = true)
    private static void yichendoll$skipPotionFog(Entity entity, float partialTick,
            CallbackInfoReturnable<?> result) {
        if (entity instanceof LivingEntity living && DollEffectProtection.isWearing(living, "yuanxi_19_new")) {
            result.setReturnValue(null);
        }
    }

    @WrapOperation(method = "setupColor", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/world/effect/MobEffect;)Z"))
    private static boolean yichendoll$nightVisionUnaffected(LivingEntity entity, MobEffect effect,
            Operation<Boolean> original) {
        return original.call(entity, effect) && !DollEffectProtection.ignores(entity, effect);
    }
}
