package com.wdiscute.starcatcher_lite.mixin;

import com.wdiscute.starcatcher_lite.minigame.KonamiDetector;
import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardHandler.class)
public class KeyboardHandlerMixin
{
    @Inject(method = "keyPress", at = @At("HEAD"))
    void starcatcherLite$keyPress(long window, int key, int scanCode, int action, int modifiers, CallbackInfo ci)
    {
        if (Minecraft.getInstance().player == null) return;
        if (action == 1)
            KonamiDetector.keyPressed(key);
    }
}
