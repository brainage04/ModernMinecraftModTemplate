package io.github.brainage04.modernminecraftmodtemplate;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestion;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfig;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfigManager;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.permissions.PermissionSet;

public final class ModernMinecraftModTemplateConfigCommandScenarios {
    private static final String CONFIG = "modernminecraftmodtemplate config ";
    private static final String LOG = ModernMinecraftModTemplateConfig.LOG_CONFIG_ON_STARTUP;
    private static final String MESSAGE = ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE;
    private static final int SUCCESS = 1;
    private static final int FAILURE = 0;

    private ModernMinecraftModTemplateConfigCommandScenarios() {}

    public static void configCommandsChangeSettingsAndReload(final GameTestHelper context) {
        final MinecraftServer server = context.getLevel().getServer();
        final CommandDispatcher<CommandSourceStack> dispatcher =
                server.getCommands().getDispatcher();
        final CommandSourceStack operator =
                server.createCommandSourceStack()
                        .withPermission(PermissionSet.ALL_PERMISSIONS)
                        .withSuppressedOutput();
        final CommandSourceStack player =
                server.createCommandSourceStack()
                        .withPermission(PermissionSet.NO_PERMISSIONS)
                        .withSuppressedOutput();
        final Path directory = createTempDirectory();
        final Path file = directory.resolve(ModernMinecraftModTemplateConfigManager.FILE_NAME);
        try {
            ModernMinecraftModTemplateConfigManager.initialize(directory);
            context.assertTrue(
                    run(dispatcher, operator, CONFIG.trim()) == SUCCESS
                            && run(dispatcher, operator, CONFIG + "status") == SUCCESS
                            && run(dispatcher, operator, CONFIG + LOG) == SUCCESS
                            && run(dispatcher, operator, CONFIG + LOG + " status") == SUCCESS
                            && run(dispatcher, operator, CONFIG + MESSAGE) == SUCCESS
                            && run(dispatcher, operator, CONFIG + MESSAGE + " status") == SUCCESS,
                    "every status form must report");

            context.assertTrue(
                    run(dispatcher, operator, CONFIG + LOG + " disable") == SUCCESS
                            && !ModernMinecraftModTemplateConfigManager.config()
                                    .logConfigOnStartup()
                            && read(file).contains("\"" + LOG + "\": false"),
                    "disable must apply at once and be saved");
            context.assertTrue(
                    run(dispatcher, operator, CONFIG + LOG + " toggle") == SUCCESS
                            && ModernMinecraftModTemplateConfigManager.config().logConfigOnStartup()
                            && read(file).contains("\"" + LOG + "\": true"),
                    "toggle must flip the setting and save it");
            context.assertTrue(
                    run(dispatcher, operator, CONFIG + LOG + " disable") == SUCCESS
                            && run(dispatcher, operator, CONFIG + LOG + " enable") == SUCCESS
                            && ModernMinecraftModTemplateConfigManager.config()
                                    .logConfigOnStartup(),
                    "enable must set the setting");

            context.assertTrue(
                    run(dispatcher, operator, CONFIG + MESSAGE + " Hello there, world") == SUCCESS
                            && "Hello there, world"
                                    .equals(
                                            ModernMinecraftModTemplateConfigManager.config()
                                                    .exampleMessage())
                            && read(file).contains("\"" + MESSAGE + "\": \"Hello there, world\""),
                    "a multi-word message must apply at once and be saved");
            context.assertTrue(
                    run(dispatcher, operator, "example") == SUCCESS,
                    "/example must send the live message");

            write(file, "{\"" + LOG + "\": false}");
            context.assertTrue(
                    run(dispatcher, operator, CONFIG + "reload") == SUCCESS
                            && !ModernMinecraftModTemplateConfigManager.config()
                                    .logConfigOnStartup()
                            && ModernMinecraftModTemplateConfig.DEFAULT_EXAMPLE_MESSAGE.equals(
                                    ModernMinecraftModTemplateConfigManager.config()
                                            .exampleMessage()),
                    "reload must apply a hand-edited file");

            write(file, "{broken");
            context.assertTrue(
                    run(dispatcher, operator, CONFIG + "reload") == FAILURE
                            && !ModernMinecraftModTemplateConfigManager.config()
                                    .logConfigOnStartup(),
                    "a failed reload must keep the settings in effect");
            context.assertTrue(
                    run(dispatcher, operator, CONFIG + LOG + " enable") == FAILURE
                            && ModernMinecraftModTemplateConfigManager.config().logConfigOnStartup()
                            && "{broken".equals(read(file)),
                    "a failed save must keep the change for the session and the file untouched");

            context.assertTrue(
                    suggestions(dispatcher, operator, CONFIG)
                            .containsAll(List.of("status", "reload", LOG, MESSAGE)),
                    "config must suggest every setting, status and reload");
            context.assertTrue(
                    suggestions(dispatcher, operator, CONFIG + LOG + " ")
                            .containsAll(List.of("status", "enable", "disable", "toggle")),
                    LOG + " must suggest status, enable, disable and toggle");
            context.assertTrue(
                    suggestions(dispatcher, player, CONFIG).isEmpty(),
                    "a player without permission must get no config suggestions");
            boolean refused = false;
            try {
                dispatcher.execute(CONFIG + LOG + " enable", player);
            } catch (CommandSyntaxException expectedRefusal) {
                refused = true;
            }
            context.assertTrue(refused, "config must require operator permission");
        } finally {
            deleteRecursively(directory);
            restoreManager();
        }
        context.succeed();
    }

    private static void restoreManager() {
        final Path directory = createTempDirectory();
        directory.toFile().deleteOnExit();
        ModernMinecraftModTemplateConfigManager.initialize(directory);
        directory
                .resolve(ModernMinecraftModTemplateConfigManager.FILE_NAME)
                .toFile()
                .deleteOnExit();
    }

    private static int run(
            final CommandDispatcher<CommandSourceStack> dispatcher,
            final CommandSourceStack source,
            final String command) {
        try {
            return dispatcher.execute(command, source);
        } catch (CommandSyntaxException exception) {
            throw new IllegalStateException("Command failed to parse: " + command, exception);
        }
    }

    private static Path createTempDirectory() {
        try {
            return Files.createTempDirectory("modernminecraftmodtemplate-config-test");
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    private static String read(final Path file) {
        try {
            return Files.readString(file);
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    private static void write(final Path file, final String content) {
        try {
            Files.writeString(file, content);
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }

    private static List<String> suggestions(
            final CommandDispatcher<CommandSourceStack> dispatcher,
            final CommandSourceStack source,
            final String input) {
        return dispatcher
                .getCompletionSuggestions(dispatcher.parse(input, source))
                .join()
                .getList()
                .stream()
                .map(Suggestion::getText)
                .toList();
    }

    private static void deleteRecursively(final Path directory) {
        try (Stream<Path> paths = Files.walk(directory)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) {
                Files.delete(path);
            }
        } catch (IOException exception) {
            throw new UncheckedIOException(exception);
        }
    }
}
