package studio.fantasyit.tour_guide.network;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.ChatFormatting;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import studio.fantasyit.tour_guide.TourGuide;
import studio.fantasyit.tour_guide.api.TourManager;
import studio.fantasyit.tour_guide.data.TourData;

public class C2SInteractTourGuideData {

    public static final ResourceLocation ID = new ResourceLocation(TourGuide.MODID, "c2s_interact_tour_guide");

    public enum Type {
        DONE,
        QUIT,
        SKIP,
        BACK
    }

    public static FriendlyByteBuf toNetwork(Type type) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeEnum(type);
        return buf;
    }

    public static void handle(MinecraftServer server, ServerPlayer player, ServerGamePacketListenerImpl handler, FriendlyByteBuf buf, PacketSender responseSender) {
        var type = buf.readEnum(Type.class);
        server.execute(() -> {
            if (player == null) {
                return;
            }
            TourData tourData = TourManager.get(player);
            if (tourData == null) {
                return;
            }
            try {
                switch (type) {
                    case DONE -> tourData.doneAndTryNextStep();
                    case SKIP -> tourData.skipAndTryNextStep();
                    case QUIT -> tourData.terminate();
                    case BACK -> tourData.goPrevStep();
                }
            } catch (Exception e) {
                player.sendSystemMessage(Component.literal(e.getMessage()).withStyle(ChatFormatting.RED));
            }
        });
    }
}
