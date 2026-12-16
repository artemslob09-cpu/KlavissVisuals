package com.klaviss.visuals.ui;

import com.klaviss.visuals.config.LangManager;
import com.klaviss.visuals.render.RenderUtils;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CustomMainMenu extends Screen {
    public CustomMainMenu() {
        super(Text.literal("KlavissVisuals Menu"));
    }

    @Override
    protected void init() {
        int btnWidth = 180;
        int btnHeight = 24;
        int centerX = this.width / 2 - btnWidth / 2;
        int startY = this.height / 2 - 30;

        this.addDrawableChild(ButtonWidget.builder(Text.literal(LangManager.get("menu.singleplayer")), btn ->
                this.client.setScreen(new SelectWorldScreen(this)))
                .dimensions(centerX, startY, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal(LangManager.get("menu.multiplayer")), btn ->
                this.client.setScreen(new MultiplayerScreen(this)))
                .dimensions(centerX, startY + 28, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal(LangManager.get("menu.accounts")), btn ->
                this.client.setScreen(new AltManagerScreen(this)))
                .dimensions(centerX, startY + 56, btnWidth, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal(LangManager.get("menu.settings")), btn ->
                this.client.setScreen(new OptionsScreen(this, this.client.options)))
                .dimensions(centerX, startY + 84, btnWidth / 2 - 2, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal(LangManager.get("menu.quit")), btn ->
                this.client.scheduleStop())
                .dimensions(centerX + btnWidth / 2 + 2, startY + 84, btnWidth / 2 - 2, btnHeight).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Язык: " + LangManager.getCurrentLang().displayName), btn -> {
            LangManager.cycleLanguage();
            this.clearAndInit();
        }).dimensions(this.width - 115, 10, 105, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fillGradient(0, 0, this.width, this.height, 0xFF0A0A0E, 0xFF16121E);
        int panelW = 220;
        int panelH = 195;
        RenderUtils.drawRoundedPanel(context, this.width / 2 - panelW / 2, this.height / 2 - 80, panelW, panelH, 0xCC111116, 0xFFFF7A1A);
        RenderUtils.drawKLLogo(context, this.width / 2 - 26, this.height / 2 - 68, 3.2f);
        String nick = this.client.getSession().getUsername();
        context.drawTextWithShadow(this.textRenderer, "Аккаунт: §6" + nick, 10, this.height - 20, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }
}
