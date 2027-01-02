package io.github.brainage04.modernminecraftmodtemplate.forge.client;

import io.github.brainage04.modernminecraftmodtemplate.ModernMinecraftModTemplate;
import io.github.brainage04.modernminecraftmodtemplate.client.ModernMinecraftModTemplateClient;
import io.github.brainage04.modernminecraftmodtemplate.client.platform.IModernMinecraftModTemplateClientPlatform;
import io.github.brainage04.modernminecraftmodtemplate.config.ModConfig;
import me.shedaniel.autoconfig.AutoConfigClient;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(
        modid = ModernMinecraftModTemplate.MOD_ID,
        bus = Mod.EventBusSubscriber.Bus.MOD,
        value = Dist.CLIENT)
public final class ModernMinecraftModTemplateForgeClient
        implements IModernMinecraftModTemplateClientPlatform {
    private ModernMinecraftModTemplateForgeClient() {}

    @SubscribeEvent
    public static void onClientSetup(final FMLClientSetupEvent event) {
        final ModernMinecraftModTemplateForgeClient platform =
                new ModernMinecraftModTemplateForgeClient();
        ModernMinecraftModTemplateClient.initialize(platform);
        ModList.getModContainerById(ModernMinecraftModTemplate.MOD_ID)
                .ifPresent(
                        container ->
                                container.registerExtensionPoint(
                                        ConfigScreenHandler.ConfigScreenFactory.class,
                                        () ->
                                                new ConfigScreenHandler.ConfigScreenFactory(
                                                        (minecraft, parent) ->
                                                                AutoConfigClient.getConfigScreen(
                                                                                ModConfig.class,
                                                                                parent)
                                                                        .get())));
    }

    @Override
    public void registerClientCommands(final IClientCommandRegistration registration) {
        RegisterClientCommandsEvent.BUS.addListener(
                event -> registration.register(event.getDispatcher()));
    }
}
