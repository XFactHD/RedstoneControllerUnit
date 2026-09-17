package io.github.xfacthd.rsctrlunit.common.datagen.provider;

import io.github.xfacthd.rsctrlunit.common.RCUContent;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

public final class RCURecipeProvider extends RecipeProvider {
    public RCURecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    @Override
    protected void buildRecipes() {
        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, RCUContent.BLOCK_CONTROLLER.value())
                .pattern("DRD")
                .pattern("RCR")
                .pattern("SRS")
                .define('D', Tags.Items.DUSTS_REDSTONE)
                .define('R', Items.REPEATER)
                .define('C', Items.COMPARATOR)
                .define('S', Items.STONE_SLAB)
                .unlockedBy("has_comparator", has(Items.COMPARATOR))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, RCUContent.ITEM_MEMORY_CARD.value())
                .pattern(" TD")
                .pattern("TGT")
                .pattern("DTD")
                .define('T', Items.REDSTONE_TORCH)
                .define('D', Tags.Items.DUSTS_REDSTONE)
                .define('G', Tags.Items.INGOTS_GOLD)
                .unlockedBy("has_redstone", has(Tags.Items.DUSTS_REDSTONE))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, RCUContent.ITEM_PROGRAMMER.value())
                .pattern("III")
                .pattern("ICI")
                .pattern("III")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('C', RCUContent.ITEM_MEMORY_CARD.value())
                .unlockedBy("has_memory_card", has(RCUContent.ITEM_MEMORY_CARD.value()))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, RCUContent.BLOCK_ADC.value())
                .pattern("RID")
                .pattern("SCS")
                .define('D', Tags.Items.DUSTS_REDSTONE)
                .define('I', Tags.Items.INGOTS_GOLD)
                .define('R', Items.REPEATER)
                .define('C', Items.COMPARATOR)
                .define('S', Items.STONE_SLAB)
                .unlockedBy("has_comparator", has(Items.COMPARATOR))
                .save(output);

        ShapedRecipeBuilder.shaped(items, RecipeCategory.REDSTONE, RCUContent.BLOCK_DAC.value())
                .pattern("RID")
                .pattern("SCS")
                .define('D', Tags.Items.DUSTS_REDSTONE)
                .define('I', Tags.Items.INGOTS_COPPER)
                .define('R', Items.REPEATER)
                .define('C', Items.COMPARATOR)
                .define('S', Items.STONE_SLAB)
                .unlockedBy("has_comparator", has(Items.COMPARATOR))
                .save(output);
    }
}
