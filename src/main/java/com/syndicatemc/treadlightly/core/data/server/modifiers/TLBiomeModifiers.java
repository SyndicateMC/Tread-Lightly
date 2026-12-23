package com.syndicatemc.treadlightly.core.data.server.modifiers;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLBiomeTags;
import com.syndicatemc.treadlightly.core.registry.datapack.TLPlacedFeatures;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.BiomeModifiers;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TLBiomeModifiers {
    public static void bootstrap(BootstrapContext<BiomeModifier> context) {
        addFeature(context, "patch_grass_variants/sparse", TLBiomeTags.HAS_GRASS_VARIANTS_SPARSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_GRASS_VARIANTS_SPARSE);
        addFeature(context, "patch_grass_variants/moderate", TLBiomeTags.HAS_GRASS_VARIANTS_MODERATE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_GRASS_VARIANTS_MODERATE);
        addFeature(context, "patch_grass_variants/dense", TLBiomeTags.HAS_GRASS_VARIANTS_DENSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_GRASS_VARIANTS_DENSE);
        addFeature(context, "patch_dry_grass/sparse", TLBiomeTags.HAS_DRY_GRASS_SPARSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_DRY_GRASS_SPARSE);
        addFeature(context, "patch_dry_grass/moderate", TLBiomeTags.HAS_DRY_GRASS_MODERATE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_DRY_GRASS_MODERATE);
        addFeature(context, "patch_wheatgrass/sparse", TLBiomeTags.HAS_WHEATGRASS_SPARSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_WHEATGRASS_SPARSE);
        addFeature(context, "patch_wheatgrass/dense", TLBiomeTags.HAS_WHEATGRASS_DENSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_WHEATGRASS_DENSE);

        addFeature(context, "patch_bush/sparse", TLBiomeTags.HAS_BUSH_SPARSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_BUSH_SPARSE);
        addFeature(context, "patch_bush/moderate", TLBiomeTags.HAS_BUSH_MODERATE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_BUSH_MODERATE);
        addFeature(context, "patch_bush/dense", TLBiomeTags.HAS_BUSH_DENSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_BUSH_DENSE);

        addFeature(context, "leaf_litter/deciduous", TLBiomeTags.HAS_LEAF_LITTER_DECIDUOUS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.LEAF_LITTER_DECIDUOUS);
        addFeature(context, "leaf_litter/mixed", TLBiomeTags.HAS_LEAF_LITTER_MIXED, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.LEAF_LITTER_MIXED);
        addFeature(context, "leaf_litter/coniferous", TLBiomeTags.HAS_LEAF_LITTER_CONIFEROUS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.LEAF_LITTER_CONIFEROUS);

        addFeature(context, "bamboo_shoots", TLBiomeTags.HAS_BAMBOO_SHOOTS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.BAMBOO_SHOOTS);
        addFeature(context, "patch_spore_sprouts", TLBiomeTags.HAS_SPORE_SPROUTS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_SPORE_SPROUTS);

        addFeature(context, "outcrops/sparse", TLBiomeTags.HAS_OUTCROPS_SPARSE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.OUTCROPS_SPARSE);
        addFeature(context, "outcrops/moderate", TLBiomeTags.HAS_OUTCROPS_MODERATE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.OUTCROPS_MODERATE);

        addFeature(context, "flower_rose", TLBiomeTags.HAS_ROSES, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.FLOWER_ROSE);

        addFeature(context, "ore_malachite", TLBiomeTags.HAS_MALACHITE, GenerationStep.Decoration.UNDERGROUND_ORES, TLPlacedFeatures.ORE_MALACHITE);
    }

    @SafeVarargs
    private static void addFeature(BootstrapContext<BiomeModifier> context, String name, TagKey<Biome> biomes, GenerationStep.Decoration step, ResourceKey<PlacedFeature>... features) {
        register(context, "add_feature/" + name, () -> new BiomeModifiers.AddFeaturesBiomeModifier(context.lookup(Registries.BIOME).getOrThrow(biomes), featureSet(context, features), step));
    }

    private static void register(BootstrapContext<BiomeModifier> context, String name, Supplier<? extends BiomeModifier> modifier) {
        context.register(ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS, TreadLightly.location(name)), modifier.get());
    }

    @SafeVarargs
    private static HolderSet<PlacedFeature> featureSet(BootstrapContext<?> context, ResourceKey<PlacedFeature>... features) {
        return HolderSet.direct(Stream.of(features).map(key -> context.lookup(Registries.PLACED_FEATURE).getOrThrow(key)).collect(Collectors.toList()));
    }
}
