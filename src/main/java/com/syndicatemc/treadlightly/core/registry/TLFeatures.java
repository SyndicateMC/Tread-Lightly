package com.syndicatemc.treadlightly.core.registry;

import com.syndicatemc.treadlightly.common.levelgen.feature.DryGrassFeature;
import com.syndicatemc.treadlightly.common.levelgen.feature.LeafLitterFeature;
import com.syndicatemc.treadlightly.common.levelgen.feature.SporeSproutsFeature;
import com.syndicatemc.treadlightly.core.TreadLightly;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TLFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(Registries.FEATURE, TreadLightly.MOD_ID);

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DRY_GRASS = FEATURES.register("dry_grass", () -> new DryGrassFeature(NoneFeatureConfiguration.CODEC));
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> SPORE_SPROUTS = FEATURES.register("spore_sprouts", () -> new SporeSproutsFeature(NoneFeatureConfiguration.CODEC));

    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> LEAF_LITTER = FEATURES.register("leaf_litter", () -> new LeafLitterFeature(NoneFeatureConfiguration.CODEC, TLBlocks.LEAF_LITTER.get(), 2));
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> DRY_LEAF_LITTER = FEATURES.register("dry_leaf_litter", () -> new LeafLitterFeature(NoneFeatureConfiguration.CODEC, TLBlocks.DRY_LEAF_LITTER.get(), 2));
    public static final DeferredHolder<Feature<?>, Feature<NoneFeatureConfiguration>> PINE_PILE = FEATURES.register("pine_pile", () -> new LeafLitterFeature(NoneFeatureConfiguration.CODEC, TLBlocks.PINE_PILE.get(), 2));
}
