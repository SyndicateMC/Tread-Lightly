package com.syndicatemc.treadlightly.core.registry;

import com.syndicatemc.treadlightly.common.item.ConverterItem;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLBlockTags;
import com.teamabnormals.blueprint.core.util.item.CreativeModeTabContentsPopulator;
import com.teamabnormals.blueprint.core.util.registry.ItemSubRegistryHelper;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.registries.DeferredItem;

import static net.minecraft.world.item.crafting.Ingredient.of;

public class TLItems {
    public static final ItemSubRegistryHelper ITEMS = TreadLightly.REGISTRY_HELPER.getItemSubHelper();

    public static final DeferredItem<Item> GRASS_SEEDS = ITEMS.createItem("grass_seeds", () -> new ConverterItem(new Item.Properties(), TLBlockTags.GRASS_SEEDS_PLANTABLE, Blocks.GRASS_BLOCK));
    public static final DeferredItem<Item> MYCELIUM_SPORES = ITEMS.createItem("mycelium_spores", () -> new ConverterItem(new Item.Properties(), TLBlockTags.MYCELIUM_SPORES_PLANTABLE, Blocks.MYCELIUM));
    public static final DeferredItem<Item> HUMUS = ITEMS.createItem("humus", () -> new ConverterItem(new Item.Properties(), TLBlockTags.HUMUS_PLACEABLE, Blocks.PODZOL));

    public static void setupTabEditors() {
        CreativeModeTabContentsPopulator.mod(TreadLightly.MOD_ID)
                .tab(CreativeModeTabs.NATURAL_BLOCKS)
                .addItemsBefore(of(Items.WHEAT_SEEDS), GRASS_SEEDS, MYCELIUM_SPORES, HUMUS);
    }
}
