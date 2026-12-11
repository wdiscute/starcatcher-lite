package com.wdiscute.starcatcher_lite;

import com.wdiscute.starcatcher_lite.registry.SCLSweetSpotsBehaviour;
import com.wdiscute.starcatcher_lite.registry.sweetspotbehaviour.AbstractSweetSpotBehaviour;
import com.wdiscute.starcatcher_lite.registry.*;
import com.wdiscute.utils.Utils;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.IForgeRegistry;

import java.util.function.Supplier;

@Mod(StarcatcherLite.MOD_ID)
public class StarcatcherLite
{
    public static final String MOD_ID = "starcatcher_lite";

    //resource keys
    public static final ResourceKey<Registry<Supplier<? extends AbstractSweetSpotBehaviour>>> SWEETSPOT_BEHAVIOUR =
            ResourceKey.createRegistryKey(StarcatcherLite.rl("sweetspot_behaviour"));

    //registry
    public static IForgeRegistry<Supplier<? extends AbstractSweetSpotBehaviour>> SWEETSPOT_BEHAVIOUR_REGISTRY;

    public static ResourceLocation rl(String s)
    {
        return Utils.rl(StarcatcherLite.MOD_ID, s);
    }

    public StarcatcherLite()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModLoadingContext modContainer = ModLoadingContext.get();

        SCLDataAttachments.register(modEventBus);
        SCLSweetSpotsBehaviour.register(modEventBus);
        SCLAttributes.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.CLIENT, SCLConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.SERVER, SCLConfig.SPEC_SERVER);
    }
}
