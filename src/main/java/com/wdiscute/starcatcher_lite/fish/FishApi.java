package com.wdiscute.starcatcher_lite.fish;

import com.wdiscute.starcatcher_lite.SCLConfig;
import com.wdiscute.starcatcher_lite.data.network.SCLCBFishingStartedPayload;
import com.wdiscute.starcatcher_lite.registry.SCLDataMaps;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class FishApi
{
    public static Difficulty getDifficultyForItem(Item item)
    {
        return SCLDataMaps.FISH_DIFFICULTY.getOrDefault(item, Difficulty.EASY);
    }

    public static Textures getTexturesForItem(Item item)
    {
        return SCLDataMaps.MINIGAME_TEXTURES.getOrDefault(item, Textures.DEFAULT);
    }

    public static void startMinigame(ServerPlayer sp, ItemStack stack)
    {
        ServerPlayNetworking.send(sp, new SCLCBFishingStartedPayload(stack, getDifficultyForItem(stack.getItem()),
                getTexturesForItem(stack.getItem()), SCLConfig.server));
    }

    public static void playerCompletedMinigame(ServerPlayer player, boolean completed)
    {
        if (player.fishing instanceof PendingCatch hook)
            hook.starcatcherLite$finish(player, completed);
    }

    public interface PendingCatch
    {
        boolean starcatcherLite$waiting();

        boolean starcatcherLite$start(List<ItemStack> drops);

        List<ItemStack> starcatcherLite$catchOrDefault(List<ItemStack> drops);

        void starcatcherLite$finish(ServerPlayer sp, boolean completed);
    }
}
