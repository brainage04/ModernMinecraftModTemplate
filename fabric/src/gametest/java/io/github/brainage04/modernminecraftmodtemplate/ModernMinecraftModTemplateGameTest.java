package io.github.brainage04.modernminecraftmodtemplate;

import net.fabricmc.fabric.api.gametest.v1.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;

public class ModernMinecraftModTemplateGameTest {
    @GameTest
    public void exampleCommandIsRegistered(final GameTestHelper context) {
        ModernMinecraftModTemplateGameTests.exampleCommandIsRegistered(context);
    }

    @GameTest
    public void configCommandsChangeSettingsAndReload(final GameTestHelper context) {
        ModernMinecraftModTemplateConfigCommandScenarios.configCommandsChangeSettingsAndReload(
                context);
    }
}
