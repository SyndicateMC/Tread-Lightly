package com.syndicatemc.treadlightly.core.registry;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.teamabnormals.blueprint.core.util.registry.SoundSubRegistryHelper;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;

public class TLSoundEvents {
    public static final SoundSubRegistryHelper SOUND_EVENTS = TreadLightly.REGISTRY_HELPER.getSoundSubHelper();

    public static final DeferredHolder<SoundEvent, SoundEvent> CONVERTER_ITEM_USE = SOUND_EVENTS.createSoundEvent("item.converter.use");
}
