package com.syndicatemc.treadlightly.common.levelgen.feature;

import com.mojang.serialization.Codec;
import com.syndicatemc.treadlightly.common.block.LitterBlock;
import com.syndicatemc.treadlightly.common.levelgen.feature.configuration.OutcropConfiguration;
import com.syndicatemc.treadlightly.core.other.TLUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.HoneyBottleItem;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class OutcropFeature extends Feature<OutcropConfiguration> {

    public OutcropFeature(Codec<OutcropConfiguration> config) {
        super(config);
    }

    @Override
    public boolean place(FeaturePlaceContext<OutcropConfiguration> context) {
        OutcropConfiguration config = context.config();
        Block block = config.block();
        Block slab = config.slab();
        Block pebble = config.pebble();
        int depth = config.depth();
        WorldGenLevel world = context.level();
        RandomSource random = context.random();
        BlockPos pos = context.origin();

        if (canPlace(world, pos) && hasBlockBelow(world, pos, block, depth) && pos.getY() > 63) {
            if (random.nextBoolean()) {
                int placed = 0;
                int placedSlabs = 0;
                placeBlock(world, pos, block);
                if (world.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK)) world.setBlock(pos.below(), Blocks.DIRT.defaultBlockState(), 3);
                for (Direction direction : new Direction[] {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST}) {
                    BlockPos relativePos = pos.relative(direction);
                    if (canPlace(world, relativePos)) {
                        if (random.nextBoolean()) {
                            placePebbles(world, relativePos, pebble, direction, random);
                            placed++;
                        }
                        else if (random.nextBoolean()) {
                            placeSlab(world, relativePos, slab);
                            if (world.getBlockState(relativePos.below()).is(Blocks.GRASS_BLOCK)) world.setBlock(relativePos.below(), Blocks.DIRT.defaultBlockState(), 3);
                            placedSlabs++;
                            placed++;
                        }
                        if (placed == 0) placePebbles(world, relativePos, pebble, direction, random);
                    }
                }
                if (placedSlabs == 0) placeSlab(world, pos, slab);
            } else {
                int placed = 0;
                placeSlab(world, pos, slab);
                if (world.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK)) world.setBlock(pos.below(), Blocks.DIRT.defaultBlockState(), 3);
                for (Direction direction : new Direction[] {Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST}) {
                    BlockPos relativePos = pos.relative(direction);
                    if (canPlace(world, relativePos)) {
                        if (random.nextBoolean()) {
                            placePebbles(world, relativePos, pebble, direction, random);
                            placed++;
                        }
                        if (placed == 0) placePebbles(world, relativePos, pebble, direction, random);
                    }
                }
            }
            return true;
        }

        return false;
    }

    private boolean canPlace(WorldGenLevel world, BlockPos pos) {
        return world.getBlockState(pos).canBeReplaced() && world.getBlockState(pos.below()).isFaceSturdy(world, pos, Direction.UP);
    }

    private boolean hasBlockBelow(WorldGenLevel world, BlockPos pos, Block block, int depth) {
        for (int y = 1; y <= depth; y++) {
            if (world.getBlockState(pos.below(y)).is(block)) return true;
        }
        return false;
    }

    private void placeBlock(WorldGenLevel world, BlockPos pos, Block block) {
        world.setBlock(pos, block.defaultBlockState(), 3);
    }

    private void placeSlab(WorldGenLevel world, BlockPos pos, Block slab) {
        world.setBlock(pos, slab.defaultBlockState().setValue(SlabBlock.TYPE, SlabType.BOTTOM), 3);
    }

    private void placePebbles(WorldGenLevel world, BlockPos pos, Block pebbles, Direction direction, RandomSource random) {
        int amount = random.nextInt(3) + 1;

        world.setBlock(pos, pebbles.defaultBlockState().setValue(LitterBlock.FACING, amount < 3 ? direction.getCounterClockWise() : direction).setValue(LitterBlock.AMOUNT, amount), 3);
    }
}