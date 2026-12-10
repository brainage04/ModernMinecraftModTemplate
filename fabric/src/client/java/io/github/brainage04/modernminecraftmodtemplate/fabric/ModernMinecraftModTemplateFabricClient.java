package io.github.brainage04.modernminecraftmodtemplate.fabric;

import io.github.brainage04.modernminecraftmodtemplate.client.ModernMinecraftModTemplateClient;
import io.github.brainage04.modernminecraftmodtemplate.client.platform.IModernMinecraftModTemplateClientPlatform;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;

public final class ModernMinecraftModTemplateFabricClient
        implements ClientModInitializer, IModernMinecraftModTemplateClientPlatform {
    @Override
    public void onInitializeClient() {
        ModernMinecraftModTemplateClient.initialize(this);
    }

    @Override
    public void registerClientCommands(final IClientCommandRegistration registration) {
        ClientCommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess) -> registration.register(dispatcher));
    }
}
