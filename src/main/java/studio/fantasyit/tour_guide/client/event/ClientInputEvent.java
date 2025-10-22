package studio.fantasyit.tour_guide.client.event;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;
import studio.fantasyit.tour_guide.client.counter.ClientItemTourGuideCounter;
import studio.fantasyit.tour_guide.client.counter.ClientQuitCounter;
import studio.fantasyit.tour_guide.network.C2SInteractTourGuideData;

public class ClientInputEvent {
    public static void init() {

    }

    public static final KeyMapping KEY_CHECK_STEP = registerKeyBinding(new KeyMapping(
            "key.tour_guide.check_step",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_ENTER,
            "key.tour_guide.category"
    ));
    public static final KeyMapping KEY_SKIP = registerKeyBinding(new KeyMapping(
            "key.tour_guide.skip",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_KP_SUBTRACT,
            "key.tour_guide.category"
    ));
    public static final KeyMapping KEY_QUIT = registerKeyBinding(new KeyMapping(
            "key.tour_guide.quit",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_END,
            "key.tour_guide.category"
    ));
    public static final KeyMapping KEY_START_TOUR_GUIDE = registerKeyBinding(new KeyMapping(
            "key.tour_guide.start",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_T,
            "key.tour_guide.category"
    ));
    public static final KeyMapping KEY_SWITCH_ITEM_GUIDE = registerKeyBinding(new KeyMapping(
            "key.tour_guide.switch",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_TAB,
            "key.tour_guide.category"
    ));

    public static boolean pressingShiftKey = false;

    private static KeyMapping registerKeyBinding(KeyMapping key) {
        return KeyBindingHelper.registerKeyBinding(key);
    }

    public static void onKey() {
        ScreenEvents.BEFORE_INIT.register((client, screen, width, height) -> {
            ScreenKeyboardEvents.afterKeyPress(screen).register((screen_, keyCode, scanCode, modifiers) -> {
                InputConstants.Key key = InputConstants.getKey(keyCode, scanCode);
                if (KeyBindingHelper.getBoundKeyOf(KEY_QUIT).equals(key)) {
                    ClientQuitCounter.keyPressed();
                }
                if (KeyBindingHelper.getBoundKeyOf(KEY_SKIP).equals(key)) {
                    ClientPlayNetworking.send(
                            C2SInteractTourGuideData.ID,
                            C2SInteractTourGuideData.toNetwork(C2SInteractTourGuideData.Type.SKIP)
                    );
                }
                if (KeyBindingHelper.getBoundKeyOf(KEY_CHECK_STEP).equals(key)) {
                    if ((modifiers & GLFW.GLFW_MOD_SHIFT) != 0)
                        ClientPlayNetworking.send(
                                C2SInteractTourGuideData.ID,
                                C2SInteractTourGuideData.toNetwork(C2SInteractTourGuideData.Type.BACK)
                        );
                    else
                        ClientPlayNetworking.send(
                                C2SInteractTourGuideData.ID,
                                C2SInteractTourGuideData.toNetwork(C2SInteractTourGuideData.Type.DONE)
                        );
                }
                if (KeyBindingHelper.getBoundKeyOf(KEY_START_TOUR_GUIDE).equals(key)) {
                    ClientItemTourGuideCounter.keyPressed();
                }
                if (KeyBindingHelper.getBoundKeyOf(KEY_SWITCH_ITEM_GUIDE).equals(key)) {
                    ClientItemTourGuideCounter.offset();
                }
                if (key.getValue() == GLFW.GLFW_KEY_LEFT_SHIFT) {
                    pressingShiftKey = true;
                }
            });
            ScreenKeyboardEvents.afterKeyRelease(screen).register((screen_, keyCode, scanCode, modifiers) -> {
                InputConstants.Key key = InputConstants.getKey(keyCode, scanCode);
                if (KeyBindingHelper.getBoundKeyOf(KEY_START_TOUR_GUIDE).equals(key)) {
                    ClientItemTourGuideCounter.keyReleased();
                }
                if (key.getValue() == GLFW.GLFW_KEY_LEFT_SHIFT) {
                    pressingShiftKey = false;
                }
                if (KeyBindingHelper.getBoundKeyOf(KEY_QUIT).equals(key)) {
                    ClientQuitCounter.keyReleased();
                }
            });
        });
    }

    public static void onTick(Minecraft client) {

    }
}