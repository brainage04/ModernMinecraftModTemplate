package io.github.brainage04.modernminecraftmodtemplate.neoforge.client;

import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import io.github.brainage04.modernminecraftmodtemplate.client.ModernMinecraftModTemplateClient;
import io.github.brainage04.modernminecraftmodtemplate.client.platform.IModernMinecraftModTemplateClientPlatform;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterClientCommandsEvent;
import net.neoforged.neoforge.common.NeoForge;

@Mod(value = ModernMinecraftModTemplate.MOD_ID, dist = Dist.CLIENT)
public final class ModernMinecraftModTemplateNeoForgeClient
        implements IModernMinecraftModTemplateClientPlatform {
    public ModernMinecraftModTemplateNeoForgeClient() {
        ModernMinecraftModTemplateClient.initialize(this);
    }

    @Override
    public void registerClientCommands(final IClientCommandRegistration registration) {
        NeoForge.EVENT_BUS.addListener(
                (RegisterClientCommandsEvent event) ->
                        registration.register(event.getDispatcher()));
    }
}
