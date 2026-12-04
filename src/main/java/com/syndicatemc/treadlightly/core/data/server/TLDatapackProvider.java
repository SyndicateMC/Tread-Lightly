package com.syndicatemc.treadlightly.core.data.server;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.data.server.modifiers.TLBiomeModifiers;
import com.syndicatemc.treadlightly.core.registry.datapack.TLConfiguredFeatures;
import com.syndicatemc.treadlightly.core.registry.datapack.TLPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class TLDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, TLConfiguredFeatures::bootstrap)
            .add(Registries.PLACED_FEATURE, TLPlacedFeatures::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, TLBiomeModifiers::bootstrap);

    public TLDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, BUILDER, Set.of(TreadLightly.MOD_ID));
    }
}
