package com.wdiscute.starcatcher_lite.utils;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.item.ItemStack;

public class ScreenUtils
{
    public record Image(Identifier id, int textureWidth, int textureHeight)
    {
        public static Codec<Image> codecFixedSize(int width, int height)
        {
            return Identifier.CODEC.xmap(o -> new Image(o, width, height), Image::id);
        }

        public static StreamCodec<ByteBuf, Image> streamCodecFixedSize(int width, int height)
        {
            return Identifier.STREAM_CODEC.map(o -> new Image(o, width, height), Image::id);
        }

        public void render(GuiGraphicsExtractor g, int x, int y)
        {
            render(g, x, y, 0, 0, textureWidth, textureHeight);
        }

        public void render(GuiGraphicsExtractor g, int x, int y, float u, float v, int width, int height)
        {
            g.blit(RenderPipelines.GUI_TEXTURED, id, x, y, u, v, width, height, textureWidth, textureHeight);
        }

        public void render(GuiGraphicsExtractor g, int x, int y, float alpha)
        {
            g.blit(RenderPipelines.GUI_TEXTURED, id, x, y, 0, 0, textureWidth, textureHeight, textureWidth, textureHeight,
                    ARGB.white(Math.clamp(alpha, 0, 1)));
        }
    }

    public static void item(GuiGraphicsExtractor g, ItemStack stack, int x, int y)
    {
        g.item(stack, x, y);
    }

    public static void text(GuiGraphicsExtractor g, Font font, String text, int x, int y, int color)
    {
        g.text(font, text, x, y, color, true);
    }

    public static void centeredText(GuiGraphicsExtractor g, Font font, Component text, int x, int y, int color, boolean shadow)
    {
        g.text(font, text, x - font.width(text) / 2, y, color, shadow);
    }

    public static void outline(GuiGraphicsExtractor g, int x, int y, int width, int height, int color)
    {
        g.outline(x, y, width, height, color);
    }

    public static void fill(GuiGraphicsExtractor g, int x, int y, int width, int height, int color)
    {
        g.fill(x, y, x + width, y + height, color);
    }
}
