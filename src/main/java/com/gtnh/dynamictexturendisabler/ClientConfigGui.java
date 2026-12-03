package com.gtnh.dynamictexturendisabler;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.common.config.ConfigElement;
import net.minecraftforge.common.config.Configuration;

import cpw.mods.fml.client.config.GuiConfig;

public class ClientConfigGui extends GuiConfig {

    public ClientConfigGui(GuiScreen parentScreen) {
        super(
            parentScreen,
            new ConfigElement(
                Config.getConfiguration()
                    .getCategory(Configuration.CATEGORY_GENERAL)).getChildElements(),
            MyMod.MODID,
            false,
            false,
            "GTNH Dynamic Texture Disabler");
    }
}
