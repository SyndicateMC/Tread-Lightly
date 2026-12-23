package com.syndicatemc.treadlightly.core.other;

import com.teamabnormals.blueprint.core.util.DataUtil;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.fluids.FluidInteractionRegistry;
import net.neoforged.neoforge.fluids.FluidInteractionRegistry.InteractionInformation;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.Set;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

public class TLCompat {
    public static final Set<DeferredBlock<?>> FLAMMABLE_FOLIAGE = Set.of(
            SHORTER_GRASS, CUT_GRASS, SHORT_DRY_GRASS, TALL_DRY_GRASS, BUSH, WHEATGRASS,
            LEAF_LITTER, DRY_LEAF_LITTER, PINE_PILE, BAMBOO_SHOOTS,

            MARIGOLD, ROSE, ECHINACEA,
            MOREL, CHANTERELLE
    );

    public static void registerCompat() {
        registerFlammables();
        registerFluidInteractions();
    }

    private static void registerFlammables() {
        for (DeferredBlock<?> object : FLAMMABLE_FOLIAGE) {
            DataUtil.registerFlammable(object.get(), 60, 100);
        }
    }

    private static void registerFluidInteractions() {
        FluidInteractionRegistry.addInteraction(NeoForgeMod.LAVA_TYPE.value(), new InteractionInformation((level, current, relative, state) -> {
            boolean iceCheck = level.getBlockState(relative).is(Blocks.BLUE_ICE);
            boolean blockCheck = checkTopAndBottom(level, current, Blocks.CALCITE, Blocks.RAW_COPPER_BLOCK);
            return iceCheck && blockCheck;
        }, COBBLED_MALACHITE.get().defaultBlockState()));
        FluidInteractionRegistry.addInteraction(NeoForgeMod.LAVA_TYPE.value(), new InteractionInformation((level, current, relative, state) -> {
            boolean iceCheck = level.getBlockState(relative).is(Blocks.BLUE_ICE);
            boolean blockCheck = checkTopAndBottom(level, current, Blocks.QUARTZ_BLOCK, Blocks.DIORITE);
            return iceCheck && blockCheck;
        }, COBBLED_GRANITE.get().defaultBlockState()));
        FluidInteractionRegistry.addInteraction(NeoForgeMod.LAVA_TYPE.value(), new InteractionInformation((level, current, relative, state) -> {
            boolean iceCheck = level.getBlockState(relative).is(Blocks.BLUE_ICE);
            boolean blockCheck = level.getBlockState(current.below()).is(Blocks.DIORITE);
            return iceCheck && blockCheck;
        }, COBBLED_ANDESITE.get().defaultBlockState()));
        FluidInteractionRegistry.addInteraction(NeoForgeMod.LAVA_TYPE.value(), new InteractionInformation((level, current, relative, state) -> {
            boolean iceCheck = level.getBlockState(relative).is(Blocks.BLUE_ICE);
            boolean blockCheck = level.getBlockState(current.below()).is(Blocks.QUARTZ_BLOCK);
            return iceCheck && blockCheck;
        }, COBBLED_DIORITE.get().defaultBlockState()));
    }

    private static boolean checkTopAndBottom(Level level, BlockPos pos, Block block1, Block block2) {
        BlockState aboveState = level.getBlockState(pos.above());
        BlockState belowState = level.getBlockState(pos.below());
        return (aboveState.is(block1) && belowState.is(block2)) || (aboveState.is(block2) && belowState.is(block1));
    }
}
