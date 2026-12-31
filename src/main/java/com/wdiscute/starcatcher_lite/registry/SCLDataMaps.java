package com.wdiscute.starcatcher_lite.registry;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.JsonOps;
import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.fish.Difficulty;
import com.wdiscute.starcatcher_lite.fish.Textures;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.Item;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SCLDataMaps implements SimpleSynchronousResourceReloadListener
{
    public static Map<Item, Difficulty> FISH_DIFFICULTY = new HashMap<>();
    public static Map<Item, Textures> MINIGAME_TEXTURES = new HashMap<>();

    @Override
    public ResourceLocation getFabricId()
    {
        return StarcatcherLite.rl("data_maps");
    }

    @Override
    public void onResourceManagerReload(ResourceManager manager)
    {
        FISH_DIFFICULTY = load(manager, "fish_difficulty", Difficulty.CODEC);
        MINIGAME_TEXTURES = load(manager, "minigame_textures", Textures.CODEC);
    }

    static <T> Map<Item, T> load(ResourceManager manager, String name, Codec<T> codec)
    {
        Map<Item, T> map = new HashMap<>();
        ResourceLocation path = StarcatcherLite.rl("data_maps/item/" + name + ".json");
        for (var resource : manager.getResourceStack(path))
        {
            try (var reader = resource.openAsReader())
            {
                JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
                if (json.has("replace") && json.get("replace").getAsBoolean())
                    map.clear();

                if (json.has("values"))
                {
                    for (var entry : json.getAsJsonObject("values").entrySet())
                    {
                        ResourceLocation id = new ResourceLocation(entry.getKey());
                        if (!BuiltInRegistries.ITEM.containsKey(id)) continue;
                        var value = entry.getValue().getAsJsonObject();
                        var data = codec.parse(JsonOps.INSTANCE, value.has("value") ? value.get("value") : value);
                        if (data.result().isPresent())
                            map.put(BuiltInRegistries.ITEM.get(id), data.result().get());
                        else
                            LogUtils.getLogger().error("Invalid {} for {} in {}: {}", name, id, resource.sourcePackId(), data.error());
                    }
                }

                if (json.has("remove"))
                {
                    for (var id : json.getAsJsonArray("remove"))
                        BuiltInRegistries.ITEM.getOptional(new ResourceLocation(id.getAsString())).ifPresent(map::remove);
                }
            }
            catch (IOException | RuntimeException e)
            {
                LogUtils.getLogger().error("Failed to load {} from {}", path, resource.sourcePackId(), e);
            }
        }
        return map;
    }
}
