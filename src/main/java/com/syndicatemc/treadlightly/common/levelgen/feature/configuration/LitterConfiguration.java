package com.syndicatemc.treadlightly.common.levelgen.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

public record LitterConfiguration(Block block, int spread) implements FeatureConfiguration {
    public static final Codec<LitterConfiguration> CODEC = RecordCodecBuilder.create(i -> i.group(
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(LitterConfiguration::block),
            Codec.INT.fieldOf("spread").forGetter(LitterConfiguration::spread)
    ).apply(i, LitterConfiguration::new));
}
