package com.wdiscute.starcatcher_lite.event;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.registry.*;
import com.wdiscute.starcatcher_lite.data.network.*;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.event.entity.EntityAttributeModificationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.NewRegistryEvent;
import net.nikdo53.neobackports.event.RegisterDataMapTypesEvent;
import net.nikdo53.neobackports.event.RegisterPayloadHandlersEvent;
import net.nikdo53.neobackports.io.networking.PayloadRegistrar;
import net.nikdo53.neobackports.registry.ForgeRegistryHelper;

@Mod.EventBusSubscriber(modid = StarcatcherLite.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class SCLModEvents
{
    @SubscribeEvent
    public static void addRegistry(NewRegistryEvent event)
    {
        ForgeRegistryHelper.getInstance(StarcatcherLite.SWEETSPOT_BEHAVIOUR)
                .create(event, reg -> StarcatcherLite.SWEETSPOT_BEHAVIOUR_REGISTRY = reg);
    }

    @SubscribeEvent
    public static void modifyDefaultAttributes(EntityAttributeModificationEvent event)
    {
        SCLAttributes.REGISTRY.getEntries().forEach(o -> event.add(EntityType.PLAYER, o.value(), 1.0));
    }

    @SubscribeEvent
    public static void registerDataMaps(RegisterDataMapTypesEvent event)
    {
        event.register(SCLDataMaps.FISH_DIFFICULTY);
        event.register(SCLDataMaps.MINIGAME_TEXTURES);
    }

    @SubscribeEvent
    public static void registerPayloads(final RegisterPayloadHandlersEvent event)
    {
        final PayloadRegistrar registrar = event.registrar("1", StarcatcherLite.MOD_ID);
        registrar.playToClient(
                SCLCBFishingStartedPayload.TYPE,
                SCLCBFishingStartedPayload.STREAM_CODEC,
                SCLCBFishingStartedPayload::handle
        );

        registrar.playToServer(
                SCLSBFishingCompletedPayload.TYPE,
                SCLSBFishingCompletedPayload.STREAM_CODEC,
                SCLSBFishingCompletedPayload::handle
        );
    }
}
