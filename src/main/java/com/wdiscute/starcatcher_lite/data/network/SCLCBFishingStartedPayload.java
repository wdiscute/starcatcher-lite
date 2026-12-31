package com.wdiscute.starcatcher_lite.data.network;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.fish.Difficulty;
import com.wdiscute.starcatcher_lite.SCLConfig;
import com.wdiscute.starcatcher_lite.fish.Textures;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.item.ItemStack;

public record SCLCBFishingStartedPayload(ItemStack fish, Difficulty dif, Textures textures, SCLConfig.Server settings) implements CustomPacketPayload
{
    public static final Type<SCLCBFishingStartedPayload> TYPE = new Type<>(StarcatcherLite.rl("fishing_started"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SCLCBFishingStartedPayload> STREAM_CODEC = StreamCodec.composite(
            ItemStack.STREAM_CODEC, SCLCBFishingStartedPayload::fish,
            ByteBufCodecs.fromCodecWithRegistries(Difficulty.CODEC), SCLCBFishingStartedPayload::dif,
            Textures.STREAM_CODEC, SCLCBFishingStartedPayload::textures,
            StreamCodec.composite(
                    ByteBufCodecs.DOUBLE, SCLConfig.Server::vanishing_rate_multiplier,
                    ByteBufCodecs.DOUBLE, SCLConfig.Server::moving_speed_multiplier,
                    ByteBufCodecs.DOUBLE, SCLConfig.Server::penalty_multiplier,
                    ByteBufCodecs.DOUBLE, SCLConfig.Server::decay_multiplier,
                    ByteBufCodecs.DOUBLE, SCLConfig.Server::hp_multiplier,
                    ByteBufCodecs.DOUBLE, SCLConfig.Server::handle_speed_multiplier,
                    SCLConfig.Server::new
            ), SCLCBFishingStartedPayload::settings,
            SCLCBFishingStartedPayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type()
    {
        return TYPE;
    }
}
