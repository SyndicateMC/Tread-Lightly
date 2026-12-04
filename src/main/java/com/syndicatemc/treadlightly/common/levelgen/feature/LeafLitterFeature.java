package com.syndicatemc.treadlightly.common.levelgen.feature;

import com.mojang.serialization.Codec;
import com.syndicatemc.treadlightly.common.block.LitterBlock;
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
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.neoforged.neoforge.registries.DeferredBlock;

//adapted from the BeachgrassDunesFeature from Upgrade Aquatic
//https://github.com/team-abnormals/upgrade-aquatic/blob/1.21.1/src/main/java/com/teamabnormals/upgrade_aquatic/common/levelgen/feature/BeachgrassDunesFeature.java
public class LeafLitterFeature extends Feature<NoneFeatureConfiguration> {
    private final int spread;
    private final Block litterBlock;

    public LeafLitterFeature(Codec<NoneFeatureConfiguration> config, Block litterBlock, int spread) {
        super(config);
        this.spread = spread;
        this.litterBlock = litterBlock;
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel world = context.level();
        RandomSource rand = context.random();
        BlockPos pos = context.origin();

        for (BlockState blockstate = world.getBlockState(pos); (world.isEmptyBlock(pos) || blockstate.is(BlockTags.LEAVES)) && pos.getY() > 0; blockstate = world.getBlockState(pos)) {
            pos = pos.below();
        }

        int litterPlaced = 0;

        for (int j = 0; j < 64; ++j) {
            BlockPos blockpos = pos.offset(rand.nextInt(this.spread) - rand.nextInt(this.spread), rand.nextInt(this.spread) - rand.nextInt(this.spread), rand.nextInt(this.spread) - rand.nextInt(this.spread));
            if (world.isEmptyBlock(blockpos) && this.litterBlock.defaultBlockState().canSurvive(world, blockpos)) {
                this.placeLitter(world, blockpos, rand);
                litterPlaced++;
            }
        }

        return litterPlaced > 0;
    }

    private void placeLitter(LevelAccessor world, BlockPos pos, RandomSource rand) {
        if (world.isEmptyBlock(pos)) {
            Direction direction;
            switch (rand.nextInt(3)) {
                case 1 -> direction = Direction.SOUTH;
                case 2 -> direction = Direction.EAST;
                case 3 -> direction = Direction.WEST;
                default -> direction = Direction.NORTH;
            }

            world.setBlock(pos, this.litterBlock.defaultBlockState().setValue(LitterBlock.FACING, direction).setValue(LitterBlock.AMOUNT, rand.nextInt(3) + 1), 2);
        }
    }
}