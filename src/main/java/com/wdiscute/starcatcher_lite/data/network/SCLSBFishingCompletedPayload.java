package com.wdiscute.starcatcher_lite.data.network;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;

public record SCLSBFishingCompletedPayload(boolean completed) implements FabricPacket
{
    public static final PacketType<SCLSBFishingCompletedPayload> TYPE = PacketType.create(StarcatcherLite.rl("fishing_completed"), SCLSBFishingCompletedPayload::new);

    public SCLSBFishingCompletedPayload(FriendlyByteBuf buf)
    {
        this(buf.readBoolean());
    }

    @Override
    public void write(FriendlyByteBuf buf)
    {
        buf.writeBoolean(completed);
    }

    @Override
    public PacketType<?> getType()
    {
        return TYPE;
    }
}
