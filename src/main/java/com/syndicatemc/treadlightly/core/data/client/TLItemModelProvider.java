package com.syndicatemc.treadlightly.core.data.client;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import com.teamabnormals.blueprint.core.data.client.BlueprintItemModelProvider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class TLItemModelProvider extends BlueprintItemModelProvider {
    public TLItemModelProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, TreadLightly.MOD_ID, helper);
    }

    @Override
    protected void registerModels() {
        for (DeferredItem<?> item : new DeferredItem[]{
                TLItems.GRASS_SEEDS, TLItems.MYCELIUM_SPORES, TLItems.HUMUS
        }) {
            this.basicItem(item.get());
        }
    }
}
