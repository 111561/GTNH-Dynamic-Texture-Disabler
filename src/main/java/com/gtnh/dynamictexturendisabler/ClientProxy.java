package com.gtnh.dynamictexturendisabler;

import net.minecraft.client.Minecraft;

import cpw.mods.fml.client.event.ConfigChangedEvent;
import cpw.mods.fml.common.FMLCommonHandler;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;
import cpw.mods.fml.common.eventhandler.SubscribeEvent;

public class ClientProxy extends CommonProxy {

    @Override
    public void preInit(FMLPreInitializationEvent event) {
        super.preInit(event);
        FMLCommonHandler.instance()
            .bus()
            .register(this);
    }

    @SubscribeEvent
    public void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (!MyMod.MODID.equals(event.modID)) {
            return;
        }

        boolean previousValue = Config.animationEnabled;
        Config.synchronizeConfiguration();

        if (previousValue != Config.animationEnabled) {
            Minecraft.getMinecraft()
                .refreshResources();
        }
    }
}
