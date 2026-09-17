package io.github.xfacthd.rsctrlunit.common.datagen;

import io.github.xfacthd.rsctrlunit.RedstoneControllerUnit;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUBlockStateProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUBlockTagsProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUItemModelProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCULanguageProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCULootTableProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCURecipeProvider;
import io.github.xfacthd.rsctrlunit.common.datagen.provider.RCUSpriteSourceProvider;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeProvider;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@Mod(value = RedstoneControllerUnit.MOD_ID, dist = Dist.CLIENT)
public final class GeneratorHandler {
    public GeneratorHandler(IEventBus modBus) {
        modBus.addListener(GeneratorHandler::onGatherData);
    }

    private static void onGatherData(final GatherDataEvent.Client event) {
        event.createReloadableRegistryObjects(
                new RegistrySetBuilder()
                        .add(RecipeProvider.asBootstrap(RCURecipeProvider::new))
                        .add(Registries.LOOT_TABLE, RCULootTableProvider.create())
        );

        event.createProvider(RCUSpriteSourceProvider::new);
        event.createProvider(RCUBlockStateProvider::new);
        event.createProvider(RCUItemModelProvider::new);
        event.createProvider(RCULanguageProvider::new);

        event.createProvider(RCUBlockTagsProvider::new);
    }
}
