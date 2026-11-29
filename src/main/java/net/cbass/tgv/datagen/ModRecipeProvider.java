package net.cbass.tgv.datagen;

import net.cbass.tgv.block.ModBlocks;
import net.cbass.tgv.item.ModItemGroups;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CraftingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.data.server.recipe.StonecuttingRecipeJsonBuilder;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.StonecuttingRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void generate(RecipeExporter exporter) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.COBWEB)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_BLOCK)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "polished_bug_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_BUG_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_STAIRS)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "polished_bug_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "polished_bug_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_SLAB, 2)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "polished_bug_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "polished_bug_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_BUG_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_WALL)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "polished_bug_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_BUG_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "polished_bug_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_BUG_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "bug_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "bug_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.BUG_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "bug_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "bug_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter, "bug_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "bug_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "bug_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter, "bug_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.BUG_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "bug_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "bug_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.BUG_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter, "bug_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BUG_GEM_BRICKS, Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COBWEB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BUG_GEM_BRICKS)
                .criterion(hasItem(Items.COBWEB), conditionsFromItem(Items.COBWEB))
                .offerTo(exporter, "bug_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BUG_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_BUG_GEM_BLOCK))
                .offerTo(exporter, "bug_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.BUG_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_BUG_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.BUG_GEM_BRICKS), conditionsFromItem(ModBlocks.BUG_GEM_BRICKS))
                .offerTo(exporter, "bug_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_BUG_SMELT = List.of(ModBlocks.POLISHED_BUG_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_BUG_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_BUG_GEM_BLOCK, 0.1f, 200, "smooth_bug_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_BUG_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_BUG_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .offerTo(exporter, "smooth_bug_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_BUG_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_BUG_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .offerTo(exporter, "smooth_bug_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_BUG_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_BUG_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_BUG_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_BUG_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_BUG_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_BUG_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_BUG_GEM_BLOCK))
                .offerTo(exporter, "smooth_bug_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.ECHO_SHARD)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_BLOCK)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "polished_dark_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_DARK_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_STAIRS)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "polished_dark_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "polished_dark_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_SLAB, 2)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "polished_dark_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "polished_dark_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_DARK_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_WALL)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "polished_dark_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DARK_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "polished_dark_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_DARK_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "dark_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "dark_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.DARK_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "dark_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "dark_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter, "dark_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "dark_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "dark_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter, "dark_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.DARK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "dark_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "dark_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DARK_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter, "dark_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DARK_GEM_BRICKS, Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ECHO_SHARD), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DARK_GEM_BRICKS)
                .criterion(hasItem(Items.ECHO_SHARD), conditionsFromItem(Items.ECHO_SHARD))
                .offerTo(exporter, "dark_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DARK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DARK_GEM_BLOCK))
                .offerTo(exporter, "dark_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DARK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DARK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.DARK_GEM_BRICKS), conditionsFromItem(ModBlocks.DARK_GEM_BRICKS))
                .offerTo(exporter, "dark_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_DARK_SMELT = List.of(ModBlocks.POLISHED_DARK_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_DARK_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DARK_GEM_BLOCK, 0.1f, 200, "smooth_dark_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_DARK_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DARK_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .offerTo(exporter, "smooth_dark_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DARK_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DARK_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .offerTo(exporter, "smooth_dark_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_DARK_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_DARK_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_DARK_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_DARK_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_DARK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_DARK_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DARK_GEM_BLOCK))
                .offerTo(exporter, "smooth_dark_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.DRAGON_EGG)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_BLOCK)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "polished_dragon_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_DRAGON_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_STAIRS)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "polished_dragon_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "polished_dragon_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_SLAB, 2)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "polished_dragon_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "polished_dragon_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_DRAGON_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_WALL)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "polished_dragon_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_DRAGON_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "polished_dragon_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_DRAGON_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "dragon_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "dragon_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.DRAGON_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "dragon_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "dragon_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter, "dragon_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "dragon_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "dragon_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter, "dragon_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.DRAGON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "dragon_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "dragon_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.DRAGON_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter, "dragon_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DRAGON_GEM_BRICKS, Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRAGON_EGG), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DRAGON_GEM_BRICKS)
                .criterion(hasItem(Items.DRAGON_EGG), conditionsFromItem(Items.DRAGON_EGG))
                .offerTo(exporter, "dragon_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DRAGON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "dragon_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.DRAGON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_DRAGON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.DRAGON_GEM_BRICKS), conditionsFromItem(ModBlocks.DRAGON_GEM_BRICKS))
                .offerTo(exporter, "dragon_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_DRAGON_SMELT = List.of(ModBlocks.POLISHED_DRAGON_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_DRAGON_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DRAGON_GEM_BLOCK, 0.1f, 200, "smooth_dragon_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_DRAGON_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DRAGON_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "smooth_dragon_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DRAGON_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_DRAGON_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "smooth_dragon_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_DRAGON_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_DRAGON_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_DRAGON_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_DRAGON_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_DRAGON_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_DRAGON_GEM_BLOCK))
                .offerTo(exporter, "smooth_dragon_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.COPPER_BULB)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "polished_electric_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_ELECTRIC_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_STAIRS)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "polished_electric_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "polished_electric_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_SLAB, 2)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "polished_electric_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "polished_electric_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_WALL)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "polished_electric_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ELECTRIC_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "polished_electric_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "electric_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "electric_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.ELECTRIC_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "electric_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "electric_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter, "electric_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "electric_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "electric_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter, "electric_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.ELECTRIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "electric_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "electric_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ELECTRIC_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter, "electric_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ELECTRIC_GEM_BRICKS, Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.COPPER_BULB), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ELECTRIC_GEM_BRICKS)
                .criterion(hasItem(Items.COPPER_BULB), conditionsFromItem(Items.COPPER_BULB))
                .offerTo(exporter, "electric_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ELECTRIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "electric_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ELECTRIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ELECTRIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.ELECTRIC_GEM_BRICKS), conditionsFromItem(ModBlocks.ELECTRIC_GEM_BRICKS))
                .offerTo(exporter, "electric_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_ELECTRIC_SMELT = List.of(ModBlocks.POLISHED_ELECTRIC_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_ELECTRIC_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK, 0.1f, 200, "smooth_electric_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_ELECTRIC_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ELECTRIC_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "smooth_electric_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ELECTRIC_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ELECTRIC_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "smooth_electric_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_ELECTRIC_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_ELECTRIC_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_ELECTRIC_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_ELECTRIC_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_ELECTRIC_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ELECTRIC_GEM_BLOCK))
                .offerTo(exporter, "smooth_electric_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.AMETHYST_BLOCK)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_BLOCK)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "polished_fairy_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_FAIRY_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_STAIRS)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "polished_fairy_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "polished_fairy_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_SLAB, 2)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "polished_fairy_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "polished_fairy_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_FAIRY_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_WALL)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "polished_fairy_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FAIRY_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "polished_fairy_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_FAIRY_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "fairy_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "fairy_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.FAIRY_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "fairy_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "fairy_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter, "fairy_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "fairy_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "fairy_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter, "fairy_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.FAIRY_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "fairy_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "fairy_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FAIRY_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter, "fairy_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FAIRY_GEM_BRICKS, Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.AMETHYST_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FAIRY_GEM_BRICKS)
                .criterion(hasItem(Items.AMETHYST_BLOCK), conditionsFromItem(Items.AMETHYST_BLOCK))
                .offerTo(exporter, "fairy_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FAIRY_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "fairy_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FAIRY_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FAIRY_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FAIRY_GEM_BRICKS), conditionsFromItem(ModBlocks.FAIRY_GEM_BRICKS))
                .offerTo(exporter, "fairy_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_FAIRY_SMELT = List.of(ModBlocks.POLISHED_FAIRY_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_FAIRY_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FAIRY_GEM_BLOCK, 0.1f, 200, "smooth_fairy_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_FAIRY_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FAIRY_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "smooth_fairy_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FAIRY_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FAIRY_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "smooth_fairy_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FAIRY_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_FAIRY_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_FAIRY_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_FAIRY_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FAIRY_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FAIRY_GEM_BLOCK))
                .offerTo(exporter, "smooth_fairy_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.LEATHER)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_BLOCK)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "polished_fighting_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_FIGHTING_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_STAIRS)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "polished_fighting_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "polished_fighting_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_SLAB, 2)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "polished_fighting_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "polished_fighting_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_FIGHTING_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_WALL)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "polished_fighting_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIGHTING_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "polished_fighting_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_FIGHTING_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "fighting_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "fighting_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.FIGHTING_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "fighting_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "fighting_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter, "fighting_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "fighting_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "fighting_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter, "fighting_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.FIGHTING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "fighting_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "fighting_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIGHTING_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter, "fighting_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIGHTING_GEM_BRICKS, Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.LEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIGHTING_GEM_BRICKS)
                .criterion(hasItem(Items.LEATHER), conditionsFromItem(Items.LEATHER))
                .offerTo(exporter, "fighting_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIGHTING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "fighting_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIGHTING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIGHTING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FIGHTING_GEM_BRICKS), conditionsFromItem(ModBlocks.FIGHTING_GEM_BRICKS))
                .offerTo(exporter, "fighting_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_FIGHTING_SMELT = List.of(ModBlocks.POLISHED_FIGHTING_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_FIGHTING_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK, 0.1f, 200, "smooth_fighting_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_FIGHTING_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIGHTING_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "smooth_fighting_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIGHTING_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIGHTING_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "smooth_fighting_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FIGHTING_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_FIGHTING_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_FIGHTING_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_FIGHTING_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FIGHTING_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIGHTING_GEM_BLOCK))
                .offerTo(exporter, "smooth_fighting_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.FIRE_CHARGE)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_BLOCK)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "polished_fire_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_FIRE_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_STAIRS)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "polished_fire_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "polished_fire_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_SLAB, 2)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "polished_fire_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "polished_fire_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_FIRE_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_WALL)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "polished_fire_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FIRE_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "polished_fire_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_FIRE_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "fire_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "fire_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.FIRE_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "fire_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "fire_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter, "fire_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "fire_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "fire_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter, "fire_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.FIRE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "fire_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "fire_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FIRE_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter, "fire_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIRE_GEM_BRICKS, Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FIRE_CHARGE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIRE_GEM_BRICKS)
                .criterion(hasItem(Items.FIRE_CHARGE), conditionsFromItem(Items.FIRE_CHARGE))
                .offerTo(exporter, "fire_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIRE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FIRE_GEM_BLOCK))
                .offerTo(exporter, "fire_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FIRE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FIRE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FIRE_GEM_BRICKS), conditionsFromItem(ModBlocks.FIRE_GEM_BRICKS))
                .offerTo(exporter, "fire_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_FIRE_SMELT = List.of(ModBlocks.POLISHED_FIRE_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_FIRE_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIRE_GEM_BLOCK, 0.1f, 200, "smooth_fire_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_FIRE_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIRE_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .offerTo(exporter, "smooth_fire_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIRE_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FIRE_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .offerTo(exporter, "smooth_fire_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FIRE_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_FIRE_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_FIRE_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_FIRE_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FIRE_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FIRE_GEM_BLOCK))
                .offerTo(exporter, "smooth_fire_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.FEATHER)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_BLOCK)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "polished_flying_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_FLYING_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_STAIRS)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "polished_flying_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "polished_flying_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_SLAB, 2)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "polished_flying_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "polished_flying_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_FLYING_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_WALL)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "polished_flying_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_FLYING_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "polished_flying_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_FLYING_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "flying_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "flying_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.FLYING_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "flying_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "flying_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter, "flying_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "flying_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "flying_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter, "flying_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.FLYING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "flying_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "flying_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.FLYING_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter, "flying_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FLYING_GEM_BRICKS, Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FEATHER), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FLYING_GEM_BRICKS)
                .criterion(hasItem(Items.FEATHER), conditionsFromItem(Items.FEATHER))
                .offerTo(exporter, "flying_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FLYING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_FLYING_GEM_BLOCK))
                .offerTo(exporter, "flying_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.FLYING_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_FLYING_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.FLYING_GEM_BRICKS), conditionsFromItem(ModBlocks.FLYING_GEM_BRICKS))
                .offerTo(exporter, "flying_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_FLYING_SMELT = List.of(ModBlocks.POLISHED_FLYING_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_FLYING_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FLYING_GEM_BLOCK, 0.1f, 200, "smooth_flying_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_FLYING_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FLYING_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .offerTo(exporter, "smooth_flying_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FLYING_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_FLYING_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .offerTo(exporter, "smooth_flying_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FLYING_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_FLYING_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_FLYING_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_FLYING_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_FLYING_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_FLYING_GEM_BLOCK))
                .offerTo(exporter, "smooth_flying_chiseled_stonecutter");


        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.SOUL_SOIL)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_BLOCK)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "polished_ghost_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_GHOST_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_STAIRS)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "polished_ghost_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "polished_ghost_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_SLAB, 2)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "polished_ghost_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "polished_ghost_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_GHOST_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_WALL)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "polished_ghost_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GHOST_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "polished_ghost_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_GHOST_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "ghost_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "ghost_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.GHOST_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "ghost_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "ghost_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter, "ghost_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "ghost_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "ghost_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter, "ghost_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.GHOST_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "ghost_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "ghost_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GHOST_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter, "ghost_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GHOST_GEM_BRICKS, Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.SOUL_SOIL), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GHOST_GEM_BRICKS)
                .criterion(hasItem(Items.SOUL_SOIL), conditionsFromItem(Items.SOUL_SOIL))
                .offerTo(exporter, "ghost_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GHOST_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GHOST_GEM_BLOCK))
                .offerTo(exporter, "ghost_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GHOST_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GHOST_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.GHOST_GEM_BRICKS), conditionsFromItem(ModBlocks.GHOST_GEM_BRICKS))
                .offerTo(exporter, "ghost_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_GHOST_SMELT = List.of(ModBlocks.POLISHED_GHOST_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_GHOST_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GHOST_GEM_BLOCK, 0.1f, 200, "smooth_ghost_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_GHOST_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GHOST_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .offerTo(exporter, "smooth_ghost_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GHOST_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GHOST_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .offerTo(exporter, "smooth_ghost_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_GHOST_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_GHOST_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_GHOST_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_GHOST_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_GHOST_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GHOST_GEM_BLOCK))
                .offerTo(exporter, "smooth_ghost_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.FERN)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_BLOCK)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "polished_grass_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_GRASS_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_STAIRS)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "polished_grass_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "polished_grass_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_SLAB, 2)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "polished_grass_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "polished_grass_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_GRASS_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_WALL)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "polished_grass_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GRASS_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "polished_grass_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_GRASS_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "grass_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "grass_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.GRASS_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "grass_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "grass_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter, "grass_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "grass_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "grass_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter, "grass_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.GRASS_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "grass_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "grass_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GRASS_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter, "grass_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRASS_GEM_BRICKS, Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.FERN), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRASS_GEM_BRICKS)
                .criterion(hasItem(Items.FERN), conditionsFromItem(Items.FERN))
                .offerTo(exporter, "grass_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRASS_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GRASS_GEM_BLOCK))
                .offerTo(exporter, "grass_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GRASS_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GRASS_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.GRASS_GEM_BRICKS), conditionsFromItem(ModBlocks.GRASS_GEM_BRICKS))
                .offerTo(exporter, "grass_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_GRASS_SMELT = List.of(ModBlocks.POLISHED_GRASS_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_GRASS_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GRASS_GEM_BLOCK, 0.1f, 200, "smooth_grass_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_GRASS_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GRASS_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .offerTo(exporter, "smooth_grass_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GRASS_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GRASS_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .offerTo(exporter, "smooth_grass_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_GRASS_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_GRASS_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_GRASS_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_GRASS_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_GRASS_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GRASS_GEM_BLOCK))
                .offerTo(exporter, "smooth_grass_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.DIRT)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_BLOCK)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "polished_ground_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_GROUND_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_STAIRS)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "polished_ground_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "polished_ground_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_SLAB, 2)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "polished_ground_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "polished_ground_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_GROUND_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_WALL)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "polished_ground_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_GROUND_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "polished_ground_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_GROUND_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "ground_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "ground_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.GROUND_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "ground_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "ground_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter, "ground_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "ground_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "ground_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter, "ground_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.GROUND_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "ground_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "ground_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.GROUND_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter, "ground_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GROUND_GEM_BRICKS, Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DIRT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GROUND_GEM_BRICKS)
                .criterion(hasItem(Items.DIRT), conditionsFromItem(Items.DIRT))
                .offerTo(exporter, "ground_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GROUND_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_GROUND_GEM_BLOCK))
                .offerTo(exporter, "ground_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.GROUND_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_GROUND_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.GROUND_GEM_BRICKS), conditionsFromItem(ModBlocks.GROUND_GEM_BRICKS))
                .offerTo(exporter, "ground_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_GROUND_SMELT = List.of(ModBlocks.POLISHED_GROUND_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_GROUND_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GROUND_GEM_BLOCK, 0.1f, 200, "smooth_ground_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_GROUND_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GROUND_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .offerTo(exporter, "smooth_ground_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GROUND_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_GROUND_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .offerTo(exporter, "smooth_ground_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_GROUND_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_GROUND_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_GROUND_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_GROUND_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_GROUND_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_GROUND_GEM_BLOCK))
                .offerTo(exporter, "smooth_ground_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.ICE)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_BLOCK)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "polished_ice_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_ICE_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_STAIRS)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "polished_ice_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "polished_ice_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_SLAB, 2)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "polished_ice_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "polished_ice_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_ICE_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_WALL)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "polished_ice_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ICE_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "polished_ice_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_ICE_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "ice_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "ice_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.ICE_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "ice_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "ice_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter, "ice_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "ice_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "ice_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter, "ice_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.ICE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "ice_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "ice_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ICE_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter, "ice_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ICE_GEM_BRICKS, Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.ICE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ICE_GEM_BRICKS)
                .criterion(hasItem(Items.ICE), conditionsFromItem(Items.ICE))
                .offerTo(exporter, "ice_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ICE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ICE_GEM_BLOCK))
                .offerTo(exporter, "ice_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ICE_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ICE_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.ICE_GEM_BRICKS), conditionsFromItem(ModBlocks.ICE_GEM_BRICKS))
                .offerTo(exporter, "ice_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_ICE_SMELT = List.of(ModBlocks.POLISHED_ICE_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_ICE_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ICE_GEM_BLOCK, 0.1f, 200, "smooth_ice_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_ICE_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ICE_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .offerTo(exporter, "smooth_ice_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ICE_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ICE_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .offerTo(exporter, "smooth_ice_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_ICE_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_ICE_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_ICE_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_ICE_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ICE_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_ICE_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ICE_GEM_BLOCK))
                .offerTo(exporter, "smooth_ice_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.CALCITE)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_BLOCK)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "polished_normal_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_NORMAL_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_STAIRS)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "polished_normal_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "polished_normal_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_SLAB, 2)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "polished_normal_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "polished_normal_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_NORMAL_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_WALL)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "polished_normal_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_NORMAL_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "polished_normal_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_NORMAL_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "normal_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "normal_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.NORMAL_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "normal_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "normal_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter, "normal_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "normal_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "normal_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter, "normal_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.NORMAL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "normal_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "normal_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.NORMAL_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter, "normal_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_NORMAL_GEM_BRICKS, Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CALCITE), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_NORMAL_GEM_BRICKS)
                .criterion(hasItem(Items.CALCITE), conditionsFromItem(Items.CALCITE))
                .offerTo(exporter, "normal_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_NORMAL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "normal_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.NORMAL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_NORMAL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.NORMAL_GEM_BRICKS), conditionsFromItem(ModBlocks.NORMAL_GEM_BRICKS))
                .offerTo(exporter, "normal_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_NORMAL_SMELT = List.of(ModBlocks.POLISHED_NORMAL_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_NORMAL_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_NORMAL_GEM_BLOCK, 0.1f, 200, "smooth_normal_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_NORMAL_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_NORMAL_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "smooth_normal_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_NORMAL_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_NORMAL_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "smooth_normal_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_NORMAL_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_NORMAL_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_NORMAL_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_NORMAL_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_NORMAL_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_NORMAL_GEM_BLOCK))
                .offerTo(exporter, "smooth_normal_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.RED_MUSHROOM)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_BLOCK)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "polished_poison_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_POISON_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_STAIRS)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "polished_poison_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "polished_poison_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_SLAB, 2)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "polished_poison_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "polished_poison_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_POISON_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_WALL)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "polished_poison_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_POISON_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "polished_poison_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_POISON_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "poison_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "poison_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.POISON_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "poison_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "poison_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter, "poison_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "poison_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "poison_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter, "poison_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POISON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "poison_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "poison_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POISON_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter, "poison_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_POISON_GEM_BRICKS, Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.RED_MUSHROOM), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_POISON_GEM_BRICKS)
                .criterion(hasItem(Items.RED_MUSHROOM), conditionsFromItem(Items.RED_MUSHROOM))
                .offerTo(exporter, "poison_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_POISON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_POISON_GEM_BLOCK))
                .offerTo(exporter, "poison_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POISON_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_POISON_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POISON_GEM_BRICKS), conditionsFromItem(ModBlocks.POISON_GEM_BRICKS))
                .offerTo(exporter, "poison_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_POISON_SMELT = List.of(ModBlocks.POLISHED_POISON_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_POISON_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_POISON_GEM_BLOCK, 0.1f, 200, "smooth_poison_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_POISON_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_POISON_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .offerTo(exporter, "smooth_poison_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_POISON_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_POISON_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .offerTo(exporter, "smooth_poison_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_POISON_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_POISON_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_POISON_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_POISON_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_POISON_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_POISON_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_POISON_GEM_BLOCK))
                .offerTo(exporter, "smooth_poison_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.CHORUS_PLANT)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "polished_psychic_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_PSYCHIC_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_STAIRS)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "polished_psychic_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "polished_psychic_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_SLAB, 2)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "polished_psychic_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "polished_psychic_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_WALL)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "polished_psychic_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_PSYCHIC_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "polished_psychic_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "psychic_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "psychic_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.PSYCHIC_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "psychic_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "psychic_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter, "psychic_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "psychic_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "psychic_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter, "psychic_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.PSYCHIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "psychic_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "psychic_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.PSYCHIC_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter, "psychic_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PSYCHIC_GEM_BRICKS, Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.CHORUS_PLANT), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PSYCHIC_GEM_BRICKS)
                .criterion(hasItem(Items.CHORUS_PLANT), conditionsFromItem(Items.CHORUS_PLANT))
                .offerTo(exporter, "psychic_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PSYCHIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "psychic_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.PSYCHIC_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_PSYCHIC_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.PSYCHIC_GEM_BRICKS), conditionsFromItem(ModBlocks.PSYCHIC_GEM_BRICKS))
                .offerTo(exporter, "psychic_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_PSYCHIC_SMELT = List.of(ModBlocks.POLISHED_PSYCHIC_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_PSYCHIC_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK, 0.1f, 200, "smooth_psychic_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_PSYCHIC_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_PSYCHIC_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "smooth_psychic_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_PSYCHIC_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_PSYCHIC_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "smooth_psychic_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_PSYCHIC_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_PSYCHIC_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_PSYCHIC_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_PSYCHIC_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_PSYCHIC_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_PSYCHIC_GEM_BLOCK))
                .offerTo(exporter, "smooth_psychic_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.DRIPSTONE_BLOCK)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_BLOCK)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "polished_rock_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_ROCK_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_STAIRS)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "polished_rock_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "polished_rock_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_SLAB, 2)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "polished_rock_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "polished_rock_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_ROCK_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_WALL)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "polished_rock_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_ROCK_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "polished_rock_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_ROCK_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "rock_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "rock_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.ROCK_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "rock_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "rock_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter, "rock_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "rock_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "rock_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter, "rock_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.ROCK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "rock_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "rock_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.ROCK_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter, "rock_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROCK_GEM_BRICKS, Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.DRIPSTONE_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROCK_GEM_BRICKS)
                .criterion(hasItem(Items.DRIPSTONE_BLOCK), conditionsFromItem(Items.DRIPSTONE_BLOCK))
                .offerTo(exporter, "rock_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROCK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_ROCK_GEM_BLOCK))
                .offerTo(exporter, "rock_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.ROCK_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_ROCK_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.ROCK_GEM_BRICKS), conditionsFromItem(ModBlocks.ROCK_GEM_BRICKS))
                .offerTo(exporter, "rock_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_ROCK_SMELT = List.of(ModBlocks.POLISHED_ROCK_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_ROCK_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROCK_GEM_BLOCK, 0.1f, 200, "smooth_rock_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_ROCK_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROCK_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .offerTo(exporter, "smooth_rock_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROCK_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_ROCK_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .offerTo(exporter, "smooth_rock_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_ROCK_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_ROCK_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_ROCK_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_ROCK_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_ROCK_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_ROCK_GEM_BLOCK))
                .offerTo(exporter, "smooth_rock_chiseled_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.IRON_BLOCK)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_BLOCK)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "polished_steel_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_STEEL_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_STAIRS)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "polished_steel_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "polished_steel_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_SLAB, 2)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "polished_steel_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "polished_steel_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_STEEL_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_WALL)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "polished_steel_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_STEEL_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "polished_steel_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_STEEL_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "steel_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "steel_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.STEEL_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "steel_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "steel_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter, "steel_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "steel_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "steel_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter, "steel_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.STEEL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "steel_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "steel_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.STEEL_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter, "steel_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_STEEL_GEM_BRICKS, Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.IRON_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_STEEL_GEM_BRICKS)
                .criterion(hasItem(Items.IRON_BLOCK), conditionsFromItem(Items.IRON_BLOCK))
                .offerTo(exporter, "steel_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_STEEL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_STEEL_GEM_BLOCK))
                .offerTo(exporter, "steel_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.STEEL_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_STEEL_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.STEEL_GEM_BRICKS), conditionsFromItem(ModBlocks.STEEL_GEM_BRICKS))
                .offerTo(exporter, "steel_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_STEEL_SMELT = List.of(ModBlocks.POLISHED_STEEL_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_STEEL_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STEEL_GEM_BLOCK, 0.1f, 200, "smooth_steel_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_STEEL_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STEEL_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .offerTo(exporter, "smooth_steel_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STEEL_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_STEEL_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .offerTo(exporter, "smooth_steel_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_STEEL_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_STEEL_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_STEEL_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_STEEL_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_STEEL_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_STEEL_GEM_BLOCK))
                .offerTo(exporter, "smooth_steel_chiseled_stonecutter");


        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_BLOCK, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', Items.TUBE_CORAL_BLOCK)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_BLOCK)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "polished_water_block_stonecutter");

        createStairsRecipe(ModBlocks.POLISHED_WATER_GEM_STAIRS, Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_STAIRS)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "polished_water_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "polished_water_stairs_block_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_SLAB, Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_SLAB, 2)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "polished_water_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "polished_water_slab_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.POLISHED_WATER_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_WALL)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "polished_water_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.POLISHED_WATER_GEM_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "polished_water_wall_block_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS, 4)
                .pattern("BB")
                .pattern("BB")
                .input('B', ModBlocks.POLISHED_WATER_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "water_bricks_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "water_bricks_polished_stonecutter");

        createStairsRecipe(ModBlocks.WATER_GEM_BRICKS_STAIRS, Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_STAIRS)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "water_bricks_stairs_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "water_bricks_stairs_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_STAIRS)
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter, "water_bricks_stairs_bricks_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_SLAB, Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS))
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "water_bricks_slab_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "water_bricks_slab_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_SLAB, 2)
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter, "water_bricks_slab_bricks_stonecutter");

        ShapedRecipeJsonBuilder.create(RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_WALL, 6)
                .pattern("BBB")
                .pattern("BBB")
                .input('B', ModBlocks.WATER_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_WALL)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "water_bricks_wall_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "water_bricks_wall_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.WATER_GEM_BRICKS_WALL)
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter, "water_bricks_wall_bricks_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WATER_GEM_BRICKS, Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS_SLAB))
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS_SLAB), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(Items.TUBE_CORAL_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WATER_GEM_BRICKS)
                .criterion(hasItem(Items.TUBE_CORAL_BLOCK), conditionsFromItem(Items.TUBE_CORAL_BLOCK))
                .offerTo(exporter, "water_bricks_chiseled_raw_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.POLISHED_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WATER_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.POLISHED_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.POLISHED_WATER_GEM_BLOCK))
                .offerTo(exporter, "water_bricks_chiseled_polished_stonecutter");
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.WATER_GEM_BRICKS), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_WATER_GEM_BRICKS)
                .criterion(hasItem(ModBlocks.WATER_GEM_BRICKS), conditionsFromItem(ModBlocks.WATER_GEM_BRICKS))
                .offerTo(exporter, "water_bricks_chiseled_bricks_stonecutter");

        List<ItemConvertible> POLISHED_WATER_SMELT = List.of(ModBlocks.POLISHED_WATER_GEM_BLOCK);
        offerSmelting(exporter, POLISHED_WATER_SMELT, RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_WATER_GEM_BLOCK, 0.1f, 200, "smooth_water_gem_block");

        createStairsRecipe(ModBlocks.SMOOTH_WATER_GEM_STAIRS, Ingredient.ofItems(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_WATER_GEM_STAIRS)
                .criterion(hasItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .offerTo(exporter, "smooth_water_stairs_stonecutter");

        createSlabRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_WATER_GEM_SLAB, Ingredient.ofItems(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .criterion(hasItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.SMOOTH_WATER_GEM_SLAB, 2)
                .criterion(hasItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .offerTo(exporter, "smooth_water_slab_stonecutter");

        createChiseledBlockRecipe(RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_WATER_GEM_BLOCK, Ingredient.ofItems(ModBlocks.SMOOTH_WATER_GEM_SLAB))
                .criterion(hasItem(ModBlocks.SMOOTH_WATER_GEM_SLAB), conditionsFromItem(ModBlocks.SMOOTH_WATER_GEM_SLAB))
                .offerTo(exporter);
        StonecuttingRecipeJsonBuilder.createStonecutting(Ingredient.ofItems(ModBlocks.SMOOTH_WATER_GEM_BLOCK), RecipeCategory.BUILDING_BLOCKS, ModBlocks.CHISELED_SMOOTH_WATER_GEM_BLOCK)
                .criterion(hasItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK), conditionsFromItem(ModBlocks.SMOOTH_WATER_GEM_BLOCK))
                .offerTo(exporter, "smooth_water_chiseled_stonecutter");
    }
}
