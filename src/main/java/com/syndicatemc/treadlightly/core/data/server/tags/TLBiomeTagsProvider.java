package com.syndicatemc.treadlightly.core.data.server.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLBiomeTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class TLBiomeTagsProvider extends BiomeTagsProvider {
    public TLBiomeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, ExistingFileHelper helper) {
        super(output, provider, TreadLightly.MOD_ID, helper);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(TLBiomeTags.HAS_SHORTER_GRASS)
                .addTags(Tags.Biomes.IS_TEMPERATE_OVERWORLD)
                .addTags(Tags.Biomes.IS_DENSE_VEGETATION_OVERWORLD)
                .addTags(Tags.Biomes.IS_PLAINS)
                .addTags(Tags.Biomes.IS_WET_OVERWORLD)
                .addTags(Tags.Biomes.IS_DECIDUOUS_TREE)
                .addTags(Tags.Biomes.IS_JUNGLE_TREE)
                .addTags(Tags.Biomes.IS_CONIFEROUS_TREE)
                .addTags(Tags.Biomes.IS_OLD_GROWTH);
        this.tag(TLBiomeTags.HAS_CUT_GRASS)
                .addTags(TLBiomeTags.HAS_SHORTER_GRASS)
                .addTags(BiomeTags.IS_SAVANNA);
        this.tag(TLBiomeTags.HAS_DRY_GRASS)
                .addTags(BiomeTags.IS_SAVANNA)
                .add(Biomes.DESERT);

        this.tag(TLBiomeTags.HAS_BUSH)
                .addTags(TLBiomeTags.HAS_SHORTER_GRASS);
        this.tag(TLBiomeTags.HAS_WHEATGRASS)
                .addTags(BiomeTags.IS_SAVANNA)
                .add(Biomes.PLAINS)
                .add(Biomes.SUNFLOWER_PLAINS);

        this.tag(TLBiomeTags.HAS_LEAF_LITTER)
                .addTags(Tags.Biomes.IS_DECIDUOUS_TREE)
                .addTags(Tags.Biomes.IS_JUNGLE_TREE);
        this.tag(TLBiomeTags.HAS_PINE_PILE)
                .addTags(Tags.Biomes.IS_CONIFEROUS_TREE)
                .add(Biomes.WINDSWEPT_FOREST);

        this.tag(TLBiomeTags.HAS_BAMBOO_SHOOTS)
                .add(Biomes.BAMBOO_JUNGLE);

        this.tag(TLBiomeTags.HAS_SPORE_SPROUTS)
                .add(Biomes.MUSHROOM_FIELDS);
    }
}
