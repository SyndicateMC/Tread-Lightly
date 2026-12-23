package com.syndicatemc.treadlightly.core.other;

import com.syndicatemc.treadlightly.core.TreadLightly;
import com.syndicatemc.treadlightly.core.other.tags.TLItemTags;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

@EventBusSubscriber(modid = TreadLightly.MOD_ID, value = Dist.CLIENT)
public class TLClientEvents {
    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        Player player = event.getEntity();

        if (player == null) return;

        if (player.isCreative() || player.isSpectator()) {
            if (stack.is(TLItemTags.IS_UNOBTAINABLE)) event.getToolTip().add(1, Component.translatable("tooltip.treadlightly.unobtainable").withStyle(ChatFormatting.GRAY));
        }
    }
}
