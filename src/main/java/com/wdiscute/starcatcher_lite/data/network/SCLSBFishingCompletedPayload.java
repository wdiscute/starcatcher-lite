package com.wdiscute.starcatcher_lite.data.network;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.fish.FishApi;
import net.minecraft.server.level.ServerPlayer;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

public record SCLSBFishingCompletedPayload(boolean completed) implements CustomPacketPayload
{
    public static final Type<SCLSBFishingCompletedPayload> TYPE = new Type<>(StarcatcherLite.rl("fishing_completed"), SCLSBFishingCompletedPayload.class);

    public static final StreamCodec<SCLSBFishingCompletedPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.BOOL,
            SCLSBFishingCompletedPayload::completed,
            SCLSBFishingCompletedPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }

    public void handle(IPayloadContext context)
    {
        context.enqueueWork( () ->
                FishApi.playerCompletedMinigame(((ServerPlayer) context.player()), completed));
    }
}
