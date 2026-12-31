package com.wdiscute.starcatcher_lite;

import com.wdiscute.starcatcher_lite.data.network.SCLCBFishingStartedPayload;
import com.wdiscute.starcatcher_lite.data.network.SCLSBFishingCompletedPayload;
import com.wdiscute.starcatcher_lite.fish.FishApi;
import com.wdiscute.starcatcher_lite.registry.*;
import com.wdiscute.starcatcher_lite.registry.sweetspotbehaviour.AbstractSweetSpotBehaviour;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.registry.FabricRegistryBuilder;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;

import java.util.function.Supplier;

public class StarcatcherLite implements ModInitializer
{
    public static final String MOD_ID = "starcatcher_lite";

    public static final Registry<Supplier<? extends AbstractSweetSpotBehaviour>> SWEETSPOT_BEHAVIOUR_REGISTRY =
            FabricRegistryBuilder.<Supplier<? extends AbstractSweetSpotBehaviour>>createDefaulted(
                    ResourceKey.createRegistryKey(rl("sweetspot_behaviour")), rl("normal")).buildAndRegister();

    public static Identifier rl(String s)
    {
        return Identifier.fromNamespaceAndPath(MOD_ID, s);
    }

    @Override
    public void onInitialize()
    {
        SCLConfig.loadServer();
        SCLAttributes.register();
        SCLSweetSpotsBehaviour.register();
        ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(rl("data_maps"), new SCLDataMaps());
        CommandRegistrationCallback.EVENT.register((dispatcher, context, selection) -> SCLCommands.register(dispatcher, context));

        PayloadTypeRegistry.clientboundPlay().register(SCLCBFishingStartedPayload.TYPE, SCLCBFishingStartedPayload.STREAM_CODEC);
        PayloadTypeRegistry.serverboundPlay().register(SCLSBFishingCompletedPayload.TYPE, SCLSBFishingCompletedPayload.STREAM_CODEC);
        ServerPlayNetworking.registerGlobalReceiver(SCLSBFishingCompletedPayload.TYPE,
                (payload, context) -> FishApi.playerCompletedMinigame(context.player(), payload.completed()));
    }
}
