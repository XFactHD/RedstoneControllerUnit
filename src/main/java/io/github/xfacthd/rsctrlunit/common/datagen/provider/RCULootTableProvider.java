package io.github.xfacthd.rsctrlunit.common.datagen.provider;

import io.github.xfacthd.rsctrlunit.common.RCUContent;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;

import java.util.List;
import java.util.Set;

public final class RCULootTableProvider {
    public static LootTableProvider create() {
        return new LootTableProvider(Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(RCUBlockLootSubProvider::new, LootContextParamSets.BLOCK)
        ));
    }

    private static final class RCUBlockLootSubProvider extends BlockLootSubProvider {
        private RCUBlockLootSubProvider(LootTableSubProvider.Context context) {
            super(Set.of(), FeatureFlags.DEFAULT_FLAGS, context);
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return List.of(
                    RCUContent.BLOCK_CONTROLLER.value(),
                    RCUContent.BLOCK_ADC.value(),
                    RCUContent.BLOCK_DAC.value()
            );
        }

        @Override
        protected void generate() {
            dropSelf(RCUContent.BLOCK_CONTROLLER.value());
            dropSelf(RCUContent.BLOCK_ADC.value());
            dropSelf(RCUContent.BLOCK_DAC.value());
        }
    }

    private RCULootTableProvider() { }
}
