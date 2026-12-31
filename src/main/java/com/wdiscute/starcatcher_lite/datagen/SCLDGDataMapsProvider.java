package com.wdiscute.starcatcher_lite.datagen;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import com.wdiscute.starcatcher_lite.StarcatcherLite;
import com.wdiscute.starcatcher_lite.fish.Difficulty;
import com.wdiscute.starcatcher_lite.fish.Textures;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;

import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class SCLDGDataMapsProvider implements DataProvider
{
    Path folder;

    public SCLDGDataMapsProvider(FabricDataOutput output)
    {
        folder = output.getOutputFolder(PackOutput.Target.DATA_PACK).resolve(StarcatcherLite.MOD_ID).resolve("data_maps/item");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output)
    {
        JsonObject difficulty = new JsonObject();
        difficulty.add("minecraft:cod", Difficulty.CODEC.encodeStart(JsonOps.INSTANCE, Difficulty.EASY).result().get());
        difficulty.add("minecraft:leather", Difficulty.CODEC.encodeStart(JsonOps.INSTANCE, Difficulty.TRASH).result().get());

        JsonObject textures = new JsonObject();
        addNether(textures, "minecraft:blaze_powder");

        //nether depths upgrade
        addNether(textures, "netherdepthsupgrade:lava_pufferfish");
        addNether(textures, "netherdepthsupgrade:obsidianfish");
        addNether(textures, "netherdepthsupgrade:searing_cod");
        addNether(textures, "netherdepthsupgrade:bonefish");
        addNether(textures, "netherdepthsupgrade:wither_bonefish");
        addNether(textures, "netherdepthsupgrade:blazefish");
        addNether(textures, "netherdepthsupgrade:magmacubefish");
        addNether(textures, "netherdepthsupgrade:glowdine");
        addNether(textures, "netherdepthsupgrade:soulsucker");
        addNether(textures, "netherdepthsupgrade:fortress_grouper");
        addNether(textures, "netherdepthsupgrade:eyeball_fish");

        return CompletableFuture.allOf(
                save(output, "fish_difficulty", difficulty),
                save(output, "minigame_textures", textures)
        );
    }

    void addNether(JsonObject textures, String id)
    {
        textures.add(id, Textures.CODEC.encodeStart(JsonOps.INSTANCE, Textures.DEFAULT.withTank(Textures.NETHER)).result().get());
    }

    CompletableFuture<?> save(CachedOutput output, String name, JsonObject values)
    {
        JsonObject json = new JsonObject();
        json.add("values", values);
        return DataProvider.saveStable(output, json, folder.resolve(name + ".json"));
    }

    @Override
    public String getName()
    {
        return "Starcatcher Lite data maps";
    }
}
