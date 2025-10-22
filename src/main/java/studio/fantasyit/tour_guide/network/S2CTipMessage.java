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
import studio.fantasyit.tour_guide.client.ClientMessages;

public class S2CTipMessage {

    public static final ResourceLocation ID = new ResourceLocation(TourGuide.MODID, "s2c_tip_msg");

    public static FriendlyByteBuf toNetwork(boolean allowSkip, boolean noCondition) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeBoolean(allowSkip);
        buf.writeBoolean(noCondition);
        return buf;
    }

    @Environment(EnvType.CLIENT)
    public static void handle(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
        boolean allowSkip = buf.readBoolean();
        boolean noCondition = buf.readBoolean();
        client.execute(() -> ClientMessages.sendOp(allowSkip, noCondition));
    }
}
