/*
 * Decompiled with CFR 0.152.
 */
package ArmorHud.proxy;

import ArmorHud.ArmorHud;
import ArmorHud.GuiHandler;
import ArmorHud.client.HudArmor;
import ArmorHud.client.KeyBindings;
import ArmorHud.client.KeyInputEventHandler;
import ArmorHud.proxy.CommonProxy;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;

public class ClientProxy
extends CommonProxy {
    @Override
    public void registerRenders() {
        MinecraftForge.EVENT_BUS.register((Object)HudArmor.instancemain);
    }

    @Override
    public void registerKeybindings() {
        ClientRegistry.registerKeyBinding((KeyBinding)KeyBindings.config);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ArmorHud.instance, (IGuiHandler)new GuiHandler());
        FMLCommonHandler.instance().bus().register((Object)new KeyInputEventHandler());
    }
}

