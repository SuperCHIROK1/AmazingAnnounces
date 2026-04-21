package cc.kickbyte.announces.action.impl;

import cc.kickbyte.announces.AmazingAnnounces;
import cc.kickbyte.announces.action.Action;
import cc.kickbyte.announces.util.Text;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class PlayerAction implements Action {
    private final AmazingAnnounces plugin;

    public PlayerAction(AmazingAnnounces plugin) {
        this.plugin = plugin;
    }

    @Override
    public void run(String data, Player player) {
        Bukkit.getScheduler().runTask(plugin, () -> {
            player.performCommand(Text.placeholders(data, player));
        });
    }
}
