package github.ihatechpack.yichendoll.registry;


import github.ihatechpack.yichendoll.IHateYiChenDoll;
import github.ihatechpack.yichendoll.Res;
import github.ihatechpack.yichendoll.common.item.BudaiDollItem;
import github.ihatechpack.yichendoll.common.item.ItemDoll;
import github.ihatechpack.yichendoll.common.item.MeNetworkDollItem;
import github.ihatechpack.yichendoll.common.item.MXmDollItem;
import github.ihatechpack.yichendoll.common.item.MXmFreeDollItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.LinkedHashMap;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * @description: TODO
 * @author: HowXu
 * @date: 2026/1/11 13:26
 */
public class ModItems {

    private static final DeferredRegister<Item> REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, IHateYiChenDoll.MOD_ID);
    public static final LinkedHashMap<String, RegistryObject<Item>> ITEMS = new LinkedHashMap<>();

    public static void register(IEventBus bus) {
        DollRegistery.DOLLS.forEach(doll -> {
            ITEMS.put(doll.id(), REGISTER.register(doll.id(), () -> createDoll(doll)));
        });
        // Arrays.stream(Res.howxu).forEach(str -> {
        //     ITEMS.put(str, REGISTER.register(str, () -> new ItemDoll(ModBlocks.BLOCKS.get(str).get(),2,3)));
        // });
        // Arrays.stream(Res.hualeibao).forEach(str -> {
        //     ITEMS.put(str, REGISTER.register(str, () -> new ItemDoll(ModBlocks.BLOCKS.get(str).get(),1,1)));
        // });
        // Arrays.stream(Res.yichens).forEach(str -> {
        //     ITEMS.put(str, REGISTER.register(str, () -> new ItemDoll(ModBlocks.BLOCKS.get(str).get(),2,2)));
        // });
        // Arrays.stream(Res.tech_guys).forEach(str -> {
        //     ITEMS.put(str, REGISTER.register(str, () -> new ItemDoll(ModBlocks.BLOCKS.get(str).get(),1,0)));
        // });
        // Arrays.stream(Res.specials).forEach(str -> {
        //     ITEMS.put(str, REGISTER.register(str, () -> new ItemDoll(ModBlocks.BLOCKS.get(str).get(),2,1)));
        // });
        REGISTER.register(bus);
    }

    private static ItemDoll createDoll(DollRegistery.Doll doll) {
        var block = ModBlocks.BLOCKS.get(doll.id()).get();
        return switch (doll.id()) {
            case "m_xm_" -> new MXmDollItem(block, doll.level());
            case "m_xm_free" -> new MXmFreeDollItem(block, doll.level());
            case "budai" -> new BudaiDollItem(block, doll.level());
            case "budai_see_u", "yuanxi_19" -> new MeNetworkDollItem(block, doll.level());
            default -> new ItemDoll(block, doll.level());
        };
    }
}
