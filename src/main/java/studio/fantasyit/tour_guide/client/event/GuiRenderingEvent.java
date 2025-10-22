package studio.fantasyit.tour_guide.client.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import studio.fantasyit.tour_guide.client.MarkRendererManager;
import studio.fantasyit.tour_guide.client.TourGuidingClientData;

public class GuiRenderingEvent {

    public static void onGuiRender(GuiGraphics guiGraphics, float tickDelta) {
        Screen screen = Minecraft.getInstance().screen;
        if (screen == null)
            TourGuidingClientData.getMarks().forEach(mark ->
                    MarkRendererManager.dispatchGuiRender(mark, guiGraphics, screen));
    }

    public static void onScreenRender(Screen screen, GuiGraphics guiGraphics, int mouseX, int mouseY, float tickDelta) {
        TourGuidingClientData.getMarks().forEach(mark ->
                MarkRendererManager.dispatchGuiRender(mark, guiGraphics, screen));
    }
}
