package com.syndicatemc.treadlightly.core;

import com.teamabnormals.blueprint.core.annotations.ConfigKey;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class TLConfig {
    public static class Common {
        @ConfigKey("cobbled_stones")
        public final ConfigValue<Boolean> cobbledStones;

        @ConfigKey("malachite_copper_veins")
        public final ConfigValue<Boolean> malachiteCopperVeins;

        public Common(ModConfigSpec.Builder builder) {
            builder.push("stone");
            this.cobbledStones = builder.comment("If cobbled stone variants are obtainable").define("cobbled_stones", true);
            this.malachiteCopperVeins = builder.comment("If Malachite should replace Granite in large copper ore veins").define("malachite_copper_veins", true);
            builder.pop();
        }
    }

    public static final ModConfigSpec COMMON_SPEC;
    public static final Common COMMON;

    static {
        final Pair<Common, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(Common::new);
        COMMON_SPEC = specPair.getRight();
        COMMON = specPair.getLeft();
    }
}
