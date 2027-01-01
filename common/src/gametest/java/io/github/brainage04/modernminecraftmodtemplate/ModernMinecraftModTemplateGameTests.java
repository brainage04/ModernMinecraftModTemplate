package io.github.brainage04.modernminecraftmodtemplate;

import io.github.brainage04.modernminecraftmodtemplate.command.ExampleCommand;
import io.github.brainage04.modernminecraftmodtemplate.gametest.ServerGameTest;
import net.minecraft.commands.ParseContext;
import net.minecraft.gametest.framework.GameTestHelper;

public final class ModernMinecraftModTemplateGameTests {
    private ModernMinecraftModTemplateGameTests() {}

    @ServerGameTest
    public static void exampleCommandIsRegistered(final GameTestHelper context) {
        final var server = context.getLevel().getServer();
        final var parsed =
                server.getCommands()
                        .parseBox()
                        .parse(
                                ExampleCommand.COMMAND_NAME,
                                ParseContext.of(server.createCommandSourceStack()));
        context.assertTrue(
                !parsed.isEmpty(),
                "Expected the example command to be registered on the dedicated server.");

        context.succeed();
    }
}
