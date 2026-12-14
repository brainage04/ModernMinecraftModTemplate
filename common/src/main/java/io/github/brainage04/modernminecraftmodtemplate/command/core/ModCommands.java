package io.github.brainage04.modernminecraftmodtemplate.command.core;

import com.mojang.brigadier.CommandDispatcher;
import io.github.brainage04.modernminecraftmodtemplate.command.ExampleCommand;
import io.github.brainage04.modernminecraftmodtemplate.command.ModernMinecraftModTemplateCommand;
import net.minecraft.commands.CommandSourceStack;

public final class ModCommands {
    private ModCommands() {}

    public static void register(final CommandDispatcher<CommandSourceStack> dispatcher) {
        ModernMinecraftModTemplateCommand.initialize(dispatcher);
        ExampleCommand.initialize(dispatcher);
    }
}
