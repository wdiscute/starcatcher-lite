package com.wdiscute.starcatcher_lite.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class SCLDGDataGenerators implements DataGeneratorEntrypoint
{
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator)
    {
        generator.createPack().addProvider(SCLDGDataMapsProvider::new);
    }
}
