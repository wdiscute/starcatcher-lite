package com.wdiscute.starcatcher_lite.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

public class ScreenUtils
{
    public record Image(ResourceLocation id, int textureWidth, int textureHeight)
    {
        public static Codec<Image> codecFixedSize(int width, int height)
        {
            return ResourceLocation.CODEC.xmap(o -> new Image(o, width, height), Image::id);
        }

        public static StreamCodec<ByteBuf, Image> streamCodecFixedSize(int width, int height)
        {
            return ResourceLocation.STREAM_CODEC.map(o -> new Image(o, width, height), Image::id);
        }

        public void render(GuiGraphics g, int x, int y)
        {
            render(g, x, y, 0, 0, textureWidth, textureHeight);
        }

        public void render(GuiGraphics g, int x, int y, float u, float v, int width, int height)
        {
            g.blit(id, x, y, u, v, width, height, textureWidth, textureHeight);
        }
    }

    public static void setAlphaF(float alpha)
    {
        if (alpha < 1)
            RenderSystem.enableBlend();
        RenderSystem.setShaderColor(1, 1, 1, Math.clamp(alpha, 0, 1));
    }

    public static void item(GuiGraphics g, ItemStack stack, int x, int y)
    {
        g.renderItem(stack, x, y);
    }

    public static void text(GuiGraphics g, Font font, String text, int x, int y, int color)
    {
        g.drawString(font, text, x, y, color, true);
    }

    public static void centeredText(GuiGraphics g, Font font, Component text, int x, int y, int color, boolean shadow)
    {
        g.drawString(font, text, x - font.width(text) / 2, y, color, shadow);
    }

    public static void outline(GuiGraphics g, int x, int y, int width, int height, int color)
    {
        g.renderOutline(x, y, width, height, color);
    }

    public static void fill(GuiGraphics g, int x, int y, int width, int height, int color)
    {
        g.fill(x, y, x + width, y + height, color);
    }
}
