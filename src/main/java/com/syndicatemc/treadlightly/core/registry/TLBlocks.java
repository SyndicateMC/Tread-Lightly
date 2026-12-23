package com.syndicatemc.treadlightly.core.registry;

import com.syndicatemc.treadlightly.common.block.*;
import com.syndicatemc.treadlightly.core.TLConfig;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.TLConstants;
import com.teamabnormals.blueprint.core.util.PropertyUtil;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.minecraft.world.item.crafting.Ingredient.of;

public class TLBlocks {
    public static final BlockSubRegistryHelper BLOCKS = TreadLightly.REGISTRY_HELPER.getBlockSubHelper();

    public static final DeferredBlock<Block> SHORTER_GRASS = BLOCKS.createBlock("shorter_grass", () -> new ShorterGrassBlock(TLBlockProperties.GRASS));
    public static final DeferredBlock<Block> CUT_GRASS = BLOCKS.createBlock("cut_grass", () -> new ShorterGrassBlock(TLBlockProperties.CUT_GRASS));

    public static final DeferredBlock<Block> SHORT_DRY_GRASS = BLOCKS.createBlock("short_dry_grass", () -> new ShortDryGrassBlock(TLBlockProperties.DRY_GRASS));
    public static final DeferredBlock<Block> TALL_DRY_GRASS = BLOCKS.createBlock("tall_dry_grass", () -> new TallDryGrassBlock(TLBlockProperties.DRY_GRASS));

    public static final DeferredBlock<Block> BUSH = BLOCKS.createBlock("bush", () -> new BasicFoliageBlock(TLBlockProperties.BUSH));
    public static final DeferredBlock<Block> WHEATGRASS = BLOCKS.createBlock("wheatgrass", () -> new BasicFoliageBlock(TLBlockProperties.GRASS));

    public static final DeferredBlock<Block> LEAF_LITTER = BLOCKS.createBlock("leaf_litter", () -> new LitterBlock(TLBlockProperties.LEAF_LITTER));
    public static final DeferredBlock<Block> DRY_LEAF_LITTER = BLOCKS.createBlock("dry_leaf_litter", () -> new LitterBlock(TLBlockProperties.DRY_LEAF_LITTER));
    public static final DeferredBlock<Block> PINE_PILE = BLOCKS.createBlock("pine_pile", () -> new LitterBlock(TLBlockProperties.LEAF_LITTER));

    public static final DeferredBlock<Block> BAMBOO_SHOOTS = BLOCKS.createBlock("bamboo_shoots", () -> new BambooShootsBlock(TLBlockProperties.FOLIAGE_TOUGH));

    public static final DeferredBlock<Block> CUT_SPORE_SPROUTS = BLOCKS.createBlock("cut_spore_sprouts", () -> new CutSporeSproutsBlock(TLBlockProperties.SPORE_SPROUTS));
    public static final DeferredBlock<Block> SHORT_SPORE_SPROUTS = BLOCKS.createBlock("short_spore_sprouts", () -> new ShortSporeSproutsBlock(TLBlockProperties.SPORE_SPROUTS));
    public static final DeferredBlock<Block> TALL_SPORE_SPROUTS = BLOCKS.createBlock("tall_spore_sprouts", () -> new BasicFoliageBlock(TLBlockProperties.SPORE_SPROUTS));

    //flowers
    public static final DeferredBlock<Block> MARIGOLD = BLOCKS.createBlock("marigold", () -> new FlowerBlock(MobEffects.GLOWING, 4, PropertyUtil.flower()));
    public static final DeferredBlock<Block> POTTED_MARIGOLD = BLOCKS.createBlockNoItem("potted_marigold", () -> new FlowerPotBlock(MARIGOLD.get(), PropertyUtil.flowerPot()));
    public static final DeferredBlock<Block> ROSE = BLOCKS.createBlock("rose", () -> new FlowerBlock(MobEffects.REGENERATION, 3, PropertyUtil.flower()));
    public static final DeferredBlock<Block> POTTED_ROSE = BLOCKS.createBlockNoItem("potted_rose", () -> new FlowerPotBlock(ROSE.get(), PropertyUtil.flowerPot()));
    public static final DeferredBlock<Block> ECHINACEA = BLOCKS.createBlock("echinacea", () -> new TallFlowerBlock(PropertyUtil.flower()));

    //mushrooms
    public static final DeferredBlock<Block> MOREL = BLOCKS.createBlock("morel", () -> new MushroomBlock(TreeFeatures.HUGE_BROWN_MUSHROOM, TLBlockProperties.MOREL));
    public static final DeferredBlock<Block> CHANTERELLE = BLOCKS.createBlock("chanterelle", () -> new MushroomBlock(TreeFeatures.HUGE_BROWN_MUSHROOM, TLBlockProperties.CHANTERELLE));

    //stone
    public static final DeferredBlock<Block> COBBLED_ANDESITE = BLOCKS.createBlock("cobbled_andesite", () -> new Block(TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> COBBLED_ANDESITE_STAIRS = BLOCKS.createBlock("cobbled_andesite_stairs", () -> new StairBlock(COBBLED_ANDESITE.get().defaultBlockState(), TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> COBBLED_ANDESITE_SLAB = BLOCKS.createBlock("cobbled_andesite_slab", () -> new SlabBlock(TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> COBBLED_ANDESITE_WALL = BLOCKS.createBlock("cobbled_andesite_wall", () -> new WallBlock(TLBlockProperties.ANDESITE));

    public static final DeferredBlock<Block> COBBLED_DIORITE = BLOCKS.createBlock("cobbled_diorite", () -> new Block(TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> COBBLED_DIORITE_STAIRS = BLOCKS.createBlock("cobbled_diorite_stairs", () -> new StairBlock(COBBLED_DIORITE.get().defaultBlockState(), TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> COBBLED_DIORITE_SLAB = BLOCKS.createBlock("cobbled_diorite_slab", () -> new SlabBlock(TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> COBBLED_DIORITE_WALL = BLOCKS.createBlock("cobbled_diorite_wall", () -> new WallBlock(TLBlockProperties.DIORITE));

    public static final DeferredBlock<Block> COBBLED_GRANITE = BLOCKS.createBlock("cobbled_granite", () -> new Block(TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> COBBLED_GRANITE_STAIRS = BLOCKS.createBlock("cobbled_granite_stairs", () -> new StairBlock(COBBLED_GRANITE.get().defaultBlockState(), TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> COBBLED_GRANITE_SLAB = BLOCKS.createBlock("cobbled_granite_slab", () -> new SlabBlock(TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> COBBLED_GRANITE_WALL = BLOCKS.createBlock("cobbled_granite_wall", () -> new WallBlock(TLBlockProperties.GRANITE));

    public static final DeferredBlock<Block> COBBLED_MALACHITE = BLOCKS.createBlock("cobbled_malachite", () -> new Block(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> COBBLED_MALACHITE_STAIRS = BLOCKS.createBlock("cobbled_malachite_stairs", () -> new StairBlock(COBBLED_MALACHITE.get().defaultBlockState(), TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> COBBLED_MALACHITE_SLAB = BLOCKS.createBlock("cobbled_malachite_slab", () -> new SlabBlock(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> COBBLED_MALACHITE_WALL = BLOCKS.createBlock("cobbled_malachite_wall", () -> new WallBlock(TLBlockProperties.MALACHITE));

    public static final DeferredBlock<Block> COBBLED_TUFF = BLOCKS.createBlock("cobbled_tuff", () -> new Block(TLBlockProperties.TUFF));
    public static final DeferredBlock<Block> COBBLED_TUFF_STAIRS = BLOCKS.createBlock("cobbled_tuff_stairs", () -> new StairBlock(COBBLED_TUFF.get().defaultBlockState(), TLBlockProperties.TUFF));
    public static final DeferredBlock<Block> COBBLED_TUFF_SLAB = BLOCKS.createBlock("cobbled_tuff_slab", () -> new SlabBlock(TLBlockProperties.TUFF));
    public static final DeferredBlock<Block> COBBLED_TUFF_WALL = BLOCKS.createBlock("cobbled_tuff_wall", () -> new WallBlock(TLBlockProperties.TUFF));

    public static final DeferredBlock<Block> ANDESITE_BRICKS = BLOCKS.createBlock("andesite_bricks", () -> new Block(TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_BRICK_STAIRS = BLOCKS.createBlock("andesite_brick_stairs", () -> new StairBlock(ANDESITE_BRICKS.get().defaultBlockState(), TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_BRICK_SLAB = BLOCKS.createBlock("andesite_brick_slab", () -> new SlabBlock(TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_BRICK_WALL = BLOCKS.createBlock("andesite_brick_wall", () -> new WallBlock(TLBlockProperties.ANDESITE));

    public static final DeferredBlock<Block> DIORITE_BRICKS = BLOCKS.createBlock("diorite_bricks", () -> new Block(TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> DIORITE_BRICK_STAIRS = BLOCKS.createBlock("diorite_brick_stairs", () -> new StairBlock(DIORITE_BRICKS.get().defaultBlockState(), TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> DIORITE_BRICK_SLAB = BLOCKS.createBlock("diorite_brick_slab", () -> new SlabBlock(TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> DIORITE_BRICK_WALL = BLOCKS.createBlock("diorite_brick_wall", () -> new WallBlock(TLBlockProperties.DIORITE));

    public static final DeferredBlock<Block> GRANITE_BRICKS = BLOCKS.createBlock("granite_bricks", () -> new Block(TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> GRANITE_BRICK_STAIRS = BLOCKS.createBlock("granite_brick_stairs", () -> new StairBlock(GRANITE_BRICKS.get().defaultBlockState(), TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> GRANITE_BRICK_SLAB = BLOCKS.createBlock("granite_brick_slab", () -> new SlabBlock(TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> GRANITE_BRICK_WALL = BLOCKS.createBlock("granite_brick_wall", () -> new WallBlock(TLBlockProperties.GRANITE));

    public static final DeferredBlock<Block> MALACHITE_BRICKS = BLOCKS.createBlock("malachite_bricks", () -> new Block(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_BRICK_STAIRS = BLOCKS.createBlock("malachite_brick_stairs", () -> new StairBlock(MALACHITE_BRICKS.get().defaultBlockState(), TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_BRICK_SLAB = BLOCKS.createBlock("malachite_brick_slab", () -> new SlabBlock(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_BRICK_WALL = BLOCKS.createBlock("malachite_brick_wall", () -> new WallBlock(TLBlockProperties.MALACHITE));

    public static final DeferredBlock<Block> ANDESITE_TILES = BLOCKS.createBlock("andesite_tiles", () -> new Block(TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_TILE_STAIRS = BLOCKS.createBlock("andesite_tile_stairs", () -> new StairBlock(ANDESITE_TILES.get().defaultBlockState(), TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_TILE_SLAB = BLOCKS.createBlock("andesite_tile_slab", () -> new SlabBlock(TLBlockProperties.ANDESITE));
    public static final DeferredBlock<Block> ANDESITE_TILE_WALL = BLOCKS.createBlock("andesite_tile_wall", () -> new WallBlock(TLBlockProperties.ANDESITE));

    public static final DeferredBlock<Block> DIORITE_TILES = BLOCKS.createBlock("diorite_tiles", () -> new Block(TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> DIORITE_TILE_STAIRS = BLOCKS.createBlock("diorite_tile_stairs", () -> new StairBlock(DIORITE_TILES.get().defaultBlockState(), TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> DIORITE_TILE_SLAB = BLOCKS.createBlock("diorite_tile_slab", () -> new SlabBlock(TLBlockProperties.DIORITE));
    public static final DeferredBlock<Block> DIORITE_TILE_WALL = BLOCKS.createBlock("diorite_tile_wall", () -> new WallBlock(TLBlockProperties.DIORITE));

    public static final DeferredBlock<Block> GRANITE_TILES = BLOCKS.createBlock("granite_tiles", () -> new Block(TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> GRANITE_TILE_STAIRS = BLOCKS.createBlock("granite_tile_stairs", () -> new StairBlock(GRANITE_TILES.get().defaultBlockState(), TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> GRANITE_TILE_SLAB = BLOCKS.createBlock("granite_tile_slab", () -> new SlabBlock(TLBlockProperties.GRANITE));
    public static final DeferredBlock<Block> GRANITE_TILE_WALL = BLOCKS.createBlock("granite_tile_wall", () -> new WallBlock(TLBlockProperties.GRANITE));

    public static final DeferredBlock<Block> MALACHITE_TILES = BLOCKS.createBlock("malachite_tiles", () -> new Block(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_TILE_STAIRS = BLOCKS.createBlock("malachite_tile_stairs", () -> new StairBlock(MALACHITE_TILES.get().defaultBlockState(), TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_TILE_SLAB = BLOCKS.createBlock("malachite_tile_slab", () -> new SlabBlock(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_TILE_WALL = BLOCKS.createBlock("malachite_tile_wall", () -> new WallBlock(TLBlockProperties.MALACHITE));

    public static final DeferredBlock<Block> TUFF_TILES = BLOCKS.createBlock("tuff_tiles", () -> new Block(TLBlockProperties.TUFF_BRICKS));
    public static final DeferredBlock<Block> TUFF_TILE_STAIRS = BLOCKS.createBlock("tuff_tile_stairs", () -> new StairBlock(TUFF_TILES.get().defaultBlockState(), TLBlockProperties.TUFF_BRICKS));
    public static final DeferredBlock<Block> TUFF_TILE_SLAB = BLOCKS.createBlock("tuff_tile_slab", () -> new SlabBlock(TLBlockProperties.TUFF_BRICKS));
    public static final DeferredBlock<Block> TUFF_TILE_WALL = BLOCKS.createBlock("tuff_tile_wall", () -> new WallBlock(TLBlockProperties.TUFF_BRICKS));

    public static final DeferredBlock<Block> PEBBLES = BLOCKS.createBlock("pebbles", () -> new LitterBlock(TLBlockProperties.PEBBLES));
    public static final DeferredBlock<Block> ANDESITE_PEBBLES = BLOCKS.createBlock("andesite_pebbles", () -> new LitterBlock(TLBlockProperties.ANDESITE_PEBBLES));
    public static final DeferredBlock<Block> DIORITE_PEBBLES = BLOCKS.createBlock("diorite_pebbles", () -> new LitterBlock(TLBlockProperties.DIORITE_PEBBLES));
    public static final DeferredBlock<Block> GRANITE_PEBBLES = BLOCKS.createBlock("granite_pebbles", () -> new LitterBlock(TLBlockProperties.GRANITE_PEBBLES));
    public static final DeferredBlock<Block> MALACHITE_PEBBLES = BLOCKS.createBlock("malachite_pebbles", () -> new LitterBlock(TLBlockProperties.MALACHITE_PEBBLES));
    public static final DeferredBlock<Block> TUFF_PEBBLES = BLOCKS.createBlock("tuff_pebbles", () -> new LitterBlock(TLBlockProperties.TUFF_PEBBLES));

    public static final DeferredBlock<Block> ANDESITE_SPELEOTHEM = BLOCKS.createBlock("andesite_speleothem", () -> new SpeleothemBlock(TLBlockProperties.ANDESITE_SPELEOTHEM));

    public static final DeferredBlock<Block> MALACHITE = BLOCKS.createBlock("malachite", () -> new Block(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_STAIRS = BLOCKS.createBlock("malachite_stairs", () -> new StairBlock(MALACHITE.get().defaultBlockState(), TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_SLAB = BLOCKS.createBlock("malachite_slab", () -> new SlabBlock(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> MALACHITE_WALL = BLOCKS.createBlock("malachite_wall", () -> new WallBlock(TLBlockProperties.MALACHITE));

    public static final DeferredBlock<Block> POLISHED_MALACHITE = BLOCKS.createBlock("polished_malachite", () -> new Block(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> POLISHED_MALACHITE_STAIRS = BLOCKS.createBlock("polished_malachite_stairs", () -> new StairBlock(POLISHED_MALACHITE.get().defaultBlockState(), TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> POLISHED_MALACHITE_SLAB = BLOCKS.createBlock("polished_malachite_slab", () -> new SlabBlock(TLBlockProperties.MALACHITE));
    public static final DeferredBlock<Block> POLISHED_MALACHITE_WALL = BLOCKS.createBlock("polished_malachite_wall", () -> new WallBlock(TLBlockProperties.MALACHITE));

    public static final class TLBlockProperties {
        public static final Properties GRASS = Properties.ofFullCopy(Blocks.SHORT_GRASS);
        public static final Properties CUT_GRASS = Properties.ofFullCopy(Blocks.SHORT_GRASS).offsetType(BlockBehaviour.OffsetType.XZ);
        public static final Properties DRY_GRASS = Properties.ofFullCopy(Blocks.SHORT_GRASS).mapColor(MapColor.TERRACOTTA_YELLOW);
        public static final Properties BUSH = Properties.ofFullCopy(Blocks.SHORT_GRASS);
        public static final Properties FOLIAGE_TOUGH = Properties.ofFullCopy(Blocks.BAMBOO_SAPLING).offsetType(BlockBehaviour.OffsetType.NONE);
        public static final Properties LEAF_LITTER = Properties.ofFullCopy(Blocks.PINK_PETALS).mapColor(MapColor.PLANT).replaceable();
        public static final Properties DRY_LEAF_LITTER = Properties.ofFullCopy(Blocks.PINK_PETALS).mapColor(MapColor.COLOR_BROWN).replaceable();
        public static final Properties SPORE_SPROUTS = Properties.ofFullCopy(Blocks.SHORT_GRASS).mapColor(MapColor.COLOR_PURPLE).offsetType(BlockBehaviour.OffsetType.XZ);

        public static final Properties MOREL = Properties.ofFullCopy(Blocks.BROWN_MUSHROOM).mapColor(MapColor.TERRACOTTA_BROWN);
        public static final Properties CHANTERELLE = Properties.ofFullCopy(Blocks.BROWN_MUSHROOM).mapColor(MapColor.TERRACOTTA_YELLOW);

        public static final Properties ANDESITE = Properties.ofFullCopy(Blocks.ANDESITE);
        public static final Properties DIORITE = Properties.ofFullCopy(Blocks.DIORITE);
        public static final Properties GRANITE = Properties.ofFullCopy(Blocks.GRANITE);
        public static final Properties MALACHITE = Properties.ofFullCopy(Blocks.ANDESITE).mapColor(MapColor.TERRACOTTA_CYAN);
        public static final Properties TUFF = Properties.ofFullCopy(Blocks.TUFF);

        public static final Properties TUFF_BRICKS = Properties.ofFullCopy(Blocks.TUFF_BRICKS);

        public static final Properties PEBBLES = Properties.ofFullCopy(Blocks.COBBLESTONE).instabreak().noCollission().pushReaction(PushReaction.DESTROY);
        public static final Properties ANDESITE_PEBBLES = Properties.ofFullCopy(Blocks.ANDESITE).instabreak().noCollission().pushReaction(PushReaction.DESTROY);
        public static final Properties DIORITE_PEBBLES = Properties.ofFullCopy(Blocks.DIORITE).instabreak().noCollission().pushReaction(PushReaction.DESTROY);
        public static final Properties GRANITE_PEBBLES = Properties.ofFullCopy(Blocks.GRANITE).instabreak().noCollission().pushReaction(PushReaction.DESTROY);
        public static final Properties MALACHITE_PEBBLES = Properties.ofFullCopy(Blocks.ANDESITE).mapColor(MapColor.TERRACOTTA_CYAN).instabreak().noCollission().pushReaction(PushReaction.DESTROY);
        public static final Properties TUFF_PEBBLES = Properties.ofFullCopy(Blocks.TUFF).instabreak().noCollission().pushReaction(PushReaction.DESTROY);

        public static final Properties ANDESITE_SPELEOTHEM = Properties.ofFullCopy(Blocks.ANDESITE).instabreak().noCollission().offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY);
    }

    public static void setupTabEditors() {
        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID)
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.SHORT_GRASS), CUT_GRASS, SHORTER_GRASS)
                .addItemsAfter(of(Items.FERN), BUSH)
                .addItemsAfter(of(Items.DEAD_BUSH), SHORT_DRY_GRASS, TALL_DRY_GRASS)
                .addItemsAfter(of(Items.HANGING_ROOTS), LEAF_LITTER, DRY_LEAF_LITTER, PINE_PILE)
                .addItemsAfter(of(Items.BAMBOO), BAMBOO_SHOOTS)
                .addItemsBefore(of(Items.BIG_DRIPLEAF), CUT_SPORE_SPROUTS, SHORT_SPORE_SPROUTS, TALL_SPORE_SPROUTS)
                .addItemsAfter(of(Items.STONE), PEBBLES)
                .addItemsAfter(of(Items.GRANITE), GRANITE_PEBBLES)
                .addItemsAfter(of(Items.DIORITE), DIORITE_PEBBLES)
                .addItemsAfter(of(Items.ANDESITE), ANDESITE_PEBBLES, MALACHITE, MALACHITE_PEBBLES)
                .addItemsAfter(of(Items.TUFF), TUFF_PEBBLES)
                .tab(CreativeModeTabs.BUILDING_BLOCKS)
                .addItemsBefore(of(Items.DEEPSLATE),
                        MALACHITE, MALACHITE_STAIRS, MALACHITE_SLAB, MALACHITE_WALL,
                        POLISHED_MALACHITE, POLISHED_MALACHITE_STAIRS, POLISHED_MALACHITE_SLAB, POLISHED_MALACHITE_WALL,
                        MALACHITE_BRICKS, MALACHITE_BRICK_STAIRS, MALACHITE_BRICK_SLAB, MALACHITE_BRICK_WALL,
                        MALACHITE_TILES, MALACHITE_TILE_STAIRS, MALACHITE_TILE_SLAB, MALACHITE_TILE_WALL
                );

        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_flowers")
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.POPPY), MARIGOLD)
                .addItemsAfter(of(Items.BLUE_ORCHID), ROSE)
                .addItemsAfter(of(Items.ROSE_BUSH), ECHINACEA);

        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_mushrooms")
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.RED_MUSHROOM), MOREL, CHANTERELLE);

        if (TLConfig.COMMON.cobbledStones.get()) CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_cobbled_stones")
                .tab(CreativeModeTabs.BUILDING_BLOCKS)
                .addItemsBefore(of(Items.GRANITE), COBBLED_GRANITE, COBBLED_GRANITE_STAIRS, COBBLED_GRANITE_SLAB, COBBLED_GRANITE_WALL)
                .addItemsBefore(of(Items.DIORITE), COBBLED_DIORITE, COBBLED_DIORITE_STAIRS, COBBLED_DIORITE_SLAB, COBBLED_DIORITE_WALL)
                .addItemsBefore(of(Items.ANDESITE), COBBLED_ANDESITE, COBBLED_ANDESITE_STAIRS, COBBLED_ANDESITE_SLAB, COBBLED_ANDESITE_WALL)
                .addItemsBefore(of(TLBlocks.MALACHITE), COBBLED_MALACHITE, COBBLED_MALACHITE_STAIRS, COBBLED_MALACHITE_SLAB, COBBLED_MALACHITE_WALL)
                .addItemsBefore(of(Items.TUFF), COBBLED_TUFF, COBBLED_TUFF_STAIRS, COBBLED_TUFF_SLAB, COBBLED_TUFF_WALL);

        if (!ModList.get().isLoaded(TLConstants.CAVERNS_AND_CHASMS)) CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_stone_bricks")
                .tab(CreativeModeTabs.BUILDING_BLOCKS)
                .addItemsAfter(of(Items.POLISHED_GRANITE_SLAB), GRANITE_BRICKS, GRANITE_BRICK_STAIRS, GRANITE_BRICK_SLAB, GRANITE_BRICK_WALL, GRANITE_TILES, GRANITE_TILE_STAIRS, GRANITE_TILE_SLAB, GRANITE_TILE_WALL)
                .addItemsAfter(of(Items.POLISHED_DIORITE_SLAB), DIORITE_BRICKS, DIORITE_BRICK_STAIRS, DIORITE_BRICK_SLAB, DIORITE_BRICK_WALL, DIORITE_TILES, DIORITE_TILE_STAIRS, DIORITE_TILE_SLAB, DIORITE_TILE_WALL)
                .addItemsAfter(of(Items.POLISHED_ANDESITE_SLAB), ANDESITE_BRICKS, ANDESITE_BRICK_STAIRS, ANDESITE_BRICK_SLAB, ANDESITE_BRICK_WALL, ANDESITE_TILES, ANDESITE_TILE_STAIRS, ANDESITE_TILE_SLAB, ANDESITE_TILE_WALL)
                .addItemsAfter(of(Items.TUFF_BRICK_WALL), TUFF_TILES, TUFF_TILE_STAIRS, TUFF_TILE_SLAB, TUFF_TILE_WALL);
        else if (TLConfig.COMMON.cobbledStones.get()) CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_stone_bricks_cc")
                .tab(CreativeModeTabs.BUILDING_BLOCKS)
                .addItemsAfter(of(COBBLED_GRANITE_WALL), GRANITE_BRICKS, GRANITE_BRICK_STAIRS, GRANITE_BRICK_SLAB, GRANITE_BRICK_WALL, GRANITE_TILES, GRANITE_TILE_STAIRS, GRANITE_TILE_SLAB, GRANITE_TILE_WALL)
                .addItemsAfter(of(COBBLED_DIORITE_WALL), DIORITE_BRICKS, DIORITE_BRICK_STAIRS, DIORITE_BRICK_SLAB, DIORITE_BRICK_WALL, DIORITE_TILES, DIORITE_TILE_STAIRS, DIORITE_TILE_SLAB, DIORITE_TILE_WALL)
                .addItemsAfter(of(COBBLED_ANDESITE_WALL), ANDESITE_BRICKS, ANDESITE_BRICK_STAIRS, ANDESITE_BRICK_SLAB, ANDESITE_BRICK_WALL, ANDESITE_TILES, ANDESITE_TILE_STAIRS, ANDESITE_TILE_SLAB, ANDESITE_TILE_WALL);

        if (ModList.get().isLoaded(TLConstants.CAVERNS_AND_CHASMS)) CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_schist")
                .tab(CreativeModeTabs.BUILDING_BLOCKS)
                .addItemsAfter(of(Items.TUFF_BRICK_WALL), TUFF_TILES, TUFF_TILE_STAIRS, TUFF_TILE_SLAB, TUFF_TILE_WALL);
    }
}
