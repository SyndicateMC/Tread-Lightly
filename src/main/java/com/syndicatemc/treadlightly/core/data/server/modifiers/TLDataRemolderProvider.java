package com.syndicatemc.treadlightly.core.data.server.modifiers;

import com.mojang.serialization.Codec;
import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import com.teamabnormals.blueprint.common.remolder.data.RemolderProvider;
import com.teamabnormals.blueprint.common.remolder.util.LootRemolders;
import net.minecraft.advancements.critereon.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolSingletonContainer;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static com.teamabnormals.blueprint.common.remolder.RemolderTypes.*;
import static com.teamabnormals.blueprint.common.remolder.data.DynamicReference.target;
import static com.teamabnormals.blueprint.common.remolder.data.DynamicReference.value;
import static com.teamabnormals.blueprint.common.remolder.util.LootRemolders.replacePools;

public class TLDataRemolderProvider extends RemolderProvider {
    public TLDataRemolderProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(TreadLightly.MOD_ID, PackOutput.Target.DATA_PACK, output, provider);
    }

    @Override
    protected void registerEntries(HolderLookup.Provider provider) {
        String shortGrass = "loot_table/blocks/short_grass";
        this.entry(shortGrass)
                .path(shortGrass)
                .remolder(replace(
                        target("pools[].entries[].children[1].name"),
                        value(TLItems.GRASS_SEEDS.getRegisteredName(), Codec.STRING)
                ));
        String tallGrass = "loot_table/blocks/tall_grass";
        this.entry(tallGrass)
                .path(tallGrass)
                .remolder(sequence(
                        replace(
                            target("pools[0].entries[].children[1].name"),
                            value(TLItems.GRASS_SEEDS.getRegisteredName(), Codec.STRING)),
                        replace(
                                target("pools[1].entries[].children[1].name"),
                                value(TLItems.GRASS_SEEDS.getRegisteredName(), Codec.STRING))
                ));

        String fern = "loot_table/blocks/fern";
        this.entry(fern)
                .path(fern)
                .remolder(replace(
                        target("pools[].entries[].children[1].name"),
                        value(TLItems.GRASS_SEEDS.getRegisteredName(), Codec.STRING)
                ));
        String largeFern = "loot_table/blocks/large_fern";
        this.entry(largeFern)
                .path(largeFern)
                .remolder(sequence(
                        replace(
                                target("pools[0].entries[].children[1].name"),
                                value(TLItems.GRASS_SEEDS.getRegisteredName(), Codec.STRING)),
                        replace(
                                target("pools[1].entries[].children[1].name"),
                                value(TLItems.GRASS_SEEDS.getRegisteredName(), Codec.STRING))
                ));
    }
}
