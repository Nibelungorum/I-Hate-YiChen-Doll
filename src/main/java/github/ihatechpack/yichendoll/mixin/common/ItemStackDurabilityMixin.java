package github.ihatechpack.yichendoll.mixin.common;

import github.ihatechpack.yichendoll.common.doll.DollRuntime;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackDurabilityMixin {
    @Inject(method = "hurtAndBreak", at = @At("HEAD"), cancellable = true)
    private void yichendoll$protectDurability(int damage, LivingEntity owner, Consumer<?> broken, CallbackInfo ci) {
        if (damage <= 0 || !(owner instanceof ServerPlayer player) || !DollRuntime.isWearing(player, "qingjiao")) return;
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            if (player.getInventory().getItem(i) == (Object) this) { ci.cancel(); return; }
        }
    }
}
