package io.github.brainage04.modernminecraftmodtemplate.config;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ModernMinecraftModTemplateConfigManagerTest {
    @TempDir Path directory;

    private Path file() {
        return this.directory.resolve(ModernMinecraftModTemplateConfigManager.FILE_NAME);
    }

    @Test
    void missingFileIsCreatedWithTheDefaults() throws IOException {
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        final ModernMinecraftModTemplateConfig config =
                ModernMinecraftModTemplateConfigManager.config();
        assertEquals("This is an example command.", config.exampleMessage());
        assertTrue(config.logConfigOnStartup());
        final String written = Files.readString(this.file());
        assertTrue(
                written.contains("\"example_message\": \"This is an example command.\""), written);
        assertTrue(written.contains("\"log_config_on_startup\": true"), written);
    }

    @Test
    void changesAreSavedAndReadBackUnderTheirOwnKeys() {
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        assertTrue(ModernMinecraftModTemplateConfigManager.setExampleMessage("Hello \"world\""));
        assertTrue(ModernMinecraftModTemplateConfigManager.setLogConfigOnStartup(false));
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        assertEquals(
                "Hello \"world\"",
                ModernMinecraftModTemplateConfigManager.config().exampleMessage());
        assertFalse(ModernMinecraftModTemplateConfigManager.config().logConfigOnStartup());
    }

    @Test
    void reloadAppliesAHandEditedFileAndDefaultsMissingKeys() throws IOException {
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        ModernMinecraftModTemplateConfigManager.config().setExampleMessage("Changed");
        Files.writeString(this.file(), "{\"log_config_on_startup\": false}");
        assertTrue(ModernMinecraftModTemplateConfigManager.reload());
        assertFalse(ModernMinecraftModTemplateConfigManager.config().logConfigOnStartup());
        assertEquals(
                ModernMinecraftModTemplateConfig.DEFAULT_EXAMPLE_MESSAGE,
                ModernMinecraftModTemplateConfigManager.config().exampleMessage());
    }

    @Test
    void invalidDocumentsAreRejectedAndKeepTheSettingsInEffect() throws IOException {
        for (String invalid :
                new String[] {
                    "{broken",
                    "",
                    "null",
                    "[]",
                    "{\"log_config_on_startup\": \"yes\"}",
                    "{\"log_config_on_startup\": 1}",
                    "{\"log_config_on_startup\": null}",
                    "{\"example_message\": true}",
                    "{\"example_message\": 5}",
                    "{\"example_message\": null}",
                    "{\"example_message\": \"   \"}",
                    "{\"example_mesage\": \"typo\"}"
                }) {
            ModernMinecraftModTemplateConfigManager.initialize(this.directory);
            assertTrue(ModernMinecraftModTemplateConfigManager.setExampleMessage("Kept"));
            Files.writeString(this.file(), invalid);
            assertFalse(ModernMinecraftModTemplateConfigManager.reload(), invalid);
            assertEquals(
                    "Kept",
                    ModernMinecraftModTemplateConfigManager.config().exampleMessage(),
                    invalid);
            Files.delete(this.file());
        }
    }

    @Test
    void unreadableFileIsNotOverwrittenUntilAReloadSucceeds() throws IOException {
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        Files.writeString(this.file(), "{broken");
        assertFalse(ModernMinecraftModTemplateConfigManager.reload());
        assertFalse(ModernMinecraftModTemplateConfigManager.setExampleMessage("Session only"));
        assertEquals(
                "Session only", ModernMinecraftModTemplateConfigManager.config().exampleMessage());
        assertEquals("{broken", Files.readString(this.file()));

        Files.writeString(this.file(), "{}");
        assertTrue(ModernMinecraftModTemplateConfigManager.reload());
        assertTrue(ModernMinecraftModTemplateConfigManager.setExampleMessage("Saved"));
        assertTrue(Files.readString(this.file()).contains("\"example_message\": \"Saved\""));
    }

    @Test
    void reloadReplacesTheInstanceReadersFetchFromTheManager() throws IOException {
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        final ModernMinecraftModTemplateConfig before =
                ModernMinecraftModTemplateConfigManager.config();
        Files.writeString(this.file(), "{\"example_message\": \"Reloaded\"}");
        assertTrue(ModernMinecraftModTemplateConfigManager.reload());
        assertEquals("Reloaded", ModernMinecraftModTemplateConfigManager.config().exampleMessage());
        assertEquals(
                ModernMinecraftModTemplateConfig.DEFAULT_EXAMPLE_MESSAGE, before.exampleMessage());
    }
}
