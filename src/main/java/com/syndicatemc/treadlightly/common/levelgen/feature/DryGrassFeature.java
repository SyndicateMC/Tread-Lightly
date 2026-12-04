package com.syndicatemc.treadlightly.common.levelgen.feature;

import com.mojang.serialization.Codec;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

//adapted from the BeachgrassDunesFeature from Upgrade Aquatic
//https://github.com/team-abnormals/upgrade-aquatic/blob/1.21.1/src/main/java/com/teamabnormals/upgrade_aquatic/common/levelgen/feature/BeachgrassDunesFeature.java
public class DryGrassFeature extends Feature<NoneFeatureConfiguration> {

    public DryGrassFeature(Codec<NoneFeatureConfiguration> config) {
        super(config);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        RandomSource rand = context.random();
        BlockPos pos = context.origin();
        int spread = 3;

        for (BlockState blockstate = world.getBlockState(pos); (world.isEmptyBlock(pos) || blockstate.is(BlockTags.LEAVES)) && pos.getY() > 0; blockstate = world.getBlockState(pos)) {
            pos = pos.below();
        }

        int grassesPlaced = 0;

        for (int j = 0; j < 128; ++j) {
            BlockPos blockpos = pos.offset(rand.nextInt(spread) - rand.nextInt(spread), rand.nextInt(spread) - rand.nextInt(spread), rand.nextInt(spread) - rand.nextInt(spread));
            if (world.isEmptyBlock(blockpos) && TLBlocks.SHORT_DRY_GRASS.get().defaultBlockState().canSurvive(world, blockpos)) {
                this.placeGrass(world, blockpos, rand);
                grassesPlaced++;
            }
        }

        return grassesPlaced > 0;
    }

    private void placeGrass(LevelAccessor world, BlockPos pos, RandomSource rand) {
        if (rand.nextFloat() < 0.50F) {
            if (world.isEmptyBlock(pos)) {
                world.setBlock(pos, TLBlocks.TALL_DRY_GRASS.get().defaultBlockState(), 2);
            }
        } else {
            if (world.isEmptyBlock(pos)) {
                world.setBlock(pos, TLBlocks.SHORT_DRY_GRASS.get().defaultBlockState(), 2);
            }
        }
    }
}