package com.wdiscute.starcatcher_lite.data.network;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.fish.Difficulty;
import com.wdiscute.starcatcher_lite.minigame.FishingMinigameScreen;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.nikdo53.neobackports.io.StreamCodec;
import net.nikdo53.neobackports.io.networking.CustomPacketPayload;
import net.nikdo53.neobackports.io.networking.IPayloadContext;
import net.nikdo53.neobackports.io.utils.ByteBufCodecs;

public record SCLCBFishingStartedPayload(ItemStack fish, Difficulty dif) implements CustomPacketPayload
{
    public static final Type<SCLCBFishingStartedPayload> TYPE = new Type<>(StarcatcherLite.rl("fishing_started"), SCLCBFishingStartedPayload.class);

    public static final StreamCodec<SCLCBFishingStartedPayload> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.ITEM_STACK, SCLCBFishingStartedPayload::fish,
            Difficulty.STREAM_CODEC, SCLCBFishingStartedPayload::dif,
            SCLCBFishingStartedPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }

    public void handle(IPayloadContext context)
    {
        context.enqueueWork(() -> client(this));
    }

    @OnlyIn(Dist.CLIENT)
    public static void client(SCLCBFishingStartedPayload data)
    {
        FishingMinigameScreen.start(data.fish(), data.dif());
    }
}
