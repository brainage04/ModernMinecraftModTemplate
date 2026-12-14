package io.github.brainage04.modernminecraftmodtemplate.fabric;

import com.mojang.brigadier.CommandDispatcher;
import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import io.github.brainage04.modernminecraftmodtemplate.platform.IModernMinecraftModTemplatePlatform;
import java.nio.file.Path;
import java.util.function.Consumer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.commands.CommandSourceStack;

public final class ModernMinecraftModTemplateFabric
        implements ModInitializer, IModernMinecraftModTemplatePlatform {
    @Override
    public void onInitialize() {
        ModernMinecraftModTemplate.initialize(this);
    }

    @Override
    public String loaderName() {
        return "Fabric";
    }

    @Override
    public Path configDirectory() {
        return FabricLoader.getInstance().getConfigDir();
    }

    @Override
    public void registerCommands(
            final Consumer<CommandDispatcher<CommandSourceStack>> registration) {
        CommandRegistrationCallback.EVENT.register(
                (dispatcher, registryAccess, environment) -> registration.accept(dispatcher));
    }
}
