package studio.fantasyit.tour_guide.network;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import oshi.util.tuples.Pair;
import studio.fantasyit.tour_guide.TourGuide;
import studio.fantasyit.tour_guide.data.ItemTourGuide;

import java.util.ArrayList;
import java.util.List;

public class S2CSyncTriggerableItems {

    public static final ResourceLocation ID = new ResourceLocation(TourGuide.MODID, "s2c_sync_triggerable_items");

    public static FriendlyByteBuf toNetwork(List<Pair<ResourceLocation, ResourceLocation>> items) {
        FriendlyByteBuf buf = PacketByteBufs.create();
        buf.writeCollection(items, (t, u) -> {
            t.writeResourceLocation(u.getA());
            t.writeResourceLocation(u.getB());
        });
        return buf;
    }

    @Environment(EnvType.CLIENT)
    public static void handle(Minecraft client, ClientPacketListener handler, FriendlyByteBuf buf, PacketSender responseSender) {
        var items = buf.readCollection(ArrayList::new, t -> new Pair<>(t.readResourceLocation(), t.readResourceLocation()));
        client.execute(() -> {
            ItemTourGuide.clear();
            items.forEach(t -> {
                ItemTourGuide.register(BuiltInRegistries.ITEM.get(t.getA()), t.getB());
            });
        });
    }
}
