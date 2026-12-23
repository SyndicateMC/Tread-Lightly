package com.syndicatemc.treadlightly.core.data.client;

import com.syndicatemc.treadlightly.common.block.SpeleothemBlock;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.TLBlockFamilies;
import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.lang.reflect.AnnotatedArrayType;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

public class TLBlockStateProvider extends BlueprintBlockStateProvider {
    public TLBlockStateProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, TreadLightly.MOD_ID, helper);
    }

    @Override
    protected void registerStatesAndModels() {
        tintedCrossBlock(SHORTER_GRASS);
        tintedCrossBlock(CUT_GRASS);
        tintedCrossBlock(BUSH);

        //cross
        for (DeferredBlock<Block> object : new DeferredBlock[]{
                SHORT_DRY_GRASS, TALL_DRY_GRASS, CUT_SPORE_SPROUTS, SHORT_SPORE_SPROUTS, TALL_SPORE_SPROUTS,
                MOREL, CHANTERELLE
        }) {
            this.crossBlock(object);
        }

        tallFlowerBlock(ECHINACEA, true);

        crossBlockWithPot(MARIGOLD, POTTED_MARIGOLD);
        crossBlockWithPot(ROSE, POTTED_ROSE);

        //this.generatedItem(TALL_SPORE_SPROUTS.get(), TreadLightly.location("item/tall_spore_sprouts"));

        this.generatedItem(LEAF_LITTER.get(), "block");
        this.generatedItem(DRY_LEAF_LITTER.get(), "block");
        this.generatedItem(PINE_PILE.get(), "block");
        this.generatedItem(PEBBLES.get(), "block");
        this.generatedItem(ANDESITE_PEBBLES.get(), "block");
        this.generatedItem(DIORITE_PEBBLES.get(), "block");
        this.generatedItem(GRANITE_PEBBLES.get(), "block");
        this.generatedItem(MALACHITE_PEBBLES.get(), "block");
        this.generatedItem(TUFF_PEBBLES.get(), "block");

        this.generatedItem(BAMBOO_SHOOTS.get(), "block");

        //stones
//        for (DeferredBlock<Block> object : new DeferredBlock[]{
//                COBBLED_ANDESITE, COBBLED_DIORITE, COBBLED_GRANITE, COBBLED_MALACHITE,
//                ANDESITE_BRICKS, DIORITE_BRICKS, GRANITE_BRICKS, MALACHITE_BRICKS,
//                ANDESITE_TILES, DIORITE_TILES, GRANITE_TILES, MALACHITE_TILES
//        }) {
//            this.block(object);
//        }
        this.blockFamily(TLBlockFamilies.COBBLED_ANDESITE_FAMILY);
        this.blockFamily(TLBlockFamilies.COBBLED_GRANITE_FAMILY);
        this.blockFamily(TLBlockFamilies.COBBLED_DIORITE_FAMILY);
        this.blockFamily(TLBlockFamilies.COBBLED_MALACHITE_FAMILY);
        this.blockFamily(TLBlockFamilies.COBBLED_TUFF_FAMILY);

        this.blockFamily(TLBlockFamilies.ANDESITE_BRICK_FAMILY);
        this.blockFamily(TLBlockFamilies.GRANITE_BRICK_FAMILY);
        this.blockFamily(TLBlockFamilies.DIORITE_BRICK_FAMILY);
        this.blockFamily(TLBlockFamilies.MALACHITE_BRICK_FAMILY);

        this.blockFamily(TLBlockFamilies.ANDESITE_TILE_FAMILY);
        this.blockFamily(TLBlockFamilies.GRANITE_TILE_FAMILY);
        this.blockFamily(TLBlockFamilies.DIORITE_TILE_FAMILY);
        this.blockFamily(TLBlockFamilies.MALACHITE_TILE_FAMILY);
        this.blockFamily(TLBlockFamilies.TUFF_TILE_FAMILY);

        this.blockFamily(TLBlockFamilies.MALACHITE_FAMILY);
        this.blockFamily(TLBlockFamilies.POLISHED_MALACHITE_FAMILY);

        speleothemBlock(ANDESITE_SPELEOTHEM);
    }

    public void tintedCrossBlock(DeferredBlock<Block> cross) {
        this.simpleBlock(cross.get(), models().singleTexture(name(cross.get()), ResourceLocation.withDefaultNamespace("block/tinted_cross"), "cross", blockTexture(cross.get())));
        this.generatedItem(cross.get(), "block");
    }

    private void tallFlowerBlock(DeferredBlock<Block> flower, boolean hasSeparateItemTexture) {
        Block block = flower.get();

        this.getVariantBuilder(block).forAllStates(state -> {
            String section = state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? "top" : "bottom";
            ModelFile model = this.models().cross(name(block) + "_" + section, TreadLightly.location("block/" + name(block) + "_" + section));

            return ConfiguredModel.builder().modelFile(model).build();
        });

        this.generatedItem(block, prefix((hasSeparateItemTexture ? "item" : "block") + "/", suffix(BlueprintItemModelProvider.key(block), hasSeparateItemTexture ? "" : "_top")));
    }

    private void speleothemBlock(DeferredBlock<Block> speleothem) {
        Block block = speleothem.get();
        this.getVariantBuilder(block).forAllStatesExcept(state -> {
            boolean isHanging = state.getValue(SpeleothemBlock.HANGING);

            return ConfiguredModel.builder()
                    .modelFile(speleothemModel(block, state.getValue(SpeleothemBlock.SIZE))).rotationX(isHanging ? 180 : 0)
                    .build();
        }, SpeleothemBlock.WATERLOGGED);

        this.generatedItem(block, prefix("block/", suffix(BlueprintItemModelProvider.key(block), "_1")));
    }

    private ModelFile speleothemModel(Block block, int variant) {
        return this.models().singleTexture(name(block) + "_" + variant, this.mcLoc("block/pointed_dripstone"), "cross", TreadLightly.location("block/" + name(block) + "_" + variant));
    }
}