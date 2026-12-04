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
        addFeature(context, "patch_shorter_grass", TLBiomeTags.HAS_SHORTER_GRASS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_SHORTER_GRASS);
        addFeature(context, "patch_cut_grass", TLBiomeTags.HAS_CUT_GRASS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_CUT_GRASS);
        addFeature(context, "patch_dry_grass", TLBiomeTags.HAS_DRY_GRASS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_DRY_GRASS);

        addFeature(context, "bush", TLBiomeTags.HAS_BUSH, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.BUSH);
        addFeature(context, "wheatgrass", TLBiomeTags.HAS_WHEATGRASS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.WHEATGRASS);

        addFeature(context, "leaf_litter", TLBiomeTags.HAS_LEAF_LITTER, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.LEAF_LITTER, TLPlacedFeatures.DRY_LEAF_LITTER);
        addFeature(context, "pine_pile", TLBiomeTags.HAS_PINE_PILE, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PINE_PILE);

        addFeature(context, "bamboo_shoots", TLBiomeTags.HAS_BAMBOO_SHOOTS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.BAMBOO_SHOOTS);

        addFeature(context, "patch_spore_sprouts", TLBiomeTags.HAS_SPORE_SPROUTS, GenerationStep.Decoration.VEGETAL_DECORATION, TLPlacedFeatures.PATCH_SPORE_SPROUTS);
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
