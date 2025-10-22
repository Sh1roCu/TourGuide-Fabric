package cn.sh1rocu.tour_guide.mixin.accessor;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {
    @Accessor("hoveredSlot")
    Slot tour_guide$getSlotUnderMouse();

    @Accessor("leftPos")
    int tour_guide$getGuiLeft();

    @Accessor("imageWidth")
    int tour_guide$getXSize();

    @Accessor("topPos")
    int tour_guide$getGuiTop();
}
