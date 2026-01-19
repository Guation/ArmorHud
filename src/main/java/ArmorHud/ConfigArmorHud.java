/*
 * Decompiled with CFR 0.152.
 */
package ArmorHud;

import java.io.File;
import net.minecraftforge.common.config.Configuration;

public class ConfigArmorHud {
    private static ConfigArmorHud instance = null;
    public static String CATEGORY_HUD = "HUD";
    public static int hudPositionX;
    public static int hudPositionY;
    public static int isVertical;
    public static double hudScale;
    public static int enable;
    public static int showBox;
    public static Configuration config;

    private ConfigArmorHud(File configFile) {
        config = new Configuration(configFile);
        config.load();
        ConfigArmorHud.Configs();
        config.save();
    }

    public static ConfigArmorHud initialize(File configFile) {
        if (instance != null) {
            throw new IllegalStateException("Cannot initialize ArmorHud Config twice");
        }
        instance = new ConfigArmorHud(configFile);
        return instance;
    }

    public static ConfigArmorHud instance() {
        if (instance == null) {
            throw new IllegalStateException("Instance of ArmorHud Config requested before initialization");
        }
        return instance;
    }

    public static void Configs() {
        hudPositionX = config.get(CATEGORY_HUD, "hud position X", 0).getInt();
        hudPositionY = config.get(CATEGORY_HUD, "hud position Y", 0).getInt();
        isVertical = config.get(CATEGORY_HUD, "hud is vertical", 0).getInt();
        hudScale = config.get(CATEGORY_HUD, "hud scale", 0).getDouble();
        enable = config.get(CATEGORY_HUD, "enable", 0).getInt();
        showBox = config.get(CATEGORY_HUD, "box", 0).getInt();
        if (config.hasChanged()) {
            config.save();
        }
    }
}

