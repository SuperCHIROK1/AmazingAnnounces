package cc.kickbyte.announces.action.impl;

import cc.kickbyte.announces.action.Action;
import cc.kickbyte.announces.util.Text;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;

import java.time.Duration;

public class TitleAction implements Action {
    @Override
    public void run(String data, Player player) {
        String[] args = data.split(";");
        Duration fadeIn = Duration.ofMillis(500);
        Duration stay = Duration.ofMillis(2000);
        Duration fadeOut = Duration.ofMillis(500);

        if (args.length > 2) {
            fadeIn = Duration.ofMillis(Long.parseLong(args[2]));
            stay = Duration.ofMillis(Long.parseLong(args[3]));
            fadeOut = Duration.ofMillis(Long.parseLong(args[4]));
        }

        player.showTitle(Title.title(
                Text.colorize(args[0], player),
                Text.colorize(args[1], player),
                Title.Times.times(fadeIn, stay, fadeOut)
        ));
    }
}
