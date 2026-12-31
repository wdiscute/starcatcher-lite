package com.wdiscute.starcatcher_lite.event;

import com.wdiscute.starcatcher_lite.SCLConfig;
import com.wdiscute.starcatcher_lite.data.network.SCLCBFishingStartedPayload;
import com.wdiscute.starcatcher_lite.minigame.FishingMinigameScreen;
import com.wdiscute.starcatcher_lite.registry.SCLKeymappings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class SCLClientEvents implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        SCLConfig.loadClient();
        KeyMappingHelper.registerKeyMapping(SCLKeymappings.MINIGAME_HIT);
        ClientPlayNetworking.registerGlobalReceiver(SCLCBFishingStartedPayload.TYPE,
                (payload, context) -> FishingMinigameScreen.start(payload.fish(), payload.dif(), payload.textures(), payload.settings()));
    }
}
