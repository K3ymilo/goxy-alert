package cc.dreamcode.goxyalert.alert;

import cc.dreamcode.goxyalert.GoxyAlertPlugin;
import cc.dreamcode.notice.NoticeType;
import cc.dreamcode.notice.bukkit.BukkitNotice;
import eu.okaeri.injector.annotation.Inject;
import eu.okaeri.injector.annotation.PostConstruct;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.bukkit.plugin.PluginManager;
import pl.goxy.minecraft.pubsub.PubSub;
import pl.goxy.minecraft.pubsub.PubSubService;

@RequiredArgsConstructor(onConstructor_ = @Inject)
public class AlertService {

    public static final String CHANNEL = "goxy-alert";

    private final GoxyAlertPlugin plugin;

    private PubSub pubSub;

    // Hooks into the goxy-pubsub plugin (if present) and registers the network
    // handler that renders incoming alerts on this server. Runs once on enable.
    @PostConstruct
    public void initialize() {
        final PluginManager pluginManager = this.plugin.getServer().getPluginManager();

        if (!pluginManager.isPluginEnabled("goxy-pubsub")) {
            this.plugin.getLogger().warning("goxy-pubsub nie jest wlaczony - alerty beda dzialac tylko lokalnie.");
            return;
        }

        final PubSubService pubSubService = (PubSubService) pluginManager.getPlugin("goxy-pubsub");
        this.pubSub = pubSubService.getPubSub(this.plugin);
        this.pubSub.registerHandler(CHANNEL, AlertMessage.class, (context, data) -> display(data)).async(true);
    }

    // Broadcasts an alert to the whole Goxy network. Falls back to a local-only
    // broadcast when goxy-pubsub is unavailable (single-server mode).
    public void send(@NonNull NoticeType type, @NonNull String message) {
        final AlertMessage alert = new AlertMessage(type.name(), message);

        if (this.pubSub != null) {
            this.pubSub.sendPluginNetwork(CHANNEL, alert);
            return;
        }

        display(alert);
    }

    // Renders a received alert to every online player on this server. For
    // TITLE_SUBTITLE the message is split on '|' into title and subtitle.
    // Always dispatched on the main thread since it may run from an async handler.
    private void display(@NonNull AlertMessage data) {
        final NoticeType type;
        try {
            type = NoticeType.valueOf(data.getType());
        }
        catch (IllegalArgumentException exception) {
            return;
        }

        final BukkitNotice notice;
        if (type == NoticeType.TITLE_SUBTITLE) {
            final String[] parts = data.getMessage().split("\\|", 2);
            final String title = parts[0].trim();
            final String subtitle = parts.length > 1 && !parts[1].trim().isEmpty() ? parts[1].trim() : " ";
            notice = BukkitNotice.of(NoticeType.TITLE_SUBTITLE, title, subtitle);
        }
        else {
            notice = BukkitNotice.of(type, data.getMessage());
        }

        this.plugin.getServer().getScheduler().runTask(this.plugin, notice::sendAll);
    }
}
