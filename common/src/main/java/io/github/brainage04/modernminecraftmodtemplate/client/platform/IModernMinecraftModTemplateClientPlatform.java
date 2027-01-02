package io.github.brainage04.modernminecraftmodtemplate.client.platform;

import com.mojang.brigadier.CommandDispatcher;

public interface IModernMinecraftModTemplateClientPlatform {
    void registerClientCommands(IClientCommandRegistration registration);

    @FunctionalInterface
    interface IClientCommandRegistration {
        <S> void register(CommandDispatcher<S> dispatcher);
    }
}
