package io.github.brainage04.modernminecraftmodtemplate.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import io.github.brainage04.brainagelib.storage.ConfigFile;
import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import java.nio.file.Path;
import java.util.Map;

/**
 * The global {@code modernminecraftmodtemplate.json}. A file that fails to load keeps the settings
 * in effect and is not overwritten until a later reload succeeds, so changes made meanwhile apply
 * for the session only.
 */
public final class ModernMinecraftModTemplateConfigManager {
    public static final String FILE_NAME = "modernminecraftmodtemplate.json";

    private static final Gson GSON =
            new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static ConfigFile<ModernMinecraftModTemplateConfig> file;
    private static Path directory;
    private static volatile ModernMinecraftModTemplateConfig current =
            new ModernMinecraftModTemplateConfig();

    private ModernMinecraftModTemplateConfigManager() {}

    public static synchronized void initialize(final Path configDirectory) {
        directory = configDirectory;
        file =
                ConfigFile.builder(
                                configDirectory.resolve(FILE_NAME),
                                GSON,
                                ModernMinecraftModTemplateConfig.class,
                                new ModernMinecraftModTemplateConfig())
                        .decoder(ModernMinecraftModTemplateConfigManager::decode)
                        .description("ModernMinecraftModTemplate configuration")
                        .logger(ModernMinecraftModTemplate.LOGGER)
                        .build();
        file.loadOrCreate();
        current = file.value();
    }

    /** The directory holding the file, as given to {@link #initialize(Path)}. */
    public static synchronized Path directory() {
        return directory;
    }

    /** The settings in effect. Read it on every use: a reload replaces the instance. */
    public static ModernMinecraftModTemplateConfig config() {
        return current;
    }

    /** Changes the example message and saves it. Returns false when the save failed. */
    public static synchronized boolean setExampleMessage(final String message) {
        current.setExampleMessage(message);
        return file.save();
    }

    /** Changes the startup logging switch and saves it. Returns false when the save failed. */
    public static synchronized boolean setLogConfigOnStartup(final boolean enabled) {
        current.setLogConfigOnStartup(enabled);
        return file.save();
    }

    /** Re-reads the file. Returns false, keeping the settings in effect, when it fails to load. */
    public static synchronized boolean reload() {
        final boolean loaded = file.reload();
        current = file.value();
        return loaded;
    }

    static ModernMinecraftModTemplateConfig decode(final JsonElement document) {
        if (!document.isJsonObject()) {
            throw new JsonParseException("The document must be a JSON object");
        }
        final JsonObject object = document.getAsJsonObject();
        final ModernMinecraftModTemplateConfig config = new ModernMinecraftModTemplateConfig();
        for (Map.Entry<String, JsonElement> entry : object.entrySet()) {
            final JsonElement value = entry.getValue();
            switch (entry.getKey()) {
                case ModernMinecraftModTemplateConfig.EXAMPLE_MESSAGE -> {
                    if (!value.isJsonPrimitive()
                            || !value.getAsJsonPrimitive().isString()
                            || value.getAsString().isBlank()) {
                        throw new JsonParseException(
                                "Setting \"" + entry.getKey() + "\" must be a non-blank string");
                    }
                    config.setExampleMessage(value.getAsString());
                }
                case ModernMinecraftModTemplateConfig.LOG_CONFIG_ON_STARTUP -> {
                    if (!value.isJsonPrimitive() || !value.getAsJsonPrimitive().isBoolean()) {
                        throw new JsonParseException(
                                "Setting \"" + entry.getKey() + "\" must be true or false");
                    }
                    config.setLogConfigOnStartup(value.getAsBoolean());
                }
                default ->
                        throw new JsonParseException("Unknown setting \"" + entry.getKey() + "\"");
            }
        }
        return config;
    }
}
