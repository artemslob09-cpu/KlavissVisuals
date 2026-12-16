package com.klaviss.visuals;

import com.klaviss.visuals.module.Module;
import com.klaviss.visuals.module.ModuleManager;
import com.klaviss.visuals.render.RenderUtils;
import com.klaviss.visuals.ui.ClickGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class KlavissClient implements ClientModInitializer {
    private static KeyBinding guiKey;
    private static final KeyBinding.Category KLAVISS_CATEGORY =
            KeyBinding.Category.create(Identifier.of("klavissvisuals", "main"));

    @Override
    public void onInitializeClient() {
        ModuleManager.init();

        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.klaviss.gui",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KLAVISS_CATEGORY
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (guiKey.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
            Module fb = ModuleManager.getByName("FullBright");
            if (fb != null && fb.isEnabled() && client.options != null) {
                client.options.getGamma().setValue(16.0);
            }
        });

        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.options.hudHidden) return;

            Module wm = ModuleManager.getByName("Watermark");
            if (wm != null && wm.isEnabled()) {
                RenderUtils.drawKLLogo(drawContext, 8, 8, 1.5f);
                String info = String.format(" | %d FPS | %s", mc.getCurrentFps(), mc.getSession().getUsername());
                drawContext.drawTextWithShadow(mc.textRenderer, info, 32, 10, 0xFFFFFFFF);
            }

            Module arrayList = ModuleManager.getByName("ArrayList");
            if (arrayList != null && arrayList.isEnabled()) {
                int y = 8;
                int screenW = mc.getWindow().getScaledWidth();
                for (Module m : ModuleManager.getModules()) {
                    if (m.isEnabled()) {
                        int w = mc.textRenderer.getWidth(m.getName());
                        drawContext.fill(screenW - w - 8, y - 2, screenW - 2, y + 10, 0x99111116);
                        drawContext.drawTextWithShadow(mc.textRenderer, m.getName(), screenW - w - 5, y, 0xFFFF7A1A);
                        y += 12;
                    }
                }
            }
        });
    }
}
