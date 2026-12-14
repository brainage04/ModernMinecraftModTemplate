package io.github.brainage04.modernminecraftmodtemplate;

import io.github.brainage04.brainagelib.help.ServerModHelpEntry;
import io.github.brainage04.brainagelib.help.ServerModHelpRegistry;
import io.github.brainage04.modernminecraftmodtemplate.command.core.ModCommands;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfigManager;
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

        ModernMinecraftModTemplateConfigManager.initialize(platform.configDirectory());
        platform.registerCommands(ModCommands::register);

        ServerModHelpRegistry.register(
                new ServerModHelpEntry(
                        MOD_ID,
                        MOD_NAME,
                        "Example mod that new mods are generated from.",
                        "/modernminecraftmodtemplate help",
                        "/modernminecraftmodtemplate config"));

        if (ModernMinecraftModTemplateConfigManager.config().logConfigOnStartup()) {
            LOGGER.info(
                    "Loaded config: example_message='{}'",
                    ModernMinecraftModTemplateConfigManager.config().exampleMessage());
        }

        LOGGER.info("{} initialised.", MOD_NAME);
    }
}
