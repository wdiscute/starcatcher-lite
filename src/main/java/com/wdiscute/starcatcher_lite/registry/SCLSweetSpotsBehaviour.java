package com.wdiscute.starcatcher_lite.registry;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.registry.sweetspotbehaviour.AbstractSweetSpotBehaviour;
import com.wdiscute.starcatcher_lite.registry.sweetspotbehaviour.NormalSweetSpotBehaviour;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;

public interface SCLSweetSpotsBehaviour
{
    ResourceLocation NORMAL = StarcatcherLite.rl("normal");

    static void register()
    {
        Registry.register(StarcatcherLite.SWEETSPOT_BEHAVIOUR_REGISTRY, NORMAL, NormalSweetSpotBehaviour::new);
    }
}
