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
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.enchantment.EnchantmentData;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.EnumChatFormatting;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

import java.util.HashMap;
import java.util.Map;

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
    private final static Map<Integer, EnchantmentData> enchantmentMap = new EnchantmentMap();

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
            NBTTagList nBTTagList = stack.getItem() == Items.enchanted_book ? Items.enchanted_book.getEnchantments(stack) : stack.getEnchantmentTagList();
            if (nBTTagList != null) {
                GlStateManager.disableDepth();
                GlStateManager.scale(0.5f, 0.5f, 0.5f);
                for (int i = 0; i < nBTTagList.tagCount(); ++i) {
                    EnchantmentData enchantmentData = enchantmentMap.get(nBTTagList.getCompoundTagAt(i).getInteger("id"));
                    if (enchantmentData == null) {
                        continue;
                    }
                    short s = nBTTagList.getCompoundTagAt(i).getShort("lvl");
                    EnumChatFormatting chatColors = getColorForLevel(s, enchantmentData.maxLevel);
                    drawOutlinedString(String.format("%s%s%d", enchantmentData.shortName, chatColors, (int) s), x * 2.0f, (y + i * 4.0f) * 2.0f);
                }
                GlStateManager.scale(2.0f, 2.0f, 2.0f);
                GlStateManager.enableDepth();
            }
            GL11.glDisable((int)2896);
            GL11.glPopMatrix();
        }
    }

    public static void drawOutlinedString(String text, float x, float y) {
        String string2 = text.replaceAll("(?i)§[\\da-f]", "");
        HudArmor.mc.fontRendererObj.drawString(string2, x + 1.0f, y, 0, false);
        HudArmor.mc.fontRendererObj.drawString(string2, x - 1.0f, y, 0, false);
        HudArmor.mc.fontRendererObj.drawString(string2, x, y + 1.0f, 0, false);
        HudArmor.mc.fontRendererObj.drawString(string2, x, y - 1.0f, 0, false);
        HudArmor.mc.fontRendererObj.drawString(text, x, y, -1, false);
    }

    private static EnumChatFormatting getColorForLevel(int currentLevel, int maxLevel) {
        if (currentLevel > maxLevel) {
            return EnumChatFormatting.LIGHT_PURPLE;
        }
        if (currentLevel == maxLevel) {
            return EnumChatFormatting.RED;
        }
        switch (currentLevel) {
            case 1: {
                return EnumChatFormatting.AQUA;
            }
            case 2: {
                return EnumChatFormatting.GREEN;
            }
            case 3: {
                return EnumChatFormatting.YELLOW;
            }
            case 4: {
                return EnumChatFormatting.GOLD;
            }
        }
        return EnumChatFormatting.GRAY;
    }

    public static final class EnchantmentData {
        public final String shortName;
        public final int maxLevel;

        public EnchantmentData(String shortName, int maxLevel) {
            this.shortName = shortName;
            this.maxLevel = maxLevel;
        }
    }

    static final class EnchantmentMap extends HashMap<Integer, EnchantmentData> {
        EnchantmentMap() {
            this.put(0, new EnchantmentData("Pr", 4));
            this.put(1, new EnchantmentData("Fp", 4));
            this.put(2, new EnchantmentData("Ff", 4));
            this.put(3, new EnchantmentData("Bp", 4));
            this.put(4, new EnchantmentData("Pp", 4));
            this.put(5, new EnchantmentData("Re", 3));
            this.put(6, new EnchantmentData("Aq", 1));
            this.put(7, new EnchantmentData("Th", 3));
            this.put(8, new EnchantmentData("Ds", 3));
            this.put(16, new EnchantmentData("Sh", 5));
            this.put(17, new EnchantmentData("Sm", 5));
            this.put(18, new EnchantmentData("BoA", 5));
            this.put(19, new EnchantmentData("Kb", 2));
            this.put(20, new EnchantmentData("Fa", 2));
            this.put(21, new EnchantmentData("Lo", 3));
            this.put(32, new EnchantmentData("Ef", 5));
            this.put(33, new EnchantmentData("St", 1));
            this.put(34, new EnchantmentData("Ub", 3));
            this.put(35, new EnchantmentData("Fo", 3));
            this.put(48, new EnchantmentData("Po", 5));
            this.put(49, new EnchantmentData("Pu", 2));
            this.put(50, new EnchantmentData("Fl", 1));
            this.put(51, new EnchantmentData("Inf", 1));
            this.put(61, new EnchantmentData("LoS", 3));
            this.put(62, new EnchantmentData("Lu", 3));
        }
    }
}

