/*
 * Decompiled with CFR 0.152.
 */
package ArmorHud.client;

import ArmorHud.ArmorHud;
import ArmorHud.client.KeyBindings;
import ArmorHud.lib.Key;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;

public class KeyInputEventHandler {
    private static Key getPressedKeybinding() {
        if (KeyBindings.config.isPressed()) {
            return Key.CONFIG;
        }
        return Key.UNKNOWN;
    }

    @SubscribeEvent
    public void handleKeyInputEvent(InputEvent.KeyInputEvent event) {
        if (KeyBindings.config.isPressed()) {
            this.onKeyPressed();
        }
    }

    private void onKeyPressed() {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.currentScreen != null) {
            return;
        }
        System.out.println("HELLP");
        mc.thePlayer.openGui((Object)ArmorHud.instance, 0, (World)mc.theWorld, 0, 0, 0);
    }
}

