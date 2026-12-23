package com.syndicatemc.treadlightly.core.registry.datapack;

import com.syndicatemc.treadlightly.common.block.LitterBlock;
import com.syndicatemc.treadlightly.common.levelgen.feature.configuration.LitterConfiguration;
import com.syndicatemc.treadlightly.common.levelgen.feature.configuration.OutcropConfiguration;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLFeatures;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.features.FeatureUtils;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

public class TLConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_GRASS_VARIANTS = createKey("patch_grass_variants");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_DRY_GRASS = createKey("patch_dry_grass");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WHEATGRASS = createKey("patch_wheatgrass");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_BUSH = createKey("patch_bush");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAF_LITTER = createKey("leaf_litter");
    public static final ResourceKey<ConfiguredFeature<?, ?>> LEAF_LITTER_MIXED = createKey("leaf_litter_mixed");
    public static final ResourceKey<ConfiguredFeature<?, ?>> PINE_PILE = createKey("pine_pile");

    public static final ResourceKey<ConfiguredFeature<?, ?>> BAMBOO_SHOOTS = createKey("bamboo_shoots");

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_SPORE_SPROUTS = createKey("patch_spore_sprouts");

    public static final ResourceKey<ConfiguredFeature<?, ?>> FLOWER_ROSE = createKey("flower_rose");

    public static final ResourceKey<ConfiguredFeature<?, ?>> OUTCROPS = createKey("outcrops");

    public static final ResourceKey<ConfiguredFeature<?, ?>> ORE_MALACHITE = createKey("ore_malachite");

    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {
        //grasses
        register(context, PATCH_GRASS_VARIANTS, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfiguration(HolderSet.direct(
                PlacementUtils.inlinePlaced(Feature.RANDOM_PATCH,
                        FeatureUtils.simpleRandomPatchConfiguration(32,
                                PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.SHORTER_GRASS.get()))
                                ))),
                PlacementUtils.inlinePlaced(Feature.RANDOM_PATCH,
                        FeatureUtils.simpleRandomPatchConfiguration(64,
                                PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.CUT_GRASS.get()))
                                )))
        )));

        register(context, PATCH_DRY_GRASS, TLFeatures.DRY_GRASS.get(), FeatureConfiguration.NONE);

        //bush
        register(context, PATCH_BUSH, Feature.RANDOM_PATCH,
                FeatureUtils.simpleRandomPatchConfiguration(8,
                        PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.BUSH.get())), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.noFluid())
                        )));

        //wheatgrass
        register(context, PATCH_WHEATGRASS, Feature.RANDOM_PATCH,
                FeatureUtils.simpleRandomPatchConfiguration(5,
                        PlacementUtils.filtered(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.WHEATGRASS.get())), BlockPredicate.allOf(BlockPredicate.replaceable(), BlockPredicate.noFluid())
                        )));

        register(context, LEAF_LITTER, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfiguration(HolderSet.direct(
                        PlacementUtils.inlinePlaced(TLFeatures.LITTER.get(), new LitterConfiguration(TLBlocks.LEAF_LITTER.get(), 2)),
                        PlacementUtils.inlinePlaced(TLFeatures.LITTER.get(), new LitterConfiguration(TLBlocks.DRY_LEAF_LITTER.get(), 2))
        )));
        register(context, LEAF_LITTER_MIXED, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfiguration(HolderSet.direct(
                PlacementUtils.inlinePlaced(TLFeatures.LITTER.get(), new LitterConfiguration(TLBlocks.LEAF_LITTER.get(), 2)),
                PlacementUtils.inlinePlaced(TLFeatures.LITTER.get(), new LitterConfiguration(TLBlocks.DRY_LEAF_LITTER.get(), 2)),
                PlacementUtils.inlinePlaced(TLFeatures.LITTER.get(), new LitterConfiguration(TLBlocks.PINE_PILE.get(), 2))
        )));
        register(context, PINE_PILE, TLFeatures.LITTER.get(), new LitterConfiguration(TLBlocks.PINE_PILE.get(), 2));

        register(context, OUTCROPS, Feature.SIMPLE_RANDOM_SELECTOR, new SimpleRandomFeatureConfiguration(HolderSet.direct(
                PlacementUtils.inlinePlaced(TLFeatures.OUTCROP.get(), new OutcropConfiguration(Blocks.ANDESITE, Blocks.ANDESITE_SLAB, TLBlocks.ANDESITE_PEBBLES.get(), 12)),
                PlacementUtils.inlinePlaced(TLFeatures.OUTCROP.get(), new OutcropConfiguration(Blocks.DIORITE, Blocks.DIORITE_SLAB, TLBlocks.DIORITE_PEBBLES.get(), 12)),
                PlacementUtils.inlinePlaced(TLFeatures.OUTCROP.get(), new OutcropConfiguration(Blocks.GRANITE, Blocks.GRANITE_SLAB, TLBlocks.GRANITE_PEBBLES.get(), 12))
        )));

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

        //flowers
        register(context, FLOWER_ROSE, Feature.FLOWER, new RandomPatchConfiguration(64, 6, 2, PlacementUtils.onlyWhenEmpty(Feature.SIMPLE_BLOCK, new SimpleBlockConfiguration(BlockStateProvider.simple(TLBlocks.ROSE.get())))));

        //malachite
        register(context, ORE_MALACHITE, Feature.ORE, new OreConfiguration(new TagMatchTest(BlockTags.BASE_STONE_OVERWORLD), TLBlocks.MALACHITE.get().defaultBlockState(), 32));
    }


    public static ResourceKey<ConfiguredFeature<?, ?>> createKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, TreadLightly.location(name));
    }

    public static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, F feature, FC config) {
        context.register(key, new ConfiguredFeature<>(feature, config));
    }
}