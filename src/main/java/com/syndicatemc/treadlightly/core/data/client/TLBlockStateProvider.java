package com.syndicatemc.treadlightly.core.data.client;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.teamabnormals.blueprint.core.data.client.BlueprintBlockStateProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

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
                SHORT_DRY_GRASS, TALL_DRY_GRASS, CUT_SPORE_SPROUTS, SHORT_SPORE_SPROUTS,
                MARIGOLD, ROSE,
                MOREL, CHANTERELLE
        }) {
            this.crossBlock(object);
        }

        tallFlowerBlock(ECHINACEA);

        this.generatedItem(TALL_SPORE_SPROUTS.get(), TreadLightly.location("item/tall_spore_sprouts"));

        this.generatedItem(LEAF_LITTER.get(), "block");
        this.generatedItem(DRY_LEAF_LITTER.get(), "block");
        this.generatedItem(PINE_PILE.get(), "block");

        this.generatedItem(BAMBOO_SHOOTS.get(), "block");
    }

    public void tintedCrossBlock(DeferredBlock<Block> cross) {
        this.simpleBlock(cross.get(), models().singleTexture(name(cross.get()), ResourceLocation.withDefaultNamespace("block/tinted_cross"), "cross", blockTexture(cross.get())));
        this.generatedItem(cross.get(), "block");
    }

    private void tallFlowerBlock(DeferredBlock<Block> flower) {
        Block block = flower.get();
        ModelFile top = this.models().cross(name(block) + "_top", TreadLightly.location("block/" + name(block) + "_top"));
        ModelFile bottom = this.models().cross(name(block) + "_bottom", TreadLightly.location("block/" + name(block) + "_bottom"));

        this.getVariantBuilder(block).forAllStates(state -> ConfiguredModel.builder().modelFile(state.getValue(DoublePlantBlock.HALF) == DoubleBlockHalf.UPPER ? top : bottom).build());

        this.generatedItem(block, "item");
    }
}