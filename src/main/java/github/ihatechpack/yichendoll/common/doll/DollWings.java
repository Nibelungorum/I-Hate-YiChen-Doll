package github.ihatechpack.yichendoll.common.doll;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

import java.util.List;
import java.util.Locale;

/** Shared persistent visibility and vanilla dye behavior for dolls that provide wings. */
public final class DollWings {
    private DollWings() {}

    public static boolean isVisible(ItemStack stack) {
        return stack.getTag() == null || !stack.getTag().contains("WingsVisible") || stack.getTag().getBoolean("WingsVisible");
    }

    public static int themeColor(ItemStack stack) {
        return stack.getTagElement("display") != null && stack.getTagElement("display").contains("color")
                ? stack.getTagElement("display").getInt("color") & 0xFFFFFF : 0xFFFFFF;
    }

    public static InteractionResultHolder<ItemStack> toggle(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!level.isClientSide()) {
            boolean visible = !isVisible(stack);
            stack.getOrCreateTag().putBoolean("WingsVisible", visible);
            Component state = Component.translatable("message.ihateyichendoll.cosmic_wings."
                    + (visible ? "enabled" : "disabled"))
                    .withStyle(visible ? ChatFormatting.GREEN : ChatFormatting.RED);
            player.displayClientMessage(Component.translatable(
                    "message.ihateyichendoll.cosmic_wings.render").append(state), true);
        }
        return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
    }

    public static void appendHoverText(ItemStack stack, List<Component> lines) {
        boolean visible = isVisible(stack);
        Component state = Component.translatable("message.ihateyichendoll.cosmic_wings."
                + (visible ? "enabled" : "disabled"))
                .withStyle(visible ? ChatFormatting.GREEN : ChatFormatting.RED);
        lines.add(Component.translatable("message.ihateyichendoll.cosmic_wings.render").append(state));

        int themeColor = themeColor(stack);
        Component color = stack.getTagElement("display") != null && stack.getTagElement("display").contains("color")
                ? Component.literal(String.format(Locale.ROOT, "#%06X", themeColor))
                        .withStyle(Style.EMPTY.withColor(themeColor))
                : Component.translatable("tooltip.ihateyichendoll.cosmic_wings.undyed");
        lines.add(Component.translatable("tooltip.ihateyichendoll.cosmic_wings.theme").append(color));
    }
}
