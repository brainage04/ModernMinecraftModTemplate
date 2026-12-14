package io.github.brainage04.modernminecraftmodtemplate.command;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.github.brainage04.brainagelib.feedback.ModFeedback;
import io.github.brainage04.brainagelib.help.HelpPage;
import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfig;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfigManager;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public final class ModernMinecraftModTemplateCommand {
    public static final String COMMAND_NAME = "modernminecraftmodtemplate";
    private static final String MESSAGE_ARGUMENT = "message";
    private static final ModFeedback FEEDBACK =
            ModFeedback.create(ModernMinecraftModTemplate.MOD_NAME);
    private static final HelpPage HELP =
            HelpPage.create(FEEDBACK, COMMAND_NAME)
                    .heading("Operator commands:")
                    .line("/modernminecraftmodtemplate config [status] – show every setting")
                    .line(
                            "/modernminecraftmodtemplate config <setting> [status] – show one setting")
                    .line(
                            "/modernminecraftmodtemplate config log_config_on_startup"
                                    + " <enable|disable|toggle> – change the setting and save it")
                    .line(
                            "/modernminecraftmodtemplate config example_message set <text> – change the"
                                    + " message and save it")
                    .line(
                            "/modernminecraftmodtemplate config reload – re-read %s",
                            ModernMinecraftModTemplateConfigManager.FILE_NAME);

    private ModernMinecraftModTemplateCommand() {}

    public static void initialize(final CommandDispatcher<CommandSourceStack> dispatcher) {
        HELP.register(dispatcher);

        final LiteralArgumentBuilder<CommandSourceStack> config =
                literal("config")
                        .requires(Commands.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .executes(context -> showAll(context.getSource()))
                        .then(literal("status").executes(context -> showAll(context.getSource())))
                        .then(literal("reload").executes(context -> reload(context.getSource())))
                        .then(
                                literal(ModernMinecraftModTemplateConfig.LOG_CONFIG_ON_STARTUP)
                                        .executes(context -> showLogConfig(context.getSource()))
                                        .then(
                                                literal("status")
                                                        .executes(
                                                                context ->
                                                                        showLogConfig(
                                                                                context
                                                                                        .getSource())))
                                        .then(
                                                literal("enable")
                                                        .executes(
                                                                context ->
                                                                        changeLogConfig(
                                                                                context.getSource(),
                                                                                true)))
                                        .then(
                                                literal("disable")
                                                        .executes(
                                                                context ->
                                                                        changeLogConfig(
                                                                                context.getSource(),
                                                                                false)))
                                        .then(
                                                literal("toggle")
                                                        .executes(
                                                                context ->
                                                                        changeLogConfig(
                                                                                context.getSource(),
                                                                                !ModernMinecraftModTemplateConfigManager
                                                                                        .config()
                                                                                        .logConfigOnStartup()))))
                        .then(
                                literal(ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE)
                                        .executes(context -> showMessage(context.getSource()))
                                        .then(
                                                literal("status")
                                                        .executes(
                                                                context ->
                                                                        showMessage(
                                                                                context
                                                                                        .getSource())))
                                        .then(
                                                literal("set")
                                                        .then(
                                                                argument(
                                                                                MESSAGE_ARGUMENT,
                                                                                StringArgumentType
                                                                                        .greedyString())
                                                                        .executes(
                                                                                context ->
                                                                                        changeMessage(
                                                                                                context
                                                                                                        .getSource(),
                                                                                                StringArgumentType
                                                                                                        .getString(
                                                                                                                context,
                                                                                                                MESSAGE_ARGUMENT))))));
        dispatcher.register(literal(COMMAND_NAME).then(config));
    }

    private static int showAll(final CommandSourceStack source) {
        FEEDBACK.neutral(source, "%s settings:", ModernMinecraftModTemplateConfigManager.FILE_NAME);
        showLogConfig(source);
        return showMessage(source);
    }

    private static int showLogConfig(final CommandSourceStack source) {
        return FEEDBACK.neutral(
                source,
                "%s is %s.",
                ModernMinecraftModTemplateConfig.LOG_CONFIG_ON_STARTUP,
                state(ModernMinecraftModTemplateConfigManager.config().logConfigOnStartup()));
    }

    private static int showMessage(final CommandSourceStack source) {
        return FEEDBACK.neutral(
                source,
                "%s is \"%s\".",
                ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE,
                ModernMinecraftModTemplateConfigManager.config().exampleMessage());
    }

    private static int changeLogConfig(final CommandSourceStack source, final boolean enabled) {
        if (!ModernMinecraftModTemplateConfigManager.setLogConfigOnStartup(enabled)) {
            return FEEDBACK.failure(
                    source,
                    "%s is %s for this session, but %s could not be saved.",
                    ModernMinecraftModTemplateConfig.LOG_CONFIG_ON_STARTUP,
                    state(enabled),
                    ModernMinecraftModTemplateConfigManager.FILE_NAME);
        }
        return FEEDBACK.success(
                source,
                "%s is now %s.",
                true,
                ModernMinecraftModTemplateConfig.LOG_CONFIG_ON_STARTUP,
                state(enabled));
    }

    private static int changeMessage(final CommandSourceStack source, final String message) {
        if (message.isBlank()) {
            return FEEDBACK.failure(
                    source,
                    "%s must not be blank.",
                    ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE);
        }
        if (!ModernMinecraftModTemplateConfigManager.setExampleMessage(message)) {
            return FEEDBACK.failure(
                    source,
                    "%s is changed for this session, but %s could not be saved.",
                    ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE,
                    ModernMinecraftModTemplateConfigManager.FILE_NAME);
        }
        return FEEDBACK.success(
                source,
                "%s is now \"%s\".",
                true,
                ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE,
                message);
    }

    private static int reload(final CommandSourceStack source) {
        if (!ModernMinecraftModTemplateConfigManager.reload()) {
            return FEEDBACK.failure(
                    source,
                    "Could not reload %s, the current settings were kept.",
                    ModernMinecraftModTemplateConfigManager.FILE_NAME);
        }
        FEEDBACK.success(
                source, "Reloaded %s.", false, ModernMinecraftModTemplateConfigManager.FILE_NAME);
        return showAll(source);
    }

    private static String state(final boolean enabled) {
        return enabled ? "enabled" : "disabled";
    }
}
