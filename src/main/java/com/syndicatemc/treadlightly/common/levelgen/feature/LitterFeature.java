package com.syndicatemc.treadlightly.common.levelgen.feature;

import com.mojang.serialization.Codec;
import com.syndicatemc.treadlightly.common.block.LitterBlock;
import com.syndicatemc.treadlightly.common.levelgen.feature.configuration.LitterConfiguration;
import com.syndicatemc.treadlightly.core.other.TLUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class LitterFeature extends Feature<LitterConfiguration> {

    public LitterFeature(Codec<LitterConfiguration> config) {
        super(config);
    }

    @Override
    public boolean place(FeaturePlaceContext<LitterConfiguration> context) {
        LitterConfiguration config = context.config();
        Block litterBlock = config.block();
        int spread = config.spread();
        WorldGenLevel world = context.level();
        RandomSource random = context.random();
        BlockPos pos = context.origin();

        for (BlockState blockstate = world.getBlockState(pos); (world.isEmptyBlock(pos) || blockstate.is(BlockTags.LEAVES)) && pos.getY() > 0; blockstate = world.getBlockState(pos)) {
            pos = pos.below();
        }

        int litterPlaced = 0;

        for (int j = 0; j < 64; ++j) {
            BlockPos blockpos = pos.offset(random.nextInt(spread) - random.nextInt(spread), random.nextInt(spread) - random.nextInt(spread), random.nextInt(spread) - random.nextInt(spread));
            if (world.isEmptyBlock(blockpos) && litterBlock.defaultBlockState().canSurvive(world, blockpos)) {
                this.placeLitter(world, blockpos, random, litterBlock);
                litterPlaced++;
            }
        }

        return litterPlaced > 0;
    }

    private void placeLitter(LevelAccessor world, BlockPos pos, RandomSource random, Block litterBlock) {
        if (world.isEmptyBlock(pos)) {
            Direction direction = TLUtils.randomHorizontal(random);

            world.setBlock(pos, litterBlock.defaultBlockState().setValue(LitterBlock.FACING, direction).setValue(LitterBlock.AMOUNT, random.nextInt(3) + 1), 2);
        }
    }
}