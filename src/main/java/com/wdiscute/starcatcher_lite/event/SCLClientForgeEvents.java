package com.wdiscute.starcatcher_lite.event;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.minigame.KonamiDetector;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = StarcatcherLite.MOD_ID, value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SCLClientForgeEvents
{
    @SubscribeEvent
    public static void keyPressed(InputEvent.Key event)
    {
        if (event.getAction() == 1)
            KonamiDetector.keyPressed(event.getKey());
    }
}
