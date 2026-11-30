package github.ihatechpack.yichendoll.datagen;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.data.event.GatherDataEvent;

/**
 * @description: TODO
 * @author: HowXu
 * @date: 2026/1/11 14:49
 */
public class DataGenRegistration {

    public static void init(IEventBus mod){
        mod.addListener(DataGenRegistration::gatherData);
    }

    private static void gatherData(GatherDataEvent event) {
        var generator = event.getGenerator();
        var existingFileHelper = event.getExistingFileHelper();
        var pack = generator.getPackOutput();

        generator.addProvider(event.includeClient(), new BlockStateGenerator(pack, existingFileHelper));
        generator.addProvider(event.includeClient(),new ItemModelGenerator(pack,existingFileHelper));
        generator.addProvider(event.includeServer(),new RecipesGenerator(pack));
        generator.addProvider(event.includeServer(),new LootTableGenerator(pack));
    }
}
