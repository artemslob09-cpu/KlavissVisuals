package com.klaviss.visuals.module;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();

    public static void init() {
        register("TargetESP", Category.COMBAT);
        register("HitBubbles", Category.COMBAT);
        register("HitParticles", Category.COMBAT);
        register("JumpCircles", Category.COMBAT);
        register("Trails", Category.COMBAT);
        register("KillEffects", Category.COMBAT);
        register("DamageIndicators", Category.COMBAT);
        register("SwingAnimations", Category.COMBAT);

        register("Watermark", Category.HUD);
        register("TargetHUD", Category.HUD);
        register("Keystrokes", Category.HUD);
        register("ArmorHUD", Category.HUD);
        register("PotionHUD", Category.HUD);
        register("Hotbar", Category.HUD);
        register("Notifications", Category.HUD);
        register("Scoreboard", Category.HUD);
        register("ArrayList", Category.HUD);

        register("ESP", Category.ESP);
        register("NameTags", Category.ESP);
        register("Chams", Category.ESP);
        register("ChinaHat", Category.ESP);
        register("CustomCapes", Category.ESP);
        register("ItemESP", Category.ESP);
        register("StorageESP", Category.ESP);
        register("Tracers", Category.ESP);

        register("CustomSky", Category.WORLD);
        register("WorldTime", Category.WORLD);
        register("CustomFog", Category.WORLD);
        register("FullBright", Category.WORLD);
        register("BlockOverlay", Category.WORLD);
        register("BreakIndicators", Category.WORLD);
        register("AtmosphereParticles", Category.WORLD);
        register("ItemPhysics", Category.WORLD);

        register("ViewModel", Category.CAMERA);
        register("FreeCam", Category.CAMERA);
        register("Zoom", Category.CAMERA);
        register("NoRender", Category.CAMERA);
        register("AspectRatio", Category.CAMERA);
        register("CameraClip", Category.CAMERA);

        register("Themes", Category.POST);
        register("Blur", Category.POST);
        register("GlowBloom", Category.POST);
        register("MotionBlur", Category.POST);
        register("Crosshair", Category.POST);
    }

    private static void register(String name, Category category) {
        MODULES.add(new Module(name, category) {});
    }

    public static List<Module> getModules() { return MODULES; }

    public static List<Module> getByCategory(Category category) {
        return MODULES.stream().filter(m -> m.getCategory() == category).collect(Collectors.toList());
    }

    public static Module getByName(String name) {
        return MODULES.stream().filter(m -> m.getName().equalsIgnoreCase(name)).findFirst().orElse(null);
    }
}
