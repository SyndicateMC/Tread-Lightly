package com.syndicatemc.treadlightly.core.other.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.teamabnormals.blueprint.core.util.TagUtil;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class TLItemTags {
    public static final TagKey<Item> IS_UNOBTAINABLE = itemTag("is_unobtainable");

    private static TagKey<Item> itemTag(String tagName) {
        return TagUtil.itemTag(TreadLightly.MOD_ID, tagName);
    }
}
