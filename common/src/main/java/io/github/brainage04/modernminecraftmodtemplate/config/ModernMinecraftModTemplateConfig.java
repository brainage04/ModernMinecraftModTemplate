package io.github.brainage04.modernminecraftmodtemplate.config;

import com.google.gson.annotations.SerializedName;

public final class ModernMinecraftModTemplateConfig {
    public static final String EXAMPLE_MESSAGE = "example_message";
    public static final String LOG_CONFIG_ON_STARTUP = "log_config_on_startup";
    public static final String DEFAULT_EXAMPLE_MESSAGE = "This is an example command.";

    @SerializedName(EXAMPLE_MESSAGE)
    private volatile String exampleMessage = DEFAULT_EXAMPLE_MESSAGE;

    @SerializedName(LOG_CONFIG_ON_STARTUP)
    private volatile boolean logConfigOnStartup = true;

    public String exampleMessage() {
        return this.exampleMessage;
    }

    public void setExampleMessage(final String exampleMessage) {
        this.exampleMessage = exampleMessage;
    }

    public boolean logConfigOnStartup() {
        return this.logConfigOnStartup;
    }

    public void setLogConfigOnStartup(final boolean logConfigOnStartup) {
        this.logConfigOnStartup = logConfigOnStartup;
    }
}
