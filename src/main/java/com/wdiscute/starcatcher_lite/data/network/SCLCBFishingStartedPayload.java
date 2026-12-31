package com.wdiscute.starcatcher_lite.data.network;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.fish.Difficulty;
import com.wdiscute.starcatcher_lite.SCLConfig;
import com.wdiscute.starcatcher_lite.fish.Textures;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.ItemStack;

public record SCLCBFishingStartedPayload(ItemStack fish, Difficulty dif, Textures textures, SCLConfig.Server settings) implements FabricPacket
{
    public static final PacketType<SCLCBFishingStartedPayload> TYPE = PacketType.create(StarcatcherLite.rl("fishing_started"), SCLCBFishingStartedPayload::new);

    public SCLCBFishingStartedPayload(FriendlyByteBuf buf)
    {
        this(
                buf.readItem(),
                buf.readJsonWithCodec(Difficulty.CODEC),
                buf.readJsonWithCodec(Textures.CODEC),
                new SCLConfig.Server(buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble())
        );
    }

    @Override
    public void write(FriendlyByteBuf buf)
    {
        buf.writeItem(fish);
        buf.writeJsonWithCodec(Difficulty.CODEC, dif);
        buf.writeJsonWithCodec(Textures.CODEC, textures);
        buf.writeDouble(settings.vanishing_rate_multiplier());
        buf.writeDouble(settings.moving_speed_multiplier());
        buf.writeDouble(settings.penalty_multiplier());
        buf.writeDouble(settings.decay_multiplier());
        buf.writeDouble(settings.hp_multiplier());
        buf.writeDouble(settings.handle_speed_multiplier());
    }

    @Override
    public PacketType<?> getType()
    {
        return TYPE;
    }
}
