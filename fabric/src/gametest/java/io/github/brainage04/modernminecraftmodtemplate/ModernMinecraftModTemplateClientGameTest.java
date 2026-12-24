package io.github.brainage04.modernminecraftmodtemplate;

import io.github.brainage04.minecraftmodconventions.ClientGameTestRecorder;
import io.github.brainage04.minecraftmodconventions.ClientGameTestServers;
import io.github.brainage04.minecraftmodconventions.UiChecks;
import io.github.brainage04.modernminecraftmodtemplate.client.ModernMinecraftModTemplateClient;
import io.github.brainage04.modernminecraftmodtemplate.config.ModConfig;
import java.util.Properties;
import me.shedaniel.autoconfig.AutoConfigClient;
import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;

@SuppressWarnings("UnstableApiUsage")
public class ModernMinecraftModTemplateClientGameTest implements FabricClientGameTest {
    @Override
    public void runTest(final ClientGameTestContext context) {
        final Properties serverProperties = ClientGameTestServers.flatServerProperties();

        ClientGameTestServers.withDedicatedServer(
                context,
                serverProperties,
                "ModernMinecraftModTemplate GameTest",
                server -> {
                    context.computeOnClient(
                            client -> {
                                if (!ModernMinecraftModTemplateClient.isInitialized()) {
                                    throw new AssertionError(
                                            "Expected the client initializer to run before the client GameTest.");
                                }

                                if (client.level == null) {
                                    throw new AssertionError(
                                            "Expected the client to be connected to a world during the client GameTest.");
                                }

                                if (client.player == null) {
                                    throw new AssertionError(
                                            "Expected the client player to be available during the client GameTest.");
                                }

                                return null;
                            });

                    UiChecks.forMod(ModernMinecraftModTemplate.MOD_ID)
                            .screen(
                                    "Settings",
                                    () ->
                                            AutoConfigClient.getConfigScreen(ModConfig.class, null)
                                                    .get())
                            .run(context);

                    ClientGameTestRecorder.startRecording(context);
                    ClientGameTestRecorder.showStep(
                            context,
                            "template.ready",
                            "Template client GameTest",
                            "client initializer and world ready");
                    context.waitTicks(20);
                });
    }
}
