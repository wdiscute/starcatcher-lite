package com.wdiscute.starcatcher_lite.datagen;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = StarcatcherLite.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class SCLDGDataGenerators
{
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event)
    {
        DataGenerator gen = event.getGenerator();

        PackOutput output = gen.getPackOutput();

        //data maps
        gen.addProvider(event.includeServer(), new SCLDGDataMapsProvider(output, event.getLookupProvider()));
    }
}
