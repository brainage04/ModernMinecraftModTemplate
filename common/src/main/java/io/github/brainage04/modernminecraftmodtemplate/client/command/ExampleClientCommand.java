package io.github.brainage04.modernminecraftmodtemplate.client.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfigManager;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.network.chat.Component;

public class ExampleClientCommand {
    public static final String COMMAND_NAME = "exampleclient";
    public static final String RELOAD = "reload";

    public static int execute() {
        return send(ModernMinecraftModTemplateConfigManager.config().exampleMessage());
    }

    public static int reload() {
        return reload(ExampleClientCommand::send);
    }

    static int reload(final Consumer<String> output) {
        if (!ModernMinecraftModTemplateConfigManager.reload()) {
            output.accept(
                    "Could not reload "
                            + ModernMinecraftModTemplateConfigManager.FILE_NAME
                            + ", the current settings were kept.");
            return 0;
        }
        output.accept("Reloaded " + ModernMinecraftModTemplateConfigManager.FILE_NAME + ".");
        return 1;
    }

    private static int send(final String message) {
        final Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player != null) {
            minecraft.player.sendSystemMessage(Component.literal(message));
        }

        return 1;
    }

    public static <S extends SharedSuggestionProvider> void initialize(
            final CommandDispatcher<S> dispatcher) {
        dispatcher.register(
                LiteralArgumentBuilder.<S>literal(COMMAND_NAME)
                        .executes(context -> execute())
                        .then(
                                LiteralArgumentBuilder.<S>literal(RELOAD)
                                        .executes(context -> reload())));
    }
}
