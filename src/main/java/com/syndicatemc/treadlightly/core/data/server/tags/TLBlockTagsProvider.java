package com.syndicatemc.treadlightly.core.data.server.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLBiomeTags;
import com.syndicatemc.treadlightly.core.other.tags.TLBlockTags;
import com.teamabnormals.blueprint.core.data.server.tags.BlueprintBlockTagsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.concurrent.CompletableFuture;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

public class TLBlockTagsProvider extends BlueprintBlockTagsProvider {
    public TLBlockTagsProvider(PackOutput output, CompletableFuture<Provider> provider, ExistingFileHelper helper) {
        super(TreadLightly.MOD_ID, output, provider, helper);
    }

    @Override
    public void addTags(Provider provider) {
        for (DeferredBlock<Block> object : new DeferredBlock[]{
                SHORTER_GRASS, CUT_GRASS, SHORT_DRY_GRASS, TALL_DRY_GRASS, BUSH, WHEATGRASS,
                LEAF_LITTER, DRY_LEAF_LITTER, PINE_PILE, BAMBOO_SHOOTS,
                CUT_SPORE_SPROUTS, SHORT_SPORE_SPROUTS, TALL_SPORE_SPROUTS
        }) {
            addFoliageTags(object);
        }

        this.tag(TLBlockTags.GRASS_CAN_BE_CUT).add(SHORTER_GRASS.get(), Blocks.SHORT_GRASS, Blocks.TALL_GRASS);
        this.tag(TLBlockTags.SPORE_SPROUTS_CAN_BE_CUT).add(SHORT_SPORE_SPROUTS.get(), TALL_SPORE_SPROUTS.get());

        this.tag(TLBlockTags.GRASS_SEEDS_PLANTABLE).add(Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.MYCELIUM, Blocks.PODZOL);
        this.tag(TLBlockTags.MYCELIUM_SPORES_PLANTABLE).add(Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.GRASS_BLOCK, Blocks.PODZOL);
        this.tag(TLBlockTags.HUMUS_PLACEABLE).add(Blocks.DIRT, Blocks.COARSE_DIRT, Blocks.MYCELIUM, Blocks.GRASS_BLOCK);

        for (DeferredBlock<Block> object : new DeferredBlock[]{
                MARIGOLD, ROSE
        }) {
            addFlowerTags(object);
        }
    }

    private void addFoliageTags(DeferredBlock<Block> object) {
        Block block = object.get();

        this.tag(BlockTags.ENCHANTMENT_POWER_TRANSMITTER).add(block);
        this.tag(BlockTags.REPLACEABLE).add(block);
        this.tag(BlockTags.REPLACEABLE_BY_TREES).add(block);
        this.tag(BlockTags.SWORD_EFFICIENT).add(block);
        this.tag(BlockTags.MINEABLE_WITH_AXE).add(block);
    }

    private void addFlowerTags(DeferredBlock<Block> object) {
        Block block = object.get();

        this.tag(BlockTags.SMALL_FLOWERS).add(block);
        this.tag(BlockTags.SWORD_EFFICIENT).add(block);
        this.tag(BlockTags.ENDERMAN_HOLDABLE).add(block);
    }
}
