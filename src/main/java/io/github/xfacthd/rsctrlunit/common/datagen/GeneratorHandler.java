package io.github.xfacthd.rsctrlunit.common.datagen;

import io.github.xfacthd.rsctrlunit.RedstoneControllerUnit;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUBlockStateProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUBlockTagsProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUItemModelProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCULanguageProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUBlockLootSubProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCURecipeProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUSpriteSourceProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@Mod(value = RedstoneControllerUnit.MOD_ID, dist = Dist.CLIENT)
public final class GeneratorHandler {
    public GeneratorHandler(IEventBus modBus) {
        modBus.addListener(GeneratorHandler::onGatherDataRegistries);
        modBus.addListener(GeneratorHandler::onGatherData);
    }

    private static void onGatherDataRegistries(GatherDataRegistryEntriesEvent event) {
        event.recipe(RCURecipeProvider::new)
                .lootTable(RCUBlockLootSubProvider.create());
    }

    private static void onGatherData(final GatherDataEvent.Client event) {
        event.createProvider(RCUSpriteSourceProvider::new);
        event.createProvider(RCUBlockStateProvider::new);
        event.createProvider(RCUItemModelProvider::new);
        event.createProvider(RCULanguageProvider::new);

        event.createProvider(RCUBlockTagsProvider::new);
    }
}
