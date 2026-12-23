package com.syndicatemc.treadlightly.core;

import com.syndicatemc.treadlightly.core.data.client.TLBlockStateProvider;
import com.syndicatemc.treadlightly.core.data.client.TLItemModelProvider;
import com.syndicatemc.treadlightly.core.data.server.TLDataMapProvider;
import com.syndicatemc.treadlightly.core.data.server.TLDatapackProvider;
import com.syndicatemc.treadlightly.core.data.server.TLLootTableProvider;
import com.syndicatemc.treadlightly.core.data.server.TLRecipeProvider;
import com.syndicatemc.treadlightly.core.data.server.modifiers.TLDataRemolderProvider;
import com.syndicatemc.treadlightly.core.data.server.tags.TLBiomeTagsProvider;
import com.syndicatemc.treadlightly.core.data.server.tags.TLBlockTagsProvider;
import com.syndicatemc.treadlightly.core.data.server.tags.TLItemTagsProvider;
import com.syndicatemc.treadlightly.core.other.TLClientCompat;
import com.syndicatemc.treadlightly.core.other.TLCompat;
import com.syndicatemc.treadlightly.core.other.TLConstants;
import com.syndicatemc.treadlightly.core.registry.*;
import com.teamabnormals.blueprint.core.util.registry.BlockSubRegistryHelper;
import com.teamabnormals.blueprint.core.util.registry.RegistryHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.BuiltInPackSource;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Mod(TreadLightly.MOD_ID)
public class TreadLightly {
    public static final String MOD_ID = "treadlightly";
    public static final RegistryHelper REGISTRY_HELPER = RegistryHelper.create(MOD_ID, helper -> helper.putSubHelper(Registries.BLOCK, new BlockSubRegistryHelper(helper)));
    public static final Logger LOGGER = LogManager.getLogger();

    public TreadLightly(IEventBus bus, ModContainer container) {
        TLBlocks.BLOCKS.register(bus);
        TLItems.ITEMS.register(bus);
        TLSoundEvents.SOUND_EVENTS.register(bus);
        TLFeatures.FEATURES.register(bus);
        TLConditionSerializers.CONDITION_SERIALIZERS.register(bus);

        bus.addListener(this::commonSetup);
        bus.addListener(this::clientSetup);
        bus.addListener(this::dataSetup);


        bus.addListener(this::addPackFinders);

        container.registerConfig(ModConfig.Type.COMMON, TLConfig.COMMON_SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(TLCompat::registerCompat);
    }

    private void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(TLClientCompat::registerCompat);
    }

    private void dataSetup(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> provider = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();

        boolean server = event.includeServer();
        generator.addProvider(server, new TLDatapackProvider(output, provider));
        generator.addProvider(server, new TLRecipeProvider(output, provider));
        TLBlockTagsProvider blockTags = new TLBlockTagsProvider(output, provider, helper);
        generator.addProvider(server, blockTags);
        generator.addProvider(server, new TLItemTagsProvider(output, provider, blockTags.contentsGetter(), helper));
        generator.addProvider(server, new TLBiomeTagsProvider(output, provider, helper));
        generator.addProvider(server, new TLLootTableProvider(output, provider));
        generator.addProvider(server, new TLDataRemolderProvider(output, provider));
        generator.addProvider(server, new TLDataMapProvider(output, provider));

        boolean client = event.includeClient();
        generator.addProvider(client, new TLBlockStateProvider(output, helper));
        generator.addProvider(client, new TLItemModelProvider(output, helper));
    }

    public static ResourceLocation location(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    public void addPackFinders(AddPackFindersEvent event) {
        try {
            if (event.getPackType() == PackType.CLIENT_RESOURCES && ModList.get().isLoaded(TLConstants.CAVERNS_AND_CHASMS)) {
                addBuiltinResourcePack(event, "tl_cc_compat", Component.literal("tl_cc_compat"));
            }
        } catch (IOException ex) {
            LOGGER.error("Failed to load Caverns & Chasms resource compat for Tread Lightly");
        }
    }

    private static void addBuiltinResourcePack(AddPackFindersEvent event, String filename, Component displayName) throws IOException {
        String name = "assets/" + MOD_ID + "/resourcepacks/" + filename;
        String id = "builtin/" + name;
        Path resourcePath = ModList.get().getModFileById(MOD_ID).getFile().findResource(name);
        Pack pack = Pack.readMetaAndCreate(
                new PackLocationInfo(id, displayName, PackSource.BUILT_IN, Optional.empty()),
                BuiltInPackSource.fromName((path) -> new PathPackResources(path, resourcePath)),
                PackType.CLIENT_RESOURCES,
                new PackSelectionConfig(true, Pack.Position.TOP, false)
        );
        event.addRepositorySource((packConsumer) -> packConsumer.accept(pack));
    }
}