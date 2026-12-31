package com.wdiscute.starcatcher_lite;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

import java.util.function.DoubleConsumer;

public class SCLModMenu implements ModMenuApi
{
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory()
    {
        return ConfigScreen::new;
    }

    static class ConfigScreen extends Screen
    {
        Screen parent;

        ConfigScreen(Screen parent)
        {
            super(Component.literal("Starcatcher Lite"));
            this.parent = parent;
        }

        @Override
        protected void init()
        {
            int x = width / 2 - 150;
            int y = height / 2 - 94;
            var client = SCLConfig.client;
            addRenderableWidget(new StringWidget(x, y - 22, 300, 20, title, font));
            number("minigame_x_offset", x, y, client.minigame_x_offset, o -> client.minigame_x_offset = Mth.clamp(o, -10000, 10000));
            number("minigame_y_offset", x, y + 24, client.minigame_y_offset, o -> client.minigame_y_offset = Mth.clamp(o, -10000, 10000));
            number("minigame_scale", x, y + 48, client.minigame_scale, o -> client.minigame_scale = Mth.clamp(o, 0.1, 6));
            number("hit_delay", x, y + 72, client.hit_delay, o -> client.hit_delay = Mth.clamp(o, -20, 20));
            addRenderableWidget(CycleButton.onOffBuilder(client.debug)
                    .create(x, y + 96, 300, 20, label("debug"), (button, value) -> client.debug = value));
            addRenderableWidget(CycleButton.onOffBuilder(client.enable_hit_sounds)
                    .create(x, y + 120, 300, 20, label("enable_hit_sounds"), (button, value) -> client.enable_hit_sounds = value));
            addRenderableWidget(CycleButton.onOffBuilder(client.enable_miss_sound)
                    .create(x, y + 144, 300, 20, label("enable_miss_sound"), (button, value) -> client.enable_miss_sound = value));
            addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, o -> onClose()).bounds(x, y + 174, 300, 20).build());
        }

        Component label(String key)
        {
            return Component.translatable("starcatcher_lite.configuration." + key);
        }

        void number(String key, int x, int y, double value, DoubleConsumer setter)
        {
            addRenderableWidget(new StringWidget(x, y, 190, 20, label(key), font).alignLeft());
            EditBox box = new EditBox(font, x + 200, y, 100, 20, label(key));
            box.setValue(Double.toString(value));
            box.setFilter(o -> o.matches("-?[0-9]*\\.?[0-9]*"));
            box.setResponder(o ->
            {
                if (o.matches(".*[0-9].*"))
                    setter.accept(Double.parseDouble(o));
            });
            addRenderableWidget(box);
        }

        @Override
        public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick)
        {
            renderBackground(g);
            super.render(g, mouseX, mouseY, partialTick);
        }

        @Override
        public void onClose()
        {
            SCLConfig.saveClient();
            minecraft.setScreen(parent);
        }
    }
}
