package cc.dreamcode.goxyalert;

import cc.dreamcode.command.bukkit.BukkitCommandProvider;
import cc.dreamcode.goxyalert.alert.AlertService;
import cc.dreamcode.goxyalert.command.AlertCommand;
import cc.dreamcode.goxyalert.command.handler.InvalidInputHandlerImpl;
import cc.dreamcode.goxyalert.command.handler.InvalidPermissionHandlerImpl;
import cc.dreamcode.goxyalert.command.handler.InvalidSenderHandlerImpl;
import cc.dreamcode.goxyalert.command.handler.InvalidUsageHandlerImpl;
import cc.dreamcode.goxyalert.command.result.BukkitNoticeResolver;
import cc.dreamcode.goxyalert.config.MessageConfig;
import cc.dreamcode.goxyalert.config.PluginConfig;
import cc.dreamcode.notice.serializer.BukkitNoticeSerializer;
import cc.dreamcode.platform.DreamVersion;
import cc.dreamcode.platform.bukkit.DreamBukkitConfig;
import cc.dreamcode.platform.bukkit.DreamBukkitPlatform;
import cc.dreamcode.platform.bukkit.component.ConfigurationResolver;
import cc.dreamcode.platform.component.ComponentService;
import cc.dreamcode.platform.other.component.DreamCommandExtension;
import cc.dreamcode.utilities.adventure.AdventureProcessor;
import cc.dreamcode.utilities.adventure.AdventureUtil;
import cc.dreamcode.utilities.bukkit.StringColorUtil;
import eu.okaeri.configs.serdes.OkaeriSerdes;
import lombok.Getter;
import lombok.NonNull;

public final class GoxyAlertPlugin extends DreamBukkitPlatform implements DreamBukkitConfig {

    @Getter private static GoxyAlertPlugin instance;

    // Runs before enable: stores the singleton and enables RGB/hex color support.
    @Override
    public void load(@NonNull ComponentService componentService) {
        instance = this;

        AdventureUtil.setRgbSupport(true);
        StringColorUtil.setColorProcessor(new AdventureProcessor());
    }

    // Wires up the command framework, configs and the alert service on startup.
    @Override
    public void enable(@NonNull ComponentService componentService) {
        componentService.setDebug(false);

        this.registerInjectable(BukkitCommandProvider.create(this));
        componentService.registerExtension(DreamCommandExtension.class);

        componentService.registerResolver(ConfigurationResolver.class);
        componentService.registerComponent(MessageConfig.class);

        componentService.registerComponent(BukkitNoticeResolver.class);
        componentService.registerComponent(InvalidInputHandlerImpl.class);
        componentService.registerComponent(InvalidPermissionHandlerImpl.class);
        componentService.registerComponent(InvalidSenderHandlerImpl.class);
        componentService.registerComponent(InvalidUsageHandlerImpl.class);

        componentService.registerComponent(PluginConfig.class, pluginConfig ->
                componentService.setDebug(pluginConfig.debug));

        componentService.registerComponent(AlertService.class);
        componentService.registerComponent(AlertCommand.class);
    }

    @Override
    public void disable() {
        // features need to be call when server is stopping
    }

    @Override
    public @NonNull DreamVersion getDreamVersion() {
        return DreamVersion.create("Goxy-Alert", "1.0-InDEV", "K3ymilo");
    }

    // Serializers used when (de)serializing the okaeri YAML configs.
    @Override
    public @NonNull OkaeriSerdes getConfigSerdesPack() {
        return registry -> registry.register(new BukkitNoticeSerializer());
    }

}
