package io.github.brainage04.modernminecraftmodtemplate.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfigManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public class ExampleCommand {
    public static final String COMMAND_NAME = "example";

    public static int execute(final CommandSourceStack source) {
        source.sendSuccess(
                () ->
                        Component.literal(
                                ModernMinecraftModTemplateConfigManager.config().exampleMessage()),
                false);

        return 1;
    }

    public static void initialize(final CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(
                LiteralArgumentBuilder.<CommandSourceStack>literal(COMMAND_NAME)
                        .executes(context -> execute(context.getSource())));
    }
}
