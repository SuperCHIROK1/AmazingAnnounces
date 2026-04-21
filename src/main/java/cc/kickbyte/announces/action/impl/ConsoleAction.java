package cc.kickbyte.announces.action.impl;

import cc.kickbyte.announces.AmazingAnnounces;
import cc.kickbyte.announces.action.Action;
import cc.kickbyte.announces.util.Text;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class ConsoleAction implements Action {
    private final CommandSender console = Bukkit.getConsoleSender();
    private final AmazingAnnounces plugin;

    public ConsoleAction(AmazingAnnounces plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run(String data, Player player) {
        Bukkit.getScheduler().runTask(plugin, () -> {
            Bukkit.dispatchCommand(console, Text.placeholders(data, player));
        });
    }
}
