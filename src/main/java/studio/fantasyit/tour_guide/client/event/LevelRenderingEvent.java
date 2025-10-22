package studio.fantasyit.tour_guide.client.event;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.Minecraft;
import studio.fantasyit.tour_guide.client.MarkRendererManager;
import studio.fantasyit.tour_guide.client.TourGuidingClientData;

public class LevelRenderingEvent {

    public static void onLevelRender(WorldRenderContext context) {
        TourGuidingClientData.getMarks().forEach(mark ->
                MarkRendererManager.dispatchWorldRender(
                mark,
                Minecraft.getInstance().renderBuffers().bufferSource(),
                context.camera(),
                context.worldRenderer(),
                context.matrixStack(),
                context.tickDelta()
        ));
    }
}
