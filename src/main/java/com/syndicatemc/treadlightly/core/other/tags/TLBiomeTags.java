package com.syndicatemc.treadlightly.core.other.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class TLBiomeTags {
    public static final TagKey<Biome> HAS_GRASS_VARIANTS_SPARSE = biomeTag("has_feature/patch_grass_variants/sparse");
    public static final TagKey<Biome> HAS_GRASS_VARIANTS_MODERATE = biomeTag("has_feature/patch_grass_variants/moderate");
    public static final TagKey<Biome> HAS_GRASS_VARIANTS_DENSE = biomeTag("has_feature/patch_grass_variants/dense");
    public static final TagKey<Biome> HAS_DRY_GRASS_SPARSE = biomeTag("has_feature/patch_dry_grass/sparse");
    public static final TagKey<Biome> HAS_DRY_GRASS_MODERATE = biomeTag("has_feature/patch_dry_grass/moderate");
    public static final TagKey<Biome> HAS_WHEATGRASS_SPARSE = biomeTag("has_feature/patch_wheatgrass/sparse");
    public static final TagKey<Biome> HAS_WHEATGRASS_DENSE = biomeTag("has_feature/patch_wheatgrass/dense");

    public static final TagKey<Biome> HAS_BUSH_SPARSE = biomeTag("has_feature/patch_bush/sparse");
    public static final TagKey<Biome> HAS_BUSH_MODERATE = biomeTag("has_feature/patch_bush/moderate");
    public static final TagKey<Biome> HAS_BUSH_DENSE = biomeTag("has_feature/patch_bush/dense");

    public static final TagKey<Biome> HAS_LEAF_LITTER_DECIDUOUS = biomeTag("has_feature/leaf_litter/deciduous");
    public static final TagKey<Biome> HAS_LEAF_LITTER_MIXED = biomeTag("has_feature/leaf_litter/mixed");
    public static final TagKey<Biome> HAS_LEAF_LITTER_CONIFEROUS = biomeTag("has_feature/leaf_litter/coniferous");

    public static final TagKey<Biome> HAS_OUTCROPS_SPARSE = biomeTag("has_feature/outcrops/sparse");
    public static final TagKey<Biome> HAS_OUTCROPS_MODERATE = biomeTag("has_feature/outcrops/moderate");

    public static final TagKey<Biome> HAS_BAMBOO_SHOOTS = biomeTag("has_feature/bamboo_shoots");
    public static final TagKey<Biome> HAS_SPORE_SPROUTS = biomeTag("has_feature/patch_spore_sprouts");

    public static final TagKey<Biome> HAS_ROSES = biomeTag("has_feature/flower_rose");

    public static final TagKey<Biome> HAS_MALACHITE = biomeTag("has_feature/ore_malachite");

    private static TagKey<Biome> biomeTag(String tagName) {
        return TagUtil.biomeTag(TreadLightly.MOD_ID, tagName);
    }
}
