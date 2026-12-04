package com.syndicatemc.treadlightly.core.other.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

public class TLBlockTags {
    public static final TagKey<Block> GRASS_CAN_BE_CUT = blockTag("grass_can_be_cut");
    public static final TagKey<Block> SPORE_SPROUTS_CAN_BE_CUT = blockTag("spore_sprouts_can_be_cut");

    public static final TagKey<Block> GRASS_SEEDS_PLANTABLE = blockTag("grass_seeds_plantable");
    public static final TagKey<Block> MYCELIUM_SPORES_PLANTABLE = blockTag("mycelium_spores_plantable");
    public static final TagKey<Block> HUMUS_PLACEABLE = blockTag("humus_placeable");

    private static TagKey<Block> blockTag(String tagName) {
        return TagUtil.blockTag(TreadLightly.MOD_ID, tagName);
    }
}
