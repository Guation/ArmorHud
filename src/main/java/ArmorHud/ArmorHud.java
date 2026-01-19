/*
 * Decompiled with CFR 0.152.
 */
package ArmorHud;

import ArmorHud.ConfigArmorHud;
import ArmorHud.proxy.CommonProxy;
import java.io.File;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

@Mod(name="ArmorHud", modid="ArmorHud", version="1.0.0", acceptedMinecraftVersions="[1.8.9]")
public class ArmorHud {
    public static ConfigArmorHud config;
    @Mod.Instance(value="ArmorHud")
    public static ArmorHud instance;
    @SidedProxy(clientSide="ArmorHud.proxy.ClientProxy", serverSide="ArmorHud.proxy.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preinit(FMLPreInitializationEvent event) {
        instance = this;
        String path = event.getSuggestedConfigurationFile().getAbsolutePath().replace("ArmorHud", "ArmorHud");
        config = ConfigArmorHud.initialize(new File(path));
        proxy.registerRenders();
        proxy.registerKeybindings();
        ConfigArmorHud.config.load();
    }
}

