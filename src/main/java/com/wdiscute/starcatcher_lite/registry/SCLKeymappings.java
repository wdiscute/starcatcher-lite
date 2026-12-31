package com.wdiscute.starcatcher_lite.registry;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public interface SCLKeymappings
{
    KeyMapping MINIGAME_HIT = new KeyMapping("key.starcatcher_lite.minigame_hit", GLFW.GLFW_KEY_SPACE,
            KeyMapping.Category.register(StarcatcherLite.rl("starcatcher_lite")));
}
