package studio.fantasyit.tour_guide.client.event;

import cn.sh1rocu.tour_guide.mixin.accessor.AbstractContainerScreenAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import studio.fantasyit.tour_guide.client.counter.ClientItemTourGuideCounter;
import studio.fantasyit.tour_guide.client.counter.ClientQuitCounter;

public class TickScreenEvent {

    public static void onTick(Minecraft client) {
        if (client.screen instanceof AbstractContainerScreen<?> s && ((AbstractContainerScreenAccessor) s).tour_guide$getSlotUnderMouse() != null) {
            ClientItemTourGuideCounter.updateHoveredItem(((AbstractContainerScreenAccessor) s).tour_guide$getSlotUnderMouse().getItem().getItem());
        } else {
            ClientItemTourGuideCounter.updateHoveredItem(null);
        }
        ClientQuitCounter.tick();
    }
}
