package com.wdiscute.starcatcher_lite.minigame;

import com.wdiscute.starcatcher_lite.SCLConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class KonamiDetector
{
    private static final int[] CODE = {
            GLFW.GLFW_KEY_UP,
            GLFW.GLFW_KEY_UP,
            GLFW.GLFW_KEY_DOWN,
            GLFW.GLFW_KEY_DOWN,
            GLFW.GLFW_KEY_LEFT,
            GLFW.GLFW_KEY_RIGHT,
            GLFW.GLFW_KEY_LEFT,
            GLFW.GLFW_KEY_RIGHT,
            GLFW.GLFW_KEY_B,
            GLFW.GLFW_KEY_A
    };

    private static int progress = 0;

    public static void keyPressed(int key)
    {
        if (key == CODE[progress])
        {
            progress++;

            if (progress == CODE.length)
            {
                SCLConfig.client.debug = !SCLConfig.client.debug;
                SCLConfig.saveClient();
                if (SCLConfig.client.debug)
                    Minecraft.getInstance().player.displayClientMessage(Component.literal("hackermans mode activated"), true);
                else
                    Minecraft.getInstance().player.displayClientMessage(Component.literal("hackermans mode deactivated"), true);

                progress = 0;
            }
        }
        else
        {
            progress = 0;
        }
    }
}
