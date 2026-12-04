package com.syndicatemc.treadlightly.core.registry.datapack;

import com.syndicatemc.treadlightly.core.TreadLightly;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class TLPlacedFeatures {
    public static final ResourceKey<PlacedFeature> PATCH_SHORTER_GRASS = createKey("patch_shorter_grass");
    public static final ResourceKey<PlacedFeature> PATCH_CUT_GRASS = createKey("patch_cut_grass");
    public static final ResourceKey<PlacedFeature> PATCH_DRY_GRASS = createKey("patch_dry_grass");

    public static final ResourceKey<PlacedFeature> BUSH = createKey("bush");
    public static final ResourceKey<PlacedFeature> WHEATGRASS = createKey("wheatgrass");

    public static final ResourceKey<PlacedFeature> LEAF_LITTER = createKey("leaf_litter");
    public static final ResourceKey<PlacedFeature> DRY_LEAF_LITTER = createKey("dry_leaf_litter");
    public static final ResourceKey<PlacedFeature> PINE_PILE = createKey("pine_pile");

    public static final ResourceKey<PlacedFeature> BAMBOO_SHOOTS = createKey("bamboo_shoots");

    public static final ResourceKey<PlacedFeature> PATCH_SPORE_SPROUTS = createKey("patch_spore_sprouts");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        register(context, PATCH_SHORTER_GRASS, TLConfiguredFeatures.PATCH_SHORTER_GRASS, VegetationPlacements.worldSurfaceSquaredWithCount(8));
        register(context, PATCH_CUT_GRASS, TLConfiguredFeatures.PATCH_CUT_GRASS, VegetationPlacements.worldSurfaceSquaredWithCount(8));
        register(context, PATCH_DRY_GRASS, TLConfiguredFeatures.PATCH_DRY_GRASS, VegetationPlacements.worldSurfaceSquaredWithCount(4));

        register(context, BUSH, TLConfiguredFeatures.BUSH, VegetationPlacements.worldSurfaceSquaredWithCount(4));
        register(context, WHEATGRASS, TLConfiguredFeatures.WHEATGRASS, VegetationPlacements.worldSurfaceSquaredWithCount(2));

        register(context, LEAF_LITTER, TLConfiguredFeatures.LEAF_LITTER, VegetationPlacements.worldSurfaceSquaredWithCount(3));
        register(context, DRY_LEAF_LITTER, TLConfiguredFeatures.DRY_LEAF_LITTER, VegetationPlacements.worldSurfaceSquaredWithCount(2));
        register(context, PINE_PILE, TLConfiguredFeatures.PINE_PILE, VegetationPlacements.worldSurfaceSquaredWithCount(3));

        register(context, BAMBOO_SHOOTS, TLConfiguredFeatures.BAMBOO_SHOOTS, VegetationPlacements.worldSurfaceSquaredWithCount(6));

        register(context, PATCH_SPORE_SPROUTS, TLConfiguredFeatures.PATCH_SPORE_SPROUTS, VegetationPlacements.worldSurfaceSquaredWithCount(5));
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
