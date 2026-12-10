package io.github.brainage04.modernminecraftmodtemplate.client;

import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import io.github.brainage04.modernminecraftmodtemplate.client.command.core.ClientModCommands;
import io.github.brainage04.modernminecraftmodtemplate.client.platform.IModernMinecraftModTemplateClientPlatform;

public final class ModernMinecraftModTemplateClient {
    private static volatile boolean initialized;

    private ModernMinecraftModTemplateClient() {}

    public static void initialize(final IModernMinecraftModTemplateClientPlatform platform) {
        platform.registerClientCommands(ClientModCommands::register);
        initialized = true;

        ModernMinecraftModTemplate.LOGGER.info(
                "{} client initialised.", ModernMinecraftModTemplate.MOD_NAME);
    }

    public static boolean isInitialized() {
        return initialized;
    }
}
