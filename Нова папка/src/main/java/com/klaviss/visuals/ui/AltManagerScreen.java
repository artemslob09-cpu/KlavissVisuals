package com.klaviss.visuals.ui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

public class AltManagerScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget usernameField;
    private String status = "Введите ник для входа";

    public AltManagerScreen(Screen parent) {
        super(Text.literal("Klaviss Alt Manager"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int centerY = this.height / 2;

        this.usernameField = new TextFieldWidget(this.textRenderer, centerX - 100, centerY - 25, 200, 20, Text.literal("Никнейм"));
        this.usernameField.setMaxLength(16);
        this.usernameField.setText(this.client.getSession().getUsername());
        this.addSelectableChild(this.usernameField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Сохранить ник (Offline)"), btn -> {
            String newNick = this.usernameField.getText().trim();
            if (newNick.length() >= 3) {
                this.status = "§aВыбран ник: " + newNick;
            } else {
                this.status = "§cНик слишком короткий!";
            }
        }).dimensions(centerX - 100, centerY + 5, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Назад"), btn ->
                this.client.setScreen(this.parent))
                .dimensions(centerX - 100, centerY + 32, 200, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fillGradient(0, 0, this.width, this.height, 0xFF0A0A0E, 0xFF16121E);
        context.drawCenteredTextWithShadow(this.textRenderer, "§lМенеджер аккаунтов KlavissVisuals", this.width / 2, this.height / 2 - 55, 0xFFFF7A1A);
        context.drawCenteredTextWithShadow(this.textRenderer, this.status, this.width / 2, this.height / 2 + 60, 0xFFFFFF);
        this.usernameField.render(context, mouseX, mouseY, delta);
        super.render(context, mouseX, mouseY, delta);
    }
}
