package studio.fantasyit.tour_guide.network;

import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.network.ServerGamePacketListenerImpl;
import studio.fantasyit.tour_guide.TourGuide;
import studio.fantasyit.tour_guide.api.TourManager;

import java.util.Objects;

public class C2SStartTourGuide {

    public static final ResourceLocation ID = new ResourceLocation(TourGuide.MODID, "c2s_start_tour_guide");

    public static FriendlyByteBuf toNetwork(ResourceLocation id) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeResourceLocation(id);
        return buf;
    }

    public static void handle(MinecraftServer server, ServerPlayer player, ServerGamePacketListenerImpl handler, FriendlyByteBuf buf, PacketSender responseSender) {
        var id = buf.readResourceLocation();
        server.execute(() -> TourManager.start(Objects.requireNonNull(player), id));
    }
}
