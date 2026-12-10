package io.github.brainage04.modernminecraftmodtemplate.client.platform;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.SharedSuggestionProvider;

public interface IModernMinecraftModTemplateClientPlatform {
    void registerClientCommands(IClientCommandRegistration registration);

    @FunctionalInterface
    interface IClientCommandRegistration {
        <S extends SharedSuggestionProvider> void register(CommandDispatcher<S> dispatcher);
    }
}
