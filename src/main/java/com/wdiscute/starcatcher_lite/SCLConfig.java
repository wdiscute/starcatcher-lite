package com.wdiscute.starcatcher_lite;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.mojang.logging.LogUtils;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Mth;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class SCLConfig
{
    static Gson gson = new GsonBuilder().setPrettyPrinting().create();
    static Path folder = FabricLoader.getInstance().getConfigDir();
    public static Client client = new Client();
    public static Server server = new Server(1, 1, 1, 1, 1, 1);

    public static class Client
    {
        public double minigame_x_offset;
        public double minigame_y_offset;
        public double minigame_scale = 1.5;
        public double hit_delay;
        public boolean debug;
        public boolean enable_hit_sounds = true;
        public boolean enable_miss_sound = true;
    }

    public record Server(double vanishing_rate_multiplier, double moving_speed_multiplier, double penalty_multiplier,
                         double decay_multiplier, double hp_multiplier, double handle_speed_multiplier)
    {
    }

    public static void loadClient()
    {
        client = load("client", client, Client.class);
        client.minigame_x_offset = Mth.clamp(client.minigame_x_offset, -10000, 10000);
        client.minigame_y_offset = Mth.clamp(client.minigame_y_offset, -10000, 10000);
        client.minigame_scale = Mth.clamp(client.minigame_scale, 0.1, 6);
        client.hit_delay = Mth.clamp(client.hit_delay, -20, 20);
    }

    public static void loadServer()
    {
        server = load("server", server, Server.class);
    }

    static <T> T load(String side, T defaults, Class<T> type)
    {
        Path path = folder.resolve("starcatcher_lite-" + side + ".json");
        if (Files.notExists(path))
        {
            save(side, defaults);
            return defaults;
        }

        try
        {
            JsonObject values = gson.toJsonTree(defaults).getAsJsonObject();
            JsonObject file = gson.fromJson(Files.readString(path), JsonObject.class);
            for (String key : values.keySet())
            {
                if (!file.has(key)) continue;
                if (type == Server.class)
                    values.addProperty(key, Mth.clamp(file.get(key).getAsDouble(), 0, 100));
                else
                    values.add(key, file.get(key));
            }
            return gson.fromJson(values, type);
        }
        catch (IOException | RuntimeException e)
        {
            LogUtils.getLogger().error("Failed to load {}", path, e);
            return defaults;
        }
    }

    public static void saveClient()
    {
        save("client", client);
    }

    static void save(String side, Object config)
    {
        Path path = folder.resolve("starcatcher_lite-" + side + ".json");
        try
        {
            Files.writeString(path, gson.toJson(config));
        }
        catch (IOException e)
        {
            LogUtils.getLogger().error("Failed to save {}", path, e);
        }
    }
}
