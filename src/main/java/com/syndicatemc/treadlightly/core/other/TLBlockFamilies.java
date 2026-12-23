package com.syndicatemc.treadlightly.core.other;

import net.minecraft.data.BlockFamily;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

public class TLBlockFamilies {
    public static final BlockFamily COBBLED_ANDESITE_FAMILY = new BlockFamily.Builder(COBBLED_ANDESITE.get()).stairs(COBBLED_ANDESITE_STAIRS.get()).slab(COBBLED_ANDESITE_SLAB.get()).wall(COBBLED_ANDESITE_WALL.get()).getFamily();
    public static final BlockFamily COBBLED_DIORITE_FAMILY = new BlockFamily.Builder(COBBLED_DIORITE.get()).stairs(COBBLED_DIORITE_STAIRS.get()).slab(COBBLED_DIORITE_SLAB.get()).wall(COBBLED_DIORITE_WALL.get()).getFamily();
    public static final BlockFamily COBBLED_GRANITE_FAMILY = new BlockFamily.Builder(COBBLED_GRANITE.get()).stairs(COBBLED_GRANITE_STAIRS.get()).slab(COBBLED_GRANITE_SLAB.get()).wall(COBBLED_GRANITE_WALL.get()).getFamily();
    public static final BlockFamily COBBLED_MALACHITE_FAMILY = new BlockFamily.Builder(COBBLED_MALACHITE.get()).stairs(COBBLED_MALACHITE_STAIRS.get()).slab(COBBLED_MALACHITE_SLAB.get()).wall(COBBLED_MALACHITE_WALL.get()).getFamily();
    public static final BlockFamily COBBLED_TUFF_FAMILY = new BlockFamily.Builder(COBBLED_TUFF.get()).stairs(COBBLED_TUFF_STAIRS.get()).slab(COBBLED_TUFF_SLAB.get()).wall(COBBLED_TUFF_WALL.get()).getFamily();

    public static final BlockFamily ANDESITE_BRICK_FAMILY = new BlockFamily.Builder(ANDESITE_BRICKS.get()).stairs(ANDESITE_BRICK_STAIRS.get()).slab(ANDESITE_BRICK_SLAB.get()).wall(ANDESITE_BRICK_WALL.get()).getFamily();
    public static final BlockFamily DIORITE_BRICK_FAMILY = new BlockFamily.Builder(DIORITE_BRICKS.get()).stairs(DIORITE_BRICK_STAIRS.get()).slab(DIORITE_BRICK_SLAB.get()).wall(DIORITE_BRICK_WALL.get()).getFamily();
    public static final BlockFamily GRANITE_BRICK_FAMILY = new BlockFamily.Builder(GRANITE_BRICKS.get()).stairs(GRANITE_BRICK_STAIRS.get()).slab(GRANITE_BRICK_SLAB.get()).wall(GRANITE_BRICK_WALL.get()).getFamily();
    public static final BlockFamily MALACHITE_BRICK_FAMILY = new BlockFamily.Builder(MALACHITE_BRICKS.get()).stairs(MALACHITE_BRICK_STAIRS.get()).slab(MALACHITE_BRICK_SLAB.get()).wall(MALACHITE_BRICK_WALL.get()).getFamily();

    public static final BlockFamily ANDESITE_TILE_FAMILY = new BlockFamily.Builder(ANDESITE_TILES.get()).stairs(ANDESITE_TILE_STAIRS.get()).slab(ANDESITE_TILE_SLAB.get()).wall(ANDESITE_TILE_WALL.get()).getFamily();
    public static final BlockFamily DIORITE_TILE_FAMILY = new BlockFamily.Builder(DIORITE_TILES.get()).stairs(DIORITE_TILE_STAIRS.get()).slab(DIORITE_TILE_SLAB.get()).wall(DIORITE_TILE_WALL.get()).getFamily();
    public static final BlockFamily GRANITE_TILE_FAMILY = new BlockFamily.Builder(GRANITE_TILES.get()).stairs(GRANITE_TILE_STAIRS.get()).slab(GRANITE_TILE_SLAB.get()).wall(GRANITE_TILE_WALL.get()).getFamily();
    public static final BlockFamily MALACHITE_TILE_FAMILY = new BlockFamily.Builder(MALACHITE_TILES.get()).stairs(MALACHITE_TILE_STAIRS.get()).slab(MALACHITE_TILE_SLAB.get()).wall(MALACHITE_TILE_WALL.get()).getFamily();
    public static final BlockFamily TUFF_TILE_FAMILY = new BlockFamily.Builder(TUFF_TILES.get()).stairs(TUFF_TILE_STAIRS.get()).slab(TUFF_TILE_SLAB.get()).wall(TUFF_TILE_WALL.get()).getFamily();

    public static final BlockFamily MALACHITE_FAMILY = new BlockFamily.Builder(MALACHITE.get()).stairs(MALACHITE_STAIRS.get()).slab(MALACHITE_SLAB.get()).wall(MALACHITE_WALL.get()).getFamily();
    public static final BlockFamily POLISHED_MALACHITE_FAMILY = new BlockFamily.Builder(POLISHED_MALACHITE.get()).stairs(POLISHED_MALACHITE_STAIRS.get()).slab(POLISHED_MALACHITE_SLAB.get()).wall(POLISHED_MALACHITE_WALL.get()).getFamily();
}
