package io.github.brainage04.modernminecraftmodtemplate;

import io.github.brainage04.modernminecraftmodtemplate.command.ExampleCommand;
import io.github.brainage04.modernminecraftmodtemplate.gametest.ServerGameTest;
import net.minecraft.gametest.framework.GameTestHelper;

public final class ModernMinecraftModTemplateGameTests {
    private ModernMinecraftModTemplateGameTests() {}

    @ServerGameTest
    public static void exampleCommandIsRegistered(final GameTestHelper context) {
        context.assertTrue(
                context.getLevel()
                                .getServer()
                                .getCommands()
                                .getDispatcher()
                                .getRoot()
                                .getChild(ExampleCommand.COMMAND_NAME)
                        != null,
                "Expected the example command to be registered on the dedicated server.");

        context.succeed();
    }
}
