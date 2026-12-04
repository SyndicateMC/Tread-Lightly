package com.syndicatemc.treadlightly.core.data.server.tags;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLItemTags;
import com.teamabnormals.blueprint.core.data.server.tags.BlueprintItemTagsProvider;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

public class TLItemTagsProvider extends BlueprintItemTagsProvider {
    public TLItemTagsProvider(PackOutput output, CompletableFuture<Provider> provider, CompletableFuture<TagsProvider.TagLookup<Block>> lookup, ExistingFileHelper helper) {
        super(TreadLightly.MOD_ID, output, provider, lookup, helper);
    }

    @Override
    public void addTags(Provider provider) {
        for (Item item : new Item[]{
                MARIGOLD.asItem(), ROSE.asItem()
        }) {
            addFlowerTags(item);
        }

        this.tag(TLItemTags.IS_UNOBTAINABLE).add(MOREL.asItem(), CHANTERELLE.asItem(), ROSE.asItem(), ECHINACEA.asItem());
    }

    private void addFlowerTags(Item item) {

        this.tag(ItemTags.SMALL_FLOWERS).add(item);
        this.tag(ItemTags.BEE_FOOD).add(item);
    }
}
