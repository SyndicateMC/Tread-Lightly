package com.syndicatemc.treadlightly.core.data.server;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

import static net.minecraft.data.recipes.RecipeBuilder.getDefaultRecipeId;
import static net.minecraft.data.recipes.RecipeCategory.*;

public class TLRecipeProvider extends BlueprintRecipeProvider {
    public TLRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(TreadLightly.MOD_ID, output, provider);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
        ShapedRecipeBuilder.shaped(DECORATIONS, TLBlocks.LEAF_LITTER.asItem(), 8)
                .define('B', ItemTags.LEAVES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_leaves", has(ItemTags.LEAVES)).save(output);
        ShapedRecipeBuilder.shaped(DECORATIONS, TLBlocks.PINE_PILE.asItem(), 16)
                .define('B', Items.SPRUCE_LEAVES)
                .pattern("BBB").pattern("B B").pattern("BBB")
                .unlockedBy("has_leaves", has(Items.SPRUCE_LEAVES)).save(output);

        ShapedRecipeBuilder.shaped(DECORATIONS, TLBlocks.BAMBOO_SHOOTS.asItem(), 2)
                .define('B', Items.BAMBOO)
                .pattern("BB")
                .unlockedBy("has_bamboo", has(Items.BAMBOO)).save(output);

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(TLBlocks.LEAF_LITTER), DECORATIONS, new ItemStack(TLBlocks.DRY_LEAF_LITTER), 0.05F, 20)
                .unlockedBy("has_leaf_litter", has(TLBlocks.LEAF_LITTER))
                .save(output, getDefaultRecipeId(TLBlocks.DRY_LEAF_LITTER) + "_from_smelting_" + getDefaultRecipeId(TLBlocks.LEAF_LITTER).getPath());
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(TLBlocks.LEAF_LITTER), DECORATIONS, new ItemStack(TLBlocks.DRY_LEAF_LITTER), 0.05F, 10)
                .unlockedBy("has_leaf_litter", has(TLBlocks.LEAF_LITTER))
                .save(output, getDefaultRecipeId(TLBlocks.DRY_LEAF_LITTER) + "_from_smoking_" + getDefaultRecipeId(TLBlocks.LEAF_LITTER).getPath());

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(Items.SHORT_GRASS), DECORATIONS, new ItemStack(TLBlocks.SHORT_DRY_GRASS), 0.05F, 20)
                .unlockedBy("has_leaf_litter", has(Items.SHORT_GRASS))
                .save(output, getDefaultRecipeId(TLBlocks.SHORT_DRY_GRASS) + "_from_smelting_" + getDefaultRecipeId(Items.SHORT_GRASS).getPath());
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(Items.SHORT_GRASS), DECORATIONS, new ItemStack(TLBlocks.SHORT_DRY_GRASS), 0.05F, 10)
                .unlockedBy("has_leaf_litter", has(Items.SHORT_GRASS))
                .save(output, getDefaultRecipeId(TLBlocks.SHORT_DRY_GRASS) + "_from_smoking_" + getDefaultRecipeId(Items.SHORT_GRASS).getPath());

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(Items.TALL_GRASS), DECORATIONS, new ItemStack(TLBlocks.TALL_DRY_GRASS), 0.05F, 20)
                .unlockedBy("has_leaf_litter", has(Items.TALL_GRASS))
                .save(output, getDefaultRecipeId(TLBlocks.TALL_DRY_GRASS) + "_from_smelting_" + getDefaultRecipeId(Items.TALL_GRASS).getPath());
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(Items.TALL_GRASS), DECORATIONS, new ItemStack(TLBlocks.TALL_DRY_GRASS), 0.05F, 10)
                .unlockedBy("has_leaf_litter", has(Items.TALL_GRASS))
                .save(output, getDefaultRecipeId(TLBlocks.TALL_DRY_GRASS) + "_from_smoking_" + getDefaultRecipeId(Items.TALL_GRASS).getPath());

        ShapedRecipeBuilder.shaped(DECORATIONS, TLItems.HUMUS)
                .define('B', Ingredient.of(TLBlocks.LEAF_LITTER, TLBlocks.DRY_LEAF_LITTER))
                .pattern("BB").pattern("BB")
                .unlockedBy("has_leaf_litter", has(TLBlocks.LEAF_LITTER)).save(output);

        this.conversionRecipe(output, Items.ORANGE_DYE, TLBlocks.MARIGOLD);
    }
}
