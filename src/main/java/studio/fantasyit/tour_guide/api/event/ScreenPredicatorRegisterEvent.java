package studio.fantasyit.tour_guide.api.event;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.resources.ResourceLocation;
import studio.fantasyit.tour_guide.client.screen_predicator.ScreenPredicatorAndTransformer;

import java.util.function.BiConsumer;
import java.util.function.Predicate;

@Environment(EnvType.CLIENT)
public class ScreenPredicatorRegisterEvent {

    public static final Event<Callback> EVENT = EventFactory.createArrayBacked(Callback.class, callbacks -> event -> {
        for (Callback callback : callbacks) {
            callback.post(event);
        }
    });

    public void register(ResourceLocation id, Predicate<Screen> predicate) {
        ScreenPredicatorAndTransformer.register(id, predicate);
    }

    public void register(ResourceLocation id, BiConsumer<Screen, GuiGraphics> transformer) {
        ScreenPredicatorAndTransformer.register(id, transformer);
    }

    public interface Callback {
        void post(ScreenPredicatorRegisterEvent event);
    }
}
