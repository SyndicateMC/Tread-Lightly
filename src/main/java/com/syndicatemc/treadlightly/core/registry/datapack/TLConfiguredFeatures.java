package com.syndicatemc.treadlightly.core.registry.datapack;

import com.syndicatemc.treadlightly.common.block.LitterBlock;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.PinkPetalsBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;

public class TLConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_SHORTER_GRASS = createKey("patch_shorter_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_CUT_GRASS = createKey("patch_cut_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DRY_GRASS = createKey("patch_dry_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> BUSH = createKey("bush");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WHEATGRASS = createKey("wheatgrass");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAF_LITTER = createKey("leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> DRY_LEAF_LITTER = createKey("dry_leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINE_PILE = createKey("pine_pile");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BAMBOO_SHOOTS = createKey("bamboo_shoots");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_SPORE_SPROUTS = createKey("patch_spore_sprouts");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        //grasses
        register(context, PATCH_SHORTER_GRASS, Feature.RANDOM_PATCH,
                FeatureUtils.simpleRandomPatchConfiguration(32,
                        PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.SHORTER_GRASS.get()))
                        )));
        register(context, PATCH_CUT_GRASS, Feature.RANDOM_PATCH,
                FeatureUtils.simpleRandomPatchConfiguration(64,
                        PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.CUT_GRASS.get()))
                        )));
        register(context, PATCH_DRY_GRASS, TLFeatures.DRY_GRASS.get(), FeatureConfiguration.NONE);

        //bush
        register(context, BUSH, Feature.RANDOM_PATCH,
                FeatureUtils.simpleRandomPatchConfiguration(8,
                        PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.BUSH.get())), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.noFluid())
                        )));

        //wheatgrass
        register(context, WHEATGRASS, Feature.RANDOM_PATCH,
                FeatureUtils.simpleRandomPatchConfiguration(5,
                        PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.WHEATGRASS.get())), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.noFluid())
                        )));

//        //leaf litter
//        SimpleWeightedRandomList.Builder<BlockState> leafLitterBuilder = SimpleWeightedRandomList.builder();
//        for (int i = 1; i <= 4; i++) {
//            for (Direction direction : Direction.Plane.HORIZONTAL) {
//                leafLitterBuilder.add(
//                        TLBlocks.LEAF_LITTER.get().defaultBlockState().setValue(LitterBlock.AMOUNT, i).setValue(LitterBlock.FACING, direction), 1
//                );
//            }
//        }
//        register(context, LEAF_LITTER,
//                Feature.FLOWER, new RandomPatchConfiguration(
//                        8, 2, 2, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(leafLitterBuilder)), BlockPredicate.replaceable()
//                )));
//
//        SimpleWeightedRandomList.Builder<BlockState> driedLeafLitterBuilder = SimpleWeightedRandomList.builder();
//        for (int i = 1; i <= 4; i++) {
//            for (Direction direction : Direction.Plane.HORIZONTAL) {
//                driedLeafLitterBuilder.add(
//                        TLBlocks.DRY_LEAF_LITTER.get().defaultBlockState().setValue(LitterBlock.AMOUNT, i).setValue(LitterBlock.FACING, direction), 1
//                );
//            }
//        }
//        register(context, DRY_LEAF_LITTER,
//                Feature.FLOWER, new RandomPatchConfiguration(
//                        4, 2, 2, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(driedLeafLitterBuilder)), BlockPredicate.replaceable()
//                )));
//
//        SimpleWeightedRandomList.Builder<BlockState> pinePileBuilder = SimpleWeightedRandomList.builder();
//        for (int i = 1; i <= 4; i++) {
//            for (Direction direction : Direction.Plane.HORIZONTAL) {
//                pinePileBuilder.add(
//                        TLBlocks.PINE_PILE.get().defaultBlockState().setValue(LitterBlock.AMOUNT, i).setValue(LitterBlock.FACING, direction), 1
//                );
//            }
//        }
//        register(context, PINE_PILE,
//                Feature.FLOWER, new RandomPatchConfiguration(
//                        8, 2, 2, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(pinePileBuilder)), BlockPredicate.replaceable()
//                )));

        register(context, LEAF_LITTER, TLFeatures.LEAF_LITTER.get(), FeatureConfiguration.NONE);
        register(context, DRY_LEAF_LITTER, TLFeatures.DRY_LEAF_LITTER.get(), FeatureConfiguration.NONE);
        register(context, PINE_PILE, TLFeatures.PINE_PILE.get(), FeatureConfiguration.NONE);

        //bamboo shoots
        SimpleWeightedRandomList.Builder<BlockState> shootBuilder = SimpleWeightedRandomList.builder();
        for (int i = 1; i <= 4; i++) {
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                shootBuilder.add(
                        TLBlocks.BAMBOO_SHOOTS.get().defaultBlockState().setValue(LitterBlock.AMOUNT, i).setValue(LitterBlock.FACING, direction), 1
                );
            }
        }
        register(context, BAMBOO_SHOOTS,
                Feature.FLOWER, new RandomPatchConfiguration(
                        8, 2, 2, PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(new WeightedStateProvider(shootBuilder)), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.noFluid())
                )));

        //spore sprouts
        register(context, PATCH_SPORE_SPROUTS, TLFeatures.SPORE_SPROUTS.get(), FeatureConfiguration.NONE);
    }


    public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, TreadLightly.location(name));
    }

    public static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}
