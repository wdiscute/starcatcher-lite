package com.wdiscute.starcatcher_lite.registry;

import com.mojang.blaze3d.platform.InputConstants;
import com.wdiscute.starcatcher_lite.StarcatcherLite;
import net.minecraft.client.KeyMapping;

public interface SCLKeymappings
{
    KeyMapping MINIGAME_HIT = new KeyMapping("key.starcatcher_lite.minigame_hit", InputConstants.KEY_SPACE,
            KeyMapping.Category.register(StarcatcherLite.rl("starcatcher_lite")));
}
