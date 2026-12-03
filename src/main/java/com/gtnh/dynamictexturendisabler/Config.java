package com.gtnh.dynamictexturendisabler;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public final class Config {

    private static final String ANIMATION_ENABLED = "animationEnabled";
    private static final String ANIMATION_ENABLED_COMMENT = "Enable animated texture updates.";

    private static Configuration configuration;

    public static boolean animationEnabled = true;

    private Config() {}

    public static void synchronizeConfiguration(File configFile) {
        configuration = new Configuration(configFile);
        configuration.load();
        synchronizeConfiguration();
    }

    public static void synchronizeConfiguration() {
        if (configuration == null) {
            return;
        }

        animationEnabled = configuration.getBoolean(
            ANIMATION_ENABLED,
            Configuration.CATEGORY_GENERAL,
            true,
            ANIMATION_ENABLED_COMMENT
        );

        if (configuration.hasChanged()) {
            configuration.save();
        }
    }

    public static Configuration getConfiguration() {
        return configuration;
    }
}
