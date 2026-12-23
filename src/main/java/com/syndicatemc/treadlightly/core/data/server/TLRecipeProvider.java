package com.syndicatemc.treadlightly.core.data.server;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.TLBlockFamilies;
import com.syndicatemc.treadlightly.core.other.TLConditions;
import com.syndicatemc.treadlightly.core.other.TLConstants;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import com.teamabnormals.blueprint.core.data.server.BlueprintRecipeProvider;
import com.teamabnormals.clayworks.core.data.server.ClayworksRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.BlockFamily.Variant;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;
import net.neoforged.neoforge.common.conditions.NotCondition;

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
        this.conversionRecipe(output, Items.RED_DYE, TLBlocks.ROSE);
        this.conversionRecipe(output, Items.MAGENTA_DYE, TLBlocks.ECHINACEA, null, 2);

        stoneSmeltingRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlocks.COBBLED_ANDESITE.get(), Items.ANDESITE);
        generateRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_ANDESITE_FAMILY);
        stonecutterRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_ANDESITE_FAMILY);
        stoneSmeltingRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlocks.COBBLED_DIORITE.get(), Items.DIORITE);
        generateRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_DIORITE_FAMILY);
        stonecutterRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_DIORITE_FAMILY);
        stoneSmeltingRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlocks.COBBLED_GRANITE.get(), Items.GRANITE);
        generateRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_GRANITE_FAMILY);
        stonecutterRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_GRANITE_FAMILY);
        stoneSmeltingRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlocks.COBBLED_MALACHITE.get(), TLBlocks.MALACHITE);
        generateRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_MALACHITE_FAMILY);
        stonecutterRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_MALACHITE_FAMILY);
        stoneSmeltingRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlocks.COBBLED_TUFF.get(), Items.TUFF);
        generateRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_TUFF_FAMILY);
        stonecutterRecipes(output.withConditions(TLConditions.COBBLED_STONES), TLBlockFamilies.COBBLED_TUFF_FAMILY);

        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, Items.COBBLESTONE)
                .define('B', TLBlocks.PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_pebbles", has(TLBlocks.PEBBLES)).save(output, getModConversionRecipeName(Items.COBBLESTONE, TLBlocks.PEBBLES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.PEBBLES, 4)
                .requires(Items.COBBLESTONE)
                .unlockedBy("has_cobbled_andesite", has(Items.COBBLESTONE)).save(output);

        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.COBBLED_ANDESITE)
                .define('B', TLBlocks.ANDESITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_andesite_pebbles", has(TLBlocks.ANDESITE_PEBBLES)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.ANDESITE_PEBBLES, 4)
                .requires(TLBlocks.COBBLED_ANDESITE)
                .unlockedBy("has_cobbled_andesite", has(TLBlocks.COBBLED_ANDESITE)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, Items.ANDESITE)
                .define('B', TLBlocks.ANDESITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_andesite_pebbles", has(TLBlocks.ANDESITE_PEBBLES)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getModConversionRecipeName(Items.ANDESITE, TLBlocks.ANDESITE_PEBBLES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.ANDESITE_PEBBLES, 4)
                .requires(Items.ANDESITE)
                .unlockedBy("has_andesite", has(Items.ANDESITE)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getDefaultRecipeId(TLBlocks.ANDESITE_PEBBLES) + "_alt");

        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.COBBLED_DIORITE)
                .define('B', TLBlocks.DIORITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_diorite_pebbles", has(TLBlocks.DIORITE_PEBBLES)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.DIORITE_PEBBLES, 4)
                .requires(TLBlocks.COBBLED_DIORITE)
                .unlockedBy("has_cobbled_diorite", has(TLBlocks.COBBLED_DIORITE)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, Items.DIORITE)
                .define('B', TLBlocks.DIORITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_diorite_pebbles", has(TLBlocks.DIORITE_PEBBLES)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getModConversionRecipeName(Items.DIORITE, TLBlocks.DIORITE_PEBBLES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.DIORITE_PEBBLES, 4)
                .requires(Items.DIORITE)
                .unlockedBy("has_diorite", has(Items.DIORITE)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getDefaultRecipeId(TLBlocks.DIORITE_PEBBLES) + "_alt");

        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.COBBLED_GRANITE)
                .define('B', TLBlocks.GRANITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_granite_pebbles", has(TLBlocks.GRANITE_PEBBLES)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.GRANITE_PEBBLES, 4)
                .requires(TLBlocks.COBBLED_GRANITE)
                .unlockedBy("has_cobbled_granite", has(TLBlocks.COBBLED_GRANITE)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, Items.GRANITE)
                .define('B', TLBlocks.GRANITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_granite_pebbles", has(TLBlocks.GRANITE_PEBBLES)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getModConversionRecipeName(Items.GRANITE, TLBlocks.GRANITE_PEBBLES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.GRANITE_PEBBLES, 4)
                .requires(Items.GRANITE)
                .unlockedBy("has_granite", has(Items.GRANITE)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getDefaultRecipeId(TLBlocks.GRANITE_PEBBLES) + "_alt");

        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.COBBLED_MALACHITE)
                .define('B', TLBlocks.MALACHITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_malachite_pebbles", has(TLBlocks.MALACHITE_PEBBLES)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.MALACHITE_PEBBLES, 4)
                .requires(TLBlocks.COBBLED_MALACHITE)
                .unlockedBy("has_cobbled_malachite", has(TLBlocks.COBBLED_MALACHITE)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, Items.ANDESITE)
                .define('B', TLBlocks.MALACHITE_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_malachite_pebbles", has(TLBlocks.MALACHITE_PEBBLES)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getModConversionRecipeName(TLBlocks.MALACHITE, TLBlocks.MALACHITE_PEBBLES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.MALACHITE_PEBBLES, 4)
                .requires(TLBlocks.MALACHITE)
                .unlockedBy("has_malachite", has(TLBlocks.MALACHITE)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getDefaultRecipeId(TLBlocks.MALACHITE_PEBBLES) + "_alt");

        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.COBBLED_TUFF)
                .define('B', TLBlocks.TUFF_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_tuff_pebbles", has(TLBlocks.TUFF_PEBBLES)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.TUFF_PEBBLES, 4)
                .requires(TLBlocks.COBBLED_TUFF)
                .unlockedBy("has_cobbled_tuff", has(TLBlocks.COBBLED_TUFF)).save(output.withConditions(TLConditions.COBBLED_STONES));
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, Items.TUFF)
                .define('B', TLBlocks.TUFF_PEBBLES)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_tuff_pebbles", has(TLBlocks.TUFF_PEBBLES)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getModConversionRecipeName(Items.TUFF, TLBlocks.TUFF_PEBBLES));
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.TUFF_PEBBLES, 4)
                .requires(Items.TUFF)
                .unlockedBy("has_tuff", has(Items.TUFF)).save(output.withConditions(new NotCondition(TLConditions.COBBLED_STONES)), getDefaultRecipeId(TLBlocks.TUFF_PEBBLES) + "_alt");

        generateRecipes(output, TLBlockFamilies.ANDESITE_BRICK_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.ANDESITE_BRICK_FAMILY);
        generateRecipes(output, TLBlockFamilies.ANDESITE_TILE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.ANDESITE_TILE_FAMILY, TLBlocks.ANDESITE_BRICKS);
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.ANDESITE_BRICK_FAMILY, Items.ANDESITE, Items.POLISHED_ANDESITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.ANDESITE_BRICKS)
                .define('B', Items.POLISHED_ANDESITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_polished_andesite", has(Items.POLISHED_ANDESITE)).save(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))));
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.ANDESITE_TILE_FAMILY, Items.ANDESITE, Items.POLISHED_ANDESITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.ANDESITE_TILES)
                .define('B', TLBlocks.ANDESITE_BRICKS)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_andesite_bricks", has(TLBlocks.ANDESITE_BRICKS)).save(output);
        stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), TLBlockFamilies.ANDESITE_BRICK_FAMILY, TLBlocks.COBBLED_ANDESITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.ANDESITE_BRICKS)
                .define('B', TLBlocks.COBBLED_ANDESITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_cobbled_andesite", has(TLBlocks.COBBLED_ANDESITE)).save(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), getDefaultRecipeId(TLBlocks.ANDESITE_BRICKS) + "_alt");
        stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), TLBlockFamilies.ANDESITE_TILE_FAMILY, TLBlocks.COBBLED_ANDESITE);

        generateRecipes(output, TLBlockFamilies.DIORITE_BRICK_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.DIORITE_BRICK_FAMILY);
        generateRecipes(output, TLBlockFamilies.DIORITE_TILE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.DIORITE_TILE_FAMILY, TLBlocks.DIORITE_BRICKS);
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.DIORITE_BRICK_FAMILY, Items.DIORITE, Items.POLISHED_DIORITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.DIORITE_BRICKS)
                .define('B', Items.POLISHED_DIORITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_polished_diorite", has(Items.POLISHED_DIORITE)).save(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))));
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.DIORITE_TILE_FAMILY, Items.DIORITE, Items.POLISHED_DIORITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.DIORITE_TILES)
                .define('B', TLBlocks.DIORITE_BRICKS)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_diorite_bricks", has(TLBlocks.DIORITE_BRICKS)).save(output);
        stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), TLBlockFamilies.DIORITE_BRICK_FAMILY, TLBlocks.COBBLED_DIORITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.DIORITE_BRICKS)
                .define('B', TLBlocks.COBBLED_DIORITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_cobbled_diorite", has(TLBlocks.COBBLED_DIORITE)).save(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), getDefaultRecipeId(TLBlocks.DIORITE_BRICKS) + "_alt");
        stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), TLBlockFamilies.DIORITE_TILE_FAMILY, TLBlocks.COBBLED_DIORITE);

        generateRecipes(output, TLBlockFamilies.GRANITE_BRICK_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.GRANITE_BRICK_FAMILY);
        generateRecipes(output, TLBlockFamilies.GRANITE_TILE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.GRANITE_TILE_FAMILY, TLBlocks.GRANITE_BRICKS);
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.GRANITE_BRICK_FAMILY, Items.GRANITE, Items.POLISHED_GRANITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.GRANITE_BRICKS)
                .define('B', Items.POLISHED_GRANITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_polished_granite", has(Items.POLISHED_GRANITE)).save(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))));
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.GRANITE_TILE_FAMILY, Items.GRANITE, Items.POLISHED_GRANITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.GRANITE_TILES)
                .define('B', TLBlocks.GRANITE_BRICKS)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_granite_bricks", has(TLBlocks.GRANITE_BRICKS)).save(output);
        stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), TLBlockFamilies.GRANITE_BRICK_FAMILY, TLBlocks.COBBLED_GRANITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.GRANITE_BRICKS)
                .define('B', TLBlocks.COBBLED_GRANITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_cobbled_granite", has(TLBlocks.COBBLED_GRANITE)).save(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), getDefaultRecipeId(TLBlocks.GRANITE_BRICKS) + "_alt");
        stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS), TLConditions.COBBLED_STONES), TLBlockFamilies.GRANITE_TILE_FAMILY, TLBlocks.COBBLED_GRANITE);

        generateRecipes(output, TLBlockFamilies.MALACHITE_BRICK_FAMILY);
        generateRecipes(output, TLBlockFamilies.MALACHITE_TILE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.MALACHITE_BRICK_FAMILY, TLBlocks.MALACHITE, TLBlocks.POLISHED_MALACHITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.MALACHITE_BRICKS)
                .define('B', TLBlocks.POLISHED_MALACHITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_polished_malachite", has(TLBlocks.POLISHED_MALACHITE)).save(output);
        stonecutterRecipes(output, TLBlockFamilies.MALACHITE_TILE_FAMILY, TLBlocks.MALACHITE, TLBlocks.POLISHED_MALACHITE, TLBlocks.MALACHITE_BRICKS);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.MALACHITE_TILES)
                .define('B', TLBlocks.MALACHITE_BRICKS)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_malachite_bricks", has(TLBlocks.MALACHITE_BRICKS)).save(output);

        generateRecipes(output, TLBlockFamilies.MALACHITE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.MALACHITE_FAMILY);
        generateRecipes(output, TLBlockFamilies.POLISHED_MALACHITE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.POLISHED_MALACHITE_FAMILY, TLBlocks.MALACHITE);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.POLISHED_MALACHITE)
                .define('B', TLBlocks.MALACHITE)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_malachite", has(TLBlocks.MALACHITE)).save(output);
        ShapelessRecipeBuilder.shapeless(BUILDING_BLOCKS, TLBlocks.MALACHITE, 2)
                .requires(Items.CALCITE).requires(Items.RAW_COPPER_BLOCK)
                .unlockedBy("has_calcite", has(Items.CALCITE)).unlockedBy("has_copper", has(Items.RAW_COPPER))
                .save(output);

        generateRecipes(output, TLBlockFamilies.TUFF_TILE_FAMILY);
        stonecutterRecipes(output, TLBlockFamilies.TUFF_TILE_FAMILY, Blocks.POLISHED_TUFF, Blocks.TUFF_BRICKS);
        stonecutterRecipesNoBase(output.withConditions(new NotCondition(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS))), TLBlockFamilies.TUFF_TILE_FAMILY, Blocks.TUFF);
        //stonecutterRecipesNoBase(output.withConditions(new ModLoadedCondition(TLConstants.CAVERNS_AND_CHASMS)), TLBlockFamilies.TUFF_TILE_FAMILY, CCBlocks.SCHIST);
        ShapedRecipeBuilder.shaped(BUILDING_BLOCKS, TLBlocks.TUFF_TILES)
                .define('B', Blocks.TUFF_BRICKS)
                .pattern("BB").pattern("BB")
                .unlockedBy("has_tuff_bricks", has(Blocks.TUFF_BRICKS)).save(output);
    }

    public void stonecutterRecipes(RecipeOutput output, BlockFamily family, ItemLike... inputs) {
        for (ItemLike input : inputs) {
            stonecutterRecipe(output, BUILDING_BLOCKS, family.getBaseBlock(), input);
            stonecutterRecipe(output, BUILDING_BLOCKS, family.get(Variant.STAIRS), input);
            stonecutterRecipe(output, BUILDING_BLOCKS, family.get(Variant.SLAB), input, 2);
            stonecutterRecipe(output, DECORATIONS, family.get(Variant.WALL), input);
        }
        stonecutterRecipe(output, BUILDING_BLOCKS, family.get(Variant.STAIRS), family.getBaseBlock());
        stonecutterRecipe(output, BUILDING_BLOCKS, family.get(Variant.SLAB), family.getBaseBlock(), 2);
        stonecutterRecipe(output, DECORATIONS, family.get(Variant.WALL), family.getBaseBlock());
    }

//    public void altStonecutterRecipes(RecipeOutput output, BlockFamily family, ItemLike... inputs) {
//        for (ItemLike input : inputs) {
//            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.getBaseBlock()).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.getBaseBlock(), input) + "_stonecutting_alt");
//            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.get(Variant.STAIRS)).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.get(Variant.STAIRS), input) + "_stonecutting_alt");
//            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.get(Variant.SLAB), 2).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.get(Variant.SLAB), input) + "_stonecutting_alt");
//            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.get(Variant.WALL)).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.get(Variant.WALL), input) + "_stonecutting_alt");
//        }
//        SingleItemRecipeBuilder.stonecutting(Ingredient.of(family.getBaseBlock()), BUILDING_BLOCKS, family.get(Variant.STAIRS)).unlockedBy(getHasName(family.getBaseBlock()), has(family.getBaseBlock())).save(output, this.getModConversionRecipeName(family.get(Variant.STAIRS), family.getBaseBlock()) + "_stonecutting_alt");
//        SingleItemRecipeBuilder.stonecutting(Ingredient.of(family.getBaseBlock()), BUILDING_BLOCKS, family.get(Variant.SLAB), 2).unlockedBy(getHasName(family.getBaseBlock()), has(family.getBaseBlock())).save(output, this.getModConversionRecipeName(family.get(Variant.SLAB), family.getBaseBlock()) + "_stonecutting_alt");
//        SingleItemRecipeBuilder.stonecutting(Ingredient.of(family.getBaseBlock()), BUILDING_BLOCKS, family.get(Variant.WALL)).unlockedBy(getHasName(family.getBaseBlock()), has(family.getBaseBlock())).save(output, this.getModConversionRecipeName(family.get(Variant.WALL), family.getBaseBlock()) + "_stonecutting_alt");
//    }

    public void stonecutterRecipesNoBase(RecipeOutput output, BlockFamily family, ItemLike... inputs) {
        for (ItemLike input : inputs) {
            stonecutterRecipe(output, BUILDING_BLOCKS, family.getBaseBlock(), input);
            stonecutterRecipe(output, BUILDING_BLOCKS, family.get(Variant.STAIRS), input);
            stonecutterRecipe(output, BUILDING_BLOCKS, family.get(Variant.SLAB), input, 2);
            stonecutterRecipe(output, DECORATIONS, family.get(Variant.WALL), input);
        }
    }

    public void altStonecutterRecipesNoBase(RecipeOutput output, BlockFamily family, ItemLike... inputs) {
        for (ItemLike input : inputs) {
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.getBaseBlock()).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.getBaseBlock(), input) + "_stonecutting_alt");
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.get(Variant.STAIRS)).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.get(Variant.STAIRS), input) + "_stonecutting_alt");
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.get(Variant.SLAB), 2).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.get(Variant.SLAB), input) + "_stonecutting_alt");
            SingleItemRecipeBuilder.stonecutting(Ingredient.of(input), BUILDING_BLOCKS, family.get(Variant.WALL)).unlockedBy(getHasName(input), has(input)).save(output, this.getModConversionRecipeName(family.get(Variant.WALL), input) + "_stonecutting_alt");
        }
    }

    public void stoneSmeltingRecipes(RecipeOutput output, ItemLike input, ItemLike result) {
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(input), BUILDING_BLOCKS, result, 0.1F, 200).unlockedBy("has_stone", has(input)).save(output, getModConversionRecipeName(result, input) + "_smelting");
        ClayworksRecipeProvider.bakingRecipe(output, BUILDING_BLOCKS, input, result, 0.1F, 100, TreadLightly.MOD_ID);
    }
}
