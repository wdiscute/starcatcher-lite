package com.wdiscute.starcatcher_lite.data.network;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;

public record SCLSBFishingCompletedPayload(boolean completed) implements CustomPacketPayload
{
    public static final Type<SCLSBFishingCompletedPayload> TYPE = new Type<>(StarcatcherLite.rl("fishing_completed"));

    public static final StreamCodec<ByteBuf, SCLSBFishingCompletedPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            SCLSBFishingCompletedPayload::completed,
            SCLSBFishingCompletedPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }
}
