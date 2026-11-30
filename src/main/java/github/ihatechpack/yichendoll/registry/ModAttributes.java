package github.ihatechpack.yichendoll.registry;

import github.ihatechpack.yichendoll.IHateYiChenDoll;
import java.util.UUID;
import java.nio.charset.StandardCharsets;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

/** The modifier system owns values; damage hooks only implement their combat semantics. */
@EventBusSubscriber(modid = IHateYiChenDoll.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public final class ModAttributes {
    public static final DeferredRegister<Attribute> REGISTER =
            DeferredRegister.create(Registries.ATTRIBUTE, IHateYiChenDoll.MOD_ID);
    public static final RegistryObject<Attribute> ALL_DAMAGE = register("all_damage", Integer.MAX_VALUE);
    public static final RegistryObject<Attribute> INVULNERABILITY_TICKS = register("invulnerability_ticks", Integer.MAX_VALUE);
    public static final RegistryObject<Attribute> DAMAGE_REDUCTION = register("damage_reduction", 100);

    private ModAttributes() {}

    private static RegistryObject<Attribute> register(String name, double max) {
        return REGISTER.register(name, () -> new RangedAttribute(
                "attribute.ihateyichendoll." + name, 0, 0, max).setSyncable(true));
    }

    @SubscribeEvent
    public static void addPlayerAttributes(EntityAttributeModificationEvent event) {
        event.add(EntityType.PLAYER, ALL_DAMAGE.get());
        event.add(EntityType.PLAYER, INVULNERABILITY_TICKS.get());
        event.add(EntityType.PLAYER, DAMAGE_REDUCTION.get());
    }

    public static void update(ServerPlayer player, Attribute type, ResourceLocation name, double amount) {
        var attribute = player.getAttribute(type);
        if (attribute == null) return;
        UUID id = UUID.nameUUIDFromBytes(name.toString().getBytes(StandardCharsets.UTF_8));
        var previous = attribute.getModifier(id);
        if (amount <= 0 || !Double.isFinite(amount)) {
            if (previous != null) attribute.removeModifier(id);
        } else if (previous == null || Double.compare(previous.getAmount(), amount) != 0) {
            if (previous != null) attribute.removeModifier(id);
            attribute.addTransientModifier(new AttributeModifier(id, name.toString(), amount, AttributeModifier.Operation.ADDITION));
        }
    }
}
