package github.ihatechpack.yichendoll.mixin.common;

import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Slice;

@Mixin(Attributes.class)
public abstract class MaxHealthAttributeMixin {
    @ModifyArg(method = "<clinit>", index = 3,
            slice = @Slice(to = @At(value = "FIELD", target = "Lnet/minecraft/world/entity/ai/attributes/Attributes;MAX_HEALTH:Lnet/minecraft/world/entity/ai/attributes/Attribute;")),
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/ai/attributes/RangedAttribute;<init>(Ljava/lang/String;DDD)V"))
    private static double yichendoll$healthCeiling(double existingMax) {
        return Math.max(existingMax, Integer.MAX_VALUE);
    }
}
