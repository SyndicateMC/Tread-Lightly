package com.syndicatemc.treadlightly.core.data.server;

import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class TLDataMapProvider extends DataMapProvider {
    public TLDataMapProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider);
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(TLBlocks.SHORTER_GRASS.getId(), new Compostable(0.2F), false)
                .add(TLBlocks.CUT_GRASS.getId(), new Compostable(0.2F), false)
                .add(TLBlocks.SHORT_DRY_GRASS.getId(), new Compostable(0.3F), false)
                .add(TLBlocks.TALL_DRY_GRASS.getId(), new Compostable(0.3F), false)
                .add(TLBlocks.BUSH.getId(), new Compostable(0.3F), false)
                .add(TLBlocks.WHEATGRASS.getId(), new Compostable(0.3F), false)
                .add(TLBlocks.LEAF_LITTER.getId(), new Compostable(0.1F), false)
                .add(TLBlocks.DRY_LEAF_LITTER.getId(), new Compostable(0.1F), false)
                .add(TLBlocks.PINE_PILE.getId(), new Compostable(0.1F), false)
                .add(TLBlocks.BAMBOO_SHOOTS.getId(), new Compostable(0.25F), false)
                .add(TLBlocks.CUT_SPORE_SPROUTS.getId(), new Compostable(0.2F), false)
                .add(TLBlocks.SHORT_SPORE_SPROUTS.getId(), new Compostable(0.3F), false)
                .add(TLBlocks.TALL_SPORE_SPROUTS.getId(), new Compostable(0.5F), false)

                .add(TLItems.GRASS_SEEDS, new Compostable(0.3F), false)
                .add(TLItems.MYCELIUM_SPORES, new Compostable(0.3F), false)
                .add(TLItems.HUMUS, new Compostable(0.5F), false)

                .add(TLBlocks.MARIGOLD.getId(), new Compostable(0.65F), false)
                .add(TLBlocks.ROSE.getId(), new Compostable(0.65F), false)
                .add(TLBlocks.ECHINACEA.getId(), new Compostable(0.65F), false);
    }
}
