/*
 * Decompiled with CFR 0.152.
 */
package ArmorHud.client;

import ArmorHud.ConfigArmorHud;
import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Keyboard;

public class GuiHud
extends GuiScreen {
    private boolean dragginghud;

    public void initGui() {
        super.initGui();
    }

    public void updateScreen() {
        super.updateScreen();
        String button1 = ConfigArmorHud.isVertical == 0 ? "\u00a75Vertical" : "\u00a75Horizontal";
        String button2 = ConfigArmorHud.enable == 0 ? "\u00a7cDisable \u00a7bBigBFace's Armor HUD" : "\u00a7cEnable  \u00a7aBigBFace's Armor HUD";
        this.buttonList.clear();
        this.buttonList.add(new GuiButton(0, this.width / 2 - 100, this.height / 2 + 30, button1));
        this.buttonList.add(new GuiButton(5, this.width / 2 - 100, this.height / 2 + 50, button2));
        this.buttonList.add(new GuiButton(6, this.width / 2 - 100, this.height / 2 + 70, "\u00a79Toggle Background"));
        this.buttonList.add(new GuiButton(7, this.width - 60, this.height - 30, 40, 20, "\u00a7cRESET"));
    }

    public void drawScreen(int x, int y, float color) {
        super.drawScreen(x, y, color);
    }

    protected void mouseClicked(int x, int y, int button) throws IOException {
        super.mouseClicked(x, y, button);
    }

    protected void mouseClickMove(int x, int y, int button, long time) {
        super.mouseClickMove(x, y, button, time);
        if (!this.dragginghud && time >= 120L) {
            this.dragginghud = false;
            ConfigArmorHud.hudPositionX = x;
            ConfigArmorHud.hudPositionY = y;
            this.updateScreen();
        }
    }

    protected void actionPerformed(GuiButton button) {
        if (button.id == 0) {
            if (ConfigArmorHud.isVertical == 0) {
                ConfigArmorHud.isVertical = 1;
            } else if (ConfigArmorHud.isVertical == 1) {
                ConfigArmorHud.isVertical = 0;
            }
        }
        if (button.id == 2) {
            ConfigArmorHud.hudScale = Keyboard.isKeyDown((int)42) ? (ConfigArmorHud.hudScale += 1.0) : (ConfigArmorHud.hudScale += 0.1);
        }
        if (button.id == 3) {
            ConfigArmorHud.hudScale = Keyboard.isKeyDown((int)42) ? (ConfigArmorHud.hudScale -= 1.0) : (ConfigArmorHud.hudScale -= 0.1);
        }
        if (button.id == 5) {
            if (ConfigArmorHud.enable == 0) {
                ConfigArmorHud.enable = 1;
            } else if (ConfigArmorHud.enable == 1) {
                ConfigArmorHud.enable = 0;
            }
        }
        if (button.id == 6) {
            if (ConfigArmorHud.showBox == 0) {
                ConfigArmorHud.showBox = 1;
            } else if (ConfigArmorHud.showBox == 1) {
                ConfigArmorHud.showBox = 0;
            }
        }
        if (button.id == 7) {
            ConfigArmorHud.hudPositionX = 0;
            ConfigArmorHud.hudPositionY = 0;
            ConfigArmorHud.hudScale = 1.0;
        }
    }

    public void onGuiClosed() {
        super.onGuiClosed();
        ConfigArmorHud.config.get(ConfigArmorHud.CATEGORY_HUD, "hud position X", 0).set(ConfigArmorHud.hudPositionX);
        ConfigArmorHud.config.get(ConfigArmorHud.CATEGORY_HUD, "hud position Y", 0).set(ConfigArmorHud.hudPositionY);
        ConfigArmorHud.config.get(ConfigArmorHud.CATEGORY_HUD, "hud is vertical", 0).set(ConfigArmorHud.isVertical);
        ConfigArmorHud.config.get(ConfigArmorHud.CATEGORY_HUD, "hud scale", 0).set(ConfigArmorHud.hudScale);
        ConfigArmorHud.config.get(ConfigArmorHud.CATEGORY_HUD, "enable", 0).set(ConfigArmorHud.enable);
        ConfigArmorHud.config.get(ConfigArmorHud.CATEGORY_HUD, "box", 0).set(ConfigArmorHud.enable);
        ConfigArmorHud.config.save();
    }
}

