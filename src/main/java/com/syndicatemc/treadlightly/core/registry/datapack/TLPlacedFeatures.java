package com.syndicatemc.treadlightly.core.registry.datapack;

import com.syndicatemc.treadlightly.core.TreadLightly;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class TLPlacedFeatures {
    public static final ResourceKey<PlacedFeature> PATCH_GRASS_VARIANTS_SPARSE = createKey("patch_grass_variants/sparse");
    public static final ResourceKey<PlacedFeature> PATCH_GRASS_VARIANTS_MODERATE = createKey("patch_grass_variants/moderate");
    public static final ResourceKey<PlacedFeature> PATCH_GRASS_VARIANTS_DENSE = createKey("patch_grass_variants/dense");
    public static final ResourceKey<PlacedFeature> PATCH_DRY_GRASS_SPARSE = createKey("patch_dry_grass/sparse");
    public static final ResourceKey<PlacedFeature> PATCH_DRY_GRASS_MODERATE = createKey("patch_dry_grass/moderate");
    public static final ResourceKey<PlacedFeature> PATCH_WHEATGRASS_SPARSE = createKey("patch_wheatgrass/sparse");
    public static final ResourceKey<PlacedFeature> PATCH_WHEATGRASS_DENSE = createKey("patch_wheatgrass/dense");

    public static final ResourceKey<PlacedFeature> PATCH_BUSH_SPARSE = createKey("patch_bush/sparse");
    public static final ResourceKey<PlacedFeature> PATCH_BUSH_MODERATE = createKey("patch_bush/moderate");
    public static final ResourceKey<PlacedFeature> PATCH_BUSH_DENSE = createKey("patch_bush/dense");

    public static final ResourceKey<PlacedFeature> LEAF_LITTER_DECIDUOUS = createKey("leaf_litter/deciduous");
    public static final ResourceKey<PlacedFeature> LEAF_LITTER_MIXED = createKey("leaf_litter/mixed");
    public static final ResourceKey<PlacedFeature> LEAF_LITTER_CONIFEROUS = createKey("leaf_litter/coniferous");

    public static final ResourceKey<PlacedFeature> OUTCROPS_SPARSE = createKey("outcrops/sparse");
    public static final ResourceKey<PlacedFeature> OUTCROPS_MODERATE = createKey("outcrops/moderate");

    public static final ResourceKey<PlacedFeature> BAMBOO_SHOOTS = createKey("bamboo_shoots");

    public static final ResourceKey<PlacedFeature> PATCH_SPORE_SPROUTS = createKey("patch_spore_sprouts");

    public static final ResourceKey<PlacedFeature> FLOWER_ROSE = createKey("flower_rose");

    public static final ResourceKey<PlacedFeature> ORE_MALACHITE = createKey("ore_malachite");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        register(context, PATCH_GRASS_VARIANTS_SPARSE, TLConfiguredFeatures.PATCH_GRASS_VARIANTS, VegetationPlacements.worldSurfaceSquaredWithCount(8));
        register(context, PATCH_GRASS_VARIANTS_MODERATE, TLConfiguredFeatures.PATCH_GRASS_VARIANTS, VegetationPlacements.worldSurfaceSquaredWithCount(12));
        register(context, PATCH_GRASS_VARIANTS_DENSE, TLConfiguredFeatures.PATCH_GRASS_VARIANTS, VegetationPlacements.worldSurfaceSquaredWithCount(16));
        register(context, PATCH_DRY_GRASS_SPARSE, TLConfiguredFeatures.PATCH_DRY_GRASS, VegetationPlacements.worldSurfaceSquaredWithCount(2));
        register(context, PATCH_DRY_GRASS_MODERATE, TLConfiguredFeatures.PATCH_DRY_GRASS, VegetationPlacements.worldSurfaceSquaredWithCount(4));
        register(context, PATCH_WHEATGRASS_SPARSE, TLConfiguredFeatures.PATCH_WHEATGRASS, VegetationPlacements.worldSurfaceSquaredWithCount(1));
        register(context, PATCH_WHEATGRASS_DENSE, TLConfiguredFeatures.PATCH_WHEATGRASS, VegetationPlacements.worldSurfaceSquaredWithCount(3));

        register(context, PATCH_BUSH_SPARSE, TLConfiguredFeatures.PATCH_BUSH, VegetationPlacements.worldSurfaceSquaredWithCount(3));
        register(context, PATCH_BUSH_MODERATE, TLConfiguredFeatures.PATCH_BUSH, VegetationPlacements.worldSurfaceSquaredWithCount(4));
        register(context, PATCH_BUSH_DENSE, TLConfiguredFeatures.PATCH_BUSH, VegetationPlacements.worldSurfaceSquaredWithCount(5));

        register(context, LEAF_LITTER_DECIDUOUS, TLConfiguredFeatures.LEAF_LITTER, VegetationPlacements.worldSurfaceSquaredWithCount(4));
        register(context, LEAF_LITTER_MIXED, TLConfiguredFeatures.LEAF_LITTER_MIXED, VegetationPlacements.worldSurfaceSquaredWithCount(3));
        register(context, LEAF_LITTER_CONIFEROUS, TLConfiguredFeatures.PINE_PILE, VegetationPlacements.worldSurfaceSquaredWithCount(3));

        register(context, BAMBOO_SHOOTS, TLConfiguredFeatures.BAMBOO_SHOOTS, VegetationPlacements.worldSurfaceSquaredWithCount(6));

        register(context, PATCH_SPORE_SPROUTS, TLConfiguredFeatures.PATCH_SPORE_SPROUTS, VegetationPlacements.worldSurfaceSquaredWithCount(5));

        register(context, OUTCROPS_SPARSE, TLConfiguredFeatures.OUTCROPS, VegetationPlacements.worldSurfaceSquaredWithCount(3));
        register(context, OUTCROPS_MODERATE, TLConfiguredFeatures.OUTCROPS, VegetationPlacements.worldSurfaceSquaredWithCount(4));

        register(context, FLOWER_ROSE, TLConfiguredFeatures.FLOWER_ROSE, RarityFilter.onAverageOnceEvery(32), InSquarePlacement.spread(), PlacementUtils.HEIGHTMAP, BiomeFilter.biome());

        register(context, ORE_MALACHITE, TLConfiguredFeatures.ORE_MALACHITE,
                List.of(CountPlacement.of(1), InSquarePlacement.spread(), HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.absolute(0)), BiomeFilter.biome())
        );
    }

    public static ResourceKey<PlacedFeature> createKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, TreadLightly.location(name));
    }

    public static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(feature), modifiers));
    }

    public static void register(BootstrapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key, ResourceKey<ConfiguredFeature<?, ?>> feature, PlacementModifier... modifiers) {
        register(context, key, feature, List.of(modifiers));
    }
}
