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
import net.neoforged.neoforge.common.Tags;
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
        for (DeferredBlock<Block> object : new DeferredBlock[]{
                ECHINACEA
        }) {
            addTallFlowerTags(object);
        }

        this.tag(BlockTags.MINEABLE_WITH_PICKAXE).add(
                COBBLED_ANDESITE.get(), COBBLED_ANDESITE_STAIRS.get(), COBBLED_ANDESITE_SLAB.get(), COBBLED_ANDESITE_WALL.get(),
                COBBLED_DIORITE.get(), COBBLED_DIORITE_STAIRS.get(), COBBLED_DIORITE_SLAB.get(), COBBLED_DIORITE_WALL.get(),
                COBBLED_GRANITE.get(), COBBLED_GRANITE_STAIRS.get(), COBBLED_GRANITE_SLAB.get(), COBBLED_GRANITE_WALL.get(),
                COBBLED_MALACHITE.get(), COBBLED_MALACHITE_STAIRS.get(), COBBLED_MALACHITE_SLAB.get(), COBBLED_MALACHITE_WALL.get(),
                COBBLED_TUFF.get(), COBBLED_TUFF_STAIRS.get(), COBBLED_TUFF_SLAB.get(), COBBLED_TUFF_WALL.get(),

                ANDESITE_BRICKS.get(), ANDESITE_BRICK_STAIRS.get(), ANDESITE_BRICK_SLAB.get(), ANDESITE_BRICK_WALL.get(),
                ANDESITE_TILES.get(), ANDESITE_TILE_STAIRS.get(), ANDESITE_TILE_SLAB.get(), ANDESITE_TILE_WALL.get(),
                DIORITE_BRICKS.get(), DIORITE_BRICK_STAIRS.get(), DIORITE_BRICK_SLAB.get(), DIORITE_BRICK_WALL.get(),
                DIORITE_TILES.get(), DIORITE_TILE_STAIRS.get(), DIORITE_TILE_SLAB.get(), DIORITE_TILE_WALL.get(),
                GRANITE_BRICKS.get(), GRANITE_BRICK_STAIRS.get(), GRANITE_BRICK_SLAB.get(), GRANITE_BRICK_WALL.get(),
                GRANITE_TILES.get(), GRANITE_TILE_STAIRS.get(), GRANITE_TILE_SLAB.get(), GRANITE_TILE_WALL.get(),
                MALACHITE_BRICKS.get(), MALACHITE_BRICK_STAIRS.get(), MALACHITE_BRICK_SLAB.get(), MALACHITE_BRICK_WALL.get(),
                MALACHITE_TILES.get(), MALACHITE_TILE_STAIRS.get(), MALACHITE_TILE_SLAB.get(), MALACHITE_TILE_WALL.get(),
                TUFF_TILES.get(), TUFF_TILE_STAIRS.get(), TUFF_TILE_SLAB.get(), TUFF_TILE_WALL.get(),

                MALACHITE.get(), MALACHITE_STAIRS.get(), MALACHITE_SLAB.get(), MALACHITE_WALL.get(),
                POLISHED_MALACHITE.get(), POLISHED_MALACHITE_STAIRS.get(), POLISHED_MALACHITE_SLAB.get(), POLISHED_MALACHITE_WALL.get(),

                PEBBLES.get(), ANDESITE_PEBBLES.get(), GRANITE_PEBBLES.get(), DIORITE_PEBBLES.get(), MALACHITE_PEBBLES.get(), TUFF_PEBBLES.get(),
                ANDESITE_SPELEOTHEM.get()
        );
        this.tag(BlockTags.STAIRS).add(
                COBBLED_ANDESITE_STAIRS.get(), COBBLED_DIORITE_STAIRS.get(), COBBLED_GRANITE_STAIRS.get(), COBBLED_MALACHITE_STAIRS.get(),
                ANDESITE_BRICK_STAIRS.get(), DIORITE_BRICK_STAIRS.get(), GRANITE_BRICK_STAIRS.get(), MALACHITE_BRICK_STAIRS.get(),
                ANDESITE_TILE_STAIRS.get(), DIORITE_TILE_STAIRS.get(), GRANITE_TILE_STAIRS.get(), MALACHITE_TILE_STAIRS.get(), TUFF_TILE_STAIRS.get(),

                MALACHITE_STAIRS.get(), POLISHED_MALACHITE_STAIRS.get()
        );
        this.tag(BlockTags.SLABS).add(
                COBBLED_ANDESITE_SLAB.get(), COBBLED_DIORITE_SLAB.get(), COBBLED_GRANITE_SLAB.get(), COBBLED_MALACHITE_SLAB.get(),
                ANDESITE_BRICK_SLAB.get(), DIORITE_BRICK_SLAB.get(), GRANITE_BRICK_SLAB.get(), MALACHITE_BRICK_SLAB.get(),
                ANDESITE_TILE_SLAB.get(), DIORITE_TILE_SLAB.get(), GRANITE_TILE_SLAB.get(), MALACHITE_TILE_SLAB.get(), TUFF_TILE_SLAB.get(),

                MALACHITE_SLAB.get(), POLISHED_MALACHITE_SLAB.get()
        );
        this.tag(BlockTags.WALLS).add(
                COBBLED_ANDESITE_WALL.get(), COBBLED_DIORITE_WALL.get(), COBBLED_GRANITE_WALL.get(), COBBLED_MALACHITE_WALL.get(),
                ANDESITE_BRICK_WALL.get(), DIORITE_BRICK_WALL.get(), GRANITE_BRICK_WALL.get(), MALACHITE_BRICK_WALL.get(),
                ANDESITE_TILE_WALL.get(), DIORITE_TILE_WALL.get(), GRANITE_TILE_WALL.get(), MALACHITE_TILE_WALL.get(), TUFF_TILE_WALL.get(),

                MALACHITE_WALL.get(), POLISHED_MALACHITE_WALL.get()
        );

        this.tag(BlockTags.FLOWER_POTS).add(POTTED_MARIGOLD.get(), POTTED_ROSE.get());

        this.tag(Tags.Blocks.COBBLESTONES).add(
            COBBLED_ANDESITE.get(), COBBLED_GRANITE.get(), COBBLED_DIORITE.get(), COBBLED_MALACHITE.get(), COBBLED_TUFF.get()
        );
        addNaturalStoneTagsDeepslate(MALACHITE);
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

    private void addTallFlowerTags(DeferredBlock<Block> object) {
        Block block = object.get();

        this.tag(BlockTags.TALL_FLOWERS).add(block);
        this.tag(BlockTags.SWORD_EFFICIENT).add(block);
        this.tag(BlockTags.REPLACEABLE_BY_TREES).add(block);
    }

    private void addNaturalStoneTagsDeepslate(DeferredBlock<Block> object) {
        Block block = object.get();

        this.tag(Tags.Blocks.STONES).add(block);
        this.tag(BlockTags.DEEPSLATE_ORE_REPLACEABLES).add(block);
        this.tag(BlockTags.BASE_STONE_OVERWORLD).add(block);
    }
}
