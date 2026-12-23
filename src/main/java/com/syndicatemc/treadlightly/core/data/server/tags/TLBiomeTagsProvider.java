package com.syndicatemc.treadlightly.core.data.server.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLBiomeTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import static net.minecraft.world.level.biome.Biomes.*;

public class TLBiomeTagsProvider extends BiomeTagsProvider {
    public TLBiomeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> provider, ExistingFileHelper helper) {
        super(output, provider, TreadLightly.MOD_ID, helper);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(TLBiomeTags.HAS_GRASS_VARIANTS_SPARSE)
                .add(
                        SWAMP, MANGROVE_SWAMP, FOREST, FLOWER_FOREST, BIRCH_FOREST, DARK_FOREST,
                        OLD_GROWTH_BIRCH_FOREST, OLD_GROWTH_PINE_TAIGA, OLD_GROWTH_SPRUCE_TAIGA,
                        TAIGA,
                        SAVANNA, SAVANNA_PLATEAU,
                        WINDSWEPT_FOREST, WINDSWEPT_SAVANNA,
                        WOODED_BADLANDS,
                        CHERRY_GROVE
                );
        this.tag(TLBiomeTags.HAS_GRASS_VARIANTS_MODERATE)
                .add(PLAINS, SUNFLOWER_PLAINS, MEADOW);
        this.tag(TLBiomeTags.HAS_GRASS_VARIANTS_DENSE)
                .add(JUNGLE, SPARSE_JUNGLE, BAMBOO_JUNGLE);

        this.tag(TLBiomeTags.HAS_DRY_GRASS_SPARSE)
                .add(
                        SAVANNA, SAVANNA_PLATEAU, WINDSWEPT_SAVANNA,
                        BADLANDS, ERODED_BADLANDS, WOODED_BADLANDS
                );
        this.tag(TLBiomeTags.HAS_DRY_GRASS_MODERATE).add(DESERT);

        this.tag(TLBiomeTags.HAS_WHEATGRASS_SPARSE)
                .add(PLAINS, SUNFLOWER_PLAINS, MEADOW);
        this.tag(TLBiomeTags.HAS_WHEATGRASS_SPARSE)
                .add(SAVANNA, SAVANNA_PLATEAU, WINDSWEPT_SAVANNA);

        this.tag(TLBiomeTags.HAS_BUSH_SPARSE)
                .add(PLAINS, SUNFLOWER_PLAINS, MEADOW);
        this.tag(TLBiomeTags.HAS_BUSH_MODERATE)
                .add(
                        SWAMP, MANGROVE_SWAMP, FOREST, FLOWER_FOREST, BIRCH_FOREST, DARK_FOREST,
                        OLD_GROWTH_BIRCH_FOREST, OLD_GROWTH_PINE_TAIGA, OLD_GROWTH_SPRUCE_TAIGA,
                        TAIGA,
                        SAVANNA, SAVANNA_PLATEAU,
                        WINDSWEPT_FOREST, WINDSWEPT_SAVANNA,
                        WOODED_BADLANDS,
                        CHERRY_GROVE
                );
        this.tag(TLBiomeTags.HAS_BUSH_DENSE)
                .add(JUNGLE, SPARSE_JUNGLE, BAMBOO_JUNGLE);

        this.tag(TLBiomeTags.HAS_LEAF_LITTER_DECIDUOUS)
                .add(
                        SWAMP,
                        FOREST, FLOWER_FOREST, BIRCH_FOREST, DARK_FOREST,
                        OLD_GROWTH_BIRCH_FOREST,
                        JUNGLE, SPARSE_JUNGLE,
                        WOODED_BADLANDS
                );
        this.tag(TLBiomeTags.HAS_LEAF_LITTER_MIXED).add(WINDSWEPT_FOREST);
        this.tag(TLBiomeTags.HAS_LEAF_LITTER_CONIFEROUS)
                .add(OLD_GROWTH_PINE_TAIGA, OLD_GROWTH_SPRUCE_TAIGA, TAIGA);

        this.tag(TLBiomeTags.HAS_BAMBOO_SHOOTS).add(BAMBOO_JUNGLE);
        this.tag(TLBiomeTags.HAS_SPORE_SPROUTS).add(MUSHROOM_FIELDS);

        this.tag(TLBiomeTags.HAS_OUTCROPS_SPARSE)
                .add(
                        PLAINS, SUNFLOWER_PLAINS, MEADOW,
                        SAVANNA, SAVANNA_PLATEAU,
                        WINDSWEPT_SAVANNA,
                        WOODED_BADLANDS
                );
        this.tag(TLBiomeTags.HAS_OUTCROPS_MODERATE)
                .add(
                        FOREST, FLOWER_FOREST, BIRCH_FOREST, DARK_FOREST,
                        OLD_GROWTH_BIRCH_FOREST, OLD_GROWTH_PINE_TAIGA, OLD_GROWTH_SPRUCE_TAIGA,
                        TAIGA,
                        WINDSWEPT_FOREST
                );

        this.tag(TLBiomeTags.HAS_ROSES).add(DARK_FOREST);

        this.tag(TLBiomeTags.HAS_MALACHITE).addTags(BiomeTags.IS_OVERWORLD);
    }
}
