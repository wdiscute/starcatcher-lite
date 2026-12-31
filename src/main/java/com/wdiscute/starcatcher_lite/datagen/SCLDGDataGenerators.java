package com.wdiscute.starcatcher_lite.datagen;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = StarcatcherLite.MOD_ID)
public class SCLDGDataGenerators
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event)
    {
        //data maps
        event.addProvider(SCLDGDataMapsProvider::new);
    }
}
