package com.syndicatemc.treadlightly.mixin;

import com.syndicatemc.treadlightly.core.TLConfig;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.OreVeinifier;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(OreVeinifier.class)
public class OreVeinifierMixin {
    @Redirect(
            method = "lambda$create$0",
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/world/level/levelgen/OreVeinifier$VeinType;filler:Lnet/minecraft/world/level/block/state/BlockState;",
                    opcode = Opcodes.GETFIELD
            )
    )
    private static BlockState replaceCopperFiller(OreVeinifier.VeinType instance) {
        if (TLConfig.COMMON.malachiteCopperVeins.get() && instance == OreVeinifier.VeinType.COPPER) {
            return TLBlocks.MALACHITE.get().defaultBlockState();
        }
        return instance.filler;
    }
}