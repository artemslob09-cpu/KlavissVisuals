package com.klaviss.visuals.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;

public class RenderUtils {
    public static void drawKLLogo(DrawContext context, int x, int y, float scale) {
        TextRenderer tr = MinecraftClient.getInstance().textRenderer;
        context.getMatrices().push();
        context.getMatrices().translate(x, y, 0);
        context.getMatrices().scale(scale, scale, 1.0f);

        int outlineColor = 0xFF5A2D0C;
        int darkBorder = 0xFF121212;
        int orangeK = 0xFFFF7A1A;
        int whiteL = 0xFFFFFFFF;

        for (int dx = -2; dx <= 2; dx++) {
            for (int dy = -2; dy <= 2; dy++) {
                context.drawText(tr, "KL", dx, dy, outlineColor, false);
            }
        }
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
                context.drawText(tr, "KL", dx, dy, darkBorder, false);
            }
        }

        context.drawText(tr, "K", 0, 0, orangeK, false);
        int kWidth = tr.getWidth("K");
        context.drawText(tr, "L", kWidth - 1, 0, whiteL, false);

        context.getMatrices().pop();
    }

    public static void drawRoundedPanel(DrawContext ctx, int x, int y, int width, int height, int bgColor, int borderColor) {
        ctx.fill(x, y, x + width, y + height, bgColor);
        ctx.fill(x, y, x + width, y + 1, borderColor);
        ctx.fill(x, y + height - 1, x + width, y + height, borderColor);
        ctx.fill(x, y, x + 1, y + height, borderColor);
        ctx.fill(x + width - 1, y, x + width, y + height, borderColor);
    }
}
