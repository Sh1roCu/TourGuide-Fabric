package studio.fantasyit.tour_guide.event;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import studio.fantasyit.tour_guide.client.counter.ClientItemTourGuideCounter;

import java.util.List;

public class TooltipEvent {

    public static void onTooltip(ItemStack stack, TooltipFlag context, List<Component> lines) {
        ClientItemTourGuideCounter.addTooltip(stack.getItem(), lines);
    }
}
