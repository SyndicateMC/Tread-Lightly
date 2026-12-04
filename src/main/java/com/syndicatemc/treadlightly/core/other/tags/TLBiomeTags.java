package com.syndicatemc.treadlightly.core.other.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class TLBiomeTags {
    public static final TagKey<Biome> HAS_SHORTER_GRASS = biomeTag("has_feature/patch_short_grass");
    public static final TagKey<Biome> HAS_CUT_GRASS = biomeTag("has_feature/patch_cut_grass");
    public static final TagKey<Biome> HAS_DRY_GRASS = biomeTag("has_feature/patch_dry_grass");

    public static final TagKey<Biome> HAS_BUSH = biomeTag("has_feature/bush");
    public static final TagKey<Biome> HAS_WHEATGRASS = biomeTag("has_feature/wheatgrass");

    public static final TagKey<Biome> HAS_LEAF_LITTER = biomeTag("has_feature/leaf_litter");
    public static final TagKey<Biome> HAS_PINE_PILE = biomeTag("has_feature/pine_pile");

    public static final TagKey<Biome> HAS_BAMBOO_SHOOTS = biomeTag("has_feature/bamboo_shoots");

    public static final TagKey<Biome> HAS_SPORE_SPROUTS = biomeTag("has_feature/patch_spore_sprouts");

    private static TagKey<Biome> biomeTag(String tagName) {
        return TagUtil.biomeTag(TreadLightly.MOD_ID, tagName);
    }
}
