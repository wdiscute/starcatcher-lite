package com.wdiscute.starcatcher_lite.event;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.registry.*;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = StarcatcherLite.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SCLEvents
{
    @SubscribeEvent
    public static void itemFished(ItemFishedEvent event)
    {

    }

    @SubscribeEvent
    public static void addCommand(RegisterCommandsEvent event)
    {
        SCLCommands.register(event.getDispatcher(), event.getBuildContext());
    }

    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event)
    {
        if (event.phase != TickEvent.Phase.END) return;

        if(event.player instanceof ServerPlayer sp && sp.fishing == null)
        {
            sp.removeData(SCLDataAttachments.ITEMS_BEING_FISHED);
            sp.removeData(SCLDataAttachments.IN_FISHING_MINIGAME);
        }
    }
}
