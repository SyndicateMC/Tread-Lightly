package com.syndicatemc.treadlightly.core.other;

import com.google.common.collect.Maps;
import com.syndicatemc.treadlightly.core.TLConfig;
import com.syndicatemc.treadlightly.core.registry.TLConditionSerializers;
import com.teamabnormals.blueprint.core.api.conditions.ConfigValueCondition;
import net.neoforged.neoforge.common.ModConfigSpec;

public class TLConditions {
    public static final ConfigValueCondition COBBLED_STONES = config(TLConfig.COMMON.cobbledStones, "cobbled_stones");

    public static ConfigValueCondition config(ModConfigSpec.ConfigValue<?> value, String key, boolean inverted) {
        return new ConfigValueCondition(TLConditionSerializers.CONFIG.get(), value, key, Maps.newHashMap(), inverted);
    }

    public static ConfigValueCondition config(ModConfigSpec.ConfigValue<?> value, String key) {
        return config(value, key, false);
    }
}
