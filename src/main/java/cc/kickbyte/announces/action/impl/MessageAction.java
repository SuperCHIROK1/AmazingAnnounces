package cc.kickbyte.announces.action.impl;

import cc.kickbyte.announces.action.Action;
import cc.kickbyte.announces.util.Text;
import org.bukkit.entity.Player;

public class MessageAction implements Action {
    @Override
    public void run(String data, Player player) {
        player.sendMessage(Text.colorize(data, player));
    }
}
