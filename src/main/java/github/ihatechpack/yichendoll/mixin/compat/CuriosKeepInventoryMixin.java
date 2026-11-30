package github.ihatechpack.yichendoll.mixin.compat;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import github.ihatechpack.yichendoll.common.doll.DollKeepInventory;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;

// Only change the default gamerule input. Curios still resolves config, slot and item overrides.
@Pseudo
@Mixin(targets = "top.theillusivec4.curios.common.event.CuriosEventHandler", remap = false)
public abstract class CuriosKeepInventoryMixin {
    @ModifyExpressionValue(method = "(Lnet/minecraftforge/event/entity/living/LivingDropsEvent;Lnet/minecraft/world/entity/LivingEntity;Ltop/theillusivec4/curios/api/type/capability/ICuriosItemHandler;)V",
            remap = false, at = @At(remap = true, value = "INVOKE", target = DollKeepInventory.RULE_READ))
    private static boolean yichendoll$keepCurios(boolean original, @Local(argsOnly = true) LivingEntity entity) {
        return original || DollKeepInventory.protectedDeath(entity);
    }
}
