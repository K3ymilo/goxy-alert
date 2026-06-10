package cc.dreamcode.goxyalert.command.result;

import cc.dreamcode.command.DreamSender;
import cc.dreamcode.command.bukkit.BukkitSender;
import cc.dreamcode.command.result.ResultResolver;
import cc.dreamcode.notice.bukkit.BukkitNotice;
import lombok.NonNull;

public class BukkitNoticeResolver implements ResultResolver {
    // Matches command methods that return a BukkitNotice.
    @Override
    public boolean isAssignableFrom(@NonNull Class<?> type) {
        return BukkitNotice.class.isAssignableFrom(type);
    }

    // Sends the returned notice back to the command sender.
    @Override
    public void resolveResult(@NonNull DreamSender<?> sender, @NonNull Class<?> type, @NonNull Object object) {
        final BukkitSender bukkitSender = (BukkitSender) sender;
        final BukkitNotice bukkitNotice = (BukkitNotice) object;

        bukkitNotice.send(bukkitSender.getHandler());
    }
}
