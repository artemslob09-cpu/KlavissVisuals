package com.klaviss.visuals.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import org.joml.Matrix3x2fStack;

public class RenderUtils {
    public static void drawKLLogo(DrawContext context, int x, int y, float scale) {
        TextRenderer tr = MinecraftClient.getInstance().textRenderer;
        Matrix3x2fStack matrices = context.getMatrices();

        matrices.pushMatrix();
        matrices.translate((float) x, (float) y);
        matrices.scale(scale, scale);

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

        matrices.popMatrix();
    }

    public static void drawRoundedPanel(DrawContext ctx, int x, int y, int width, int height, int bgColor, int borderColor) {
        ctx.fill(x, y, x + width, y + height, bgColor);
        ctx.fill(x, y, x + width, y + 1, borderColor);
        ctx.fill(x, y + height - 1, x + width, y + height, borderColor);
        ctx.fill(x, y, x + 1, y + height, borderColor);
        ctx.fill(x + width - 1, y, x + width, y + height, borderColor);
    }
}
