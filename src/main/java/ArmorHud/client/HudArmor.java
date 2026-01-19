/*
 * Decompiled with CFR 0.152.
 */
package ArmorHud.client;

import ArmorHud.ConfigArmorHud;
import ArmorHud.client.GuiHud;
import ArmorHud.client.KeyBindings;
import ArmorHud.util.GuiUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

public class HudArmor {
    public static final HudArmor instancemain = new HudArmor();
    private static Minecraft mc = Minecraft.getMinecraft();
    public static KeyBindings key;
    public static int LocX;
    public static int LocY;
    public static int isVertical;
    public static int LocOffsetX;
    public static int LocOffsetY;
    public static int hight;
    public static int width;
    public static double scale;
    public static float scaleF;

    @SideOnly(value=Side.CLIENT)
    @SubscribeEvent(priority=EventPriority.LOW)
    public void onRenderExperienceBar(RenderGameOverlayEvent event) {
        if (event.isCancelable() || event.type != RenderGameOverlayEvent.ElementType.ALL) {
            return;
        }
        LocX = ConfigArmorHud.hudPositionX;
        LocY = ConfigArmorHud.hudPositionY;
        isVertical = ConfigArmorHud.isVertical;
        if (isVertical == 0) {
            LocOffsetY = -15;
            LocOffsetX = 0;
            hight = 17;
            width = 62;
        }
        if (isVertical == 1) {
            LocOffsetY = 0;
            LocOffsetX = -15;
            hight = 62;
            width = 17;
        }
        if ((HudArmor.mc.inGameHasFocus || HudArmor.mc.currentScreen == null || HudArmor.mc.currentScreen instanceof GuiChat || HudArmor.mc.currentScreen instanceof GuiHud && !HudArmor.mc.gameSettings.showDebugInfo) && ConfigArmorHud.enable == 0) {
            this.drawBaublesHudIcons(event.resolution);
        }
    }

    public void drawBaublesHudIcons(ScaledResolution res) {
        EntityPlayerSP player = HudArmor.mc.thePlayer;
        for (int i = 0; i < 4; ++i) {
            this.renderItemStack(player.getCurrentArmor(i), LocX + i * LocOffsetX, LocY + i * LocOffsetY);
        }
    }

    public void renderItemStack(ItemStack stack, int x, int y) {
        if (stack != null) {
            GL11.glEnable((int)3042);
            GL11.glPushMatrix();
            GL11.glBlendFunc((int)770, (int)771);
            RenderHelper.enableGUIStandardItemLighting();
            if (HudArmor.mc.currentScreen instanceof GuiHud || ConfigArmorHud.showBox == 1) {
                GuiUtil.drawTooltipBox(LocX + LocOffsetX * 3, LocY + LocOffsetY * 3, hight, width);
            }
            RenderItem itemRenderer = Minecraft.getMinecraft().getRenderItem();
            itemRenderer.renderItemAndEffectIntoGUI(stack, x, y);
            itemRenderer.renderItemOverlayIntoGUI(HudArmor.mc.fontRendererObj, stack, x, y, "");
            if (isVertical == 0) {
                HudArmor.mc.fontRendererObj.drawString("" + (stack.getMaxDamage() - stack.getItemDamage()), x + 20, y + 5, 0);
                HudArmor.mc.fontRendererObj.drawString("/" + stack.getMaxDamage(), x + 40, y + 5, 0);
            }
            GL11.glDisable((int)2896);
            GL11.glPopMatrix();
        }
    }
}

