package com.klaviss.visuals.config;

import java.util.HashMap;
import java.util.Map;

public class LangManager {
    public enum Language {
        RU("Русский"),
        UK("Українська"),
        EN("English");

        public final String displayName;
        Language(String displayName) { this.displayName = displayName; }
    }

    private static Language currentLang = Language.RU;
    private static final Map<Language, Map<String, String>> TRANSLATIONS = new HashMap<>();

    static {
        Map<String, String> ru = new HashMap<>();
        ru.put("menu.singleplayer", "Одиночная игра");
        ru.put("menu.multiplayer", "Сетевая игра");
        ru.put("menu.accounts", "Аккаунты");
        ru.put("menu.settings", "Настройки");
        ru.put("menu.quit", "Выйти из игры");
        ru.put("cat.combat", "Бой и Цели");
        ru.put("cat.hud", "Интерфейс (HUD)");
        ru.put("cat.esp", "Игроки и Модели");
        ru.put("cat.world", "Мир и Атмосфера");
        ru.put("cat.camera", "Камера и Обзор");
        ru.put("cat.post", "Шейдеры и Цвет");
        TRANSLATIONS.put(Language.RU, ru);

        Map<String, String> uk = new HashMap<>();
        uk.put("menu.singleplayer", "Одиночна гра");
        uk.put("menu.multiplayer", "Мережева гра");
        uk.put("menu.accounts", "Акаунти");
        uk.put("menu.settings", "Налаштування");
        uk.put("menu.quit", "Вийти з гри");
        uk.put("cat.combat", "Бій та Цілі");
        uk.put("cat.hud", "Інтерфейс (HUD)");
        uk.put("cat.esp", "Гравці та Моделі");
        uk.put("cat.world", "Світ та Атмосфера");
        uk.put("cat.camera", "Камера та Огляд");
        uk.put("cat.post", "Шейдери та Колір");
        TRANSLATIONS.put(Language.UK, uk);

        Map<String, String> en = new HashMap<>();
        en.put("menu.singleplayer", "Singleplayer");
        en.put("menu.multiplayer", "Multiplayer");
        en.put("menu.accounts", "Accounts");
        en.put("menu.settings", "Options");
        en.put("menu.quit", "Quit Game");
        en.put("cat.combat", "Combat & Target");
        en.put("cat.hud", "HUD & Interface");
        en.put("cat.esp", "ESP & Models");
        en.put("cat.world", "World & Environment");
        en.put("cat.camera", "Camera & View");
        en.put("cat.post", "Post-Processing");
        TRANSLATIONS.put(Language.EN, en);
    }

    public static String get(String key) {
        return TRANSLATIONS.getOrDefault(currentLang, TRANSLATIONS.get(Language.RU)).getOrDefault(key, key);
    }

    public static Language getCurrentLang() { return currentLang; }

    public static void cycleLanguage() {
        Language[] langs = Language.values();
        currentLang = langs[(currentLang.ordinal() + 1) % langs.length];
    }
}
