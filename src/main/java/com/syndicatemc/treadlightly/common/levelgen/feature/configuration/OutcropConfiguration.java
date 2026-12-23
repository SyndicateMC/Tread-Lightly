package com.syndicatemc.treadlightly.common.levelgen.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.syndicatemc.treadlightly.common.block.LitterBlock;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record OutcropConfiguration(Block block, Block slab, Block pebble, int depth) implements FeatureConfiguration {
    public static final Codec<OutcropConfiguration> CODEC = RecordCodecBuilder.create(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(OutcropConfiguration::block),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("slab").forGetter(OutcropConfiguration::slab),
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("pebble").forGetter(OutcropConfiguration::pebble),
            Codec.INT.fieldOf("depth").forGetter(OutcropConfiguration::depth)
    ).apply(i, OutcropConfiguration::new));
}
