package io.github.brainage04.modernminecraftmodtemplate.client.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.brainage04.modernminecraftmodtemplate.config.ModernMinecraftModTemplateConfigManager;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ExampleClientCommandTest {
    @TempDir Path directory;

    @Test
    void reloadReturnsZeroWhenTheFileCannotBeLoadedAndOneWhenItCan() throws IOException {
        ModernMinecraftModTemplateConfigManager.initialize(this.directory);
        final Path file = this.directory.resolve(ModernMinecraftModTemplateConfigManager.FILE_NAME);
        final List<String> output = new ArrayList<>();

        Files.writeString(file, "{broken");
        assertEquals(0, ExampleClientCommand.reload(output::add));
        assertTrue(output.getLast().startsWith("Could not reload"), output.toString());

        Files.writeString(file, "{\"example_message\": \"Fixed\"}");
        assertEquals(1, ExampleClientCommand.reload(output::add));
        assertTrue(output.getLast().startsWith("Reloaded"), output.toString());
        assertEquals("Fixed", ModernMinecraftModTemplateConfigManager.config().exampleMessage());
    }
}
