package io.github.brainage04.modernminecraftmodtemplate;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import net.fabricmc.api.EnvType;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.metadata.ModMetadata;
import org.junit.jupiter.api.Test;

class ModernMinecraftModTemplateMetadataTest {
    @Test
    void fabricLoaderBootsInServerModeForTests() {
        assertEquals(EnvType.SERVER, FabricLoader.getInstance().getEnvironmentType());
    }

    @Test
    void fabricLoaderCanResolveTheTemplateModMetadata() {
        final ModContainer mod =
                FabricLoader.getInstance()
                        .getModContainer(ModernMinecraftModTemplate.MOD_ID)
                        .orElseThrow(
                                () ->
                                        new AssertionError(
                                                "Expected the template mod to be loaded for tests."));
        final ModMetadata metadata = mod.getMetadata();

        assertAll(
                () -> assertEquals(ModernMinecraftModTemplate.MOD_ID, metadata.getId()),
                () -> assertEquals(ModernMinecraftModTemplate.MOD_NAME, metadata.getName()),
                () -> assertTrue(metadata.getLicense().contains("MIT")),
                () -> assertTrue(mod.findPath("fabric.mod.json").isPresent()));
    }
}
