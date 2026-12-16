package com.klaviss.visuals.ui;

import com.klaviss.visuals.module.Category;
import com.klaviss.visuals.module.Module;
import com.klaviss.visuals.module.ModuleManager;
import com.klaviss.visuals.render.RenderUtils;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Text.literal("KlavissVisuals ClickGUI"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x88000000);
        RenderUtils.drawKLLogo(context, 15, 12, 2.0f);

        int startX = 20;
        int panelWidth = 135;
        int spacing = 142;

        for (Category cat : Category.values()) {
            var modules = ModuleManager.getByCategory(cat);
            int panelHeight = 24 + modules.size() * 16;

            RenderUtils.drawRoundedPanel(context, startX, 45, panelWidth, panelHeight, 0xE6121218, 0xFFFF7A1A);
            context.drawTextWithShadow(this.textRenderer, "§l" + cat.getName(), startX + 8, 52, 0xFFFF7A1A);

            int modY = 70;
            for (Module mod : modules) {
                int color = mod.isEnabled() ? 0xFFFF7A1A : 0xFFCCCCCC;
                if (mod.isEnabled()) {
                    context.fill(startX + 4, modY - 2, startX + panelWidth - 4, modY + 12, 0x33FF7A1A);
                }
                context.drawTextWithShadow(this.textRenderer, mod.getName(), startX + 8, modY, color);
                modY += 16;
            }
            startX += spacing;
        }
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int startX = 20;
            int panelWidth = 135;
            int spacing = 142;

            for (Category cat : Category.values()) {
                int modY = 70;
                for (Module mod : ModuleManager.getByCategory(cat)) {
                    if (mouseX >= startX && mouseX <= startX + panelWidth && mouseY >= modY - 2 && mouseY <= modY + 12) {
                        mod.toggle();
                        return true;
                    }
                    modY += 16;
                }
                startX += spacing;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
