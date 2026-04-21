package cc.kickbyte.announces.action;

import org.bukkit.entity.Player;

public interface Action {
    void run(String data, Player player);
}
