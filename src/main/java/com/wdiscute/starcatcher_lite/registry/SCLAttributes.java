package com.wdiscute.starcatcher_lite.registry;

import com.wdiscute.starcatcher_lite.StarcatcherLite;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public interface SCLAttributes
{
    Attribute HANDLE_ROTATION_SPEED_MULTIPLIER = register("handle_rotation_speed_multiplier", 1, 0, 10);
    Attribute PENALTY_MULTIPLIER = register("penalty_multiplier", 1, 0, 10);
    Attribute BASE_DECAY_MULTIPLIER = register("base_decay_multiplier", 1, 0, 10);
    Attribute REQUIRED_SCORE_MULTIPLIER = register("required_score_multiplier", 1, 0, 10);
    Attribute VANISHING_RATE_MULTIPLIER = register("vanishing_rate_multiplier", 1, 0, 10);

    private static Attribute register(String name, double defaultVal, double min, double max)
    {
        return Registry.register(BuiltInRegistries.ATTRIBUTE, StarcatcherLite.rl(name), new RangedAttribute(name, defaultVal, min, max).setSyncable(true));
    }

    static void register()
    {
    }
}
