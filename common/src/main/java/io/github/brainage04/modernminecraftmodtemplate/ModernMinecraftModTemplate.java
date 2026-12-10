package io.github.brainage04.modernminecraftmodtemplate;

import io.github.brainage04.modernminecraftmodtemplate.command.core.ModCommands;
import io.github.brainage04.modernminecraftmodtemplate.config.ModConfig;
import io.github.brainage04.modernminecraftmodtemplate.platform.IModernMinecraftModTemplatePlatform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ModernMinecraftModTemplate {
    public static final String MOD_ID = "modernminecraftmodtemplate";
    public static final String MOD_NAME = "ModernMinecraftModTemplate";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    private ModernMinecraftModTemplate() {}

    public static void initialize(final IModernMinecraftModTemplatePlatform platform) {
        LOGGER.info("{} initialising on {}...", MOD_NAME, platform.loaderName());

        ModConfig.init();
        platform.registerCommands(ModCommands::register);

        if (ModConfig.get().logConfigOnStartup) {
            LOGGER.info("Loaded config: exampleMessage='{}'", ModConfig.get().exampleMessage);
        }

        LOGGER.info("{} initialised.", MOD_NAME);
    }
}
