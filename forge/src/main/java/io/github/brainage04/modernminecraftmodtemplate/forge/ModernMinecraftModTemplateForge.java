package io.github.brainage04.modernminecraftmodtemplate.forge;

import com.mojang.brigadier.CommandDispatcher;
import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import io.github.brainage04.modernminecraftmodtemplate.platform.IModernMinecraftModTemplatePlatform;
import java.util.function.Consumer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(ModernMinecraftModTemplate.MOD_ID)
public final class ModernMinecraftModTemplateForge implements IModernMinecraftModTemplatePlatform {
    public ModernMinecraftModTemplateForge() {
        ModernMinecraftModTemplate.initialize(this);
    }

    @Override
    public String loaderName() {
        return "Forge";
    }

    @Override
    public void registerCommands(
            final Consumer<CommandDispatcher<CommandSourceStack>> registration) {
        RegisterCommandsEvent.BUS.addListener(event -> registration.accept(event.getDispatcher()));
    }
}
