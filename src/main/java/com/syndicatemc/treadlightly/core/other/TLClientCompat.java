package com.syndicatemc.treadlightly.core.other;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.registry.TLBlocks;
import com.syndicatemc.treadlightly.core.registry.TLItems;
import net.minecraft.client.renderer.BiomeColors;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.FoliageColor;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;
import net.neoforged.neoforge.registries.DeferredBlock;

import static com.syndicatemc.treadlightly.core.registry.TLBlocks.*;

@EventBusSubscriber(modid = TreadLightly.MOD_ID, value = Dist.CLIENT)
public class TLClientCompat {

    public static void registerCompat() {
        TLBlocks.setupTabEditors();
        TLItems.setupTabEditors();
        registerRenderLayers();
    }

    private static void registerRenderLayers() {
        for (DeferredBlock<?> block : new DeferredBlock[]{
                SHORTER_GRASS, CUT_GRASS, BUSH, WHEATGRASS,
                SHORT_DRY_GRASS, TALL_DRY_GRASS,
                LEAF_LITTER, DRY_LEAF_LITTER, PINE_PILE,
                BAMBOO_SHOOTS,
                CUT_SPORE_SPROUTS, SHORT_SPORE_SPROUTS, TALL_SPORE_SPROUTS,

                MARIGOLD, ROSE, ECHINACEA,
                POTTED_MARIGOLD, POTTED_ROSE,

                MOREL, CHANTERELLE,

                PEBBLES, ANDESITE_PEBBLES, DIORITE_PEBBLES, GRANITE_PEBBLES, MALACHITE_PEBBLES, TUFF_PEBBLES,
                ANDESITE_SPELEOTHEM
        }) {
            ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout());
        }
    }

    @SubscribeEvent
    public static void registerBlockColors(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, tintIndex) -> level != null && pos != null ? BiomeColors.getAverageGrassColor(level, pos) : GrassColor.get(0.5D, 1.0D),
                SHORTER_GRASS.get(), CUT_GRASS.get(), BUSH.get(), WHEATGRASS.get()
        );
        event.register((state, level, pos, tintIndex) -> level != null && pos != null ? BiomeColors.getAverageFoliageColor(level, pos) : FoliageColor.get(0.5D, 1.0D),
                LEAF_LITTER.get()
        );
        event.register((state, level, pos, tintIndex) -> FoliageColor.getEvergreenColor(),
                PINE_PILE.get()
        );
    }

    @SubscribeEvent
    public static void registerItemColors(RegisterColorHandlersEvent.Item event) {
        event.register((item, tintIndex) -> GrassColor.get(0.5D, 1.0D), SHORTER_GRASS);
        event.register((item, tintIndex) -> GrassColor.get(0.5D, 1.0D), CUT_GRASS);
        event.register((item, tintIndex) -> GrassColor.get(0.5D, 1.0D), BUSH);
        event.register((item, tintIndex) -> FoliageColor.get(0.5D, 1.0D), LEAF_LITTER);
        event.register((item, tintIndex) -> FoliageColor.getEvergreenColor(), PINE_PILE);
    }
}
