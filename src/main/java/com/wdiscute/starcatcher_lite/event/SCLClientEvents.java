package com.wdiscute.starcatcher_lite.event;

import com.wdiscute.starcatcher_lite.SCLConfig;
import com.wdiscute.starcatcher_lite.data.network.SCLCBFishingStartedPayload;
import com.wdiscute.starcatcher_lite.minigame.FishingMinigameScreen;
import com.wdiscute.starcatcher_lite.registry.SCLKeymappings;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class SCLClientEvents implements ClientModInitializer
{
    @Override
    public void onInitializeClient()
    {
        SCLConfig.loadClient();
        KeyBindingHelper.registerKeyBinding(SCLKeymappings.MINIGAME_HIT);
        ClientPlayNetworking.registerGlobalReceiver(SCLCBFishingStartedPayload.TYPE,
                (payload, player, sender) -> FishingMinigameScreen.start(payload.fish(), payload.dif(), payload.textures(), payload.settings()));
    }
}
