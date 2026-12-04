package com.syndicatemc.treadlightly.common.block;

import com.mojang.serialization.MapCodec;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.neoforged.neoforge.common.IShearable;

public class CutSporeSproutsBlock extends BushBlock implements BonemealableBlock, IShearable {
    public static final MapCodec<CutSporeSproutsBlock> CODEC = simpleCodec(CutSporeSproutsBlock::new);
    protected static final VoxelShape SHAPE = Block.box(2.0F, 0.0F, 2.0F, 14.0F, 7.0F, 14.0F);

    public MapCodec<CutSporeSproutsBlock> codec() {
        return CODEC;
    }

    public CutSporeSproutsBlock(Properties properties) {
        super(properties);
    }

    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    public boolean isValidBonemealTarget(LevelReader level, BlockPos pos, BlockState state) {
        return true;
    }

    public boolean isBonemealSuccess(Level level, RandomSource random, BlockPos pos, BlockState state) {
        return true;
    }

    public void performBonemeal(ServerLevel level, RandomSource random, BlockPos pos, BlockState state) {
        level.setBlock(pos, TLBlocks.SHORT_SPORE_SPROUTS.get().defaultBlockState(), 2);
    }
}
