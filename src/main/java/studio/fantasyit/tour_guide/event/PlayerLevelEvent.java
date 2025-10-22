package studio.fantasyit.tour_guide.event;

import cn.sh1rocu.tour_guide.api.event.PlayerEvent;
import net.minecraft.server.level.ServerPlayer;
import studio.fantasyit.tour_guide.api.TourManager;

public class PlayerLevelEvent {
    public static void onPlayerLevel(PlayerEvent.PlayerLoggedOutEvent event) {
        if (event.getEntity() instanceof ServerPlayer sp)
            TourManager.remove(sp);
    }
}
