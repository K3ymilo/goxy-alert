package cc.dreamcode.goxyalert.command;

import cc.dreamcode.command.CommandBase;
import cc.dreamcode.command.annotation.Arg;
import cc.dreamcode.command.annotation.Args;
import cc.dreamcode.command.annotation.Command;
import cc.dreamcode.command.annotation.Executor;
import cc.dreamcode.command.annotation.Permission;
import cc.dreamcode.goxyalert.alert.AlertService;
import cc.dreamcode.goxyalert.config.MessageConfig;
import cc.dreamcode.notice.NoticeType;
import cc.dreamcode.notice.bukkit.BukkitNotice;
import cc.dreamcode.utilities.StringUtil;
import eu.okaeri.injector.annotation.Inject;
import lombok.RequiredArgsConstructor;

@Command(name = "alert")
@RequiredArgsConstructor(onConstructor_ = @Inject)
public class AlertCommand implements CommandBase {

    private final AlertService alertService;
    private final MessageConfig messageConfig;

    // Handles "/alert <type> <message>": joins the trailing words into the alert
    // body and hands it to the service for network-wide delivery.
    @Permission("goxy.alert")
    @Executor(description = "Wysyla alert na cala siec Goxy.")
    BukkitNotice send(@Arg("typ") NoticeType type, @Args(value = "wiadomosc", min = 1) String[] messageArray) {
        final String message = StringUtil.join(messageArray, " ");
        if (message.trim().isEmpty()) {
            return this.messageConfig.alertEmpty;
        }

        this.alertService.send(type, message);

        return this.messageConfig.alertSent
                .with("typ", type.name());
    }
}
