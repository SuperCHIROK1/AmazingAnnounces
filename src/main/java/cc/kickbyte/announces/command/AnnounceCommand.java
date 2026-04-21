package cc.kickbyte.announces.command;

import cc.kickbyte.announces.AmazingAnnounces;
import cc.kickbyte.announces.config.MainConfig;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class AnnounceCommand implements CommandExecutor {

    private final AmazingAnnounces plugin;

    public AnnounceCommand(AmazingAnnounces plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (!commandSender.hasPermission("aannounces.admin")) {
            commandSender.sendMessage(MainConfig.noPermissionMessage);
            return true;
        }

        plugin.reload();
        commandSender.sendMessage(MainConfig.reloadedMessage);
        return true;
    }

}
