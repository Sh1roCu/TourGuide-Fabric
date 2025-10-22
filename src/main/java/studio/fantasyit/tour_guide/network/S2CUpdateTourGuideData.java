package studio.fantasyit.tour_guide.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import studio.fantasyit.tour_guide.TourGuide;
import studio.fantasyit.tour_guide.client.TourGuidingClientData;
import studio.fantasyit.tour_guide.mark.ContextMarkSerializer;
import studio.fantasyit.tour_guide.mark.IMark;

import java.util.List;

public class S2CUpdateTourGuideData {

    public static final ResourceLocation ID = new ResourceLocation(TourGuide.MODID, "s2c_update_data");

    public static FriendlyByteBuf toNetwork(List<IMark> marks) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeCollection(marks, ContextMarkSerializer::serialize);
        return buf;
    }

    @Environment(EnvType.CLIENT)
    public static void handle(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
        List<IMark> marks = buf.readList(ContextMarkSerializer::deserialize);
        client.execute(() -> TourGuidingClientData.setMarks(marks));
    }
}
