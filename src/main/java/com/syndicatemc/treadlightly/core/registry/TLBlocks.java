package com.syndicatemc.treadlightly.core.registry;

import com.syndicatemc.treadlightly.common.block.*;
import com.syndicatemc.treadlightly.core.TreadLightly;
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
import net.neoforged.neoforge.registries.DeferredBlock;

import static net.minecraft.world.item.crafting.Ingredient.of;

public class TLBlocks {
    public static final BlockSubRegistryHelper BLOCKS = TreadLightly.REGISTRY_HELPER.getBlockSubHelper();

    public static final DeferredBlock<Block> SHORTER_GRASS = BLOCKS.createBlock("shorter_grass", () -> new ShorterGrassBlock(TLBlockProperties.GRASS));
    public static final DeferredBlock<Block> CUT_GRASS = BLOCKS.createBlock("cut_grass", () -> new ShorterGrassBlock(TLBlockProperties.GRASS));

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
    public static final DeferredBlock<Block> TALL_SPORE_SPROUTS = BLOCKS.createBlock("tall_spore_sprouts", () -> new DoublePlantBlock(TLBlockProperties.SPORE_SPROUTS));

    //flowers
    public static final DeferredBlock<Block> MARIGOLD = BLOCKS.createBlock("marigold", () -> new FlowerBlock(MobEffects.GLOWING, 4, PropertyUtil.flower()));
    public static final DeferredBlock<Block> ROSE = BLOCKS.createBlock("rose", () -> new FlowerBlock(MobEffects.REGENERATION, 3, PropertyUtil.flower()));
    public static final DeferredBlock<Block> ECHINACEA = BLOCKS.createBlock("echinacea", () -> new TallFlowerBlock(PropertyUtil.flower()));

    //mushrooms
    public static final DeferredBlock<Block> MOREL = BLOCKS.createBlock("morel", () -> new MushroomBlock(TreeFeatures.HUGE_BROWN_MUSHROOM, TLBlockProperties.MOREL));
    public static final DeferredBlock<Block> CHANTERELLE = BLOCKS.createBlock("chanterelle", () -> new MushroomBlock(TreeFeatures.HUGE_BROWN_MUSHROOM, TLBlockProperties.CHANTERELLE));

    public static final class TLBlockProperties {
        public static final Properties GRASS = Properties.ofFullCopy(Blocks.SHORT_GRASS);
        public static final Properties DRY_GRASS = Properties.ofFullCopy(Blocks.SHORT_GRASS).mapColor(MapColor.TERRACOTTA_YELLOW);
        public static final Properties BUSH = Properties.ofFullCopy(Blocks.SHORT_GRASS);
        public static final Properties FOLIAGE_TOUGH = Properties.ofFullCopy(Blocks.BAMBOO_SAPLING).offsetType(BlockBehaviour.OffsetType.NONE);
        public static final Properties LEAF_LITTER = Properties.ofFullCopy(Blocks.PINK_PETALS).mapColor(MapColor.PLANT).replaceable();
        public static final Properties DRY_LEAF_LITTER = Properties.ofFullCopy(Blocks.PINK_PETALS).mapColor(MapColor.COLOR_BROWN).replaceable();
        public static final Properties SPORE_SPROUTS = Properties.ofFullCopy(Blocks.SHORT_GRASS).mapColor(MapColor.COLOR_PURPLE);

        public static final Properties MOREL = Properties.ofFullCopy(Blocks.BROWN_MUSHROOM).mapColor(MapColor.TERRACOTTA_BROWN);
        public static final Properties CHANTERELLE = Properties.ofFullCopy(Blocks.BROWN_MUSHROOM).mapColor(MapColor.TERRACOTTA_YELLOW);
    }

    public static void setupTabEditors() {
        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID)
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.SHORT_GRASS), CUT_GRASS, SHORTER_GRASS)
                .addItemsAfter(of(Items.FERN), BUSH)
                .addItemsAfter(of(Items.DEAD_BUSH), SHORT_DRY_GRASS, TALL_DRY_GRASS)
                .addItemsAfter(of(Items.HANGING_ROOTS), LEAF_LITTER, DRY_LEAF_LITTER, PINE_PILE)
                .addItemsAfter(of(Items.BAMBOO), BAMBOO_SHOOTS)
                .addItemsBefore(of(Items.BIG_DRIPLEAF), CUT_SPORE_SPROUTS, SHORT_SPORE_SPROUTS, TALL_SPORE_SPROUTS);

        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_flowers")
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.POPPY), MARIGOLD)
                .addItemsAfter(of(Items.BLUE_ORCHID), ROSE);

        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID + "_mushrooms")
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.RED_MUSHROOM), MOREL, CHANTERELLE);
    }
}
