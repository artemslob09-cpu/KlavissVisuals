package com.klaviss.visuals.module;

import com.klaviss.visuals.config.LangManager;

public enum Category {
    COMBAT("cat.combat"),
    HUD("cat.hud"),
    ESP("cat.esp"),
    WORLD("cat.world"),
    CAMERA("cat.camera"),
    POST("cat.post");

    private final String langKey;
    Category(String langKey) { this.langKey = langKey; }
    public String getName() { return LangManager.get(langKey); }
}
